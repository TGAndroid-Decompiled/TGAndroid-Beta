package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class dif extends FrameLayout {
    public static final int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final eif f;

    public dif(eif eifVar, Context context) {
        super(context);
        this.f = eifVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new hk((byte) 25));
        setClipToOutline(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        eif eifVar = this.f;
        jjf jjfVar = eifVar.r;
        jjf jjfVar2 = eifVar.s;
        jjfVar.setPivotX(jjfVar2.getMeasuredWidth());
        jjfVar.setPivotY(jjfVar2.getMeasuredHeight());
        jjfVar.setTranslationX((1.0f / getScaleX()) * (-nm.M(4.0f)) * eifVar.w);
        jjfVar.setTranslationY((1.0f / getScaleY()) * (-nm.M(4.0f)) * eifVar.w);
        jjfVar.setRoundCorners((1.0f / getScaleY()) * nm.M(8.0f) * eifVar.w);
        jjfVar.setScaleX(((1.0f - eifVar.w) * 0.6f) + 0.4f);
        jjfVar.setScaleY(((1.0f - eifVar.w) * 0.6f) + 0.4f);
        jjfVar.setAlpha(Math.min(1.0f, 1.0f - eifVar.w));
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = nm.M(16.0f);
        this.c = nm.M(16.0f);
        this.d = nm.M(60.0f);
        this.e = nm.M(16.0f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dif.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
