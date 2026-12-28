package defpackage;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class lab extends jf9 {
    public int c;
    public final tab d;

    public lab(tab tabVar) {
        this.d = tabVar;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        if (kg9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int length;
        tab tabVar = this.d;
        qab[] qabVarArr = tabVar.j3;
        if (qabVarArr == null) {
            length = 0;
        } else {
            length = qabVarArr.length;
        }
        int i = length + 1;
        if (i != this.c) {
            cu8 cu8Var = tabVar.w3;
            if (cu8Var != null) {
                cu8Var.requestLayout();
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
    public final void t(kg9 kg9Var, int i) {
        tab tabVar;
        qab[] qabVarArr;
        boolean z = true;
        if (kg9Var.f == 1 && (qabVarArr = (tabVar = this.d).j3) != null) {
            int i2 = i - 1;
            qab qabVar = qabVarArr[i2];
            final pab pabVar = (pab) kg9Var.a;
            if (tabVar.x3 != i2) {
                z = false;
            }
            pabVar.getClass();
            if (!TextUtils.isEmpty(qabVar.d)) {
                pabVar.setContentDescription(qabVar.d);
            } else if (!TextUtils.isEmpty(qabVar.a)) {
                pabVar.setContentDescription(qabVar.a);
            } else {
                pabVar.setContentDescription(null);
            }
            ValueAnimator valueAnimator = pabVar.K;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                pabVar.K = null;
            }
            pabVar.setImageResource(0);
            pabVar.a();
            final boolean K1 = pabVar.L.K1();
            pabVar.x = false;
            pabVar.H = 1.0f;
            cn.g(b6f.w0).b(qabVar.c, new zm() {
                @Override
                public final void a(TLRPC.Document document) {
                    pab pabVar2 = pab.this;
                    pabVar2.setOnlyLastFrame(!K1);
                    pabVar2.g(24, 24, document);
                    pabVar2.d();
                }
            });
            nm.i3(new zya(pabVar, (byte) 17), 60L);
            pabVar.l(z, false);
            pabVar.setAlpha(tabVar.z3);
            pabVar.setScaleX(tabVar.z3);
            pabVar.setScaleY(tabVar.z3);
            pabVar.j();
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        pab pabVar;
        tab tabVar = this.d;
        if (i == 0) {
            cu8 cu8Var = new cu8((byte) 12, tabVar.getContext(), this);
            tabVar.w3 = cu8Var;
            pabVar = cu8Var;
        } else {
            pabVar = new pab(tabVar, tabVar.getContext());
        }
        return new kg9(pabVar);
    }

    @Override
    public final void y(kg9 kg9Var) {
        boolean z = true;
        if (kg9Var.f == 1) {
            pab pabVar = (pab) kg9Var.a;
            if (this.d.x3 != kg9Var.b() - 1) {
                z = false;
            }
            pabVar.l(z, false);
            pabVar.j();
        }
    }
}
