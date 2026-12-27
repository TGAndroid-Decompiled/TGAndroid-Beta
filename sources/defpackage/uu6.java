package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class uu6 extends AnimatedPhoneNumberEditText {
    public final byte g2;
    public final wu6 h2;

    public uu6(wu6 wu6Var, Context context, byte b) {
        super(context);
        this.g2 = b;
        this.h2 = wu6Var;
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.g2;
        float f = 1.0f;
        wu6 wu6Var = this.h2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                wa8 wa8Var = wu6Var.f;
                if (!z && !wu6Var.b.isFocused()) {
                    f = 0.0f;
                }
                wa8Var.b(f, f, true);
                if (z) {
                    wu6Var.m0.c.setEditText(this);
                    return;
                }
                return;
            default:
                super.onFocusChanged(z, i, rect);
                xu6 xu6Var = wu6Var.m0;
                wa8 wa8Var2 = wu6Var.f;
                if (!z && !wu6Var.a.isFocused()) {
                    f = 0.0f;
                }
                wa8Var2.b(f, f, true);
                if (z) {
                    xu6Var.c.setEditText(this);
                    xu6Var.c.setDispatchBackWhenEmpty(true);
                    if (wu6Var.I == 2) {
                        wu6.n(wu6Var, qo6.M0(2131742205, null));
                        return;
                    }
                    return;
                } else if (wu6Var.I == 2) {
                    wu6.n(wu6Var, null);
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
                wu6 wu6Var = this.h2;
                uu6 uu6Var = wu6Var.a;
                if (i == 67 && wu6Var.b.length() == 0) {
                    uu6Var.requestFocus();
                    uu6Var.setSelection(uu6Var.length());
                    uu6Var.dispatchKeyEvent(keyEvent);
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
                    xu6 xu6Var = this.h2.m0;
                    short s = xu6.G0;
                    if (!xu6Var.d2(this)) {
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
