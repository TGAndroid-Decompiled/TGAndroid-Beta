package defpackage;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class s44 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public int d;
    public final mm e;
    public boolean f;
    public final t44 h;

    public s44(t44 t44Var, Context context) {
        super(context);
        this.h = t44Var;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.e = new mm(this, 0L, 250L, v43.h);
        this.f = true;
        setWillNotDraw(false);
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(hl.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setPathEffect(new DashPathEffect(new float[]{hl.M(10.0f), hl.M(10.0f)}, 0.5f));
        paint.setShadowLayer(hl.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint2.setColor(-15033089);
        paint3.setColor(-1);
        paint3.setStyle(style);
        paint3.setStrokeWidth(hl.O(2.66f));
        paint3.setShadowLayer(hl.O(0.75f), 0.0f, 0.0f, 1342177280);
    }

    public int a(float f, float f2) {
        float M = hl.M(19.5f);
        float M2 = hl.M(1.0f) + M;
        float f3 = M2 * 2.0f;
        float measuredWidth = getMeasuredWidth() - f3;
        float z = dp1.z(getMeasuredHeight(), f3, 2.0f, M2);
        if (f > M2 - M && f2 > z - M && f < M2 + M && f2 < z + M) {
            return 1;
        }
        float f4 = M2 + measuredWidth;
        if (f > f4 - M && f2 > z - M && f < f4 + M && f2 < z + M) {
            return 2;
        }
        return 0;
    }

    public final void b() {
        t44 t44Var = this.h;
        o99 selectionBounds = t44Var.getSelectionBounds();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.leftMargin = (int) selectionBounds.a;
        layoutParams.topMargin = (int) selectionBounds.b;
        layoutParams.width = (int) selectionBounds.c;
        layoutParams.height = (int) selectionBounds.d;
        setLayoutParams(layoutParams);
        setRotation(t44Var.getRotation());
    }

    public float getShowAlpha() {
        return this.e.d(this.f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s44.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
