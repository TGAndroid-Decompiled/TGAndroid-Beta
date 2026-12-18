package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class afd extends EditTextBoldCursor {
    public final hn Q1;
    public final hn R1;
    public float S1;
    public float T1;
    public final efd U1;

    public afd(efd efdVar, Context context) {
        super(context);
        this.U1 = efdVar;
        this.Q1 = new hn(180L, this, i83.h);
        this.R1 = new hn(320L, this, efd.W);
        this.S1 = 1.0f;
    }

    @Override
    public final void n(Canvas canvas, GradientDrawable gradientDrawable) {
        gradientDrawable.setCornerRadius(cm.O(1.5f));
        int lineBaseline = getLayout().getLineBaseline(0);
        Rect bounds = gradientDrawable.getBounds();
        float f = lineBaseline;
        int round = Math.round(((bounds.top - lineBaseline) * this.S1) + f);
        int round2 = Math.round(((bounds.bottom - lineBaseline) * this.S1) + f);
        int i = bounds.left;
        int width = bounds.width();
        if (this.T1 > 0.0f) {
            float f2 = i;
            i = Math.round((((((((getWidth() + getScrollX()) - getCompoundPaddingLeft()) - getCompoundPaddingRight()) - getPaint().measureText("0")) - width) - f2) * this.T1) + f2);
        }
        gradientDrawable.setBounds(i, round, width + i, round2);
        gradientDrawable.draw(canvas);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.afd.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        if (i != i2) {
            this.U1.b();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (motionEvent.getActionMasked() == 0) {
            this.U1.b();
            if (length() == 0) {
                z = true;
            } else {
                z = false;
            }
            this.R1.a(z);
        }
        return super.onTouchEvent(motionEvent);
    }
}
