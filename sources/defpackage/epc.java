package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class epc extends FrameLayout {
    public static final int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final fpc f;

    public epc(fpc fpcVar, Context context) {
        super(context);
        this.f = fpcVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new yi((byte) 22));
        setClipToOutline(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        fpc fpcVar = this.f;
        kqc kqcVar = fpcVar.r;
        kqc kqcVar2 = fpcVar.s;
        kqcVar.setPivotX(kqcVar2.getMeasuredWidth());
        kqcVar.setPivotY(kqcVar2.getMeasuredHeight());
        kqcVar.setTranslationX((1.0f / getScaleX()) * (-hl.M(4.0f)) * fpcVar.w);
        kqcVar.setTranslationY((1.0f / getScaleY()) * (-hl.M(4.0f)) * fpcVar.w);
        kqcVar.setRoundCorners((1.0f / getScaleY()) * hl.M(8.0f) * fpcVar.w);
        kqcVar.setScaleX(((1.0f - fpcVar.w) * 0.6f) + 0.4f);
        kqcVar.setScaleY(((1.0f - fpcVar.w) * 0.6f) + 0.4f);
        kqcVar.setAlpha(Math.min(1.0f, 1.0f - fpcVar.w));
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = hl.M(16.0f);
        this.c = hl.M(16.0f);
        this.d = hl.M(60.0f);
        this.e = hl.M(16.0f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.epc.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
