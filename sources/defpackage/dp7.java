package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class dp7 extends AnimatedPhoneNumberEditText {
    public final byte d2;
    public final ep7 e2;

    public dp7(ep7 ep7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = ep7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(ctb.w0(null, ctb.H6, false));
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
        ep7 ep7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                ry7 ry7Var = ep7Var.o1;
                if (!z && !ep7Var.F1.isFocused()) {
                    f = 0.0f;
                }
                ry7Var.b(f, f, true);
                return;
            default:
                super.onFocusChanged(z, i, rect);
                ry7 ry7Var2 = ep7Var.o1;
                if (!z && !ep7Var.D1.isFocused()) {
                    f = 0.0f;
                }
                ry7Var2.b(f, f, true);
                return;
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    ep7 ep7Var = this.e2;
                    if (ep7Var.F1.length() == 0) {
                        ep7Var.D1.requestFocus();
                        dp7 dp7Var = ep7Var.D1;
                        dp7Var.setSelection(dp7Var.length());
                        ep7Var.D1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}
