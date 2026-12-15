package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class mvc extends FrameLayout {
    public static final int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final nvc f;

    public mvc(nvc nvcVar, Context context) {
        super(context);
        this.f = nvcVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new sj((byte) 22));
        setClipToOutline(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        nvc nvcVar = this.f;
        qwc qwcVar = nvcVar.r;
        qwc qwcVar2 = nvcVar.s;
        qwcVar.setPivotX(qwcVar2.getMeasuredWidth());
        qwcVar.setPivotY(qwcVar2.getMeasuredHeight());
        qwcVar.setTranslationX((1.0f / getScaleX()) * (-bm.M(4.0f)) * nvcVar.w);
        qwcVar.setTranslationY((1.0f / getScaleY()) * (-bm.M(4.0f)) * nvcVar.w);
        qwcVar.setRoundCorners((1.0f / getScaleY()) * bm.M(8.0f) * nvcVar.w);
        qwcVar.setScaleX(((1.0f - nvcVar.w) * 0.6f) + 0.4f);
        qwcVar.setScaleY(((1.0f - nvcVar.w) * 0.6f) + 0.4f);
        qwcVar.setAlpha(Math.min(1.0f, 1.0f - nvcVar.w));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mvc.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
