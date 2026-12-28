package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class npa extends jf9 {
    public final Context c;
    public final uqa d;

    public npa(uqa uqaVar, Context context) {
        this.d = uqaVar;
        this.c = context;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        kqa[] kqaVarArr = this.d.i1;
        if (kqaVarArr[5].a.size() == 0 && !kqaVarArr[5].g) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        kqa[] kqaVarArr = this.d.i1;
        if (kqaVarArr[5].a.size() == 0 && !kqaVarArr[5].g) {
            return 1;
        }
        return kqaVarArr[5].a.size();
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        kqa[] kqaVarArr = this.d.i1;
        if (kqaVarArr[5].a.size() == 0 && !kqaVarArr[5].g) {
            return 11;
        }
        return 12;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        char c;
        if (kg9Var.f == 12) {
            uqa uqaVar = this.d;
            xa7 xa7Var = (xa7) uqaVar.i1[5].a.get(i);
            TLRPC.Document I0 = xa7Var.I0();
            if (I0 != null) {
                View view = kg9Var.a;
                if (view instanceof qy2) {
                    qy2 qy2Var = (qy2) view;
                    qy2Var.d(xa7Var.k.date, xa7Var, I0);
                    boolean z = false;
                    if (uqaVar.r1) {
                        SparseArray[] sparseArrayArr = uqaVar.S0;
                        if (xa7.E0(xa7Var.k) == uqaVar.c1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(xa7Var.j1()) >= 0) {
                            z = true;
                        }
                        qy2Var.c(z, !uqaVar.U0);
                        return;
                    }
                    qy2Var.c(false, !uqaVar.U0);
                }
            }
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        uqa uqaVar = this.d;
        wie wieVar = uqaVar.u1;
        Context context = this.c;
        if (i == 11) {
            nj G = uqa.G(5, uqaVar.c1, wieVar, context);
            G.setLayoutParams(new wf9(-1, -1));
            return new kg9(G);
        }
        qy2 qy2Var = new qy2(wieVar, context, true);
        qy2Var.setCanPreviewGif(true);
        return new kg9(qy2Var);
    }

    @Override
    public final void y(kg9 kg9Var) {
        View view = kg9Var.a;
        if (view instanceof qy2) {
            ImageReceiver photoImage = ((qy2) view).getPhotoImage();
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
