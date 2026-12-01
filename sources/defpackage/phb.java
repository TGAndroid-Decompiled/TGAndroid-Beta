package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class phb extends ohb {
    public final bfb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final g89 c;
    public final shb d;

    public phb(shb shbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = shbVar;
        bfb bfbVar = new bfb(null);
        this.a = bfbVar;
        g89 g89Var = new g89(null);
        this.c = g89Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            bfbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            bfbVar.a();
        }
        g89Var.i = true;
        g89Var.e(m99.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override
    public final void a(Canvas canvas, float f) {
        ImageReceiver imageReceiver;
        int i;
        g89 g89Var = this.c;
        vl vlVar = g89Var.b;
        if (vlVar != null) {
            imageReceiver = vlVar.k;
        } else {
            imageReceiver = g89Var.a;
        }
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            r69 y = imageReceiver.y();
            if (y != null && y.t()) {
                return;
            }
            shb shbVar = this.d;
            double d = shbVar.d;
            TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
            TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
            float f2 = (float) (((mediaAreaCoordinates.x * d) / 100.0d) + shbVar.b);
            double d2 = shbVar.c;
            double d3 = shbVar.e;
            float f3 = (float) (((mediaAreaCoordinates.y * d3) / 100.0d) + d2);
            float f4 = ((float) ((d * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
            float f5 = ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
            bfb bfbVar = this.a;
            bfbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
            bfbVar.e = (int) (255.0f * f);
            canvas.save();
            double d4 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
            if (d4 != 0.0d) {
                canvas.rotate((float) d4, f2, f3);
            }
            Rect rect = gl.Q;
            float height = (bfbVar.getBounds().height() * 0.61f) / 2.0f;
            rect.set((int) (bfbVar.getBounds().centerX() - height), (int) (bfbVar.getBounds().centerY() - height), (int) (bfbVar.getBounds().centerX() + height), (int) (bfbVar.getBounds().centerY() + height));
            bfbVar.c(1.0f);
            bfbVar.draw(canvas);
            g89Var.c(rect);
            g89Var.h = f;
            if (bfbVar.a == 1) {
                i = -1;
            } else {
                i = -16777216;
            }
            g89Var.d(i);
            g89Var.a(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override
    public final void c(View view) {
        g89 g89Var = this.c;
        if (g89Var.f == view) {
            return;
        }
        if (g89Var.g) {
            g89Var.b(false);
            g89Var.f = view;
            g89Var.b(true);
            return;
        }
        g89Var.f = view;
    }
}
