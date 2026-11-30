package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class bn7 extends AnimatedPhoneNumberEditText {
    public final byte d2;
    public final cn7 e2;

    public bn7(cn7 cn7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = cn7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(pqb.w0(null, pqb.H6, false));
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
        cn7 cn7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                hw7 hw7Var = cn7Var.s1;
                if (!z && !cn7Var.J1.isFocused()) {
                    f = 0.0f;
                }
                hw7Var.b(f, f, true);
                return;
            default:
                super.onFocusChanged(z, i, rect);
                hw7 hw7Var2 = cn7Var.s1;
                if (!z && !cn7Var.H1.isFocused()) {
                    f = 0.0f;
                }
                hw7Var2.b(f, f, true);
                return;
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    cn7 cn7Var = this.e2;
                    if (cn7Var.J1.length() == 0) {
                        cn7Var.H1.requestFocus();
                        bn7 bn7Var = cn7Var.H1;
                        bn7Var.setSelection(bn7Var.length());
                        cn7Var.H1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}
