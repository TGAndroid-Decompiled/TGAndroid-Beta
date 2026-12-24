package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class pe1 extends mf7 {
    public final byte c0;
    public final KeyEvent.Callback d0;

    public pe1(KeyEvent.Callback callback, Context context, long j, e eVar, h8c h8cVar, byte b) {
        super(context, j, 0L, eVar, h8cVar);
        this.c0 = b;
        this.d0 = callback;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        switch (this.c0) {
            case 0:
                te1 te1Var = (te1) this.d0;
                Paint paint = te1Var.e;
                RectF rectF = te1Var.C0;
                rectF.set(rect);
                boolean g = te1Var.g();
                xo0 xo0Var = te1Var.a0;
                if (g) {
                    te1Var.h(xo0Var, canvas, te1Var.C0, f, false, -te1Var.Q.getX(), -te1Var.Q.getY(), false);
                    return;
                }
                Paint c = xo0Var.c(1.0f);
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
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((a52) this.d0).s1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.l0();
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
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((a52) this.d0).s1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.l0();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
