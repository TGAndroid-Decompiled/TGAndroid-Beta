package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class rka extends qb9 {
    public final Context c;
    public final tla d;

    public rka(tla tlaVar, Context context) {
        this.d = tlaVar;
        this.c = context;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        kla[] klaVarArr = this.d.i1;
        if (klaVarArr[5].a.size() == 0 && !klaVarArr[5].g) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        kla[] klaVarArr = this.d.i1;
        if (klaVarArr[5].a.size() == 0 && !klaVarArr[5].g) {
            return 1;
        }
        return klaVarArr[5].a.size();
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        kla[] klaVarArr = this.d.i1;
        if (klaVarArr[5].a.size() == 0 && !klaVarArr[5].g) {
            return 11;
        }
        return 12;
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        char c;
        if (rc9Var.f == 12) {
            tla tlaVar = this.d;
            z77 z77Var = (z77) tlaVar.i1[5].a.get(i);
            TLRPC.Document I0 = z77Var.I0();
            if (I0 != null) {
                View view = rc9Var.a;
                if (view instanceof dx2) {
                    dx2 dx2Var = (dx2) view;
                    dx2Var.d(z77Var.k.date, z77Var, I0);
                    boolean z = false;
                    if (tlaVar.r1) {
                        SparseArray[] sparseArrayArr = tlaVar.S0;
                        if (z77.E0(z77Var.k) == tlaVar.c1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(z77Var.j1()) >= 0) {
                            z = true;
                        }
                        dx2Var.c(z, !tlaVar.U0);
                        return;
                    }
                    dx2Var.c(false, !tlaVar.U0);
                }
            }
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        tla tlaVar = this.d;
        wue wueVar = tlaVar.u1;
        Context context = this.c;
        if (i == 11) {
            pj G = tla.G(5, tlaVar.c1, wueVar, context);
            G.setLayoutParams(new dc9(-1, -1));
            return new rc9(G);
        }
        dx2 dx2Var = new dx2(wueVar, context, true);
        dx2Var.setCanPreviewGif(true);
        return new rc9(dx2Var);
    }

    @Override
    public final void y(rc9 rc9Var) {
        View view = rc9Var.a;
        if (view instanceof dx2) {
            ImageReceiver photoImage = ((dx2) view).getPhotoImage();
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
