package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class nwb extends mwb {
    public final ztb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final kl9 c;
    public final qwb d;

    public nwb(qwb qwbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = qwbVar;
        ztb ztbVar = new ztb(null);
        this.a = ztbVar;
        kl9 kl9Var = new kl9(null);
        this.c = kl9Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            ztbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            ztbVar.a();
        }
        kl9Var.i = true;
        kl9Var.e(pm9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override
    public final void a(Canvas canvas, float f) {
        ImageReceiver imageReceiver;
        int i;
        kl9 kl9Var = this.c;
        rn rnVar = kl9Var.b;
        if (rnVar != null) {
            imageReceiver = rnVar.k;
        } else {
            imageReceiver = kl9Var.a;
        }
        if (imageReceiver != null && imageReceiver.C() && imageReceiver.B()) {
            vj9 x = imageReceiver.x();
            if (x != null && x.u()) {
                return;
            }
            qwb qwbVar = this.d;
            double d = qwbVar.d;
            TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
            TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
            float f2 = (float) (((mediaAreaCoordinates.x * d) / 100.0d) + qwbVar.b);
            double d2 = qwbVar.c;
            double d3 = qwbVar.e;
            float f3 = (float) (((mediaAreaCoordinates.y * d3) / 100.0d) + d2);
            float f4 = ((float) ((d * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
            float f5 = ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
            ztb ztbVar = this.a;
            ztbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
            ztbVar.e = (int) (255.0f * f);
            canvas.save();
            double d4 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
            if (d4 != 0.0d) {
                canvas.rotate((float) d4, f2, f3);
            }
            Rect rect = cn.Q;
            float height = (ztbVar.getBounds().height() * 0.61f) / 2.0f;
            rect.set((int) (ztbVar.getBounds().centerX() - height), (int) (ztbVar.getBounds().centerY() - height), (int) (ztbVar.getBounds().centerX() + height), (int) (ztbVar.getBounds().centerY() + height));
            ztbVar.c(1.0f);
            ztbVar.draw(canvas);
            kl9Var.c(rect);
            kl9Var.h = f;
            if (ztbVar.a == 1) {
                i = -1;
            } else {
                i = -16777216;
            }
            kl9Var.d(i);
            kl9Var.a(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override
    public final void c(View view) {
        kl9 kl9Var = this.c;
        if (kl9Var.f == view) {
            return;
        }
        if (kl9Var.g) {
            kl9Var.b(false);
            kl9Var.f = view;
            kl9Var.b(true);
            return;
        }
        kl9Var.f = view;
    }
}
