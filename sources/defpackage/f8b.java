package defpackage;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class f8b extends lc9 {
    public int c;
    public final n8b d;

    public f8b(n8b n8bVar) {
        this.d = n8bVar;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int length;
        n8b n8bVar = this.d;
        k8b[] k8bVarArr = n8bVar.g3;
        if (k8bVarArr == null) {
            length = 0;
        } else {
            length = k8bVarArr.length;
        }
        int i = length + 1;
        if (i != this.c) {
            yv8 yv8Var = n8bVar.t3;
            if (yv8Var != null) {
                yv8Var.requestLayout();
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
    public final void t(pd9 pd9Var, int i) {
        n8b n8bVar;
        k8b[] k8bVarArr;
        boolean z = true;
        if (pd9Var.f == 1 && (k8bVarArr = (n8bVar = this.d).g3) != null) {
            int i2 = i - 1;
            k8b k8bVar = k8bVarArr[i2];
            final j8b j8bVar = (j8b) pd9Var.a;
            if (n8bVar.u3 != i2) {
                z = false;
            }
            j8bVar.getClass();
            if (!TextUtils.isEmpty(k8bVar.d)) {
                j8bVar.setContentDescription(k8bVar.d);
            } else if (!TextUtils.isEmpty(k8bVar.a)) {
                j8bVar.setContentDescription(k8bVar.a);
            } else {
                j8bVar.setContentDescription(null);
            }
            ValueAnimator valueAnimator = j8bVar.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                j8bVar.H = null;
            }
            j8bVar.setImageResource(0);
            j8bVar.a();
            final boolean I1 = j8bVar.I.I1();
            j8bVar.x = false;
            j8bVar.E = 1.0f;
            em.g(ygc.t0).b(k8bVar.c, new bm() {
                @Override
                public final void a(TLRPC.Document document) {
                    j8b j8bVar2 = j8b.this;
                    j8bVar2.setOnlyLastFrame(!I1);
                    j8bVar2.g(24, 24, document);
                    j8bVar2.d();
                }
            });
            pl.f3(new doa(j8bVar, (byte) 23), 60L);
            j8bVar.l(z, false);
            j8bVar.setAlpha(n8bVar.w3);
            j8bVar.setScaleX(n8bVar.w3);
            j8bVar.setScaleY(n8bVar.w3);
            j8bVar.j();
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        j8b j8bVar;
        n8b n8bVar = this.d;
        if (i == 0) {
            yv8 yv8Var = new yv8((byte) 10, n8bVar.getContext(), this);
            n8bVar.t3 = yv8Var;
            j8bVar = yv8Var;
        } else {
            j8bVar = new j8b(n8bVar, n8bVar.getContext());
        }
        return new pd9(j8bVar);
    }

    @Override
    public final void y(pd9 pd9Var) {
        boolean z = true;
        if (pd9Var.f == 1) {
            j8b j8bVar = (j8b) pd9Var.a;
            if (this.d.u3 != pd9Var.b() - 1) {
                z = false;
            }
            j8bVar.l(z, false);
            j8bVar.j();
        }
    }
}
