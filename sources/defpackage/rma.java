package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class rma extends pb9 {
    public final Context c;
    public final coa d;

    public rma(coa coaVar, Context context) {
        this.d = coaVar;
        this.c = context;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        rna[] rnaVarArr = this.d.w1;
        if (rnaVarArr[5].a.size() == 0 && !rnaVarArr[5].g) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        rna[] rnaVarArr = this.d.w1;
        if (rnaVarArr[5].a.size() == 0 && !rnaVarArr[5].g) {
            return 1;
        }
        return rnaVarArr[5].a.size();
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        rna[] rnaVarArr = this.d.w1;
        if (rnaVarArr[5].a.size() == 0 && !rnaVarArr[5].g) {
            return 11;
        }
        return 12;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        char c;
        if (vc9Var.f == 12) {
            coa coaVar = this.d;
            z77 z77Var = (z77) coaVar.w1[5].a.get(i);
            TLRPC.Document F0 = z77Var.F0();
            if (F0 != null) {
                View view = vc9Var.a;
                if (view instanceof zx2) {
                    zx2 zx2Var = (zx2) view;
                    zx2Var.d(z77Var.k.date, z77Var, F0);
                    boolean z = false;
                    if (coaVar.F1) {
                        SparseArray[] sparseArrayArr = coaVar.c1;
                        if (z77.B0(z77Var.k) == coaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(z77Var.e1()) >= 0) {
                            z = true;
                        }
                        zx2Var.c(z, !coaVar.e1);
                        return;
                    }
                    zx2Var.c(false, !coaVar.e1);
                }
            }
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        coa coaVar = this.d;
        vsb vsbVar = coaVar.I1;
        Context context = this.c;
        if (i == 11) {
            bi G = coa.G(5, coaVar.m1, vsbVar, context);
            G.setLayoutParams(new hc9(-1, -1));
            return new vc9(G);
        }
        zx2 zx2Var = new zx2(vsbVar, context, true);
        zx2Var.setCanPreviewGif(true);
        return new vc9(zx2Var);
    }

    @Override
    public final void y(vc9 vc9Var) {
        View view = vc9Var.a;
        if (view instanceof zx2) {
            ImageReceiver photoImage = ((zx2) view).getPhotoImage();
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
