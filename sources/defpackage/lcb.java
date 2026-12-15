package defpackage;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class lcb extends fg9 {
    public int c;
    public final tcb d;

    public lcb(tcb tcbVar) {
        this.d = tcbVar;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        if (hh9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int length;
        tcb tcbVar = this.d;
        qcb[] qcbVarArr = tcbVar.h3;
        if (qcbVarArr == null) {
            length = 0;
        } else {
            length = qcbVarArr.length;
        }
        int i = length + 1;
        if (i != this.c) {
            sz8 sz8Var = tcbVar.u3;
            if (sz8Var != null) {
                sz8Var.requestLayout();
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
    public final void t(hh9 hh9Var, int i) {
        tcb tcbVar;
        qcb[] qcbVarArr;
        boolean z = true;
        if (hh9Var.f == 1 && (qcbVarArr = (tcbVar = this.d).h3) != null) {
            int i2 = i - 1;
            qcb qcbVar = qcbVarArr[i2];
            final pcb pcbVar = (pcb) hh9Var.a;
            if (tcbVar.v3 != i2) {
                z = false;
            }
            pcbVar.getClass();
            if (!TextUtils.isEmpty(qcbVar.d)) {
                pcbVar.setContentDescription(qcbVar.d);
            } else if (!TextUtils.isEmpty(qcbVar.a)) {
                pcbVar.setContentDescription(qcbVar.a);
            } else {
                pcbVar.setContentDescription(null);
            }
            ValueAnimator valueAnimator = pcbVar.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                pcbVar.H = null;
            }
            pcbVar.setImageResource(0);
            pcbVar.a();
            final boolean I1 = pcbVar.I.I1();
            pcbVar.x = false;
            pcbVar.E = 1.0f;
            qm.g(ilc.t0).b(qcbVar.c, new nm() {
                @Override
                public final void a(TLRPC.Document document) {
                    pcb pcbVar2 = pcb.this;
                    pcbVar2.setOnlyLastFrame(!I1);
                    pcbVar2.g(24, 24, document);
                    pcbVar2.d();
                }
            });
            bm.g3(new g8b(pcbVar, (byte) 6), 60L);
            pcbVar.l(z, false);
            pcbVar.setAlpha(tcbVar.x3);
            pcbVar.setScaleX(tcbVar.x3);
            pcbVar.setScaleY(tcbVar.x3);
            pcbVar.j();
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        pcb pcbVar;
        tcb tcbVar = this.d;
        if (i == 0) {
            sz8 sz8Var = new sz8((byte) 11, tcbVar.getContext(), this);
            tcbVar.u3 = sz8Var;
            pcbVar = sz8Var;
        } else {
            pcbVar = new pcb(tcbVar, tcbVar.getContext());
        }
        return new hh9(pcbVar);
    }

    @Override
    public final void y(hh9 hh9Var) {
        boolean z = true;
        if (hh9Var.f == 1) {
            pcb pcbVar = (pcb) hh9Var.a;
            if (this.d.v3 != hh9Var.b() - 1) {
                z = false;
            }
            pcbVar.l(z, false);
            pcbVar.j();
        }
    }
}
