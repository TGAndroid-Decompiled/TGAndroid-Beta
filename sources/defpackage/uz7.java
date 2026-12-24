package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class uz7 extends AnimatedPhoneNumberEditText {
    public final byte g2;
    public final vz7 h2;

    public uz7(vz7 vz7Var, Context context, byte b) {
        super(context);
        this.g2 = b;
        this.h2 = vz7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.g2) {
            case 1:
                this.Q1.setColor(l8c.v0(null, l8c.B6, false));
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
        vz7 vz7Var = this.h2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                ab8 ab8Var = vz7Var.r1;
                if (!z && !vz7Var.I1.isFocused()) {
                    f = 0.0f;
                }
                ab8Var.b(f, f, true);
                return;
            default:
                super.onFocusChanged(z, i, rect);
                ab8 ab8Var2 = vz7Var.r1;
                if (!z && !vz7Var.G1.isFocused()) {
                    f = 0.0f;
                }
                ab8Var2.b(f, f, true);
                return;
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.g2) {
            case 1:
                if (i == 67) {
                    vz7 vz7Var = this.h2;
                    if (vz7Var.I1.length() == 0) {
                        vz7Var.G1.requestFocus();
                        uz7 uz7Var = vz7Var.G1;
                        uz7Var.setSelection(uz7Var.length());
                        vz7Var.G1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}
