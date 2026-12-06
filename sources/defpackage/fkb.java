package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class fkb extends ekb {
    public final rhb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final qa9 c;
    public final ikb d;

    public fkb(ikb ikbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = ikbVar;
        rhb rhbVar = new rhb(null);
        this.a = rhbVar;
        qa9 qa9Var = new qa9(null);
        this.c = qa9Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            rhbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            rhbVar.a();
        }
        qa9Var.i = true;
        qa9Var.e(wb9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override
    public final void a(Canvas canvas, float f) {
        ImageReceiver imageReceiver;
        int i;
        qa9 qa9Var = this.c;
        jm jmVar = qa9Var.b;
        if (jmVar != null) {
            imageReceiver = jmVar.k;
        } else {
            imageReceiver = qa9Var.a;
        }
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            d99 y = imageReceiver.y();
            if (y != null && y.u()) {
                return;
            }
            ikb ikbVar = this.d;
            double d = ikbVar.d;
            TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
            TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
            float f2 = (float) (((mediaAreaCoordinates.x * d) / 100.0d) + ikbVar.b);
            double d2 = ikbVar.c;
            double d3 = ikbVar.e;
            float f3 = (float) (((mediaAreaCoordinates.y * d3) / 100.0d) + d2);
            float f4 = ((float) ((d * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
            float f5 = ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
            rhb rhbVar = this.a;
            rhbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
            rhbVar.e = (int) (255.0f * f);
            canvas.save();
            double d4 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
            if (d4 != 0.0d) {
                canvas.rotate((float) d4, f2, f3);
            }
            Rect rect = ul.Q;
            float height = (rhbVar.getBounds().height() * 0.61f) / 2.0f;
            rect.set((int) (rhbVar.getBounds().centerX() - height), (int) (rhbVar.getBounds().centerY() - height), (int) (rhbVar.getBounds().centerX() + height), (int) (rhbVar.getBounds().centerY() + height));
            rhbVar.c(1.0f);
            rhbVar.draw(canvas);
            qa9Var.c(rect);
            qa9Var.h = f;
            if (rhbVar.a == 1) {
                i = -1;
            } else {
                i = -16777216;
            }
            qa9Var.d(i);
            qa9Var.a(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override
    public final void c(View view) {
        qa9 qa9Var = this.c;
        if (qa9Var.f == view) {
            return;
        }
        if (qa9Var.g) {
            qa9Var.b(false);
            qa9Var.f = view;
            qa9Var.b(true);
            return;
        }
        qa9Var.f = view;
    }
}
