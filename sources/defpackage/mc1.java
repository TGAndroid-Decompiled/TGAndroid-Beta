package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class mc1 extends k67 {
    public final byte W;
    public final KeyEvent.Callback a0;

    public mc1(KeyEvent.Callback callback, Context context, long j, e eVar, hvb hvbVar, byte b) {
        super(context, j, 0L, eVar, hvbVar);
        this.W = b;
        this.a0 = callback;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        switch (this.W) {
            case 0:
                qc1 qc1Var = (qc1) this.a0;
                Paint paint = qc1Var.e;
                RectF rectF = qc1Var.z0;
                rectF.set(rect);
                boolean g = qc1Var.g();
                vm0 vm0Var = qc1Var.U;
                if (g) {
                    qc1Var.h(vm0Var, canvas, qc1Var.z0, f, false, -qc1Var.N.getX(), -qc1Var.N.getY(), false);
                    return;
                }
                Paint c = vm0Var.c(1.0f);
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
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((w22) this.a0).p1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.k0();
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
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((w22) this.a0).p1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.k0();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
