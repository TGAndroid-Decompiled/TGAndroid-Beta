package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class jq7 extends AnimatedPhoneNumberEditText {
    public final byte d2;
    public final kq7 e2;

    public jq7(kq7 kq7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = kq7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(svb.x0(null, svb.H6, false));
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
        kq7 kq7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                x08 x08Var = kq7Var.o1;
                if (!z && !kq7Var.F1.isFocused()) {
                    f = 0.0f;
                }
                x08Var.b(f, f, true);
                return;
            default:
                super.onFocusChanged(z, i, rect);
                x08 x08Var2 = kq7Var.o1;
                if (!z && !kq7Var.D1.isFocused()) {
                    f = 0.0f;
                }
                x08Var2.b(f, f, true);
                return;
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    kq7 kq7Var = this.e2;
                    if (kq7Var.F1.length() == 0) {
                        kq7Var.D1.requestFocus();
                        jq7 jq7Var = kq7Var.D1;
                        jq7Var.setSelection(jq7Var.length());
                        kq7Var.D1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}
