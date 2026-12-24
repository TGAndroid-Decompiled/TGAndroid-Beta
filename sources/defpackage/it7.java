package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class it7 extends AnimatedPhoneNumberEditText {
    public final byte d2;
    public final jt7 e2;

    public it7(jt7 jt7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = jt7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(p0c.v0(null, p0c.B6, false));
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
        jt7 jt7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                n48 n48Var = jt7Var.o1;
                if (!z && !jt7Var.F1.isFocused()) {
                    f = 0.0f;
                }
                n48Var.b(f, f, true);
                return;
            default:
                super.onFocusChanged(z, i, rect);
                n48 n48Var2 = jt7Var.o1;
                if (!z && !jt7Var.D1.isFocused()) {
                    f = 0.0f;
                }
                n48Var2.b(f, f, true);
                return;
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    jt7 jt7Var = this.e2;
                    if (jt7Var.F1.length() == 0) {
                        jt7Var.D1.requestFocus();
                        it7 it7Var = jt7Var.D1;
                        it7Var.setSelection(it7Var.length());
                        jt7Var.D1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}
