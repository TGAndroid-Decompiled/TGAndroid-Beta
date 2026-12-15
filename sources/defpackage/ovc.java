package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class ovc extends FrameLayout {
    public static final int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final pvc f;

    public ovc(pvc pvcVar, Context context) {
        super(context);
        this.f = pvcVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new sj((byte) 22));
        setClipToOutline(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        pvc pvcVar = this.f;
        twc twcVar = pvcVar.r;
        twc twcVar2 = pvcVar.s;
        twcVar.setPivotX(twcVar2.getMeasuredWidth());
        twcVar.setPivotY(twcVar2.getMeasuredHeight());
        twcVar.setTranslationX((1.0f / getScaleX()) * (-bm.M(4.0f)) * pvcVar.w);
        twcVar.setTranslationY((1.0f / getScaleY()) * (-bm.M(4.0f)) * pvcVar.w);
        twcVar.setRoundCorners((1.0f / getScaleY()) * bm.M(8.0f) * pvcVar.w);
        twcVar.setScaleX(((1.0f - pvcVar.w) * 0.6f) + 0.4f);
        twcVar.setScaleY(((1.0f - pvcVar.w) * 0.6f) + 0.4f);
        twcVar.setAlpha(Math.min(1.0f, 1.0f - pvcVar.w));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ovc.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
