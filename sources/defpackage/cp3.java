package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.ActionBar.a;
public final class cp3 extends View implements c6c {
    public final fo0 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    public final pi3 f;

    public cp3(Context context) {
        super(context);
        this.a = new fo0(380L, this, i83.h);
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new pi3(this, (byte) 12);
        updateColors();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cm.g3(this.f, 3000L);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cm.r(this.f);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f = this.a.e;
        RectF rectF = this.d;
        RectF rectF2 = this.c;
        RectF rectF3 = this.e;
        cm.Y1(f, rectF, rectF2, rectF3);
        float X1 = cm.X1(f, cm.M(15.0f), 0);
        canvas.drawRoundRect(rectF3, X1, X1, this.b);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        int paddingTop = getPaddingTop();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(paddingTop + currentActionBarHeight, 1073741824));
        this.c.set(0.0f, 0.0f, getMeasuredWidth(), paddingTop);
        int M = ((currentActionBarHeight / 2) + paddingTop) - cm.M(15.0f);
        int M2 = cm.M(12.0f);
        this.d.set(cm.M(12.0f), M, cm.M(30.0f) + M2, cm.M(30.0f) + M);
    }

    @Override
    public final void updateColors() {
        this.b.setColor(j6c.v0(null, j6c.Ql, false));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
