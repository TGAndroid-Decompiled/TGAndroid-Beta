package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ola extends qa9 {
    public final Context c;
    public final yma d;

    public ola(yma ymaVar, Context context) {
        this.d = ymaVar;
        this.c = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        nma[] nmaVarArr = this.d.w1;
        if (nmaVarArr[5].a.size() == 0 && !nmaVarArr[5].g) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        nma[] nmaVarArr = this.d.w1;
        if (nmaVarArr[5].a.size() == 0 && !nmaVarArr[5].g) {
            return 1;
        }
        return nmaVarArr[5].a.size();
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        nma[] nmaVarArr = this.d.w1;
        if (nmaVarArr[5].a.size() == 0 && !nmaVarArr[5].g) {
            return 11;
        }
        return 12;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        char c;
        if (ub9Var.f == 12) {
            yma ymaVar = this.d;
            a77 a77Var = (a77) ymaVar.w1[5].a.get(i);
            TLRPC.Document F0 = a77Var.F0();
            if (F0 != null) {
                View view = ub9Var.a;
                if (view instanceof gx2) {
                    gx2 gx2Var = (gx2) view;
                    gx2Var.d(a77Var.k.date, a77Var, F0);
                    boolean z = false;
                    if (ymaVar.F1) {
                        SparseArray[] sparseArrayArr = ymaVar.c1;
                        if (a77.B0(a77Var.k) == ymaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(a77Var.e1()) >= 0) {
                            z = true;
                        }
                        gx2Var.c(z, !ymaVar.e1);
                        return;
                    }
                    gx2Var.c(false, !ymaVar.e1);
                }
            }
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        yma ymaVar = this.d;
        trb trbVar = ymaVar.I1;
        Context context = this.c;
        if (i == 11) {
            ci G = yma.G(5, ymaVar.m1, trbVar, context);
            G.setLayoutParams(new gb9(-1, -1));
            return new ub9(G);
        }
        gx2 gx2Var = new gx2(trbVar, context, true);
        gx2Var.setCanPreviewGif(true);
        return new ub9(gx2Var);
    }

    @Override
    public final void y(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof gx2) {
            ImageReceiver photoImage = ((gx2) view).getPhotoImage();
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
