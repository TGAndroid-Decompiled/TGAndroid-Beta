package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class nfb extends mfb {
    public final zcb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final f69 c;
    public final qfb d;

    public nfb(qfb qfbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = qfbVar;
        zcb zcbVar = new zcb(null);
        this.a = zcbVar;
        f69 f69Var = new f69(null);
        this.c = f69Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            zcbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            zcbVar.a();
        }
        f69Var.i = true;
        f69Var.e(l79.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override
    public final void a(Canvas canvas, float f) {
        ImageReceiver imageReceiver;
        int i;
        f69 f69Var = this.c;
        wm wmVar = f69Var.b;
        if (wmVar != null) {
            imageReceiver = wmVar.k;
        } else {
            imageReceiver = f69Var.a;
        }
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            q49 y = imageReceiver.y();
            if (y != null && y.t()) {
                return;
            }
            qfb qfbVar = this.d;
            double d = qfbVar.d;
            TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
            TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
            float f2 = (float) (((mediaAreaCoordinates.x * d) / 100.0d) + qfbVar.b);
            double d2 = qfbVar.c;
            double d3 = qfbVar.e;
            float f3 = (float) (((mediaAreaCoordinates.y * d3) / 100.0d) + d2);
            float f4 = ((float) ((d * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
            float f5 = ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
            zcb zcbVar = this.a;
            zcbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
            zcbVar.e = (int) (255.0f * f);
            canvas.save();
            double d4 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
            if (d4 != 0.0d) {
                canvas.rotate((float) d4, f2, f3);
            }
            Rect rect = hm.Q;
            float height = (zcbVar.getBounds().height() * 0.61f) / 2.0f;
            rect.set((int) (zcbVar.getBounds().centerX() - height), (int) (zcbVar.getBounds().centerY() - height), (int) (zcbVar.getBounds().centerX() + height), (int) (zcbVar.getBounds().centerY() + height));
            zcbVar.c(1.0f);
            zcbVar.draw(canvas);
            f69Var.c(rect);
            f69Var.h = f;
            if (zcbVar.a == 1) {
                i = -1;
            } else {
                i = -16777216;
            }
            f69Var.d(i);
            f69Var.a(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override
    public final void c(View view) {
        f69 f69Var = this.c;
        if (f69Var.f == view) {
            return;
        }
        if (f69Var.g) {
            f69Var.b(false);
            f69Var.f = view;
            f69Var.b(true);
            return;
        }
        f69Var.f = view;
    }
}
