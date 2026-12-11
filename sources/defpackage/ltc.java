package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class ltc extends FrameLayout {
    public static final int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final mtc f;

    public ltc(mtc mtcVar, Context context) {
        super(context);
        this.f = mtcVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new rj((byte) 22));
        setClipToOutline(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        mtc mtcVar = this.f;
        puc pucVar = mtcVar.r;
        puc pucVar2 = mtcVar.s;
        pucVar.setPivotX(pucVar2.getMeasuredWidth());
        pucVar.setPivotY(pucVar2.getMeasuredHeight());
        pucVar.setTranslationX((1.0f / getScaleX()) * (-am.M(4.0f)) * mtcVar.w);
        pucVar.setTranslationY((1.0f / getScaleY()) * (-am.M(4.0f)) * mtcVar.w);
        pucVar.setRoundCorners((1.0f / getScaleY()) * am.M(8.0f) * mtcVar.w);
        pucVar.setScaleX(((1.0f - mtcVar.w) * 0.6f) + 0.4f);
        pucVar.setScaleY(((1.0f - mtcVar.w) * 0.6f) + 0.4f);
        pucVar.setAlpha(Math.min(1.0f, 1.0f - mtcVar.w));
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = am.M(16.0f);
        this.c = am.M(16.0f);
        this.d = am.M(60.0f);
        this.e = am.M(16.0f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ltc.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
