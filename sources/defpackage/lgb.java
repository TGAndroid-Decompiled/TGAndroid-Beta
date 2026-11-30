package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class lgb extends kgb {
    public final xdb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final d79 c;
    public final ogb d;

    public lgb(ogb ogbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = ogbVar;
        xdb xdbVar = new xdb(null);
        this.a = xdbVar;
        d79 d79Var = new d79(null);
        this.c = d79Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            xdbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            xdbVar.a();
        }
        d79Var.i = true;
        d79Var.e(k89.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override
    public final void a(Canvas canvas, float f) {
        ImageReceiver imageReceiver;
        int i;
        d79 d79Var = this.c;
        wl wlVar = d79Var.b;
        if (wlVar != null) {
            imageReceiver = wlVar.k;
        } else {
            imageReceiver = d79Var.a;
        }
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            p59 y = imageReceiver.y();
            if (y != null && y.t()) {
                return;
            }
            ogb ogbVar = this.d;
            double d = ogbVar.d;
            TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
            TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
            float f2 = (float) (((mediaAreaCoordinates.x * d) / 100.0d) + ogbVar.b);
            double d2 = ogbVar.c;
            double d3 = ogbVar.e;
            float f3 = (float) (((mediaAreaCoordinates.y * d3) / 100.0d) + d2);
            float f4 = ((float) ((d * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
            float f5 = ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
            xdb xdbVar = this.a;
            xdbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
            xdbVar.e = (int) (255.0f * f);
            canvas.save();
            double d4 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
            if (d4 != 0.0d) {
                canvas.rotate((float) d4, f2, f3);
            }
            Rect rect = hl.Q;
            float height = (xdbVar.getBounds().height() * 0.61f) / 2.0f;
            rect.set((int) (xdbVar.getBounds().centerX() - height), (int) (xdbVar.getBounds().centerY() - height), (int) (xdbVar.getBounds().centerX() + height), (int) (xdbVar.getBounds().centerY() + height));
            xdbVar.c(1.0f);
            xdbVar.draw(canvas);
            d79Var.c(rect);
            d79Var.h = f;
            if (xdbVar.a == 1) {
                i = -1;
            } else {
                i = -16777216;
            }
            d79Var.d(i);
            d79Var.a(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override
    public final void c(View view) {
        d79 d79Var = this.c;
        if (d79Var.f == view) {
            return;
        }
        if (d79Var.g) {
            d79Var.b(false);
            d79Var.f = view;
            d79Var.b(true);
            return;
        }
        d79Var.f = view;
    }
}
