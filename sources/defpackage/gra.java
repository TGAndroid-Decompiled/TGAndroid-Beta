package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class gra extends dg9 {
    public final Context c;
    public final rsa d;

    public gra(rsa rsaVar, Context context) {
        this.d = rsaVar;
        this.c = context;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        gsa[] gsaVarArr = this.d.w1;
        if (gsaVarArr[5].a.size() == 0 && !gsaVarArr[5].g) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        gsa[] gsaVarArr = this.d.w1;
        if (gsaVarArr[5].a.size() == 0 && !gsaVarArr[5].g) {
            return 1;
        }
        return gsaVarArr[5].a.size();
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        gsa[] gsaVarArr = this.d.w1;
        if (gsaVarArr[5].a.size() == 0 && !gsaVarArr[5].g) {
            return 11;
        }
        return 12;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        char c;
        if (fh9Var.f == 12) {
            rsa rsaVar = this.d;
            bb7 bb7Var = (bb7) rsaVar.w1[5].a.get(i);
            TLRPC.Document F0 = bb7Var.F0();
            if (F0 != null) {
                View view = fh9Var.a;
                if (view instanceof mz2) {
                    mz2 mz2Var = (mz2) view;
                    mz2Var.d(bb7Var.k.date, bb7Var, F0);
                    boolean z = false;
                    if (rsaVar.F1) {
                        SparseArray[] sparseArrayArr = rsaVar.c1;
                        if (bb7.B0(bb7Var.k) == rsaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(bb7Var.f1()) >= 0) {
                            z = true;
                        }
                        mz2Var.c(z, !rsaVar.e1);
                        return;
                    }
                    mz2Var.c(false, !rsaVar.e1);
                }
            }
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        rsa rsaVar = this.d;
        ayb aybVar = rsaVar.I1;
        Context context = this.c;
        if (i == 11) {
            wi H = rsa.H(5, rsaVar.m1, aybVar, context);
            H.setLayoutParams(new rg9(-1, -1));
            return new fh9(H);
        }
        mz2 mz2Var = new mz2(aybVar, context, true);
        mz2Var.setCanPreviewGif(true);
        return new fh9(mz2Var);
    }

    @Override
    public final void y(fh9 fh9Var) {
        View view = fh9Var.a;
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
