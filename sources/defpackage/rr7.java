package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class rr7 extends AnimatedPhoneNumberEditText {
    public final byte d2;
    public final sr7 e2;

    public rr7(sr7 sr7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = sr7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(nwb.x0(null, nwb.H6, false));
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
        sr7 sr7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                c28 c28Var = sr7Var.o1;
                if (!z && !sr7Var.F1.isFocused()) {
                    f = 0.0f;
                }
                c28Var.b(f, f, true);
                return;
            default:
                super.onFocusChanged(z, i, rect);
                c28 c28Var2 = sr7Var.o1;
                if (!z && !sr7Var.D1.isFocused()) {
                    f = 0.0f;
                }
                c28Var2.b(f, f, true);
                return;
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    sr7 sr7Var = this.e2;
                    if (sr7Var.F1.length() == 0) {
                        sr7Var.D1.requestFocus();
                        rr7 rr7Var = sr7Var.D1;
                        rr7Var.setSelection(rr7Var.length());
                        sr7Var.D1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}
