package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class dq7 extends AnimatedPhoneNumberEditText {
    public final byte d2;
    public final eq7 e2;

    public dq7(eq7 eq7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = eq7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(lvb.w0(null, lvb.H6, false));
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
        eq7 eq7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                q08 q08Var = eq7Var.o1;
                if (!z && !eq7Var.F1.isFocused()) {
                    f = 0.0f;
                }
                q08Var.b(f, f, true);
                return;
            default:
                super.onFocusChanged(z, i, rect);
                q08 q08Var2 = eq7Var.o1;
                if (!z && !eq7Var.D1.isFocused()) {
                    f = 0.0f;
                }
                q08Var2.b(f, f, true);
                return;
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    eq7 eq7Var = this.e2;
                    if (eq7Var.F1.length() == 0) {
                        eq7Var.D1.requestFocus();
                        dq7 dq7Var = eq7Var.D1;
                        dq7Var.setSelection(dq7Var.length());
                        eq7Var.D1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}
