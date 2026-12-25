package defpackage;

import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class lf8 implements TextView.OnEditorActionListener {
    public final byte a;
    public final wg8 b;

    public lf8(wg8 wg8Var, byte b) {
        this.a = b;
        this.b = wg8Var;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        wg8 wg8Var = this.b;
        switch (b) {
            case 0:
                if (i == 5) {
                    wg8Var.c0[2].requestFocus();
                    return true;
                } else if (i != 6) {
                    return false;
                } else {
                    wg8Var.P.callOnClick();
                    return true;
                }
            case 1:
                if (i != 5) {
                    return false;
                }
                int intValue = ((Integer) textView.getTag()).intValue() + 1;
                EditTextBoldCursor[] editTextBoldCursorArr = wg8Var.c0;
                if (intValue >= editTextBoldCursorArr.length) {
                    return true;
                }
                boolean isFocusable = editTextBoldCursorArr[intValue].isFocusable();
                EditTextBoldCursor[] editTextBoldCursorArr2 = wg8Var.c0;
                if (isFocusable) {
                    editTextBoldCursorArr2[intValue].requestFocus();
                    return true;
                }
                editTextBoldCursorArr2[intValue].dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0));
                textView.clearFocus();
                cn.x1(textView);
                return true;
            case 2:
                if (i != 5) {
                    return false;
                }
                int intValue2 = ((Integer) textView.getTag()).intValue() + 1;
                EditTextBoldCursor[] editTextBoldCursorArr3 = wg8Var.e0;
                if (intValue2 >= editTextBoldCursorArr3.length) {
                    return true;
                }
                boolean isFocusable2 = editTextBoldCursorArr3[intValue2].isFocusable();
                EditTextBoldCursor[] editTextBoldCursorArr4 = wg8Var.e0;
                if (isFocusable2) {
                    editTextBoldCursorArr4[intValue2].requestFocus();
                    return true;
                }
                editTextBoldCursorArr4[intValue2].dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0));
                textView.clearFocus();
                cn.x1(textView);
                return true;
            case 3:
                if (i != 6 && i != 5) {
                    return false;
                }
                wg8Var.P.callOnClick();
                return true;
            case 4:
                if (i != 5) {
                    return false;
                }
                int intValue3 = ((Integer) textView.getTag()).intValue() + 1;
                EditTextBoldCursor[] editTextBoldCursorArr5 = wg8Var.c0;
                if (intValue3 >= editTextBoldCursorArr5.length) {
                    return true;
                }
                boolean isFocusable3 = editTextBoldCursorArr5[intValue3].isFocusable();
                EditTextBoldCursor[] editTextBoldCursorArr6 = wg8Var.c0;
                if (isFocusable3) {
                    editTextBoldCursorArr6[intValue3].requestFocus();
                    return true;
                }
                editTextBoldCursorArr6[intValue3].dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0));
                textView.clearFocus();
                cn.x1(textView);
                return true;
            case 5:
                if (i != 5 && i != 6) {
                    return false;
                }
                wg8Var.P.callOnClick();
                return true;
            default:
                if (i != 6 && i != 5) {
                    return false;
                }
                wg8Var.P.callOnClick();
                return true;
        }
    }
}
