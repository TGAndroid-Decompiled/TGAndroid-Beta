package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class uma extends tb9 {
    public final Context c;
    public final foa d;

    public uma(foa foaVar, Context context) {
        this.d = foaVar;
        this.c = context;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        una[] unaVarArr = this.d.w1;
        if (unaVarArr[5].a.size() == 0 && !unaVarArr[5].g) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        una[] unaVarArr = this.d.w1;
        if (unaVarArr[5].a.size() == 0 && !unaVarArr[5].g) {
            return 1;
        }
        return unaVarArr[5].a.size();
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        una[] unaVarArr = this.d.w1;
        if (unaVarArr[5].a.size() == 0 && !unaVarArr[5].g) {
            return 11;
        }
        return 12;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        char c;
        if (zc9Var.f == 12) {
            foa foaVar = this.d;
            z77 z77Var = (z77) foaVar.w1[5].a.get(i);
            TLRPC.Document F0 = z77Var.F0();
            if (F0 != null) {
                View view = zc9Var.a;
                if (view instanceof zx2) {
                    zx2 zx2Var = (zx2) view;
                    zx2Var.d(z77Var.k.date, z77Var, F0);
                    boolean z = false;
                    if (foaVar.F1) {
                        SparseArray[] sparseArrayArr = foaVar.c1;
                        if (z77.B0(z77Var.k) == foaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(z77Var.e1()) >= 0) {
                            z = true;
                        }
                        zx2Var.c(z, !foaVar.e1);
                        return;
                    }
                    zx2Var.c(false, !foaVar.e1);
                }
            }
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        foa foaVar = this.d;
        atb atbVar = foaVar.I1;
        Context context = this.c;
        if (i == 11) {
            bi G = foa.G(5, foaVar.m1, atbVar, context);
            G.setLayoutParams(new lc9(-1, -1));
            return new zc9(G);
        }
        zx2 zx2Var = new zx2(atbVar, context, true);
        zx2Var.setCanPreviewGif(true);
        return new zc9(zx2Var);
    }

    @Override
    public final void y(zc9 zc9Var) {
        View view = zc9Var.a;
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
