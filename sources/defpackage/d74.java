package defpackage;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class d74 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public int d;
    public final gn e;
    public boolean f;
    public final e74 h;

    public d74(e74 e74Var, Context context) {
        super(context);
        this.h = e74Var;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.e = new gn(this, 0L, 250L, a73.h);
        this.f = true;
        setWillNotDraw(false);
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(bm.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setPathEffect(new DashPathEffect(new float[]{bm.M(10.0f), bm.M(10.0f)}, 0.5f));
        paint.setShadowLayer(bm.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint2.setColor(-15033089);
        paint3.setColor(-1);
        paint3.setStyle(style);
        paint3.setStrokeWidth(bm.O(2.66f));
        paint3.setShadowLayer(bm.O(0.75f), 0.0f, 0.0f, 1342177280);
    }

    public int a(float f, float f2) {
        float M = bm.M(19.5f);
        float M2 = bm.M(1.0f) + M;
        float f3 = M2 * 2.0f;
        float measuredWidth = getMeasuredWidth() - f3;
        float y = xr1.y(getMeasuredHeight(), f3, 2.0f, M2);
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
        e74 e74Var = this.h;
        yg9 selectionBounds = e74Var.getSelectionBounds();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.leftMargin = (int) selectionBounds.a;
        layoutParams.topMargin = (int) selectionBounds.b;
        layoutParams.width = (int) selectionBounds.c;
        layoutParams.height = (int) selectionBounds.d;
        setLayoutParams(layoutParams);
        setRotation(e74Var.getRotation());
    }

    public float getShowAlpha() {
        return this.e.e(this.f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d74.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
