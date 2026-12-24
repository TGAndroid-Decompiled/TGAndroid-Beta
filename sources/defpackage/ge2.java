package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class ge2 extends View implements h0c {
    public final hnc a;
    public final wja b;
    public int c;
    public int d;
    public rd2 e;
    public float f;
    public int h;

    public ge2(Context context, k0c k0cVar) {
        super(context);
        this.b = new wja(k0cVar);
        hnc hncVar = new hnc();
        this.a = hncVar;
        hncVar.setCallback(this);
        hncVar.n = wi6.M0(2131743304, null);
        hncVar.o = wi6.M0(2131743305, null);
        hncVar.p = wi6.M0(2131743303, null);
        hncVar.j = new ep1(this, (byte) 29);
    }

    public final void a(Canvas canvas) {
        float f = this.f;
        wja wjaVar = this.b;
        wjaVar.c(getMeasuredWidth(), this.h, 0.0f, f);
        RectF rectF = bm.P;
        rectF.set(bm.M(18.0f), bm.M(6.0f), bm.M(18.0f) + this.c, bm.M(6.0f) + this.d);
        canvas.drawRoundRect(rectF, bm.M(18.0f), bm.M(18.0f), wjaVar.b(1.0f, 1));
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        hnc hncVar = this.a;
        hncVar.setBounds(bm.M(18.0f), bm.M(6.0f), bm.M(18.0f) + this.c, bm.M(6.0f) + this.d);
        hncVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - bm.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, bm.M(12.0f) + a);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(rd2 rd2Var) {
        this.e = rd2Var;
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
