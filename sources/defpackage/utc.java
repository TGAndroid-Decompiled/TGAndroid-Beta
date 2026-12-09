package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class utc extends FrameLayout {
    public static final int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final vtc f;

    public utc(vtc vtcVar, Context context) {
        super(context);
        this.f = vtcVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new sj((byte) 22));
        setClipToOutline(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        vtc vtcVar = this.f;
        yuc yucVar = vtcVar.r;
        yuc yucVar2 = vtcVar.s;
        yucVar.setPivotX(yucVar2.getMeasuredWidth());
        yucVar.setPivotY(yucVar2.getMeasuredHeight());
        yucVar.setTranslationX((1.0f / getScaleX()) * (-bm.M(4.0f)) * vtcVar.w);
        yucVar.setTranslationY((1.0f / getScaleY()) * (-bm.M(4.0f)) * vtcVar.w);
        yucVar.setRoundCorners((1.0f / getScaleY()) * bm.M(8.0f) * vtcVar.w);
        yucVar.setScaleX(((1.0f - vtcVar.w) * 0.6f) + 0.4f);
        yucVar.setScaleY(((1.0f - vtcVar.w) * 0.6f) + 0.4f);
        yucVar.setAlpha(Math.min(1.0f, 1.0f - vtcVar.w));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.utc.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
