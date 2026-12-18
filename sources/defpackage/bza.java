package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class bza extends an9 {
    public final Context c;
    public final m0b d;

    public bza(m0b m0bVar, Context context) {
        this.d = m0bVar;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        b0b[] b0bVarArr = this.d.g1;
        if (b0bVarArr[5].a.size() == 0 && !b0bVarArr[5].g) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        b0b[] b0bVarArr = this.d.g1;
        if (b0bVarArr[5].a.size() == 0 && !b0bVarArr[5].g) {
            return 1;
        }
        return b0bVarArr[5].a.size();
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        b0b[] b0bVarArr = this.d.g1;
        if (b0bVarArr[5].a.size() == 0 && !b0bVarArr[5].g) {
            return 11;
        }
        return 12;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        char c;
        if (co9Var.f == 12) {
            m0b m0bVar = this.d;
            ug7 ug7Var = (ug7) m0bVar.g1[5].a.get(i);
            TLRPC.Document F0 = ug7Var.F0();
            if (F0 != null) {
                View view = co9Var.a;
                if (view instanceof r03) {
                    r03 r03Var = (r03) view;
                    r03Var.d(ug7Var.k.date, ug7Var, F0);
                    boolean z = false;
                    if (m0bVar.p1) {
                        SparseArray[] sparseArrayArr = m0bVar.Q0;
                        if (ug7.B0(ug7Var.k) == m0bVar.a1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(ug7Var.f1()) >= 0) {
                            z = true;
                        }
                        r03Var.c(z, !m0bVar.S0);
                        return;
                    }
                    r03Var.c(false, !m0bVar.S0);
                }
            }
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        m0b m0bVar = this.d;
        f6c f6cVar = m0bVar.s1;
        Context context = this.c;
        if (i == 11) {
            xi G = m0b.G(5, m0bVar.a1, f6cVar, context);
            G.setLayoutParams(new on9(-1, -1));
            return new co9(G);
        }
        r03 r03Var = new r03(f6cVar, context, true);
        r03Var.setCanPreviewGif(true);
        return new co9(r03Var);
    }

    @Override
    public final void y(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof r03) {
            ImageReceiver photoImage = ((r03) view).getPhotoImage();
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
