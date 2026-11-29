package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class pka extends t99 {
    public final Context c;
    public final zla d;

    public pka(zla zlaVar, Context context) {
        this.d = zlaVar;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        ola[] olaVarArr = this.d.w1;
        if (olaVarArr[5].a.size() == 0 && !olaVarArr[5].g) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        ola[] olaVarArr = this.d.w1;
        if (olaVarArr[5].a.size() == 0 && !olaVarArr[5].g) {
            return 1;
        }
        return olaVarArr[5].a.size();
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        ola[] olaVarArr = this.d.w1;
        if (olaVarArr[5].a.size() == 0 && !olaVarArr[5].g) {
            return 11;
        }
        return 12;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        char c;
        if (xa9Var.f == 12) {
            zla zlaVar = this.d;
            s67 s67Var = (s67) zlaVar.w1[5].a.get(i);
            TLRPC.Document F0 = s67Var.F0();
            if (F0 != null) {
                View view = xa9Var.a;
                if (view instanceof by2) {
                    by2 by2Var = (by2) view;
                    by2Var.d(s67Var.k.date, s67Var, F0);
                    boolean z = false;
                    if (zlaVar.F1) {
                        SparseArray[] sparseArrayArr = zlaVar.c1;
                        if (s67.B0(s67Var.k) == zlaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(s67Var.e1()) >= 0) {
                            z = true;
                        }
                        by2Var.c(z, !zlaVar.e1);
                        return;
                    }
                    by2Var.c(false, !zlaVar.e1);
                }
            }
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        zla zlaVar = this.d;
        wqb wqbVar = zlaVar.I1;
        Context context = this.c;
        if (i == 11) {
            cj G = zla.G(5, zlaVar.m1, wqbVar, context);
            G.setLayoutParams(new ja9(-1, -1));
            return new xa9(G);
        }
        by2 by2Var = new by2(wqbVar, context, true);
        by2Var.setCanPreviewGif(true);
        return new xa9(by2Var);
    }

    @Override
    public final void y(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof by2) {
            ImageReceiver photoImage = ((by2) view).getPhotoImage();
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
