package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class qz7 extends AnimatedPhoneNumberEditText {
    public final byte g2;
    public final rz7 h2;

    public qz7(rz7 rz7Var, Context context, byte b) {
        super(context);
        this.g2 = b;
        this.h2 = rz7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.g2) {
            case 1:
                this.Q1.setColor(ord.v0(null, ord.B6, false));
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.g2;
        float f = 1.0f;
        rz7 rz7Var = this.h2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                wa8 wa8Var = rz7Var.r1;
                if (!z && !rz7Var.I1.isFocused()) {
                    f = 0.0f;
                }
                wa8Var.b(f, f, true);
                return;
            default:
                super.onFocusChanged(z, i, rect);
                wa8 wa8Var2 = rz7Var.r1;
                if (!z && !rz7Var.G1.isFocused()) {
                    f = 0.0f;
                }
                wa8Var2.b(f, f, true);
                return;
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.g2) {
            case 1:
                if (i == 67) {
                    rz7 rz7Var = this.h2;
                    if (rz7Var.I1.length() == 0) {
                        rz7Var.G1.requestFocus();
                        qz7 qz7Var = rz7Var.G1;
                        qz7Var.setSelection(qz7Var.length());
                        rz7Var.G1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}
