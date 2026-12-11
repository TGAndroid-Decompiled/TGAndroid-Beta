package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class tpa extends xe9 {
    public final Context c;
    public final era d;

    public tpa(era eraVar, Context context) {
        this.d = eraVar;
        this.c = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        tqa[] tqaVarArr = this.d.w1;
        if (tqaVarArr[5].a.size() == 0 && !tqaVarArr[5].g) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        tqa[] tqaVarArr = this.d.w1;
        if (tqaVarArr[5].a.size() == 0 && !tqaVarArr[5].g) {
            return 1;
        }
        return tqaVarArr[5].a.size();
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        tqa[] tqaVarArr = this.d.w1;
        if (tqaVarArr[5].a.size() == 0 && !tqaVarArr[5].g) {
            return 11;
        }
        return 12;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        char c;
        if (zf9Var.f == 12) {
            era eraVar = this.d;
            ca7 ca7Var = (ca7) eraVar.w1[5].a.get(i);
            TLRPC.Document F0 = ca7Var.F0();
            if (F0 != null) {
                View view = zf9Var.a;
                if (view instanceof zy2) {
                    zy2 zy2Var = (zy2) view;
                    zy2Var.d(ca7Var.k.date, ca7Var, F0);
                    boolean z = false;
                    if (eraVar.F1) {
                        SparseArray[] sparseArrayArr = eraVar.c1;
                        if (ca7.B0(ca7Var.k) == eraVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(ca7Var.f1()) >= 0) {
                            z = true;
                        }
                        zy2Var.c(z, !eraVar.e1);
                        return;
                    }
                    zy2Var.c(false, !eraVar.e1);
                }
            }
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        era eraVar = this.d;
        ewb ewbVar = eraVar.I1;
        Context context = this.c;
        if (i == 11) {
            vi H = era.H(5, eraVar.m1, ewbVar, context);
            H.setLayoutParams(new lf9(-1, -1));
            return new zf9(H);
        }
        zy2 zy2Var = new zy2(ewbVar, context, true);
        zy2Var.setCanPreviewGif(true);
        return new zf9(zy2Var);
    }

    @Override
    public final void y(zf9 zf9Var) {
        View view = zf9Var.a;
        if (view instanceof zy2) {
            ImageReceiver photoImage = ((zy2) view).getPhotoImage();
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
