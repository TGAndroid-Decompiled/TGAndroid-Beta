package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.ActionBar.a;
public final class pm3 extends View implements h0c {
    public final mn0 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    public final uf3 f;

    public pm3(Context context) {
        super(context);
        this.a = new mn0(380L, this, a73.h);
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new uf3(this, (byte) 11);
        updateColors();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bm.h3(this.f, 3000L);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bm.r(this.f);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f = this.a.e;
        RectF rectF = this.d;
        RectF rectF2 = this.c;
        RectF rectF3 = this.e;
        bm.Z1(f, rectF, rectF2, rectF3);
        float Y1 = bm.Y1(f, bm.M(15.0f), 0);
        canvas.drawRoundRect(rectF3, Y1, Y1, this.b);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        int paddingTop = getPaddingTop();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(paddingTop + currentActionBarHeight, 1073741824));
        this.c.set(0.0f, 0.0f, getMeasuredWidth(), paddingTop);
        int M = ((currentActionBarHeight / 2) + paddingTop) - bm.M(15.0f);
        int M2 = bm.M(12.0f);
        this.d.set(bm.M(12.0f), M, bm.M(30.0f) + M2, bm.M(30.0f) + M);
    }

    @Override
    public final void updateColors() {
        this.b.setColor(p0c.v0(null, p0c.Ql, false));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
