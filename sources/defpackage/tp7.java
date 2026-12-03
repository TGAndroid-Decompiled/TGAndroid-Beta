package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class tp7 extends AnimatedPhoneNumberEditText {
    public final byte d2;
    public final up7 e2;

    public tp7(up7 up7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = up7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(wtb.w0(null, wtb.H6, false));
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
        up7 up7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                iz7 iz7Var = up7Var.o1;
                if (!z && !up7Var.F1.isFocused()) {
                    f = 0.0f;
                }
                iz7Var.b(f, f, true);
                return;
            default:
                super.onFocusChanged(z, i, rect);
                iz7 iz7Var2 = up7Var.o1;
                if (!z && !up7Var.D1.isFocused()) {
                    f = 0.0f;
                }
                iz7Var2.b(f, f, true);
                return;
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    up7 up7Var = this.e2;
                    if (up7Var.F1.length() == 0) {
                        up7Var.D1.requestFocus();
                        tp7 tp7Var = up7Var.D1;
                        tp7Var.setSelection(tp7Var.length());
                        up7Var.D1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}
