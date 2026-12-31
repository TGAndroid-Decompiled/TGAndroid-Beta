package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class cuf extends FrameLayout {
    public static final int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final duf f;

    public cuf(duf dufVar, Context context) {
        super(context);
        this.f = dufVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new jk((byte) 25));
        setClipToOutline(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        duf dufVar = this.f;
        hvf hvfVar = dufVar.r;
        hvf hvfVar2 = dufVar.s;
        hvfVar.setPivotX(hvfVar2.getMeasuredWidth());
        hvfVar.setPivotY(hvfVar2.getMeasuredHeight());
        hvfVar.setTranslationX((1.0f / getScaleX()) * (-pm.M(4.0f)) * dufVar.w);
        hvfVar.setTranslationY((1.0f / getScaleY()) * (-pm.M(4.0f)) * dufVar.w);
        hvfVar.setRoundCorners((1.0f / getScaleY()) * pm.M(8.0f) * dufVar.w);
        hvfVar.setScaleX(((1.0f - dufVar.w) * 0.6f) + 0.4f);
        hvfVar.setScaleY(((1.0f - dufVar.w) * 0.6f) + 0.4f);
        hvfVar.setAlpha(Math.min(1.0f, 1.0f - dufVar.w));
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = pm.M(16.0f);
        this.c = pm.M(16.0f);
        this.d = pm.M(60.0f);
        this.e = pm.M(16.0f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cuf.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
