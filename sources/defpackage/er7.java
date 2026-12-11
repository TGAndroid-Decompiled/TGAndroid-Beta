package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class er7 extends AnimatedPhoneNumberEditText {
    public final byte d2;
    public final fr7 e2;

    public er7(fr7 fr7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = fr7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(jwb.x0(null, jwb.H6, false));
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
        fr7 fr7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                r18 r18Var = fr7Var.o1;
                if (!z && !fr7Var.F1.isFocused()) {
                    f = 0.0f;
                }
                r18Var.b(f, f, true);
                return;
            default:
                super.onFocusChanged(z, i, rect);
                r18 r18Var2 = fr7Var.o1;
                if (!z && !fr7Var.D1.isFocused()) {
                    f = 0.0f;
                }
                r18Var2.b(f, f, true);
                return;
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    fr7 fr7Var = this.e2;
                    if (fr7Var.F1.length() == 0) {
                        fr7Var.D1.requestFocus();
                        er7 er7Var = fr7Var.D1;
                        er7Var.setSelection(er7Var.length());
                        fr7Var.D1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}
