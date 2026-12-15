package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ira extends fg9 {
    public final Context c;
    public final tsa d;

    public ira(tsa tsaVar, Context context) {
        this.d = tsaVar;
        this.c = context;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        isa[] isaVarArr = this.d.w1;
        if (isaVarArr[5].a.size() == 0 && !isaVarArr[5].g) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        isa[] isaVarArr = this.d.w1;
        if (isaVarArr[5].a.size() == 0 && !isaVarArr[5].g) {
            return 1;
        }
        return isaVarArr[5].a.size();
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        isa[] isaVarArr = this.d.w1;
        if (isaVarArr[5].a.size() == 0 && !isaVarArr[5].g) {
            return 11;
        }
        return 12;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        char c;
        if (hh9Var.f == 12) {
            tsa tsaVar = this.d;
            db7 db7Var = (db7) tsaVar.w1[5].a.get(i);
            TLRPC.Document F0 = db7Var.F0();
            if (F0 != null) {
                View view = hh9Var.a;
                if (view instanceof mz2) {
                    mz2 mz2Var = (mz2) view;
                    mz2Var.d(db7Var.k.date, db7Var, F0);
                    boolean z = false;
                    if (tsaVar.F1) {
                        SparseArray[] sparseArrayArr = tsaVar.c1;
                        if (db7.B0(db7Var.k) == tsaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(db7Var.f1()) >= 0) {
                            z = true;
                        }
                        mz2Var.c(z, !tsaVar.e1);
                        return;
                    }
                    mz2Var.c(false, !tsaVar.e1);
                }
            }
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        tsa tsaVar = this.d;
        cyb cybVar = tsaVar.I1;
        Context context = this.c;
        if (i == 11) {
            wi H = tsa.H(5, tsaVar.m1, cybVar, context);
            H.setLayoutParams(new tg9(-1, -1));
            return new hh9(H);
        }
        mz2 mz2Var = new mz2(cybVar, context, true);
        mz2Var.setCanPreviewGif(true);
        return new hh9(mz2Var);
    }

    @Override
    public final void y(hh9 hh9Var) {
        View view = hh9Var.a;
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
