package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class gwb extends fwb {
    public final stb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final el9 c;
    public final jwb d;

    public gwb(jwb jwbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = jwbVar;
        stb stbVar = new stb(null);
        this.a = stbVar;
        el9 el9Var = new el9(null);
        this.c = el9Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            stbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            stbVar.a();
        }
        el9Var.i = true;
        el9Var.e(jm9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override
    public final void a(Canvas canvas, float f) {
        ImageReceiver imageReceiver;
        int i;
        el9 el9Var = this.c;
        pn pnVar = el9Var.b;
        if (pnVar != null) {
            imageReceiver = pnVar.k;
        } else {
            imageReceiver = el9Var.a;
        }
        if (imageReceiver != null && imageReceiver.C() && imageReceiver.B()) {
            qj9 x = imageReceiver.x();
            if (x != null && x.u()) {
                return;
            }
            jwb jwbVar = this.d;
            double d = jwbVar.d;
            TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
            TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
            float f2 = (float) (((mediaAreaCoordinates.x * d) / 100.0d) + jwbVar.b);
            double d2 = jwbVar.c;
            double d3 = jwbVar.e;
            float f3 = (float) (((mediaAreaCoordinates.y * d3) / 100.0d) + d2);
            float f4 = ((float) ((d * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
            float f5 = ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
            stb stbVar = this.a;
            stbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
            stbVar.e = (int) (255.0f * f);
            canvas.save();
            double d4 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
            if (d4 != 0.0d) {
                canvas.rotate((float) d4, f2, f3);
            }
            Rect rect = an.Q;
            float height = (stbVar.getBounds().height() * 0.61f) / 2.0f;
            rect.set((int) (stbVar.getBounds().centerX() - height), (int) (stbVar.getBounds().centerY() - height), (int) (stbVar.getBounds().centerX() + height), (int) (stbVar.getBounds().centerY() + height));
            stbVar.c(1.0f);
            stbVar.draw(canvas);
            el9Var.c(rect);
            el9Var.h = f;
            if (stbVar.a == 1) {
                i = -1;
            } else {
                i = -16777216;
            }
            el9Var.d(i);
            el9Var.a(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override
    public final void c(View view) {
        el9 el9Var = this.c;
        if (el9Var.f == view) {
            return;
        }
        if (el9Var.g) {
            el9Var.b(false);
            el9Var.f = view;
            el9Var.b(true);
            return;
        }
        el9Var.f = view;
    }
}
