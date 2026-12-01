package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class iqc extends FrameLayout {
    public static final int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final jqc f;

    public iqc(jqc jqcVar, Context context) {
        super(context);
        this.f = jqcVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new xi((byte) 22));
        setClipToOutline(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        jqc jqcVar = this.f;
        nrc nrcVar = jqcVar.r;
        nrc nrcVar2 = jqcVar.s;
        nrcVar.setPivotX(nrcVar2.getMeasuredWidth());
        nrcVar.setPivotY(nrcVar2.getMeasuredHeight());
        nrcVar.setTranslationX((1.0f / getScaleX()) * (-gl.M(4.0f)) * jqcVar.w);
        nrcVar.setTranslationY((1.0f / getScaleY()) * (-gl.M(4.0f)) * jqcVar.w);
        nrcVar.setRoundCorners((1.0f / getScaleY()) * gl.M(8.0f) * jqcVar.w);
        nrcVar.setScaleX(((1.0f - jqcVar.w) * 0.6f) + 0.4f);
        nrcVar.setScaleY(((1.0f - jqcVar.w) * 0.6f) + 0.4f);
        nrcVar.setAlpha(Math.min(1.0f, 1.0f - jqcVar.w));
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = gl.M(16.0f);
        this.c = gl.M(16.0f);
        this.d = gl.M(60.0f);
        this.e = gl.M(16.0f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iqc.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
