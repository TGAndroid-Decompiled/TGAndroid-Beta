package defpackage;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class s9b extends sd9 {
    public int c;
    public final aab d;

    public s9b(aab aabVar) {
        this.d = aabVar;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        if (ue9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int length;
        aab aabVar = this.d;
        x9b[] x9bVarArr = aabVar.g3;
        if (x9bVarArr == null) {
            length = 0;
        } else {
            length = x9bVarArr.length;
        }
        int i = length + 1;
        if (i != this.c) {
            fx8 fx8Var = aabVar.t3;
            if (fx8Var != null) {
                fx8Var.requestLayout();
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
    public final void t(ue9 ue9Var, int i) {
        aab aabVar;
        x9b[] x9bVarArr;
        boolean z = true;
        if (ue9Var.f == 1 && (x9bVarArr = (aabVar = this.d).g3) != null) {
            int i2 = i - 1;
            x9b x9bVar = x9bVarArr[i2];
            final w9b w9bVar = (w9b) ue9Var.a;
            if (aabVar.u3 != i2) {
                z = false;
            }
            w9bVar.getClass();
            if (!TextUtils.isEmpty(x9bVar.d)) {
                w9bVar.setContentDescription(x9bVar.d);
            } else if (!TextUtils.isEmpty(x9bVar.a)) {
                w9bVar.setContentDescription(x9bVar.a);
            } else {
                w9bVar.setContentDescription(null);
            }
            ValueAnimator valueAnimator = w9bVar.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                w9bVar.H = null;
            }
            w9bVar.setImageResource(0);
            w9bVar.a();
            final boolean H1 = w9bVar.I.H1();
            w9bVar.x = false;
            w9bVar.E = 1.0f;
            em.g(nic.t0).b(x9bVar.c, new bm() {
                @Override
                public final void a(TLRPC.Document document) {
                    w9b w9bVar2 = w9b.this;
                    w9bVar2.setOnlyLastFrame(!H1);
                    w9bVar2.g(24, 24, document);
                    w9bVar2.d();
                }
            });
            pl.f3(new yma(w9bVar, (byte) 28), 60L);
            w9bVar.l(z, false);
            w9bVar.setAlpha(aabVar.w3);
            w9bVar.setScaleX(aabVar.w3);
            w9bVar.setScaleY(aabVar.w3);
            w9bVar.j();
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        w9b w9bVar;
        aab aabVar = this.d;
        if (i == 0) {
            fx8 fx8Var = new fx8((byte) 10, aabVar.getContext(), this);
            aabVar.t3 = fx8Var;
            w9bVar = fx8Var;
        } else {
            w9bVar = new w9b(aabVar, aabVar.getContext());
        }
        return new ue9(w9bVar);
    }

    @Override
    public final void y(ue9 ue9Var) {
        boolean z = true;
        if (ue9Var.f == 1) {
            w9b w9bVar = (w9b) ue9Var.a;
            if (this.d.u3 != ue9Var.b() - 1) {
                z = false;
            }
            w9bVar.l(z, false);
            w9bVar.j();
        }
    }
}
