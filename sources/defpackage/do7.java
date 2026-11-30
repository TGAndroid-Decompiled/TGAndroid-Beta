package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class do7 extends AnimatedPhoneNumberEditText {
    public final byte d2;
    public final eo7 e2;

    public do7(eo7 eo7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = eo7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(xrb.w0(null, xrb.H6, false));
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.d2;
        float f = 1.0f;
        eo7 eo7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                nx7 nx7Var = eo7Var.s1;
                if (!z && !eo7Var.J1.isFocused()) {
                    f = 0.0f;
                }
                nx7Var.b(f, f, true);
                return;
            default:
                super.onFocusChanged(z, i, rect);
                nx7 nx7Var2 = eo7Var.s1;
                if (!z && !eo7Var.H1.isFocused()) {
                    f = 0.0f;
                }
                nx7Var2.b(f, f, true);
                return;
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    eo7 eo7Var = this.e2;
                    if (eo7Var.J1.length() == 0) {
                        eo7Var.H1.requestFocus();
                        do7 do7Var = eo7Var.H1;
                        do7Var.setSelection(do7Var.length());
                        eo7Var.H1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}
