package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class j0b extends no9 {
    public final Context c;
    public final s1b d;

    public j0b(s1b s1bVar, Context context) {
        this.d = s1bVar;
        this.c = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        h1b[] h1bVarArr = this.d.i1;
        if (h1bVarArr[5].a.size() == 0 && !h1bVarArr[5].g) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        h1b[] h1bVarArr = this.d.i1;
        if (h1bVarArr[5].a.size() == 0 && !h1bVarArr[5].g) {
            return 1;
        }
        return h1bVarArr[5].a.size();
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        h1b[] h1bVarArr = this.d.i1;
        if (h1bVarArr[5].a.size() == 0 && !h1bVarArr[5].g) {
            return 11;
        }
        return 12;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        char c;
        if (pp9Var.f == 12) {
            s1b s1bVar = this.d;
            vh7 vh7Var = (vh7) s1bVar.i1[5].a.get(i);
            TLRPC.Document I0 = vh7Var.I0();
            if (I0 != null) {
                View view = pp9Var.a;
                if (view instanceof l13) {
                    l13 l13Var = (l13) view;
                    l13Var.d(vh7Var.k.date, vh7Var, I0);
                    boolean z = false;
                    if (s1bVar.r1) {
                        SparseArray[] sparseArrayArr = s1bVar.S0;
                        if (vh7.E0(vh7Var.k) == s1bVar.c1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(vh7Var.i1()) >= 0) {
                            z = true;
                        }
                        l13Var.c(z, !s1bVar.U0);
                        return;
                    }
                    l13Var.c(false, !s1bVar.U0);
                }
            }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        s1b s1bVar = this.d;
        krd krdVar = s1bVar.u1;
        Context context = this.c;
        if (i == 11) {
            wj G = s1b.G(5, s1bVar.c1, krdVar, context);
            G.setLayoutParams(new bp9(-1, -1));
            return new pp9(G);
        }
        l13 l13Var = new l13(krdVar, context, true);
        l13Var.setCanPreviewGif(true);
        return new pp9(l13Var);
    }

    @Override
    public final void y(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof l13) {
            ImageReceiver photoImage = ((l13) view).getPhotoImage();
            if (this.d.b0[0].y == 5) {
                photoImage.x0 = true;
                photoImage.v0(false);
                return;
            }
            photoImage.x0 = false;
            photoImage.w0();
        }
    }
}
