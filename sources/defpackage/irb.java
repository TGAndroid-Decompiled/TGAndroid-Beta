package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import org.telegram.tgnet.tl.TL_account;
public final class irb implements q8 {
    public final int a;
    public final ca2 b;
    public final k0c c;
    public final cd9 d;
    public TL_account.TL_birthday e;
    public dxb f;
    public dxb[] g;
    public dxb[] h;
    public boolean i;
    public dxb j;
    public final RectF k = new RectF();
    public final Paint l = new Paint(1);
    public final b61 m;

    public irb(int i, ca2 ca2Var, k0c k0cVar) {
        this.a = i;
        this.b = ca2Var;
        this.c = k0cVar;
        cd9 cd9Var = new cd9(2131623955, bm.M(66.0f), bm.M(66.0f), true, null);
        this.d = cd9Var;
        cd9Var.D(false);
        this.m = new b61(ca2Var);
    }

    @Override
    public final void b(Canvas canvas) {
        int M = bm.M(66.0f);
        int width = (int) getWidth();
        int i = (width - M) / 2;
        cd9 cd9Var = this.d;
        cd9Var.setBounds(i, bm.M(9.0f), i + M, bm.M(9.0f) + M);
        cd9Var.draw(canvas);
        dxb dxbVar = this.f;
        float f = width;
        dxbVar.c((f - dxbVar.j()) / 2.0f, bm.M(15.0f) + M, 1.0f, -1, canvas);
        int h = (int) (this.f.h() + bm.M(15.0f) + M + bm.M(17.0f));
        int i2 = 0;
        for (int i3 = 0; i3 < this.g.length; i3++) {
            i2 = (int) (Math.max(this.g[i3].j(), this.h[i3].j()) + bm.M(9.0f) + bm.M(9.0f) + i2);
        }
        int i4 = (width - i2) / 2;
        int i5 = 0;
        int i6 = i4;
        while (i5 < this.g.length) {
            float max = Math.max(this.g[i5].j(), this.h[i5].j()) + bm.M(9.0f) + bm.M(9.0f);
            float f2 = i6;
            float f3 = (max / 2.0f) + f2;
            int i7 = (int) (f2 + max);
            dxb dxbVar2 = this.g[i5];
            dxbVar2.c(f3 - (dxbVar2.j() / 2.0f), h, 0.75f, -1, canvas);
            dxb dxbVar3 = this.h[i5];
            dxbVar3.c(f3 - (dxbVar3.j() / 2.0f), bm.M(16.0f) + h, 1.0f, -1, canvas);
            i5++;
            i6 = i7;
        }
        if (this.i) {
            canvas.save();
            float j = this.j.j() + bm.M(26.0f);
            float M2 = bm.M(30.0f);
            float M3 = bm.M(38.0f) + h;
            RectF rectF = this.k;
            rectF.set((f - j) / 2.0f, M3, (f + j) / 2.0f, M3 + M2);
            float a = this.m.a(0.1f);
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            float f4 = M2 / 2.0f;
            canvas.drawRoundRect(rectF, f4, f4, this.l);
            this.j.c(bm.M(13.0f) + rectF.left, rectF.centerY(), 1.0f, -1, canvas);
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
        return bm.M(4.0f);
    }

    @Override
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean contains = this.k.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        int action = motionEvent.getAction();
        b61 b61Var = this.m;
        if (action == 0) {
            b61Var.c(contains);
        } else if (motionEvent.getAction() != 2) {
            if (motionEvent.getAction() == 1) {
                if (b61Var.i) {
                    dk.l(this.b.getContext(), wi6.M0(2131751628, null), wi6.M0(2131751627, null), this.e, new gr9(this, (byte) 24), null, true, false, this.c).i1();
                }
                b61Var.c(false);
            } else if (motionEvent.getAction() == 3) {
                b61Var.c(false);
            }
        }
        return b61Var.i;
    }

    @Override
    public final float getHeight() {
        int i;
        int M = bm.M(140.0f) + ((int) this.f.h());
        if (this.i) {
            i = bm.M(40.0f);
        } else {
            i = 0;
        }
        return M + i;
    }

    @Override
    public final float getWidth() {
        return bm.M(174.0f);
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
        return bm.M(8.0f);
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), paint);
    }

    @Override
    public final void e(Canvas canvas) {
    }
}
