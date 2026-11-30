package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.ActionBar.a;
public final class ek3 extends View implements hqb {
    public final fm0 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    public final ih3 f;

    public ek3(Context context) {
        super(context);
        this.a = new fm0(380L, this, t43.h);
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new ih3(this, (byte) 9);
        updateColors();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gl.e3(this.f, 3000L);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gl.r(this.f);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f = this.a.e;
        RectF rectF = this.d;
        RectF rectF2 = this.c;
        RectF rectF3 = this.e;
        gl.W1(f, rectF, rectF2, rectF3);
        float V1 = gl.V1(f, gl.M(15.0f), 0);
        canvas.drawRoundRect(rectF3, V1, V1, this.b);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        int paddingTop = getPaddingTop();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(paddingTop + currentActionBarHeight, 1073741824));
        this.c.set(0.0f, 0.0f, getMeasuredWidth(), paddingTop);
        int M = ((currentActionBarHeight / 2) + paddingTop) - gl.M(15.0f);
        int M2 = gl.M(12.0f);
        this.d.set(gl.M(12.0f), M, gl.M(30.0f) + M2, gl.M(30.0f) + M);
    }

    @Override
    public final void updateColors() {
        this.b.setColor(pqb.w0(null, pqb.Yl, false));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
