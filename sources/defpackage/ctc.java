package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class ctc extends FrameLayout {
    public static final int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final dtc f;

    public ctc(dtc dtcVar, Context context) {
        super(context);
        this.f = dtcVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new mj((byte) 22));
        setClipToOutline(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        dtc dtcVar = this.f;
        guc gucVar = dtcVar.r;
        guc gucVar2 = dtcVar.s;
        gucVar.setPivotX(gucVar2.getMeasuredWidth());
        gucVar.setPivotY(gucVar2.getMeasuredHeight());
        gucVar.setTranslationX((1.0f / getScaleX()) * (-ul.M(4.0f)) * dtcVar.w);
        gucVar.setTranslationY((1.0f / getScaleY()) * (-ul.M(4.0f)) * dtcVar.w);
        gucVar.setRoundCorners((1.0f / getScaleY()) * ul.M(8.0f) * dtcVar.w);
        gucVar.setScaleX(((1.0f - dtcVar.w) * 0.6f) + 0.4f);
        gucVar.setScaleY(((1.0f - dtcVar.w) * 0.6f) + 0.4f);
        gucVar.setAlpha(Math.min(1.0f, 1.0f - dtcVar.w));
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = ul.M(16.0f);
        this.c = ul.M(16.0f);
        this.d = ul.M(60.0f);
        this.e = ul.M(16.0f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ctc.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
