package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class j8d extends FrameLayout {
    public static final int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final k8d f;

    public j8d(k8d k8dVar, Context context) {
        super(context);
        this.f = k8dVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new tk((byte) 20));
        setClipToOutline(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        k8d k8dVar = this.f;
        r9d r9dVar = k8dVar.r;
        r9d r9dVar2 = k8dVar.s;
        r9dVar.setPivotX(r9dVar2.getMeasuredWidth());
        r9dVar.setPivotY(r9dVar2.getMeasuredHeight());
        r9dVar.setTranslationX((1.0f / getScaleX()) * (-cn.M(4.0f)) * k8dVar.w);
        r9dVar.setTranslationY((1.0f / getScaleY()) * (-cn.M(4.0f)) * k8dVar.w);
        r9dVar.setRoundCorners((1.0f / getScaleY()) * cn.M(8.0f) * k8dVar.w);
        r9dVar.setScaleX(((1.0f - k8dVar.w) * 0.6f) + 0.4f);
        r9dVar.setScaleY(((1.0f - k8dVar.w) * 0.6f) + 0.4f);
        r9dVar.setAlpha(Math.min(1.0f, 1.0f - k8dVar.w));
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = cn.M(16.0f);
        this.c = cn.M(16.0f);
        this.d = cn.M(60.0f);
        this.e = cn.M(16.0f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j8d.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
