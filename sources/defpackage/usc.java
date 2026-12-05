package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class usc extends FrameLayout {
    public static final int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final vsc f;

    public usc(vsc vscVar, Context context) {
        super(context);
        this.f = vscVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new gj((byte) 22));
        setClipToOutline(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        vsc vscVar = this.f;
        ztc ztcVar = vscVar.r;
        ztc ztcVar2 = vscVar.s;
        ztcVar.setPivotX(ztcVar2.getMeasuredWidth());
        ztcVar.setPivotY(ztcVar2.getMeasuredHeight());
        ztcVar.setTranslationX((1.0f / getScaleX()) * (-pl.M(4.0f)) * vscVar.w);
        ztcVar.setTranslationY((1.0f / getScaleY()) * (-pl.M(4.0f)) * vscVar.w);
        ztcVar.setRoundCorners((1.0f / getScaleY()) * pl.M(8.0f) * vscVar.w);
        ztcVar.setScaleX(((1.0f - vscVar.w) * 0.6f) + 0.4f);
        ztcVar.setScaleY(((1.0f - vscVar.w) * 0.6f) + 0.4f);
        ztcVar.setAlpha(Math.min(1.0f, 1.0f - vscVar.w));
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = pl.M(16.0f);
        this.c = pl.M(16.0f);
        this.d = pl.M(60.0f);
        this.e = pl.M(16.0f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.usc.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
