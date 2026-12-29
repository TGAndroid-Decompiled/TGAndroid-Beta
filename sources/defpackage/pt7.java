package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class pt7 extends AnimatedPhoneNumberEditText {
    public final byte g2;
    public final qt7 h2;

    public pt7(qt7 qt7Var, Context context, byte b) {
        super(context);
        this.g2 = b;
        this.h2 = qt7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.g2) {
            case 1:
                this.Q1.setColor(yle.v0(null, yle.B6, false));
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
        qt7 qt7Var = this.h2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                w48 w48Var = qt7Var.r1;
                if (!z && !qt7Var.I1.isFocused()) {
                    f = 0.0f;
                }
                w48Var.b(f, f, true);
                return;
            default:
                super.onFocusChanged(z, i, rect);
                w48 w48Var2 = qt7Var.r1;
                if (!z && !qt7Var.G1.isFocused()) {
                    f = 0.0f;
                }
                w48Var2.b(f, f, true);
                return;
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.g2) {
            case 1:
                if (i == 67) {
                    qt7 qt7Var = this.h2;
                    if (qt7Var.I1.length() == 0) {
                        qt7Var.G1.requestFocus();
                        pt7 pt7Var = qt7Var.G1;
                        pt7Var.setSelection(pt7Var.length());
                        qt7Var.G1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}
