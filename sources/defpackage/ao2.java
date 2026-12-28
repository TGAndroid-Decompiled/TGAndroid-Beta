package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.MotionEvent;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.q;
public final class ao2 extends EditTextBoldCursor {
    public final byte Q1;
    public final int R1;
    public final q S1;

    public ao2(q qVar, Context context, int i, byte b) {
        super(context);
        this.Q1 = b;
        this.S1 = qVar;
        this.R1 = i;
    }

    @Override
    public final boolean getGlobalVisibleRect(Rect rect, Point point) {
        switch (this.Q1) {
            case 1:
                boolean globalVisibleRect = super.getGlobalVisibleRect(rect, point);
                rect.bottom = nm.M(40.0f) + rect.bottom;
                return globalVisibleRect;
            default:
                return super.getGlobalVisibleRect(rect, point);
        }
    }

    @Override
    public final void invalidate() {
        switch (this.Q1) {
            case 1:
                super.invalidate();
                this.S1.I[this.R1 - 1].invalidate();
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.Q1) {
            case 0:
                EditTextBoldCursor[] editTextBoldCursorArr = this.S1.I;
                if (getAlpha() == 1.0f && motionEvent.getAction() == 0) {
                    int i = this.R1 + 1;
                    if (editTextBoldCursorArr[i].isFocused()) {
                        nm.J3(editTextBoldCursorArr[i]);
                    } else {
                        editTextBoldCursorArr[i].requestFocus();
                    }
                }
                return false;
            default:
                if (getAlpha() != 1.0f) {
                    return false;
                }
                if (!isFocused()) {
                    requestFocus();
                    return false;
                }
                nm.J3(this);
                return super.onTouchEvent(motionEvent);
        }
    }
}
