package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class smb extends rmb {
    public final ekb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final sc9 c;
    public final vmb d;

    public smb(vmb vmbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = vmbVar;
        ekb ekbVar = new ekb(null);
        this.a = ekbVar;
        sc9 sc9Var = new sc9(null);
        this.c = sc9Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            ekbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            ekbVar.a();
        }
        sc9Var.i = true;
        sc9Var.e(yd9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override
    public final void a(Canvas canvas, float f) {
        ImageReceiver imageReceiver;
        int i;
        sc9 sc9Var = this.c;
        qm qmVar = sc9Var.b;
        if (qmVar != null) {
            imageReceiver = qmVar.k;
        } else {
            imageReceiver = sc9Var.a;
        }
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            eb9 y = imageReceiver.y();
            if (y != null && y.u()) {
                return;
            }
            vmb vmbVar = this.d;
            double d = vmbVar.d;
            TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
            TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
            float f2 = (float) (((mediaAreaCoordinates.x * d) / 100.0d) + vmbVar.b);
            double d2 = vmbVar.c;
            double d3 = vmbVar.e;
            float f3 = (float) (((mediaAreaCoordinates.y * d3) / 100.0d) + d2);
            float f4 = ((float) ((d * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
            float f5 = ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
            ekb ekbVar = this.a;
            ekbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
            ekbVar.e = (int) (255.0f * f);
            canvas.save();
            double d4 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
            if (d4 != 0.0d) {
                canvas.rotate((float) d4, f2, f3);
            }
            Rect rect = bm.Q;
            float height = (ekbVar.getBounds().height() * 0.61f) / 2.0f;
            rect.set((int) (ekbVar.getBounds().centerX() - height), (int) (ekbVar.getBounds().centerY() - height), (int) (ekbVar.getBounds().centerX() + height), (int) (ekbVar.getBounds().centerY() + height));
            ekbVar.c(1.0f);
            ekbVar.draw(canvas);
            sc9Var.c(rect);
            sc9Var.h = f;
            if (ekbVar.a == 1) {
                i = -1;
            } else {
                i = -16777216;
            }
            sc9Var.d(i);
            sc9Var.a(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override
    public final void c(View view) {
        sc9 sc9Var = this.c;
        if (sc9Var.f == view) {
            return;
        }
        if (sc9Var.g) {
            sc9Var.b(false);
            sc9Var.f = view;
            sc9Var.b(true);
            return;
        }
        sc9Var.f = view;
    }
}
