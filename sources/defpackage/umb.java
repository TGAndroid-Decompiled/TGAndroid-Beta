package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class umb extends tmb {
    public final gkb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final uc9 c;
    public final xmb d;

    public umb(xmb xmbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = xmbVar;
        gkb gkbVar = new gkb(null);
        this.a = gkbVar;
        uc9 uc9Var = new uc9(null);
        this.c = uc9Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            gkbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            gkbVar.a();
        }
        uc9Var.i = true;
        uc9Var.e(ae9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override
    public final void a(Canvas canvas, float f) {
        ImageReceiver imageReceiver;
        int i;
        uc9 uc9Var = this.c;
        qm qmVar = uc9Var.b;
        if (qmVar != null) {
            imageReceiver = qmVar.k;
        } else {
            imageReceiver = uc9Var.a;
        }
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            gb9 y = imageReceiver.y();
            if (y != null && y.u()) {
                return;
            }
            xmb xmbVar = this.d;
            double d = xmbVar.d;
            TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
            TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
            float f2 = (float) (((mediaAreaCoordinates.x * d) / 100.0d) + xmbVar.b);
            double d2 = xmbVar.c;
            double d3 = xmbVar.e;
            float f3 = (float) (((mediaAreaCoordinates.y * d3) / 100.0d) + d2);
            float f4 = ((float) ((d * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
            float f5 = ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
            gkb gkbVar = this.a;
            gkbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
            gkbVar.e = (int) (255.0f * f);
            canvas.save();
            double d4 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
            if (d4 != 0.0d) {
                canvas.rotate((float) d4, f2, f3);
            }
            Rect rect = bm.Q;
            float height = (gkbVar.getBounds().height() * 0.61f) / 2.0f;
            rect.set((int) (gkbVar.getBounds().centerX() - height), (int) (gkbVar.getBounds().centerY() - height), (int) (gkbVar.getBounds().centerX() + height), (int) (gkbVar.getBounds().centerY() + height));
            gkbVar.c(1.0f);
            gkbVar.draw(canvas);
            uc9Var.c(rect);
            uc9Var.h = f;
            if (gkbVar.a == 1) {
                i = -1;
            } else {
                i = -16777216;
            }
            uc9Var.d(i);
            uc9Var.a(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override
    public final void c(View view) {
        uc9 uc9Var = this.c;
        if (uc9Var.f == view) {
            return;
        }
        if (uc9Var.g) {
            uc9Var.b(false);
            uc9Var.f = view;
            uc9Var.b(true);
            return;
        }
        uc9Var.f = view;
    }
}
