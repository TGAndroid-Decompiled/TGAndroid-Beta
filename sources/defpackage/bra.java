package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class bra extends zf9 {
    public final Context c;
    public final nsa d;

    public bra(nsa nsaVar, Context context) {
        this.d = nsaVar;
        this.c = context;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        csa[] csaVarArr = this.d.w1;
        if (csaVarArr[5].a.size() == 0 && !csaVarArr[5].g) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        csa[] csaVarArr = this.d.w1;
        if (csaVarArr[5].a.size() == 0 && !csaVarArr[5].g) {
            return 1;
        }
        return csaVarArr[5].a.size();
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        csa[] csaVarArr = this.d.w1;
        if (csaVarArr[5].a.size() == 0 && !csaVarArr[5].g) {
            return 11;
        }
        return 12;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        char c;
        if (bh9Var.f == 12) {
            nsa nsaVar = this.d;
            xa7 xa7Var = (xa7) nsaVar.w1[5].a.get(i);
            TLRPC.Document F0 = xa7Var.F0();
            if (F0 != null) {
                View view = bh9Var.a;
                if (view instanceof mz2) {
                    mz2 mz2Var = (mz2) view;
                    mz2Var.d(xa7Var.k.date, xa7Var, F0);
                    boolean z = false;
                    if (nsaVar.F1) {
                        SparseArray[] sparseArrayArr = nsaVar.c1;
                        if (xa7.B0(xa7Var.k) == nsaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(xa7Var.f1()) >= 0) {
                            z = true;
                        }
                        mz2Var.c(z, !nsaVar.e1);
                        return;
                    }
                    mz2Var.c(false, !nsaVar.e1);
                }
            }
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        nsa nsaVar = this.d;
        rxb rxbVar = nsaVar.I1;
        Context context = this.c;
        if (i == 11) {
            wi H = nsa.H(5, nsaVar.m1, rxbVar, context);
            H.setLayoutParams(new ng9(-1, -1));
            return new bh9(H);
        }
        mz2 mz2Var = new mz2(rxbVar, context, true);
        mz2Var.setCanPreviewGif(true);
        return new bh9(mz2Var);
    }

    @Override
    public final void y(bh9 bh9Var) {
        View view = bh9Var.a;
        if (view instanceof mz2) {
            ImageReceiver photoImage = ((mz2) view).getPhotoImage();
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
