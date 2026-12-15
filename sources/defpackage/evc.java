package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class evc extends FrameLayout {
    public static final int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final fvc f;

    public evc(fvc fvcVar, Context context) {
        super(context);
        this.f = fvcVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new sj((byte) 22));
        setClipToOutline(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        fvc fvcVar = this.f;
        iwc iwcVar = fvcVar.r;
        iwc iwcVar2 = fvcVar.s;
        iwcVar.setPivotX(iwcVar2.getMeasuredWidth());
        iwcVar.setPivotY(iwcVar2.getMeasuredHeight());
        iwcVar.setTranslationX((1.0f / getScaleX()) * (-bm.M(4.0f)) * fvcVar.w);
        iwcVar.setTranslationY((1.0f / getScaleY()) * (-bm.M(4.0f)) * fvcVar.w);
        iwcVar.setRoundCorners((1.0f / getScaleY()) * bm.M(8.0f) * fvcVar.w);
        iwcVar.setScaleX(((1.0f - fvcVar.w) * 0.6f) + 0.4f);
        iwcVar.setScaleY(((1.0f - fvcVar.w) * 0.6f) + 0.4f);
        iwcVar.setAlpha(Math.min(1.0f, 1.0f - fvcVar.w));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.evc.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
