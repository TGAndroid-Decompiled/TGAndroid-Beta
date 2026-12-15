package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class ko6 extends AnimatedPhoneNumberEditText {
    public final byte d2;
    public final mo6 e2;

    public ko6(mo6 mo6Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = mo6Var;
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.d2;
        float f = 1.0f;
        mo6 mo6Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                b38 b38Var = mo6Var.f;
                if (!z && !mo6Var.b.isFocused()) {
                    f = 0.0f;
                }
                b38Var.b(f, f, true);
                if (z) {
                    mo6Var.h0.c.setEditText(this);
                    return;
                }
                return;
            default:
                super.onFocusChanged(z, i, rect);
                no6 no6Var = mo6Var.h0;
                b38 b38Var2 = mo6Var.f;
                if (!z && !mo6Var.a.isFocused()) {
                    f = 0.0f;
                }
                b38Var2.b(f, f, true);
                if (z) {
                    no6Var.c.setEditText(this);
                    no6Var.c.setDispatchBackWhenEmpty(true);
                    if (mo6Var.F == 2) {
                        mo6.n(mo6Var, ki6.M0(2131742316, null));
                        return;
                    }
                    return;
                } else if (mo6Var.F == 2) {
                    mo6.n(mo6Var, null);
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
                mo6 mo6Var = this.e2;
                ko6 ko6Var = mo6Var.a;
                if (i == 67 && mo6Var.b.length() == 0) {
                    ko6Var.requestFocus();
                    ko6Var.setSelection(ko6Var.length());
                    ko6Var.dispatchKeyEvent(keyEvent);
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
                    no6 no6Var = this.e2.h0;
                    short s = no6.C0;
                    if (!no6Var.O1(this)) {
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
