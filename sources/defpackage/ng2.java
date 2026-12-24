package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class ng2 extends View implements e8c {
    public final pvc a;
    public final ora b;
    public int c;
    public int d;
    public xf2 e;
    public float f;
    public int h;

    public ng2(Context context, h8c h8cVar) {
        super(context);
        this.b = new ora(h8cVar);
        pvc pvcVar = new pvc();
        this.a = pvcVar;
        pvcVar.setCallback(this);
        pvcVar.n = xo6.M0(2131743273, null);
        pvcVar.o = xo6.M0(2131743274, null);
        pvcVar.p = xo6.M0(2131743272, null);
        pvcVar.j = new mg2(this, (byte) 0);
    }

    public final void a(Canvas canvas) {
        float f = this.f;
        ora oraVar = this.b;
        oraVar.c(getMeasuredWidth(), this.h, 0.0f, f);
        RectF rectF = cn.P;
        rectF.set(cn.M(18.0f), cn.M(6.0f), cn.M(18.0f) + this.c, cn.M(6.0f) + this.d);
        canvas.drawRoundRect(rectF, cn.M(18.0f), cn.M(18.0f), oraVar.b(1.0f, 1));
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        pvc pvcVar = this.a;
        pvcVar.setBounds(cn.M(18.0f), cn.M(6.0f), cn.M(18.0f) + this.c, cn.M(6.0f) + this.d);
        pvcVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - cn.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, cn.M(12.0f) + a);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(xf2 xf2Var) {
        this.e = xf2Var;
    }

    @Override
    public final void updateColors() {
        this.a.b();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.a) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
