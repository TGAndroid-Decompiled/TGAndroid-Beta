package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class ds7 extends AnimatedPhoneNumberEditText {
    public final byte d2;
    public final es7 e2;

    public ds7(es7 es7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = es7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(cyb.v0(null, cyb.B6, false));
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
        es7 es7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                x28 x28Var = es7Var.o1;
                if (!z && !es7Var.F1.isFocused()) {
                    f = 0.0f;
                }
                x28Var.b(f, f, true);
                return;
            default:
                super.onFocusChanged(z, i, rect);
                x28 x28Var2 = es7Var.o1;
                if (!z && !es7Var.D1.isFocused()) {
                    f = 0.0f;
                }
                x28Var2.b(f, f, true);
                return;
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    es7 es7Var = this.e2;
                    if (es7Var.F1.length() == 0) {
                        es7Var.D1.requestFocus();
                        ds7 ds7Var = es7Var.D1;
                        ds7Var.setSelection(ds7Var.length());
                        es7Var.D1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}
