package defpackage;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class e8b extends kc9 {
    public int c;
    public final m8b d;

    public e8b(m8b m8bVar) {
        this.d = m8bVar;
    }

    @Override
    public final boolean D(od9 od9Var) {
        if (od9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int length;
        m8b m8bVar = this.d;
        j8b[] j8bVarArr = m8bVar.g3;
        if (j8bVarArr == null) {
            length = 0;
        } else {
            length = j8bVarArr.length;
        }
        int i = length + 1;
        if (i != this.c) {
            xv8 xv8Var = m8bVar.t3;
            if (xv8Var != null) {
                xv8Var.requestLayout();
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
    public final void t(od9 od9Var, int i) {
        m8b m8bVar;
        j8b[] j8bVarArr;
        boolean z = true;
        if (od9Var.f == 1 && (j8bVarArr = (m8bVar = this.d).g3) != null) {
            int i2 = i - 1;
            j8b j8bVar = j8bVarArr[i2];
            final i8b i8bVar = (i8b) od9Var.a;
            if (m8bVar.u3 != i2) {
                z = false;
            }
            i8bVar.getClass();
            if (!TextUtils.isEmpty(j8bVar.d)) {
                i8bVar.setContentDescription(j8bVar.d);
            } else if (!TextUtils.isEmpty(j8bVar.a)) {
                i8bVar.setContentDescription(j8bVar.a);
            } else {
                i8bVar.setContentDescription(null);
            }
            ValueAnimator valueAnimator = i8bVar.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                i8bVar.H = null;
            }
            i8bVar.setImageResource(0);
            i8bVar.a();
            final boolean I1 = i8bVar.I.I1();
            i8bVar.x = false;
            i8bVar.E = 1.0f;
            dm.g(xgc.t0).b(j8bVar.c, new am() {
                @Override
                public final void a(TLRPC.Document document) {
                    i8b i8bVar2 = i8b.this;
                    i8bVar2.setOnlyLastFrame(!I1);
                    i8bVar2.g(24, 24, document);
                    i8bVar2.d();
                }
            });
            ol.e3(new eoa(i8bVar, (byte) 22), 60L);
            i8bVar.l(z, false);
            i8bVar.setAlpha(m8bVar.w3);
            i8bVar.setScaleX(m8bVar.w3);
            i8bVar.setScaleY(m8bVar.w3);
            i8bVar.j();
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        i8b i8bVar;
        m8b m8bVar = this.d;
        if (i == 0) {
            xv8 xv8Var = new xv8((byte) 10, m8bVar.getContext(), this);
            m8bVar.t3 = xv8Var;
            i8bVar = xv8Var;
        } else {
            i8bVar = new i8b(m8bVar, m8bVar.getContext());
        }
        return new od9(i8bVar);
    }

    @Override
    public final void y(od9 od9Var) {
        boolean z = true;
        if (od9Var.f == 1) {
            i8b i8bVar = (i8b) od9Var.a;
            if (this.d.u3 != od9Var.b() - 1) {
                z = false;
            }
            i8bVar.l(z, false);
            i8bVar.j();
        }
    }
}
