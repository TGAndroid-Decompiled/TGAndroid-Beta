package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class ipb implements o8 {
    public final int a;
    public final y92 b;
    public final ule c;
    public final ic9 d;
    public osb e;
    public mie f;
    public mie[] g;
    public mie[] h;
    public boolean i;
    public mie j;
    public final RectF k = new RectF();
    public final Paint l = new Paint(1);
    public final m61 m;

    public ipb(int i, y92 y92Var, ule uleVar) {
        this.a = i;
        this.b = y92Var;
        this.c = uleVar;
        ic9 ic9Var = new ic9(2131623955, nm.M(66.0f), nm.M(66.0f), true, null);
        this.d = ic9Var;
        ic9Var.D(false);
        this.m = new m61(y92Var);
    }

    @Override
    public final void b(Canvas canvas) {
        int M = nm.M(66.0f);
        int width = (int) getWidth();
        int i = (width - M) / 2;
        ic9 ic9Var = this.d;
        ic9Var.setBounds(i, nm.M(9.0f), i + M, nm.M(9.0f) + M);
        ic9Var.draw(canvas);
        mie mieVar = this.f;
        float f = width;
        mieVar.c((f - mieVar.j()) / 2.0f, nm.M(15.0f) + M, 1.0f, -1, canvas);
        int h = (int) (this.f.h() + nm.M(15.0f) + M + nm.M(17.0f));
        int i2 = 0;
        for (int i3 = 0; i3 < this.g.length; i3++) {
            i2 = (int) (Math.max(this.g[i3].j(), this.h[i3].j()) + nm.M(9.0f) + nm.M(9.0f) + i2);
        }
        int i4 = (width - i2) / 2;
        int i5 = 0;
        int i6 = i4;
        while (i5 < this.g.length) {
            float max = Math.max(this.g[i5].j(), this.h[i5].j()) + nm.M(9.0f) + nm.M(9.0f);
            float f2 = i6;
            float f3 = (max / 2.0f) + f2;
            int i7 = (int) (f2 + max);
            mie mieVar2 = this.g[i5];
            mieVar2.c(f3 - (mieVar2.j() / 2.0f), h, 0.75f, -1, canvas);
            mie mieVar3 = this.h[i5];
            mieVar3.c(f3 - (mieVar3.j() / 2.0f), nm.M(16.0f) + h, 1.0f, -1, canvas);
            i5++;
            i6 = i7;
        }
        if (this.i) {
            canvas.save();
            float j = this.j.j() + nm.M(26.0f);
            float M2 = nm.M(30.0f);
            float M3 = nm.M(38.0f) + h;
            RectF rectF = this.k;
            rectF.set((f - j) / 2.0f, M3, (f + j) / 2.0f, M3 + M2);
            float a = this.m.a(0.1f);
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            float f4 = M2 / 2.0f;
            canvas.drawRoundRect(rectF, f4, f4, this.l);
            this.j.c(nm.M(13.0f) + rectF.left, rectF.centerY(), 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    @Override
    public final void c() {
        this.d.N(null);
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final float f(int i) {
        return nm.M(4.0f);
    }

    @Override
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean contains = this.k.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        int action = motionEvent.getAction();
        m61 m61Var = this.m;
        if (action == 0) {
            m61Var.c(contains);
        } else if (motionEvent.getAction() != 2) {
            if (motionEvent.getAction() == 1) {
                if (m61Var.i) {
                    qk.l(this.b.getContext(), fj6.M0(2131751595, null), fj6.M0(2131751594, null), this.e, new fq9(this, (byte) 23), null, true, false, this.c).P();
                }
                m61Var.c(false);
            } else if (motionEvent.getAction() == 3) {
                m61Var.c(false);
            }
        }
        return m61Var.i;
    }

    @Override
    public final float getHeight() {
        int i;
        int M = nm.M(140.0f) + ((int) this.f.h());
        if (this.i) {
            i = nm.M(40.0f);
        } else {
            i = 0;
        }
        return M + i;
    }

    @Override
    public final float getWidth() {
        return nm.M(174.0f);
    }

    @Override
    public final void h() {
        this.d.N(this.b);
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final int j() {
        return nm.M(8.0f);
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, nm.M(16.0f), nm.M(16.0f), paint);
    }

    @Override
    public final void e(Canvas canvas) {
    }
}
