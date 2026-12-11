package defpackage;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class o64 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public int d;
    public final fn e;
    public boolean f;
    public final p64 h;

    public o64(p64 p64Var, Context context) {
        super(context);
        this.h = p64Var;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.e = new fn(this, 0L, 250L, r63.h);
        this.f = true;
        setWillNotDraw(false);
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(am.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setPathEffect(new DashPathEffect(new float[]{am.M(10.0f), am.M(10.0f)}, 0.5f));
        paint.setShadowLayer(am.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint2.setColor(-15033089);
        paint3.setColor(-1);
        paint3.setStyle(style);
        paint3.setStrokeWidth(am.O(2.66f));
        paint3.setShadowLayer(am.O(0.75f), 0.0f, 0.0f, 1342177280);
    }

    public int a(float f, float f2) {
        float M = am.M(19.5f);
        float M2 = am.M(1.0f) + M;
        float f3 = M2 * 2.0f;
        float measuredWidth = getMeasuredWidth() - f3;
        float y = kq1.y(getMeasuredHeight(), f3, 2.0f, M2);
        if (f > M2 - M && f2 > y - M && f < M2 + M && f2 < y + M) {
            return 1;
        }
        float f4 = M2 + measuredWidth;
        if (f > f4 - M && f2 > y - M && f < f4 + M && f2 < y + M) {
            return 2;
        }
        return 0;
    }

    public final void b() {
        p64 p64Var = this.h;
        vd9 selectionBounds = p64Var.getSelectionBounds();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.leftMargin = (int) selectionBounds.a;
        layoutParams.topMargin = (int) selectionBounds.b;
        layoutParams.width = (int) selectionBounds.c;
        layoutParams.height = (int) selectionBounds.d;
        setLayoutParams(layoutParams);
        setRotation(p64Var.getRotation());
    }

    public float getShowAlpha() {
        return this.e.d(this.f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o64.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
