package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class rt6 extends AnimatedPhoneNumberEditText {
    public final byte g2;
    public final tt6 h2;

    public rt6(tt6 tt6Var, Context context, byte b) {
        super(context);
        this.g2 = b;
        this.h2 = tt6Var;
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.g2;
        float f = 1.0f;
        tt6 tt6Var = this.h2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                l98 l98Var = tt6Var.f;
                if (!z && !tt6Var.b.isFocused()) {
                    f = 0.0f;
                }
                l98Var.b(f, f, true);
                if (z) {
                    tt6Var.k0.c.setEditText(this);
                    return;
                }
                return;
            default:
                super.onFocusChanged(z, i, rect);
                ut6 ut6Var = tt6Var.k0;
                l98 l98Var2 = tt6Var.f;
                if (!z && !tt6Var.a.isFocused()) {
                    f = 0.0f;
                }
                l98Var2.b(f, f, true);
                if (z) {
                    ut6Var.c.setEditText(this);
                    ut6Var.c.setDispatchBackWhenEmpty(true);
                    if (tt6Var.I == 2) {
                        tt6.n(tt6Var, on6.M0(2131742278, null));
                        return;
                    }
                    return;
                } else if (tt6Var.I == 2) {
                    tt6.n(tt6Var, null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.g2) {
            case 1:
                tt6 tt6Var = this.h2;
                rt6 rt6Var = tt6Var.a;
                if (i == 67 && tt6Var.b.length() == 0) {
                    rt6Var.requestFocus();
                    rt6Var.setSelection(rt6Var.length());
                    rt6Var.dispatchKeyEvent(keyEvent);
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.g2) {
            case 1:
                if (motionEvent.getAction() == 0) {
                    ut6 ut6Var = this.h2.k0;
                    short s = ut6.F0;
                    if (!ut6Var.V1(this)) {
                        clearFocus();
                        requestFocus();
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
