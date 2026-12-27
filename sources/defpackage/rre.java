package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class rre extends FrameLayout {
    public static final int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final sre f;

    public rre(sre sreVar, Context context) {
        super(context);
        this.f = sreVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new sk((byte) 20));
        setClipToOutline(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        sre sreVar = this.f;
        xse xseVar = sreVar.r;
        xse xseVar2 = sreVar.s;
        xseVar.setPivotX(xseVar2.getMeasuredWidth());
        xseVar.setPivotY(xseVar2.getMeasuredHeight());
        xseVar.setTranslationX((1.0f / getScaleX()) * (-an.M(4.0f)) * sreVar.w);
        xseVar.setTranslationY((1.0f / getScaleY()) * (-an.M(4.0f)) * sreVar.w);
        xseVar.setRoundCorners((1.0f / getScaleY()) * an.M(8.0f) * sreVar.w);
        xseVar.setScaleX(((1.0f - sreVar.w) * 0.6f) + 0.4f);
        xseVar.setScaleY(((1.0f - sreVar.w) * 0.6f) + 0.4f);
        xseVar.setAlpha(Math.min(1.0f, 1.0f - sreVar.w));
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = an.M(16.0f);
        this.c = an.M(16.0f);
        this.d = an.M(60.0f);
        this.e = an.M(16.0f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rre.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
