package defpackage;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class e5b extends qb9 {
    public int c;
    public final l5b d;

    public e5b(l5b l5bVar) {
        this.d = l5bVar;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        if (rc9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int length;
        l5b l5bVar = this.d;
        j5b[] j5bVarArr = l5bVar.j3;
        if (j5bVarArr == null) {
            length = 0;
        } else {
            length = j5bVarArr.length;
        }
        int i = length + 1;
        if (i != this.c) {
            ti8 ti8Var = l5bVar.w3;
            if (ti8Var != null) {
                ti8Var.requestLayout();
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
    public final void t(rc9 rc9Var, int i) {
        l5b l5bVar;
        j5b[] j5bVarArr;
        boolean z = true;
        if (rc9Var.f == 1 && (j5bVarArr = (l5bVar = this.d).j3) != null) {
            int i2 = i - 1;
            j5b j5bVar = j5bVarArr[i2];
            final i5b i5bVar = (i5b) rc9Var.a;
            if (l5bVar.x3 != i2) {
                z = false;
            }
            i5bVar.getClass();
            if (!TextUtils.isEmpty(j5bVar.d)) {
                i5bVar.setContentDescription(j5bVar.d);
            } else if (!TextUtils.isEmpty(j5bVar.a)) {
                i5bVar.setContentDescription(j5bVar.a);
            } else {
                i5bVar.setContentDescription(null);
            }
            ValueAnimator valueAnimator = i5bVar.K;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                i5bVar.K = null;
            }
            i5bVar.setImageResource(0);
            i5bVar.a();
            final boolean K1 = i5bVar.L.K1();
            i5bVar.x = false;
            i5bVar.H = 1.0f;
            en.g(zhf.w0).b(j5bVar.c, new bn() {
                @Override
                public final void a(TLRPC.Document document) {
                    i5b i5bVar2 = i5b.this;
                    i5bVar2.setOnlyLastFrame(!K1);
                    i5bVar2.g(24, 24, document);
                    i5bVar2.d();
                }
            });
            pm.i3(new jva(i5bVar, (byte) 16), 60L);
            i5bVar.l(z, false);
            i5bVar.setAlpha(l5bVar.z3);
            i5bVar.setScaleX(l5bVar.z3);
            i5bVar.setScaleY(l5bVar.z3);
            i5bVar.j();
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        i5b i5bVar;
        l5b l5bVar = this.d;
        if (i == 0) {
            ti8 ti8Var = new ti8((byte) 14, l5bVar.getContext(), this);
            l5bVar.w3 = ti8Var;
            i5bVar = ti8Var;
        } else {
            i5bVar = new i5b(l5bVar, l5bVar.getContext());
        }
        return new rc9(i5bVar);
    }

    @Override
    public final void y(rc9 rc9Var) {
        boolean z = true;
        if (rc9Var.f == 1) {
            i5b i5bVar = (i5b) rc9Var.a;
            if (this.d.x3 != rc9Var.b() - 1) {
                z = false;
            }
            i5bVar.l(z, false);
            i5bVar.j();
        }
    }
}
