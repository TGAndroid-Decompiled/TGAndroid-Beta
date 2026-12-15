package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class imb extends hmb {
    public final ujb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final oc9 c;
    public final lmb d;

    public imb(lmb lmbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = lmbVar;
        ujb ujbVar = new ujb(null);
        this.a = ujbVar;
        oc9 oc9Var = new oc9(null);
        this.c = oc9Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            ujbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            ujbVar.a();
        }
        oc9Var.i = true;
        oc9Var.e(ud9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override
    public final void a(Canvas canvas, float f) {
        ImageReceiver imageReceiver;
        int i;
        oc9 oc9Var = this.c;
        qm qmVar = oc9Var.b;
        if (qmVar != null) {
            imageReceiver = qmVar.k;
        } else {
            imageReceiver = oc9Var.a;
        }
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            ab9 y = imageReceiver.y();
            if (y != null && y.u()) {
                return;
            }
            lmb lmbVar = this.d;
            double d = lmbVar.d;
            TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
            TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
            float f2 = (float) (((mediaAreaCoordinates.x * d) / 100.0d) + lmbVar.b);
            double d2 = lmbVar.c;
            double d3 = lmbVar.e;
            float f3 = (float) (((mediaAreaCoordinates.y * d3) / 100.0d) + d2);
            float f4 = ((float) ((d * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
            float f5 = ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
            ujb ujbVar = this.a;
            ujbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
            ujbVar.e = (int) (255.0f * f);
            canvas.save();
            double d4 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
            if (d4 != 0.0d) {
                canvas.rotate((float) d4, f2, f3);
            }
            Rect rect = bm.Q;
            float height = (ujbVar.getBounds().height() * 0.61f) / 2.0f;
            rect.set((int) (ujbVar.getBounds().centerX() - height), (int) (ujbVar.getBounds().centerY() - height), (int) (ujbVar.getBounds().centerX() + height), (int) (ujbVar.getBounds().centerY() + height));
            ujbVar.c(1.0f);
            ujbVar.draw(canvas);
            oc9Var.c(rect);
            oc9Var.h = f;
            if (ujbVar.a == 1) {
                i = -1;
            } else {
                i = -16777216;
            }
            oc9Var.d(i);
            oc9Var.a(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override
    public final void c(View view) {
        oc9 oc9Var = this.c;
        if (oc9Var.f == view) {
            return;
        }
        if (oc9Var.g) {
            oc9Var.b(false);
            oc9Var.f = view;
            oc9Var.b(true);
            return;
        }
        oc9Var.f = view;
    }
}
