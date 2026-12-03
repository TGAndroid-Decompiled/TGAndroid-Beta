package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class sp7 extends AnimatedPhoneNumberEditText {
    public final byte d2;
    public final tp7 e2;

    public sp7(tp7 tp7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = tp7Var;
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
        tp7 tp7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                hz7 hz7Var = tp7Var.o1;
                if (!z && !tp7Var.F1.isFocused()) {
                    f = 0.0f;
                }
                hz7Var.b(f, f, true);
                return;
            default:
                super.onFocusChanged(z, i, rect);
                hz7 hz7Var2 = tp7Var.o1;
                if (!z && !tp7Var.D1.isFocused()) {
                    f = 0.0f;
                }
                hz7Var2.b(f, f, true);
                return;
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    tp7 tp7Var = this.e2;
                    if (tp7Var.F1.length() == 0) {
                        tp7Var.D1.requestFocus();
                        sp7 sp7Var = tp7Var.D1;
                        sp7Var.setSelection(sp7Var.length());
                        tp7Var.D1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}
