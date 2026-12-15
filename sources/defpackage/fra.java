package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class fra extends cg9 {
    public final Context c;
    public final qsa d;

    public fra(qsa qsaVar, Context context) {
        this.d = qsaVar;
        this.c = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        fsa[] fsaVarArr = this.d.w1;
        if (fsaVarArr[5].a.size() == 0 && !fsaVarArr[5].g) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        fsa[] fsaVarArr = this.d.w1;
        if (fsaVarArr[5].a.size() == 0 && !fsaVarArr[5].g) {
            return 1;
        }
        return fsaVarArr[5].a.size();
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        fsa[] fsaVarArr = this.d.w1;
        if (fsaVarArr[5].a.size() == 0 && !fsaVarArr[5].g) {
            return 11;
        }
        return 12;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        char c;
        if (eh9Var.f == 12) {
            qsa qsaVar = this.d;
            ab7 ab7Var = (ab7) qsaVar.w1[5].a.get(i);
            TLRPC.Document F0 = ab7Var.F0();
            if (F0 != null) {
                View view = eh9Var.a;
                if (view instanceof mz2) {
                    mz2 mz2Var = (mz2) view;
                    mz2Var.d(ab7Var.k.date, ab7Var, F0);
                    boolean z = false;
                    if (qsaVar.F1) {
                        SparseArray[] sparseArrayArr = qsaVar.c1;
                        if (ab7.B0(ab7Var.k) == qsaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(ab7Var.f1()) >= 0) {
                            z = true;
                        }
                        mz2Var.c(z, !qsaVar.e1);
                        return;
                    }
                    mz2Var.c(false, !qsaVar.e1);
                }
            }
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        qsa qsaVar = this.d;
        yxb yxbVar = qsaVar.I1;
        Context context = this.c;
        if (i == 11) {
            wi H = qsa.H(5, qsaVar.m1, yxbVar, context);
            H.setLayoutParams(new qg9(-1, -1));
            return new eh9(H);
        }
        mz2 mz2Var = new mz2(yxbVar, context, true);
        mz2Var.setCanPreviewGif(true);
        return new eh9(mz2Var);
    }

    @Override
    public final void y(eh9 eh9Var) {
        View view = eh9Var.a;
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
