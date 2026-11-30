package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ika extends k99 {
    public final Context c;
    public final sla d;

    public ika(sla slaVar, Context context) {
        this.d = slaVar;
        this.c = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        hla[] hlaVarArr = this.d.w1;
        if (hlaVarArr[5].a.size() == 0 && !hlaVarArr[5].g) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        hla[] hlaVarArr = this.d.w1;
        if (hlaVarArr[5].a.size() == 0 && !hlaVarArr[5].g) {
            return 1;
        }
        return hlaVarArr[5].a.size();
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        hla[] hlaVarArr = this.d.w1;
        if (hlaVarArr[5].a.size() == 0 && !hlaVarArr[5].g) {
            return 11;
        }
        return 12;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        char c;
        if (na9Var.f == 12) {
            sla slaVar = this.d;
            y57 y57Var = (y57) slaVar.w1[5].a.get(i);
            TLRPC.Document F0 = y57Var.F0();
            if (F0 != null) {
                View view = na9Var.a;
                if (view instanceof ex2) {
                    ex2 ex2Var = (ex2) view;
                    ex2Var.d(y57Var.k.date, y57Var, F0);
                    boolean z = false;
                    if (slaVar.F1) {
                        SparseArray[] sparseArrayArr = slaVar.c1;
                        if (y57.B0(y57Var.k) == slaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(y57Var.e1()) >= 0) {
                            z = true;
                        }
                        ex2Var.c(z, !slaVar.e1);
                        return;
                    }
                    ex2Var.c(false, !slaVar.e1);
                }
            }
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        sla slaVar = this.d;
        kqb kqbVar = slaVar.I1;
        Context context = this.c;
        if (i == 11) {
            bi G = sla.G(5, slaVar.m1, kqbVar, context);
            G.setLayoutParams(new z99(-1, -1));
            return new na9(G);
        }
        ex2 ex2Var = new ex2(kqbVar, context, true);
        ex2Var.setCanPreviewGif(true);
        return new na9(ex2Var);
    }

    @Override
    public final void y(na9 na9Var) {
        View view = na9Var.a;
        if (view instanceof ex2) {
            ImageReceiver photoImage = ((ex2) view).getPhotoImage();
            if (this.d.n0[0].F == 5) {
                photoImage.u0 = true;
                photoImage.w0(false);
                return;
            }
            photoImage.u0 = false;
            photoImage.x0();
        }
    }
}
