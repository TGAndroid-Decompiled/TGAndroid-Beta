package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class nc1 extends z37 {
    public final byte W;
    public final KeyEvent.Callback a0;

    public nc1(KeyEvent.Callback callback, Context context, long j, e eVar, wqb wqbVar, byte b) {
        super(context, j, 0L, eVar, wqbVar);
        this.W = b;
        this.a0 = callback;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        switch (this.W) {
            case 0:
                rc1 rc1Var = (rc1) this.a0;
                Paint paint = rc1Var.e;
                RectF rectF = rc1Var.z0;
                rectF.set(rect);
                boolean g = rc1Var.g();
                xm0 xm0Var = rc1Var.U;
                if (g) {
                    rc1Var.h(xm0Var, canvas, rc1Var.z0, f, false, -rc1Var.N.getX(), -rc1Var.N.getY(), false);
                    return;
                }
                Paint c = xm0Var.c(1.0f);
                if (c == null) {
                    paint.setAlpha(128);
                    canvas.drawRoundRect(rectF, f, f, paint);
                    return;
                }
                canvas.drawRoundRect(rectF, f, f, c);
                paint.setAlpha(80);
                canvas.drawRoundRect(rectF, f, f, paint);
                return;
            default:
                super.f(canvas, rect, f);
                return;
        }
    }

    @Override
    public final boolean h() {
        switch (this.W) {
            case 0:
                return true;
            default:
                return super.h();
        }
    }

    @Override
    public final void i() {
        switch (this.W) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((o22) this.a0).d2;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.W();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(boolean z) {
        switch (this.W) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((o22) this.a0).d2;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.W();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
