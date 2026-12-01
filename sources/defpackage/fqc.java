package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class fqc extends FrameLayout {
    public static final int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final gqc f;

    public fqc(gqc gqcVar, Context context) {
        super(context);
        this.f = gqcVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new xi((byte) 22));
        setClipToOutline(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        gqc gqcVar = this.f;
        krc krcVar = gqcVar.r;
        krc krcVar2 = gqcVar.s;
        krcVar.setPivotX(krcVar2.getMeasuredWidth());
        krcVar.setPivotY(krcVar2.getMeasuredHeight());
        krcVar.setTranslationX((1.0f / getScaleX()) * (-gl.M(4.0f)) * gqcVar.w);
        krcVar.setTranslationY((1.0f / getScaleY()) * (-gl.M(4.0f)) * gqcVar.w);
        krcVar.setRoundCorners((1.0f / getScaleY()) * gl.M(8.0f) * gqcVar.w);
        krcVar.setScaleX(((1.0f - gqcVar.w) * 0.6f) + 0.4f);
        krcVar.setScaleY(((1.0f - gqcVar.w) * 0.6f) + 0.4f);
        krcVar.setAlpha(Math.min(1.0f, 1.0f - gqcVar.w));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fqc.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
