package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class bta extends ai9 {
    public final Context c;
    public final kua d;

    public bta(kua kuaVar, Context context) {
        this.d = kuaVar;
        this.c = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        zta[] ztaVarArr = this.d.f1;
        if (ztaVarArr[5].a.size() == 0 && !ztaVarArr[5].g) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        zta[] ztaVarArr = this.d.f1;
        if (ztaVarArr[5].a.size() == 0 && !ztaVarArr[5].g) {
            return 1;
        }
        return ztaVarArr[5].a.size();
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        zta[] ztaVarArr = this.d.f1;
        if (ztaVarArr[5].a.size() == 0 && !ztaVarArr[5].g) {
            return 11;
        }
        return 12;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        char c;
        if (cj9Var.f == 12) {
            kua kuaVar = this.d;
            fc7 fc7Var = (fc7) kuaVar.f1[5].a.get(i);
            TLRPC.Document I0 = fc7Var.I0();
            if (I0 != null) {
                View view = cj9Var.a;
                if (view instanceof jz2) {
                    jz2 jz2Var = (jz2) view;
                    jz2Var.d(fc7Var.k.date, fc7Var, I0);
                    boolean z = false;
                    if (kuaVar.o1) {
                        SparseArray[] sparseArrayArr = kuaVar.P0;
                        if (fc7.E0(fc7Var.k) == kuaVar.Z0) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(fc7Var.i1()) >= 0) {
                            z = true;
                        }
                        jz2Var.c(z, !kuaVar.R0);
                        return;
                    }
                    jz2Var.c(false, !kuaVar.R0);
                }
            }
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        kua kuaVar = this.d;
        k0c k0cVar = kuaVar.r1;
        Context context = this.c;
        if (i == 11) {
            wi G = kua.G(5, kuaVar.Z0, k0cVar, context);
            G.setLayoutParams(new oi9(-1, -1));
            return new cj9(G);
        }
        jz2 jz2Var = new jz2(k0cVar, context, true);
        jz2Var.setCanPreviewGif(true);
        return new cj9(jz2Var);
    }

    @Override
    public final void y(cj9 cj9Var) {
        View view = cj9Var.a;
        if (view instanceof jz2) {
            ImageReceiver photoImage = ((jz2) view).getPhotoImage();
            if (this.d.V[0].y == 5) {
                photoImage.u0 = true;
                photoImage.u0(false);
                return;
            }
            photoImage.u0 = false;
            photoImage.v0();
        }
    }
}
