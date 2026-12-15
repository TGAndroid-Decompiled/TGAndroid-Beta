package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class pmb extends omb {
    public final bkb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final rc9 c;
    public final smb d;

    public pmb(smb smbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = smbVar;
        bkb bkbVar = new bkb(null);
        this.a = bkbVar;
        rc9 rc9Var = new rc9(null);
        this.c = rc9Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            bkbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            bkbVar.a();
        }
        rc9Var.i = true;
        rc9Var.e(xd9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override
    public final void a(Canvas canvas, float f) {
        ImageReceiver imageReceiver;
        int i;
        rc9 rc9Var = this.c;
        qm qmVar = rc9Var.b;
        if (qmVar != null) {
            imageReceiver = qmVar.k;
        } else {
            imageReceiver = rc9Var.a;
        }
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            db9 y = imageReceiver.y();
            if (y != null && y.u()) {
                return;
            }
            smb smbVar = this.d;
            double d = smbVar.d;
            TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
            TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
            float f2 = (float) (((mediaAreaCoordinates.x * d) / 100.0d) + smbVar.b);
            double d2 = smbVar.c;
            double d3 = smbVar.e;
            float f3 = (float) (((mediaAreaCoordinates.y * d3) / 100.0d) + d2);
            float f4 = ((float) ((d * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
            float f5 = ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
            bkb bkbVar = this.a;
            bkbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
            bkbVar.e = (int) (255.0f * f);
            canvas.save();
            double d4 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
            if (d4 != 0.0d) {
                canvas.rotate((float) d4, f2, f3);
            }
            Rect rect = bm.Q;
            float height = (bkbVar.getBounds().height() * 0.61f) / 2.0f;
            rect.set((int) (bkbVar.getBounds().centerX() - height), (int) (bkbVar.getBounds().centerY() - height), (int) (bkbVar.getBounds().centerX() + height), (int) (bkbVar.getBounds().centerY() + height));
            bkbVar.c(1.0f);
            bkbVar.draw(canvas);
            rc9Var.c(rect);
            rc9Var.h = f;
            if (bkbVar.a == 1) {
                i = -1;
            } else {
                i = -16777216;
            }
            rc9Var.d(i);
            rc9Var.a(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override
    public final void c(View view) {
        rc9 rc9Var = this.c;
        if (rc9Var.f == view) {
            return;
        }
        if (rc9Var.g) {
            rc9Var.b(false);
            rc9Var.f = view;
            rc9Var.b(true);
            return;
        }
        rc9Var.f = view;
    }
}
