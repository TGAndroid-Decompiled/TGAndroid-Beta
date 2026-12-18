package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class iy7 extends AnimatedPhoneNumberEditText {
    public final byte g2;
    public final jy7 h2;

    public iy7(jy7 jy7Var, Context context, byte b) {
        super(context);
        this.g2 = b;
        this.h2 = jy7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.g2) {
            case 1:
                this.Q1.setColor(j6c.v0(null, j6c.B6, false));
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
        jy7 jy7Var = this.h2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                l98 l98Var = jy7Var.r1;
                if (!z && !jy7Var.I1.isFocused()) {
                    f = 0.0f;
                }
                l98Var.b(f, f, true);
                return;
            default:
                super.onFocusChanged(z, i, rect);
                l98 l98Var2 = jy7Var.r1;
                if (!z && !jy7Var.G1.isFocused()) {
                    f = 0.0f;
                }
                l98Var2.b(f, f, true);
                return;
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.g2) {
            case 1:
                if (i == 67) {
                    jy7 jy7Var = this.h2;
                    if (jy7Var.I1.length() == 0) {
                        jy7Var.G1.requestFocus();
                        iy7 iy7Var = jy7Var.G1;
                        iy7Var.setSelection(iy7Var.length());
                        jy7Var.G1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}
