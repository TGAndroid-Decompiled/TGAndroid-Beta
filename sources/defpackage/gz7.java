package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class gz7 extends AnimatedPhoneNumberEditText {
    public final byte g2;
    public final hz7 h2;

    public gz7(hz7 hz7Var, Context context, byte b) {
        super(context);
        this.g2 = b;
        this.h2 = hz7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.g2) {
            case 1:
                this.Q1.setColor(d7c.v0(null, d7c.B6, false));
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
        hz7 hz7Var = this.h2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                da8 da8Var = hz7Var.r1;
                if (!z && !hz7Var.I1.isFocused()) {
                    f = 0.0f;
                }
                da8Var.b(f, f, true);
                return;
            default:
                super.onFocusChanged(z, i, rect);
                da8 da8Var2 = hz7Var.r1;
                if (!z && !hz7Var.G1.isFocused()) {
                    f = 0.0f;
                }
                da8Var2.b(f, f, true);
                return;
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.g2) {
            case 1:
                if (i == 67) {
                    hz7 hz7Var = this.h2;
                    if (hz7Var.I1.length() == 0) {
                        hz7Var.G1.requestFocus();
                        gz7 gz7Var = hz7Var.G1;
                        gz7Var.setSelection(gz7Var.length());
                        hz7Var.G1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}
