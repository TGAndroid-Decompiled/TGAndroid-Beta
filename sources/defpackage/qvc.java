package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class qvc extends FrameLayout {
    public static final int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final rvc f;

    public qvc(rvc rvcVar, Context context) {
        super(context);
        this.f = rvcVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new sj((byte) 22));
        setClipToOutline(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        rvc rvcVar = this.f;
        vwc vwcVar = rvcVar.r;
        vwc vwcVar2 = rvcVar.s;
        vwcVar.setPivotX(vwcVar2.getMeasuredWidth());
        vwcVar.setPivotY(vwcVar2.getMeasuredHeight());
        vwcVar.setTranslationX((1.0f / getScaleX()) * (-bm.M(4.0f)) * rvcVar.w);
        vwcVar.setTranslationY((1.0f / getScaleY()) * (-bm.M(4.0f)) * rvcVar.w);
        vwcVar.setRoundCorners((1.0f / getScaleY()) * bm.M(8.0f) * rvcVar.w);
        vwcVar.setScaleX(((1.0f - rvcVar.w) * 0.6f) + 0.4f);
        vwcVar.setScaleY(((1.0f - rvcVar.w) * 0.6f) + 0.4f);
        vwcVar.setAlpha(Math.min(1.0f, 1.0f - rvcVar.w));
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = bm.M(16.0f);
        this.c = bm.M(16.0f);
        this.d = bm.M(60.0f);
        this.e = bm.M(16.0f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qvc.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
