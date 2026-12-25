package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class ne1 extends xe7 {
    public final byte c0;
    public final KeyEvent.Callback d0;

    public ne1(KeyEvent.Callback callback, Context context, long j, e eVar, z6c z6cVar, byte b) {
        super(context, j, 0L, eVar, z6cVar);
        this.c0 = b;
        this.d0 = callback;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        switch (this.c0) {
            case 0:
                re1 re1Var = (re1) this.d0;
                Paint paint = re1Var.e;
                RectF rectF = re1Var.C0;
                rectF.set(rect);
                boolean g = re1Var.g();
                wo0 wo0Var = re1Var.a0;
                if (g) {
                    re1Var.h(wo0Var, canvas, re1Var.C0, f, false, -re1Var.Q.getX(), -re1Var.Q.getY(), false);
                    return;
                }
                Paint c = wo0Var.c(1.0f);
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
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((y42) this.d0).s1;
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
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((y42) this.d0).s1;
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
