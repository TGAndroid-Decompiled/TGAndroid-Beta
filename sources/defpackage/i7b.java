package defpackage;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class i7b extends pb9 {
    public int c;
    public final q7b d;

    public i7b(q7b q7bVar) {
        this.d = q7bVar;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        if (vc9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int length;
        q7b q7bVar = this.d;
        n7b[] n7bVarArr = q7bVar.g3;
        if (n7bVarArr == null) {
            length = 0;
        } else {
            length = n7bVarArr.length;
        }
        int i = length + 1;
        if (i != this.c) {
            ev8 ev8Var = q7bVar.t3;
            if (ev8Var != null) {
                ev8Var.requestLayout();
            }
            this.c = i;
        }
        return i;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        q7b q7bVar;
        n7b[] n7bVarArr;
        boolean z = true;
        if (vc9Var.f == 1 && (n7bVarArr = (q7bVar = this.d).g3) != null) {
            int i2 = i - 1;
            n7b n7bVar = n7bVarArr[i2];
            final m7b m7bVar = (m7b) vc9Var.a;
            if (q7bVar.u3 != i2) {
                z = false;
            }
            m7bVar.getClass();
            if (!TextUtils.isEmpty(n7bVar.d)) {
                m7bVar.setContentDescription(n7bVar.d);
            } else if (!TextUtils.isEmpty(n7bVar.a)) {
                m7bVar.setContentDescription(n7bVar.a);
            } else {
                m7bVar.setContentDescription(null);
            }
            ValueAnimator valueAnimator = m7bVar.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                m7bVar.H = null;
            }
            m7bVar.setImageResource(0);
            m7bVar.a();
            final boolean H1 = m7bVar.I.H1();
            m7bVar.x = false;
            m7bVar.E = 1.0f;
            vl.g(yfc.t0).b(n7bVar.c, new sl() {
                @Override
                public final void a(TLRPC.Document document) {
                    m7b m7bVar2 = m7b.this;
                    m7bVar2.setOnlyLastFrame(!H1);
                    m7bVar2.g(24, 24, document);
                    m7bVar2.d();
                }
            });
            gl.e3(new lna(m7bVar, (byte) 24), 60L);
            m7bVar.l(z, false);
            m7bVar.setAlpha(q7bVar.w3);
            m7bVar.setScaleX(q7bVar.w3);
            m7bVar.setScaleY(q7bVar.w3);
            m7bVar.j();
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        m7b m7bVar;
        q7b q7bVar = this.d;
        if (i == 0) {
            ev8 ev8Var = new ev8((byte) 11, q7bVar.getContext(), this);
            q7bVar.t3 = ev8Var;
            m7bVar = ev8Var;
        } else {
            m7bVar = new m7b(q7bVar, q7bVar.getContext());
        }
        return new vc9(m7bVar);
    }

    @Override
    public final void y(vc9 vc9Var) {
        boolean z = true;
        if (vc9Var.f == 1) {
            m7b m7bVar = (m7b) vc9Var.a;
            if (this.d.u3 != vc9Var.b() - 1) {
                z = false;
            }
            m7bVar.l(z, false);
            m7bVar.j();
        }
    }
}
