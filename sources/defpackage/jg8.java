package defpackage;

import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class jg8 implements TextView.OnEditorActionListener {
    public final byte a;
    public final rh8 b;

    public jg8(rh8 rh8Var, byte b) {
        this.a = b;
        this.b = rh8Var;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        rh8 rh8Var = this.b;
        switch (b) {
            case 0:
                if (i != 6 && i != 5) {
                    return false;
                }
                rh8Var.P.callOnClick();
                return true;
            case 1:
                if (i != 5) {
                    return false;
                }
                int intValue = ((Integer) textView.getTag()).intValue() + 1;
                EditTextBoldCursor[] editTextBoldCursorArr = rh8Var.c0;
                if (intValue < editTextBoldCursorArr.length) {
                    boolean isFocusable = editTextBoldCursorArr[intValue].isFocusable();
                    EditTextBoldCursor[] editTextBoldCursorArr2 = rh8Var.c0;
                    if (isFocusable) {
                        editTextBoldCursorArr2[intValue].requestFocus();
                    } else {
                        editTextBoldCursorArr2[intValue].dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0));
                        textView.clearFocus();
                        an.x1(textView);
                    }
                }
                return true;
            case 2:
                if (i != 5) {
                    return false;
                }
                int intValue2 = ((Integer) textView.getTag()).intValue() + 1;
                EditTextBoldCursor[] editTextBoldCursorArr3 = rh8Var.e0;
                if (intValue2 < editTextBoldCursorArr3.length) {
                    boolean isFocusable2 = editTextBoldCursorArr3[intValue2].isFocusable();
                    EditTextBoldCursor[] editTextBoldCursorArr4 = rh8Var.e0;
                    if (isFocusable2) {
                        editTextBoldCursorArr4[intValue2].requestFocus();
                    } else {
                        editTextBoldCursorArr4[intValue2].dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0));
                        textView.clearFocus();
                        an.x1(textView);
                    }
                }
                return true;
            case 3:
                if (i != 5) {
                    return false;
                }
                int intValue3 = ((Integer) textView.getTag()).intValue() + 1;
                EditTextBoldCursor[] editTextBoldCursorArr5 = rh8Var.c0;
                if (intValue3 < editTextBoldCursorArr5.length) {
                    boolean isFocusable3 = editTextBoldCursorArr5[intValue3].isFocusable();
                    EditTextBoldCursor[] editTextBoldCursorArr6 = rh8Var.c0;
                    if (isFocusable3) {
                        editTextBoldCursorArr6[intValue3].requestFocus();
                    } else {
                        editTextBoldCursorArr6[intValue3].dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0));
                        textView.clearFocus();
                        an.x1(textView);
                    }
                }
                return true;
            case 4:
                if (i != 5 && i != 6) {
                    return false;
                }
                rh8Var.P.callOnClick();
                return true;
            case 5:
                if (i != 6 && i != 5) {
                    return false;
                }
                rh8Var.P.callOnClick();
                return true;
            default:
                if (i == 5) {
                    rh8Var.c0[2].requestFocus();
                } else if (i != 6) {
                    return false;
                } else {
                    rh8Var.P.callOnClick();
                }
                return true;
        }
    }
}
