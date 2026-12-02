package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class jib extends iib {
    public final vfb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final z89 c;
    public final mib d;

    public jib(mib mibVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = mibVar;
        vfb vfbVar = new vfb(null);
        this.a = vfbVar;
        z89 z89Var = new z89(null);
        this.c = z89Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            vfbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            vfbVar.a();
        }
        z89Var.i = true;
        z89Var.e(fa9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override
    public final void a(Canvas canvas, float f) {
        ImageReceiver imageReceiver;
        int i;
        z89 z89Var = this.c;
        dm dmVar = z89Var.b;
        if (dmVar != null) {
            imageReceiver = dmVar.k;
        } else {
            imageReceiver = z89Var.a;
        }
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            l79 y = imageReceiver.y();
            if (y != null && y.t()) {
                return;
            }
            mib mibVar = this.d;
            double d = mibVar.d;
            TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
            TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
            float f2 = (float) (((mediaAreaCoordinates.x * d) / 100.0d) + mibVar.b);
            double d2 = mibVar.c;
            double d3 = mibVar.e;
            float f3 = (float) (((mediaAreaCoordinates.y * d3) / 100.0d) + d2);
            float f4 = ((float) ((d * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
            float f5 = ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
            vfb vfbVar = this.a;
            vfbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
            vfbVar.e = (int) (255.0f * f);
            canvas.save();
            double d4 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
            if (d4 != 0.0d) {
                canvas.rotate((float) d4, f2, f3);
            }
            Rect rect = ol.Q;
            float height = (vfbVar.getBounds().height() * 0.61f) / 2.0f;
            rect.set((int) (vfbVar.getBounds().centerX() - height), (int) (vfbVar.getBounds().centerY() - height), (int) (vfbVar.getBounds().centerX() + height), (int) (vfbVar.getBounds().centerY() + height));
            vfbVar.c(1.0f);
            vfbVar.draw(canvas);
            z89Var.c(rect);
            z89Var.h = f;
            if (vfbVar.a == 1) {
                i = -1;
            } else {
                i = -16777216;
            }
            z89Var.d(i);
            z89Var.a(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override
    public final void c(View view) {
        z89 z89Var = this.c;
        if (z89Var.f == view) {
            return;
        }
        if (z89Var.g) {
            z89Var.b(false);
            z89Var.f = view;
            z89Var.b(true);
            return;
        }
        z89Var.f = view;
    }
}
