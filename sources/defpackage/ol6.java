package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class ol6 extends AnimatedPhoneNumberEditText {
    public final byte d2;
    public final rl6 e2;

    public ol6(rl6 rl6Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = rl6Var;
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.d2;
        float f = 1.0f;
        rl6 rl6Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                iz7 iz7Var = rl6Var.f;
                if (!z && !rl6Var.b.isFocused()) {
                    f = 0.0f;
                }
                iz7Var.b(f, f, true);
                if (z) {
                    rl6Var.h0.c.setEditText(this);
                    return;
                }
                return;
            default:
                super.onFocusChanged(z, i, rect);
                sl6 sl6Var = rl6Var.h0;
                iz7 iz7Var2 = rl6Var.f;
                if (!z && !rl6Var.a.isFocused()) {
                    f = 0.0f;
                }
                iz7Var2.b(f, f, true);
                if (z) {
                    sl6Var.c.setEditText(this);
                    sl6Var.c.setDispatchBackWhenEmpty(true);
                    if (rl6Var.F == 2) {
                        rl6.n(rl6Var, pf6.M0(2131742403, null));
                        return;
                    }
                    return;
                } else if (rl6Var.F == 2) {
                    rl6.n(rl6Var, null);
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
                rl6 rl6Var = this.e2;
                ol6 ol6Var = rl6Var.a;
                if (i == 67 && rl6Var.b.length() == 0) {
                    ol6Var.requestFocus();
                    ol6Var.setSelection(ol6Var.length());
                    ol6Var.dispatchKeyEvent(keyEvent);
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
                    sl6 sl6Var = this.e2.h0;
                    short s = sl6.A0;
                    if (!sl6Var.M1(this)) {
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
