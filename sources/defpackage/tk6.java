package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class tk6 extends AnimatedPhoneNumberEditText {
    public final byte d2;
    public final wk6 e2;

    public tk6(wk6 wk6Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = wk6Var;
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.d2;
        float f = 1.0f;
        wk6 wk6Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                sy7 sy7Var = wk6Var.f;
                if (!z && !wk6Var.b.isFocused()) {
                    f = 0.0f;
                }
                sy7Var.b(f, f, true);
                if (z) {
                    wk6Var.h0.c.setEditText(this);
                    return;
                }
                return;
            default:
                super.onFocusChanged(z, i, rect);
                xk6 xk6Var = wk6Var.h0;
                sy7 sy7Var2 = wk6Var.f;
                if (!z && !wk6Var.a.isFocused()) {
                    f = 0.0f;
                }
                sy7Var2.b(f, f, true);
                if (z) {
                    xk6Var.c.setEditText(this);
                    xk6Var.c.setDispatchBackWhenEmpty(true);
                    if (wk6Var.F == 2) {
                        wk6.n(wk6Var, ue6.M0(2131742407, null));
                        return;
                    }
                    return;
                } else if (wk6Var.F == 2) {
                    wk6.n(wk6Var, null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                wk6 wk6Var = this.e2;
                tk6 tk6Var = wk6Var.a;
                if (i == 67 && wk6Var.b.length() == 0) {
                    tk6Var.requestFocus();
                    tk6Var.setSelection(tk6Var.length());
                    tk6Var.dispatchKeyEvent(keyEvent);
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.d2) {
            case 1:
                if (motionEvent.getAction() == 0) {
                    xk6 xk6Var = this.e2.h0;
                    short s = xk6.A0;
                    if (!xk6Var.M1(this)) {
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
