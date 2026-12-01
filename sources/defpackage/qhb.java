package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class qhb extends phb {
    public final cfb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final h89 c;
    public final thb d;

    public qhb(thb thbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = thbVar;
        cfb cfbVar = new cfb(null);
        this.a = cfbVar;
        h89 h89Var = new h89(null);
        this.c = h89Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            cfbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            cfbVar.a();
        }
        h89Var.i = true;
        h89Var.e(o99.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override
    public final void a(Canvas canvas, float f) {
        ImageReceiver imageReceiver;
        int i;
        h89 h89Var = this.c;
        vl vlVar = h89Var.b;
        if (vlVar != null) {
            imageReceiver = vlVar.k;
        } else {
            imageReceiver = h89Var.a;
        }
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            t69 y = imageReceiver.y();
            if (y != null && y.t()) {
                return;
            }
            thb thbVar = this.d;
            double d = thbVar.d;
            TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
            TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
            float f2 = (float) (((mediaAreaCoordinates.x * d) / 100.0d) + thbVar.b);
            double d2 = thbVar.c;
            double d3 = thbVar.e;
            float f3 = (float) (((mediaAreaCoordinates.y * d3) / 100.0d) + d2);
            float f4 = ((float) ((d * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
            float f5 = ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
            cfb cfbVar = this.a;
            cfbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
            cfbVar.e = (int) (255.0f * f);
            canvas.save();
            double d4 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
            if (d4 != 0.0d) {
                canvas.rotate((float) d4, f2, f3);
            }
            Rect rect = gl.Q;
            float height = (cfbVar.getBounds().height() * 0.61f) / 2.0f;
            rect.set((int) (cfbVar.getBounds().centerX() - height), (int) (cfbVar.getBounds().centerY() - height), (int) (cfbVar.getBounds().centerX() + height), (int) (cfbVar.getBounds().centerY() + height));
            cfbVar.c(1.0f);
            cfbVar.draw(canvas);
            h89Var.c(rect);
            h89Var.h = f;
            if (cfbVar.a == 1) {
                i = -1;
            } else {
                i = -16777216;
            }
            h89Var.d(i);
            h89Var.a(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override
    public final void c(View view) {
        h89 h89Var = this.c;
        if (h89Var.f == view) {
            return;
        }
        if (h89Var.g) {
            h89Var.b(false);
            h89Var.f = view;
            h89Var.b(true);
            return;
        }
        h89Var.f = view;
    }
}
