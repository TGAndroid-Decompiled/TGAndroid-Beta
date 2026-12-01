package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class lqc extends FrameLayout {
    public static final int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final mqc f;

    public lqc(mqc mqcVar, Context context) {
        super(context);
        this.f = mqcVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new xi((byte) 22));
        setClipToOutline(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        mqc mqcVar = this.f;
        prc prcVar = mqcVar.r;
        prc prcVar2 = mqcVar.s;
        prcVar.setPivotX(prcVar2.getMeasuredWidth());
        prcVar.setPivotY(prcVar2.getMeasuredHeight());
        prcVar.setTranslationX((1.0f / getScaleX()) * (-gl.M(4.0f)) * mqcVar.w);
        prcVar.setTranslationY((1.0f / getScaleY()) * (-gl.M(4.0f)) * mqcVar.w);
        prcVar.setRoundCorners((1.0f / getScaleY()) * gl.M(8.0f) * mqcVar.w);
        prcVar.setScaleX(((1.0f - mqcVar.w) * 0.6f) + 0.4f);
        prcVar.setScaleY(((1.0f - mqcVar.w) * 0.6f) + 0.4f);
        prcVar.setAlpha(Math.min(1.0f, 1.0f - mqcVar.w));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lqc.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
