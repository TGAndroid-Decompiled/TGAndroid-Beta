package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class mhb extends lhb {
    public final yeb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final d89 c;
    public final phb d;

    public mhb(phb phbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = phbVar;
        yeb yebVar = new yeb(null);
        this.a = yebVar;
        d89 d89Var = new d89(null);
        this.c = d89Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            yebVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            yebVar.a();
        }
        d89Var.i = true;
        d89Var.e(k99.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override
    public final void a(Canvas canvas, float f) {
        ImageReceiver imageReceiver;
        int i;
        d89 d89Var = this.c;
        vl vlVar = d89Var.b;
        if (vlVar != null) {
            imageReceiver = vlVar.k;
        } else {
            imageReceiver = d89Var.a;
        }
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            o69 y = imageReceiver.y();
            if (y != null && y.t()) {
                return;
            }
            phb phbVar = this.d;
            double d = phbVar.d;
            TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
            TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
            float f2 = (float) (((mediaAreaCoordinates.x * d) / 100.0d) + phbVar.b);
            double d2 = phbVar.c;
            double d3 = phbVar.e;
            float f3 = (float) (((mediaAreaCoordinates.y * d3) / 100.0d) + d2);
            float f4 = ((float) ((d * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
            float f5 = ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
            yeb yebVar = this.a;
            yebVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
            yebVar.e = (int) (255.0f * f);
            canvas.save();
            double d4 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
            if (d4 != 0.0d) {
                canvas.rotate((float) d4, f2, f3);
            }
            Rect rect = gl.Q;
            float height = (yebVar.getBounds().height() * 0.61f) / 2.0f;
            rect.set((int) (yebVar.getBounds().centerX() - height), (int) (yebVar.getBounds().centerY() - height), (int) (yebVar.getBounds().centerX() + height), (int) (yebVar.getBounds().centerY() + height));
            yebVar.c(1.0f);
            yebVar.draw(canvas);
            d89Var.c(rect);
            d89Var.h = f;
            if (yebVar.a == 1) {
                i = -1;
            } else {
                i = -16777216;
            }
            d89Var.d(i);
            d89Var.a(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override
    public final void c(View view) {
        d89 d89Var = this.c;
        if (d89Var.f == view) {
            return;
        }
        if (d89Var.g) {
            d89Var.b(false);
            d89Var.f = view;
            d89Var.b(true);
            return;
        }
        d89Var.f = view;
    }
}
