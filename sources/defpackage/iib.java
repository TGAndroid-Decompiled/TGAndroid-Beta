package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class iib extends hib {
    public final ufb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final y89 c;
    public final lib d;

    public iib(lib libVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = libVar;
        ufb ufbVar = new ufb(null);
        this.a = ufbVar;
        y89 y89Var = new y89(null);
        this.c = y89Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            ufbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            ufbVar.a();
        }
        y89Var.i = true;
        y89Var.e(ea9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override
    public final void a(Canvas canvas, float f) {
        ImageReceiver imageReceiver;
        int i;
        y89 y89Var = this.c;
        dm dmVar = y89Var.b;
        if (dmVar != null) {
            imageReceiver = dmVar.k;
        } else {
            imageReceiver = y89Var.a;
        }
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            k79 y = imageReceiver.y();
            if (y != null && y.u()) {
                return;
            }
            lib libVar = this.d;
            double d = libVar.d;
            TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
            TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
            float f2 = (float) (((mediaAreaCoordinates.x * d) / 100.0d) + libVar.b);
            double d2 = libVar.c;
            double d3 = libVar.e;
            float f3 = (float) (((mediaAreaCoordinates.y * d3) / 100.0d) + d2);
            float f4 = ((float) ((d * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
            float f5 = ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
            ufb ufbVar = this.a;
            ufbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
            ufbVar.e = (int) (255.0f * f);
            canvas.save();
            double d4 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
            if (d4 != 0.0d) {
                canvas.rotate((float) d4, f2, f3);
            }
            Rect rect = ol.Q;
            float height = (ufbVar.getBounds().height() * 0.61f) / 2.0f;
            rect.set((int) (ufbVar.getBounds().centerX() - height), (int) (ufbVar.getBounds().centerY() - height), (int) (ufbVar.getBounds().centerX() + height), (int) (ufbVar.getBounds().centerY() + height));
            ufbVar.c(1.0f);
            ufbVar.draw(canvas);
            y89Var.c(rect);
            y89Var.h = f;
            if (ufbVar.a == 1) {
                i = -1;
            } else {
                i = -16777216;
            }
            y89Var.d(i);
            y89Var.a(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override
    public final void c(View view) {
        y89 y89Var = this.c;
        if (y89Var.f == view) {
            return;
        }
        if (y89Var.g) {
            y89Var.b(false);
            y89Var.f = view;
            y89Var.b(true);
            return;
        }
        y89Var.f = view;
    }
}
