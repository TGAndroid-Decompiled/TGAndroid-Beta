package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class es7 extends AnimatedPhoneNumberEditText {
    public final byte d2;
    public final fs7 e2;

    public es7(fs7 fs7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = fs7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(eyb.v0(null, eyb.B6, false));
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
        fs7 fs7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                y28 y28Var = fs7Var.o1;
                if (!z && !fs7Var.F1.isFocused()) {
                    f = 0.0f;
                }
                y28Var.b(f, f, true);
                return;
            default:
                super.onFocusChanged(z, i, rect);
                y28 y28Var2 = fs7Var.o1;
                if (!z && !fs7Var.D1.isFocused()) {
                    f = 0.0f;
                }
                y28Var2.b(f, f, true);
                return;
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    fs7 fs7Var = this.e2;
                    if (fs7Var.F1.length() == 0) {
                        fs7Var.D1.requestFocus();
                        es7 es7Var = fs7Var.D1;
                        es7Var.setSelection(es7Var.length());
                        fs7Var.D1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}
