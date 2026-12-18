package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class mub extends lub {
    public final xrb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final qj9 c;
    public final pub d;

    public mub(pub pubVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = pubVar;
        xrb xrbVar = new xrb(null);
        this.a = xrbVar;
        qj9 qj9Var = new qj9(null);
        this.c = qj9Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            xrbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            xrbVar.a();
        }
        qj9Var.i = true;
        qj9Var.e(vk9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override
    public final void a(Canvas canvas, float f) {
        ImageReceiver imageReceiver;
        int i;
        qj9 qj9Var = this.c;
        rm rmVar = qj9Var.b;
        if (rmVar != null) {
            imageReceiver = rmVar.k;
        } else {
            imageReceiver = qj9Var.a;
        }
        if (imageReceiver != null && imageReceiver.C() && imageReceiver.B()) {
            bi9 x = imageReceiver.x();
            if (x != null && x.u()) {
                return;
            }
            pub pubVar = this.d;
            double d = pubVar.d;
            TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
            TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
            float f2 = (float) (((mediaAreaCoordinates.x * d) / 100.0d) + pubVar.b);
            double d2 = pubVar.c;
            double d3 = pubVar.e;
            float f3 = (float) (((mediaAreaCoordinates.y * d3) / 100.0d) + d2);
            float f4 = ((float) ((d * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
            float f5 = ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
            xrb xrbVar = this.a;
            xrbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
            xrbVar.e = (int) (255.0f * f);
            canvas.save();
            double d4 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
            if (d4 != 0.0d) {
                canvas.rotate((float) d4, f2, f3);
            }
            Rect rect = cm.Q;
            float height = (xrbVar.getBounds().height() * 0.61f) / 2.0f;
            rect.set((int) (xrbVar.getBounds().centerX() - height), (int) (xrbVar.getBounds().centerY() - height), (int) (xrbVar.getBounds().centerX() + height), (int) (xrbVar.getBounds().centerY() + height));
            xrbVar.c(1.0f);
            xrbVar.draw(canvas);
            qj9Var.c(rect);
            qj9Var.h = f;
            if (xrbVar.a == 1) {
                i = -1;
            } else {
                i = -16777216;
            }
            qj9Var.d(i);
            qj9Var.a(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override
    public final void c(View view) {
        qj9 qj9Var = this.c;
        if (qj9Var.f == view) {
            return;
        }
        if (qj9Var.g) {
            qj9Var.b(false);
            qj9Var.f = view;
            qj9Var.b(true);
            return;
        }
        qj9Var.f = view;
    }
}
