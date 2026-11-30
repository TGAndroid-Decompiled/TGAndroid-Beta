package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class vnc extends FrameLayout {
    public static final int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final wnc f;

    public vnc(wnc wncVar, Context context) {
        super(context);
        this.f = wncVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new xi((byte) 22));
        setClipToOutline(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        wnc wncVar = this.f;
        apc apcVar = wncVar.r;
        apc apcVar2 = wncVar.s;
        apcVar.setPivotX(apcVar2.getMeasuredWidth());
        apcVar.setPivotY(apcVar2.getMeasuredHeight());
        apcVar.setTranslationX((1.0f / getScaleX()) * (-gl.M(4.0f)) * wncVar.w);
        apcVar.setTranslationY((1.0f / getScaleY()) * (-gl.M(4.0f)) * wncVar.w);
        apcVar.setRoundCorners((1.0f / getScaleY()) * gl.M(8.0f) * wncVar.w);
        apcVar.setScaleX(((1.0f - wncVar.w) * 0.6f) + 0.4f);
        apcVar.setScaleY(((1.0f - wncVar.w) * 0.6f) + 0.4f);
        apcVar.setAlpha(Math.min(1.0f, 1.0f - wncVar.w));
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = gl.M(16.0f);
        this.c = gl.M(16.0f);
        this.d = gl.M(60.0f);
        this.e = gl.M(16.0f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vnc.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
