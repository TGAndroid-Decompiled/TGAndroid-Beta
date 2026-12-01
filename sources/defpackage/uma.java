package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class uma extends sb9 {
    public final Context c;
    public final eoa d;

    public uma(eoa eoaVar, Context context) {
        this.d = eoaVar;
        this.c = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        tna[] tnaVarArr = this.d.w1;
        if (tnaVarArr[5].a.size() == 0 && !tnaVarArr[5].g) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        tna[] tnaVarArr = this.d.w1;
        if (tnaVarArr[5].a.size() == 0 && !tnaVarArr[5].g) {
            return 1;
        }
        return tnaVarArr[5].a.size();
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        tna[] tnaVarArr = this.d.w1;
        if (tnaVarArr[5].a.size() == 0 && !tnaVarArr[5].g) {
            return 11;
        }
        return 12;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        char c;
        if (yc9Var.f == 12) {
            eoa eoaVar = this.d;
            a87 a87Var = (a87) eoaVar.w1[5].a.get(i);
            TLRPC.Document F0 = a87Var.F0();
            if (F0 != null) {
                View view = yc9Var.a;
                if (view instanceof zx2) {
                    zx2 zx2Var = (zx2) view;
                    zx2Var.d(a87Var.k.date, a87Var, F0);
                    boolean z = false;
                    if (eoaVar.F1) {
                        SparseArray[] sparseArrayArr = eoaVar.c1;
                        if (a87.B0(a87Var.k) == eoaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(a87Var.e1()) >= 0) {
                            z = true;
                        }
                        zx2Var.c(z, !eoaVar.e1);
                        return;
                    }
                    zx2Var.c(false, !eoaVar.e1);
                }
            }
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        eoa eoaVar = this.d;
        ysb ysbVar = eoaVar.I1;
        Context context = this.c;
        if (i == 11) {
            bi G = eoa.G(5, eoaVar.m1, ysbVar, context);
            G.setLayoutParams(new kc9(-1, -1));
            return new yc9(G);
        }
        zx2 zx2Var = new zx2(ysbVar, context, true);
        zx2Var.setCanPreviewGif(true);
        return new yc9(zx2Var);
    }

    @Override
    public final void y(yc9 yc9Var) {
        View view = yc9Var.a;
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
