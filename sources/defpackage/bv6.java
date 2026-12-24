package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class bv6 extends AnimatedPhoneNumberEditText {
    public final byte g2;
    public final dv6 h2;

    public bv6(dv6 dv6Var, Context context, byte b) {
        super(context);
        this.g2 = b;
        this.h2 = dv6Var;
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.g2;
        float f = 1.0f;
        dv6 dv6Var = this.h2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                ab8 ab8Var = dv6Var.f;
                if (!z && !dv6Var.b.isFocused()) {
                    f = 0.0f;
                }
                ab8Var.b(f, f, true);
                if (z) {
                    dv6Var.m0.c.setEditText(this);
                    return;
                }
                return;
            default:
                super.onFocusChanged(z, i, rect);
                ev6 ev6Var = dv6Var.m0;
                ab8 ab8Var2 = dv6Var.f;
                if (!z && !dv6Var.a.isFocused()) {
                    f = 0.0f;
                }
                ab8Var2.b(f, f, true);
                if (z) {
                    ev6Var.c.setEditText(this);
                    ev6Var.c.setDispatchBackWhenEmpty(true);
                    if (dv6Var.I == 2) {
                        dv6.n(dv6Var, xo6.M0(2131742202, null));
                        return;
                    }
                    return;
                } else if (dv6Var.I == 2) {
                    dv6.n(dv6Var, null);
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
                dv6 dv6Var = this.h2;
                bv6 bv6Var = dv6Var.a;
                if (i == 67 && dv6Var.b.length() == 0) {
                    bv6Var.requestFocus();
                    bv6Var.setSelection(bv6Var.length());
                    bv6Var.dispatchKeyEvent(keyEvent);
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
                    ev6 ev6Var = this.h2.m0;
                    short s = ev6.G0;
                    if (!ev6Var.d2(this)) {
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
