package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class cp7 extends AnimatedPhoneNumberEditText {
    public final byte d2;
    public final dp7 e2;

    public cp7(dp7 dp7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = dp7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(zsb.w0(null, zsb.H6, false));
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
        dp7 dp7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                oy7 oy7Var = dp7Var.o1;
                if (!z && !dp7Var.F1.isFocused()) {
                    f = 0.0f;
                }
                oy7Var.b(f, f, true);
                return;
            default:
                super.onFocusChanged(z, i, rect);
                oy7 oy7Var2 = dp7Var.o1;
                if (!z && !dp7Var.D1.isFocused()) {
                    f = 0.0f;
                }
                oy7Var2.b(f, f, true);
                return;
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    dp7 dp7Var = this.e2;
                    if (dp7Var.F1.length() == 0) {
                        dp7Var.D1.requestFocus();
                        cp7 cp7Var = dp7Var.D1;
                        cp7Var.setSelection(cp7Var.length());
                        dp7Var.D1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}
