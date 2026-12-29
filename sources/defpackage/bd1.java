package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class bd1 extends l97 {
    public final byte c0;
    public final KeyEvent.Callback d0;

    public bd1(KeyEvent.Callback callback, Context context, long j, e eVar, ule uleVar, byte b) {
        super(context, j, 0L, eVar, uleVar);
        this.c0 = b;
        this.d0 = callback;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        switch (this.c0) {
            case 0:
                fd1 fd1Var = (fd1) this.d0;
                Paint paint = fd1Var.e;
                RectF rectF = fd1Var.C0;
                rectF.set(rect);
                boolean g = fd1Var.g();
                xn0 xn0Var = fd1Var.a0;
                if (g) {
                    fd1Var.h(xn0Var, canvas, fd1Var.C0, f, false, -fd1Var.Q.getX(), -fd1Var.Q.getY(), false);
                    return;
                }
                Paint c = xn0Var.c(1.0f);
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
        switch (this.c0) {
            case 0:
                return true;
            default:
                return super.h();
        }
    }

    @Override
    public final void i() {
        switch (this.c0) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((w22) this.d0).s1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.m0();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(boolean z) {
        switch (this.c0) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((w22) this.d0).s1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.m0();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
