package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class hp6 extends AnimatedPhoneNumberEditText {
    public final byte g2;
    public final jp6 h2;

    public hp6(jp6 jp6Var, Context context, byte b) {
        super(context);
        this.g2 = b;
        this.h2 = jp6Var;
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.g2;
        float f = 1.0f;
        jp6 jp6Var = this.h2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                w48 w48Var = jp6Var.f;
                if (!z && !jp6Var.b.isFocused()) {
                    f = 0.0f;
                }
                w48Var.b(f, f, true);
                if (z) {
                    jp6Var.m0.c.setEditText(this);
                    return;
                }
                return;
            default:
                super.onFocusChanged(z, i, rect);
                kp6 kp6Var = jp6Var.m0;
                w48 w48Var2 = jp6Var.f;
                if (!z && !jp6Var.a.isFocused()) {
                    f = 0.0f;
                }
                w48Var2.b(f, f, true);
                if (z) {
                    kp6Var.c.setEditText(this);
                    kp6Var.c.setDispatchBackWhenEmpty(true);
                    if (jp6Var.I == 2) {
                        jp6.n(jp6Var, fj6.M0(2131742170, null));
                        return;
                    }
                    return;
                } else if (jp6Var.I == 2) {
                    jp6.n(jp6Var, null);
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
                jp6 jp6Var = this.h2;
                hp6 hp6Var = jp6Var.a;
                if (i == 67 && jp6Var.b.length() == 0) {
                    hp6Var.requestFocus();
                    hp6Var.setSelection(hp6Var.length());
                    hp6Var.dispatchKeyEvent(keyEvent);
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
                    kp6 kp6Var = this.h2.m0;
                    short s = kp6.G0;
                    if (!kp6Var.d2(this)) {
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
