package defpackage;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.widget.FrameLayout;
public abstract class l54 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public int d;
    public final mn e;
    public boolean f;
    public final m54 h;

    public l54(m54 m54Var, Context context) {
        super(context);
        this.h = m54Var;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.e = new mn(this, 0L, 250L, r53.h);
        this.f = true;
        setWillNotDraw(false);
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(hm.L(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setPathEffect(new DashPathEffect(new float[]{hm.L(10.0f), hm.L(10.0f)}, 0.5f));
        paint.setShadowLayer(hm.N(0.75f), 0.0f, 0.0f, 1342177280);
        paint2.setColor(-15033089);
        paint3.setColor(-1);
        paint3.setStyle(style);
        paint3.setStrokeWidth(hm.N(2.66f));
        paint3.setShadowLayer(hm.N(0.75f), 0.0f, 0.0f, 1342177280);
    }

    public int a(float f, float f2) {
        float L = hm.L(19.5f);
        float L2 = hm.L(1.0f) + L;
        float f3 = L2 * 2.0f;
        float measuredWidth = getMeasuredWidth() - f3;
        float z = bq1.z(getMeasuredHeight(), f3, 2.0f, L2);
        if (f > L2 - L && f2 > z - L && f < L2 + L && f2 < z + L) {
            return 1;
        }
        float f4 = L2 + measuredWidth;
        if (f > f4 - L && f2 > z - L && f < f4 + L && f2 < z + L) {
            return 2;
        }
        return 0;
    }

    public final void b() {
        m54 m54Var = this.h;
        p89 selectionBounds = m54Var.getSelectionBounds();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.leftMargin = (int) selectionBounds.a;
        layoutParams.topMargin = (int) selectionBounds.b;
        layoutParams.width = (int) selectionBounds.c;
        layoutParams.height = (int) selectionBounds.d;
        setLayoutParams(layoutParams);
        setRotation(m54Var.getRotation());
    }

    public float getShowAlpha() {
        return this.e.d(this.f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l54.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
