package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class r0b extends to9 {
    public final Context c;
    public final a2b d;

    public r0b(a2b a2bVar, Context context) {
        this.d = a2bVar;
        this.c = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        p1b[] p1bVarArr = this.d.i1;
        if (p1bVarArr[5].a.size() == 0 && !p1bVarArr[5].g) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        p1b[] p1bVarArr = this.d.i1;
        if (p1bVarArr[5].a.size() == 0 && !p1bVarArr[5].g) {
            return 1;
        }
        return p1bVarArr[5].a.size();
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        p1b[] p1bVarArr = this.d.i1;
        if (p1bVarArr[5].a.size() == 0 && !p1bVarArr[5].g) {
            return 11;
        }
        return 12;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        char c;
        if (vp9Var.f == 12) {
            a2b a2bVar = this.d;
            fi7 fi7Var = (fi7) a2bVar.i1[5].a.get(i);
            TLRPC.Document I0 = fi7Var.I0();
            if (I0 != null) {
                View view = vp9Var.a;
                if (view instanceof t13) {
                    t13 t13Var = (t13) view;
                    t13Var.d(fi7Var.k.date, fi7Var, I0);
                    boolean z = false;
                    if (a2bVar.r1) {
                        SparseArray[] sparseArrayArr = a2bVar.S0;
                        if (fi7.E0(fi7Var.k) == a2bVar.c1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(fi7Var.i1()) >= 0) {
                            z = true;
                        }
                        t13Var.c(z, !a2bVar.U0);
                        return;
                    }
                    t13Var.c(false, !a2bVar.U0);
                }
            }
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        a2b a2bVar = this.d;
        h8c h8cVar = a2bVar.u1;
        Context context = this.c;
        if (i == 11) {
            xj G = a2b.G(5, a2bVar.c1, h8cVar, context);
            G.setLayoutParams(new hp9(-1, -1));
            return new vp9(G);
        }
        t13 t13Var = new t13(h8cVar, context, true);
        t13Var.setCanPreviewGif(true);
        return new vp9(t13Var);
    }

    @Override
    public final void y(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof t13) {
            ImageReceiver photoImage = ((t13) view).getPhotoImage();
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
