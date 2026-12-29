package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public abstract class kq0 extends View {
    public final xia a;
    public final lq0 b;
    public final hwe c;
    public int d;
    public float e;

    public kq0(int i, ule uleVar, Context context) {
        super(context);
        xia xiaVar = new xia(uleVar);
        this.a = xiaVar;
        this.b = new lq0(context, i, uleVar, xiaVar);
        hwe hweVar = new hwe(i, this, uleVar, xiaVar, true);
        this.c = hweVar;
        hweVar.f = new mie("", 14.0f, nm.o());
    }

    public final void a(float f, int i) {
        this.d = i;
        this.e = f;
    }

    public int getSideMenuWidth() {
        return 0;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int sideMenuWidth = getSideMenuWidth();
        int measuredWidth = getMeasuredWidth();
        lq0 lq0Var = this.b;
        int i = ((measuredWidth - lq0Var.i) + sideMenuWidth) / 2;
        int M = nm.M(34.0f);
        float f = sideMenuWidth;
        this.a.c(getMeasuredWidth(), this.d, f / 2.0f, this.e);
        this.c.c(canvas, getWidth(), f, 0.0f, 1.0f, 1.0f, false);
        lq0Var.setBounds(i, M, lq0Var.i + i, lq0Var.j + M);
        lq0Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(40.0f) + this.b.j, 1073741824));
    }

    public void setDialogId(long j) {
        lq0 lq0Var = this.b;
        mie mieVar = lq0Var.e;
        k2d b2 = mk7.w1(lq0Var.b).b2(Long.valueOf(j));
        mie mieVar2 = lq0Var.f;
        mieVar2.l(1);
        mieVar2.o(9999.0f);
        mieVar2.p(fj6.a0(null, null, 2131753025, faf.r(b2)));
        float b = (mieVar2.b() / 2.0f) * 1.2f;
        mieVar2.l(4);
        float f = (int) (nm.q.x * 0.95f);
        mieVar2.o(Math.min(f, b));
        if (mieVar2.b.getLineCount() > 2) {
            mieVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, mieVar2.b()), mieVar.b()) + nm.M(32.0f), f);
        float h = mieVar.h();
        float h2 = mieVar2.h();
        lq0Var.i = (int) min;
        lq0Var.j = (int) (h2 + h + nm.M(17.0f) + 0.0f + nm.M(70.0f) + nm.M(14.0f) + nm.M(4.0f) + nm.M(2.0f) + nm.M(20.0f) + nm.M(5.0f));
    }
}
