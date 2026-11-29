package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class goc extends FrameLayout {
    public static final int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final hoc f;

    public goc(hoc hocVar, Context context) {
        super(context);
        this.f = hocVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new yj((byte) 22));
        setClipToOutline(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        hoc hocVar = this.f;
        kpc kpcVar = hocVar.r;
        kpc kpcVar2 = hocVar.s;
        kpcVar.setPivotX(kpcVar2.getMeasuredWidth());
        kpcVar.setPivotY(kpcVar2.getMeasuredHeight());
        kpcVar.setTranslationX((1.0f / getScaleX()) * (-hm.L(4.0f)) * hocVar.w);
        kpcVar.setTranslationY((1.0f / getScaleY()) * (-hm.L(4.0f)) * hocVar.w);
        kpcVar.setRoundCorners((1.0f / getScaleY()) * hm.L(8.0f) * hocVar.w);
        kpcVar.setScaleX(((1.0f - hocVar.w) * 0.6f) + 0.4f);
        kpcVar.setScaleY(((1.0f - hocVar.w) * 0.6f) + 0.4f);
        kpcVar.setAlpha(Math.min(1.0f, 1.0f - hocVar.w));
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = hm.L(16.0f);
        this.c = hm.L(16.0f);
        this.d = hm.L(60.0f);
        this.e = hm.L(16.0f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.goc.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
