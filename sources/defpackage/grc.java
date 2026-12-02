package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class grc extends FrameLayout {
    public static final int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final hrc f;

    public grc(hrc hrcVar, Context context) {
        super(context);
        this.f = hrcVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new fj((byte) 22));
        setClipToOutline(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        hrc hrcVar = this.f;
        ksc kscVar = hrcVar.r;
        ksc kscVar2 = hrcVar.s;
        kscVar.setPivotX(kscVar2.getMeasuredWidth());
        kscVar.setPivotY(kscVar2.getMeasuredHeight());
        kscVar.setTranslationX((1.0f / getScaleX()) * (-ol.M(4.0f)) * hrcVar.w);
        kscVar.setTranslationY((1.0f / getScaleY()) * (-ol.M(4.0f)) * hrcVar.w);
        kscVar.setRoundCorners((1.0f / getScaleY()) * ol.M(8.0f) * hrcVar.w);
        kscVar.setScaleX(((1.0f - hrcVar.w) * 0.6f) + 0.4f);
        kscVar.setScaleY(((1.0f - hrcVar.w) * 0.6f) + 0.4f);
        kscVar.setAlpha(Math.min(1.0f, 1.0f - hrcVar.w));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.grc.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
