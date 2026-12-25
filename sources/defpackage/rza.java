package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class rza extends tn9 {
    public final Context c;
    public final a1b d;

    public rza(a1b a1bVar, Context context) {
        this.d = a1bVar;
        this.c = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        p0b[] p0bVarArr = this.d.i1;
        if (p0bVarArr[5].a.size() == 0 && !p0bVarArr[5].g) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        p0b[] p0bVarArr = this.d.i1;
        if (p0bVarArr[5].a.size() == 0 && !p0bVarArr[5].g) {
            return 1;
        }
        return p0bVarArr[5].a.size();
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        p0b[] p0bVarArr = this.d.i1;
        if (p0bVarArr[5].a.size() == 0 && !p0bVarArr[5].g) {
            return 11;
        }
        return 12;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        char c;
        if (vo9Var.f == 12) {
            a1b a1bVar = this.d;
            qh7 qh7Var = (qh7) a1bVar.i1[5].a.get(i);
            TLRPC.Document I0 = qh7Var.I0();
            if (I0 != null) {
                View view = vo9Var.a;
                if (view instanceof r13) {
                    r13 r13Var = (r13) view;
                    r13Var.d(qh7Var.k.date, qh7Var, I0);
                    boolean z = false;
                    if (a1bVar.r1) {
                        SparseArray[] sparseArrayArr = a1bVar.S0;
                        if (qh7.E0(qh7Var.k) == a1bVar.c1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(qh7Var.i1()) >= 0) {
                            z = true;
                        }
                        r13Var.c(z, !a1bVar.U0);
                        return;
                    }
                    r13Var.c(false, !a1bVar.U0);
                }
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        a1b a1bVar = this.d;
        z6c z6cVar = a1bVar.u1;
        Context context = this.c;
        if (i == 11) {
            xj G = a1b.G(5, a1bVar.c1, z6cVar, context);
            G.setLayoutParams(new ho9(-1, -1));
            return new vo9(G);
        }
        r13 r13Var = new r13(z6cVar, context, true);
        r13Var.setCanPreviewGif(true);
        return new vo9(r13Var);
    }

    @Override
    public final void y(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof r13) {
            ImageReceiver photoImage = ((r13) view).getPhotoImage();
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
