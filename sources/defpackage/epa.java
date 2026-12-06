package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class epa extends be9 {
    public final Context c;
    public final oqa d;

    public epa(oqa oqaVar, Context context) {
        this.d = oqaVar;
        this.c = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        dqa[] dqaVarArr = this.d.w1;
        if (dqaVarArr[5].a.size() == 0 && !dqaVarArr[5].g) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        dqa[] dqaVarArr = this.d.w1;
        if (dqaVarArr[5].a.size() == 0 && !dqaVarArr[5].g) {
            return 1;
        }
        return dqaVarArr[5].a.size();
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        dqa[] dqaVarArr = this.d.w1;
        if (dqaVarArr[5].a.size() == 0 && !dqaVarArr[5].g) {
            return 11;
        }
        return 12;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        char c;
        if (ef9Var.f == 12) {
            oqa oqaVar = this.d;
            k97 k97Var = (k97) oqaVar.w1[5].a.get(i);
            TLRPC.Document F0 = k97Var.F0();
            if (F0 != null) {
                View view = ef9Var.a;
                if (view instanceof xy2) {
                    xy2 xy2Var = (xy2) view;
                    xy2Var.d(k97Var.k.date, k97Var, F0);
                    boolean z = false;
                    if (oqaVar.F1) {
                        SparseArray[] sparseArrayArr = oqaVar.c1;
                        if (k97.B0(k97Var.k) == oqaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(k97Var.f1()) >= 0) {
                            z = true;
                        }
                        xy2Var.c(z, !oqaVar.e1);
                        return;
                    }
                    xy2Var.c(false, !oqaVar.e1);
                }
            }
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        oqa oqaVar = this.d;
        nvb nvbVar = oqaVar.I1;
        Context context = this.c;
        if (i == 11) {
            qi H = oqa.H(5, oqaVar.m1, nvbVar, context);
            H.setLayoutParams(new qe9(-1, -1));
            return new ef9(H);
        }
        xy2 xy2Var = new xy2(nvbVar, context, true);
        xy2Var.setCanPreviewGif(true);
        return new ef9(xy2Var);
    }

    @Override
    public final void y(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof xy2) {
            ImageReceiver photoImage = ((xy2) view).getPhotoImage();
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
