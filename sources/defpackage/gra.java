package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class gra extends bh9 {
    public final Context c;
    public final nsa d;

    public gra(nsa nsaVar, Context context) {
        this.d = nsaVar;
        this.c = context;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        dsa[] dsaVarArr = this.d.i1;
        if (dsaVarArr[5].a.size() == 0 && !dsaVarArr[5].g) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        dsa[] dsaVarArr = this.d.i1;
        if (dsaVarArr[5].a.size() == 0 && !dsaVarArr[5].g) {
            return 1;
        }
        return dsaVarArr[5].a.size();
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        dsa[] dsaVarArr = this.d.i1;
        if (dsaVarArr[5].a.size() == 0 && !dsaVarArr[5].g) {
            return 11;
        }
        return 12;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        char c;
        if (ci9Var.f == 12) {
            nsa nsaVar = this.d;
            dc7 dc7Var = (dc7) nsaVar.i1[5].a.get(i);
            TLRPC.Document I0 = dc7Var.I0();
            if (I0 != null) {
                View view = ci9Var.a;
                if (view instanceof sy2) {
                    sy2 sy2Var = (sy2) view;
                    sy2Var.d(dc7Var.k.date, dc7Var, I0);
                    boolean z = false;
                    if (nsaVar.r1) {
                        SparseArray[] sparseArrayArr = nsaVar.S0;
                        if (dc7.E0(dc7Var.k) == nsaVar.c1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(dc7Var.j1()) >= 0) {
                            z = true;
                        }
                        sy2Var.c(z, !nsaVar.U0);
                        return;
                    }
                    sy2Var.c(false, !nsaVar.U0);
                }
            }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        nsa nsaVar = this.d;
        ule uleVar = nsaVar.u1;
        Context context = this.c;
        if (i == 11) {
            nj G = nsa.G(5, nsaVar.c1, uleVar, context);
            G.setLayoutParams(new oh9(-1, -1));
            return new ci9(G);
        }
        sy2 sy2Var = new sy2(uleVar, context, true);
        sy2Var.setCanPreviewGif(true);
        return new ci9(sy2Var);
    }

    @Override
    public final void y(ci9 ci9Var) {
        View view = ci9Var.a;
        if (view instanceof sy2) {
            ImageReceiver photoImage = ((sy2) view).getPhotoImage();
            if (this.d.b0[0].y == 5) {
                photoImage.x0 = true;
                photoImage.u0(false);
                return;
            }
            photoImage.x0 = false;
            photoImage.v0();
        }
    }
}
