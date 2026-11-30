package defpackage;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class a5b extends k99 {
    public int c;
    public final i5b d;

    public a5b(i5b i5bVar) {
        this.d = i5bVar;
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int length;
        i5b i5bVar = this.d;
        f5b[] f5bVarArr = i5bVar.g3;
        if (f5bVarArr == null) {
            length = 0;
        } else {
            length = f5bVarArr.length;
        }
        int i = length + 1;
        if (i != this.c) {
            vs8 vs8Var = i5bVar.t3;
            if (vs8Var != null) {
                vs8Var.requestLayout();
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
    public final void t(na9 na9Var, int i) {
        i5b i5bVar;
        f5b[] f5bVarArr;
        boolean z = true;
        if (na9Var.f == 1 && (f5bVarArr = (i5bVar = this.d).g3) != null) {
            int i2 = i - 1;
            f5b f5bVar = f5bVarArr[i2];
            final e5b e5bVar = (e5b) na9Var.a;
            if (i5bVar.u3 != i2) {
                z = false;
            }
            e5bVar.getClass();
            if (!TextUtils.isEmpty(f5bVar.d)) {
                e5bVar.setContentDescription(f5bVar.d);
            } else if (!TextUtils.isEmpty(f5bVar.a)) {
                e5bVar.setContentDescription(f5bVar.a);
            } else {
                e5bVar.setContentDescription(null);
            }
            ValueAnimator valueAnimator = e5bVar.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                e5bVar.H = null;
            }
            e5bVar.setImageResource(0);
            e5bVar.a();
            final boolean E1 = e5bVar.I.E1();
            e5bVar.x = false;
            e5bVar.E = 1.0f;
            vl.g(pdc.t0).b(f5bVar.c, new sl() {
                @Override
                public final void a(TLRPC.Document document) {
                    e5b e5bVar2 = e5b.this;
                    e5bVar2.setOnlyLastFrame(!E1);
                    e5bVar2.g(24, 24, document);
                    e5bVar2.d();
                }
            });
            gl.e3(new epa(e5bVar, (byte) 19), 60L);
            e5bVar.l(z, false);
            e5bVar.setAlpha(i5bVar.w3);
            e5bVar.setScaleX(i5bVar.w3);
            e5bVar.setScaleY(i5bVar.w3);
            e5bVar.j();
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        e5b e5bVar;
        i5b i5bVar = this.d;
        if (i == 0) {
            vs8 vs8Var = new vs8((byte) 11, i5bVar.getContext(), this);
            i5bVar.t3 = vs8Var;
            e5bVar = vs8Var;
        } else {
            e5bVar = new e5b(i5bVar, i5bVar.getContext());
        }
        return new na9(e5bVar);
    }

    @Override
    public final void y(na9 na9Var) {
        boolean z = true;
        if (na9Var.f == 1) {
            e5b e5bVar = (e5b) na9Var.a;
            if (this.d.u3 != na9Var.b() - 1) {
                z = false;
            }
            e5bVar.l(z, false);
            e5bVar.j();
        }
    }
}
