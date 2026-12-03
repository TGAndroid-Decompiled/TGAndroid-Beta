package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class frc extends FrameLayout {
    public static final int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final grc f;

    public frc(grc grcVar, Context context) {
        super(context);
        this.f = grcVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new fj((byte) 22));
        setClipToOutline(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        grc grcVar = this.f;
        jsc jscVar = grcVar.r;
        jsc jscVar2 = grcVar.s;
        jscVar.setPivotX(jscVar2.getMeasuredWidth());
        jscVar.setPivotY(jscVar2.getMeasuredHeight());
        jscVar.setTranslationX((1.0f / getScaleX()) * (-ol.M(4.0f)) * grcVar.w);
        jscVar.setTranslationY((1.0f / getScaleY()) * (-ol.M(4.0f)) * grcVar.w);
        jscVar.setRoundCorners((1.0f / getScaleY()) * ol.M(8.0f) * grcVar.w);
        jscVar.setScaleX(((1.0f - grcVar.w) * 0.6f) + 0.4f);
        jscVar.setScaleY(((1.0f - grcVar.w) * 0.6f) + 0.4f);
        jscVar.setAlpha(Math.min(1.0f, 1.0f - grcVar.w));
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = ol.M(16.0f);
        this.c = ol.M(16.0f);
        this.d = ol.M(60.0f);
        this.e = ol.M(16.0f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.frc.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
