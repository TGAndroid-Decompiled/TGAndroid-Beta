package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class uu0 extends EditTextBoldCursor {
    public final byte Q1;

    public uu0(tca tcaVar, Context context) {
        super(context);
        this.Q1 = (byte) 5;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.Q1) {
            case 4:
                return false;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.Q1) {
            case 0:
                super.onDetachedFromWindow();
                cm.w1(this);
                return;
            case 1:
                super.onDetachedFromWindow();
                cm.w1(this);
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.Q1) {
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(64.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.Q1) {
            case 2:
                if (!isEnabled()) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 3:
            case 4:
            default:
                return super.onTouchEvent(motionEvent);
            case 5:
                if (!isEnabled()) {
                    return false;
                }
                motionEvent.getAction();
                return super.onTouchEvent(motionEvent);
            case 6:
                if (motionEvent.getAction() == 0 && !cm.H3(this)) {
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 7:
                if (motionEvent.getAction() == 0 && !cm.H3(this)) {
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
        }
    }

    public uu0(Context context, byte b) {
        super(context);
        this.Q1 = b;
    }
}
