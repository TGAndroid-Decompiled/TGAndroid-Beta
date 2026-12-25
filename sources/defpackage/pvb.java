package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class pvb extends ovb {
    public final btb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final kk9 c;
    public final svb d;

    public pvb(svb svbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = svbVar;
        btb btbVar = new btb(null);
        this.a = btbVar;
        kk9 kk9Var = new kk9(null);
        this.c = kk9Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            btbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            btbVar.a();
        }
        kk9Var.i = true;
        kk9Var.e(pl9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override
    public final void a(Canvas canvas, float f) {
        ImageReceiver imageReceiver;
        int i;
        kk9 kk9Var = this.c;
        rn rnVar = kk9Var.b;
        if (rnVar != null) {
            imageReceiver = rnVar.k;
        } else {
            imageReceiver = kk9Var.a;
        }
        if (imageReceiver != null && imageReceiver.C() && imageReceiver.B()) {
            vi9 x = imageReceiver.x();
            if (x != null && x.u()) {
                return;
            }
            svb svbVar = this.d;
            double d = svbVar.d;
            TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
            TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
            float f2 = (float) (((mediaAreaCoordinates.x * d) / 100.0d) + svbVar.b);
            double d2 = svbVar.c;
            double d3 = svbVar.e;
            float f3 = (float) (((mediaAreaCoordinates.y * d3) / 100.0d) + d2);
            float f4 = ((float) ((d * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
            float f5 = ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
            btb btbVar = this.a;
            btbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
            btbVar.e = (int) (255.0f * f);
            canvas.save();
            double d4 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
            if (d4 != 0.0d) {
                canvas.rotate((float) d4, f2, f3);
            }
            Rect rect = cn.Q;
            float height = (btbVar.getBounds().height() * 0.61f) / 2.0f;
            rect.set((int) (btbVar.getBounds().centerX() - height), (int) (btbVar.getBounds().centerY() - height), (int) (btbVar.getBounds().centerX() + height), (int) (btbVar.getBounds().centerY() + height));
            btbVar.c(1.0f);
            btbVar.draw(canvas);
            kk9Var.c(rect);
            kk9Var.h = f;
            if (btbVar.a == 1) {
                i = -1;
            } else {
                i = -16777216;
            }
            kk9Var.d(i);
            kk9Var.a(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override
    public final void c(View view) {
        kk9 kk9Var = this.c;
        if (kk9Var.f == view) {
            return;
        }
        if (kk9Var.g) {
            kk9Var.b(false);
            kk9Var.f = view;
            kk9Var.b(true);
            return;
        }
        kk9Var.f = view;
    }
}
