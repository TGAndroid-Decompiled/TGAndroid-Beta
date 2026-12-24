package defpackage;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class feb extends ai9 {
    public int c;
    public final neb d;

    public feb(neb nebVar) {
        this.d = nebVar;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int length;
        neb nebVar = this.d;
        keb[] kebVarArr = nebVar.g3;
        if (kebVarArr == null) {
            length = 0;
        } else {
            length = kebVarArr.length;
        }
        int i = length + 1;
        if (i != this.c) {
            g19 g19Var = nebVar.t3;
            if (g19Var != null) {
                g19Var.requestLayout();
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
    public final void t(cj9 cj9Var, int i) {
        neb nebVar;
        keb[] kebVarArr;
        boolean z = true;
        if (cj9Var.f == 1 && (kebVarArr = (nebVar = this.d).g3) != null) {
            int i2 = i - 1;
            keb kebVar = kebVarArr[i2];
            final jeb jebVar = (jeb) cj9Var.a;
            if (nebVar.u3 != i2) {
                z = false;
            }
            jebVar.getClass();
            if (!TextUtils.isEmpty(kebVar.d)) {
                jebVar.setContentDescription(kebVar.d);
            } else if (!TextUtils.isEmpty(kebVar.a)) {
                jebVar.setContentDescription(kebVar.a);
            } else {
                jebVar.setContentDescription(null);
            }
            ValueAnimator valueAnimator = jebVar.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                jebVar.H = null;
            }
            jebVar.setImageResource(0);
            jebVar.a();
            final boolean J1 = jebVar.I.J1();
            jebVar.x = false;
            jebVar.E = 1.0f;
            qm.g(znc.t0).b(kebVar.c, new nm() {
                @Override
                public final void a(TLRPC.Document document) {
                    jeb jebVar2 = jeb.this;
                    jebVar2.setOnlyLastFrame(!J1);
                    jebVar2.g(24, 24, document);
                    jebVar2.d();
                }
            });
            bm.h3(new mcb(jebVar, (byte) 3), 60L);
            jebVar.l(z, false);
            jebVar.setAlpha(nebVar.w3);
            jebVar.setScaleX(nebVar.w3);
            jebVar.setScaleY(nebVar.w3);
            jebVar.j();
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        jeb jebVar;
        neb nebVar = this.d;
        if (i == 0) {
            g19 g19Var = new g19((byte) 11, nebVar.getContext(), this);
            nebVar.t3 = g19Var;
            jebVar = g19Var;
        } else {
            jebVar = new jeb(nebVar, nebVar.getContext());
        }
        return new cj9(jebVar);
    }

    @Override
    public final void y(cj9 cj9Var) {
        boolean z = true;
        if (cj9Var.f == 1) {
            jeb jebVar = (jeb) cj9Var.a;
            if (this.d.u3 != cj9Var.b() - 1) {
                z = false;
            }
            jebVar.l(z, false);
            jebVar.j();
        }
    }
}
