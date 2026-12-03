package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class e0d extends EditTextBoldCursor {
    public final tm N1;
    public final tm O1;
    public float P1;
    public float Q1;
    public final i0d R1;

    public e0d(i0d i0dVar, Context context) {
        super(context);
        this.R1 = i0dVar;
        this.N1 = new tm(180L, this, j63.h);
        this.O1 = new tm(320L, this, i0d.T);
        this.P1 = 1.0f;
    }

    @Override
    public final void n(Canvas canvas, GradientDrawable gradientDrawable) {
        gradientDrawable.setCornerRadius(ol.O(1.5f));
        int lineBaseline = getLayout().getLineBaseline(0);
        Rect bounds = gradientDrawable.getBounds();
        float f = lineBaseline;
        int round = Math.round(((bounds.top - lineBaseline) * this.P1) + f);
        int round2 = Math.round(((bounds.bottom - lineBaseline) * this.P1) + f);
        int i = bounds.left;
        int width = bounds.width();
        if (this.Q1 > 0.0f) {
            float f2 = i;
            i = Math.round((((((((getWidth() + getScrollX()) - getCompoundPaddingLeft()) - getCompoundPaddingRight()) - getPaint().measureText("0")) - width) - f2) * this.Q1) + f2);
        }
        gradientDrawable.setBounds(i, round, width + i, round2);
        gradientDrawable.draw(canvas);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e0d.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        if (i != i2) {
            this.R1.b();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (motionEvent.getActionMasked() == 0) {
            this.R1.b();
            if (length() == 0) {
                z = true;
            } else {
                z = false;
            }
            this.O1.a(z);
        }
        return super.onTouchEvent(motionEvent);
    }
}
