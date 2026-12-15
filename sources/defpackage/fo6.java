package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class fo6 extends AnimatedPhoneNumberEditText {
    public final byte d2;
    public final ho6 e2;

    public fo6(ho6 ho6Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = ho6Var;
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.d2;
        float f = 1.0f;
        ho6 ho6Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                t28 t28Var = ho6Var.f;
                if (!z && !ho6Var.b.isFocused()) {
                    f = 0.0f;
                }
                t28Var.b(f, f, true);
                if (z) {
                    ho6Var.h0.c.setEditText(this);
                    return;
                }
                return;
            default:
                super.onFocusChanged(z, i, rect);
                io6 io6Var = ho6Var.h0;
                t28 t28Var2 = ho6Var.f;
                if (!z && !ho6Var.a.isFocused()) {
                    f = 0.0f;
                }
                t28Var2.b(f, f, true);
                if (z) {
                    io6Var.c.setEditText(this);
                    io6Var.c.setDispatchBackWhenEmpty(true);
                    if (ho6Var.F == 2) {
                        ho6.n(ho6Var, fi6.M0(2131742316, null));
                        return;
                    }
                    return;
                } else if (ho6Var.F == 2) {
                    ho6.n(ho6Var, null);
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
                ho6 ho6Var = this.e2;
                fo6 fo6Var = ho6Var.a;
                if (i == 67 && ho6Var.b.length() == 0) {
                    fo6Var.requestFocus();
                    fo6Var.setSelection(fo6Var.length());
                    fo6Var.dispatchKeyEvent(keyEvent);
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
                    io6 io6Var = this.e2.h0;
                    short s = io6.C0;
                    if (!io6Var.O1(this)) {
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
