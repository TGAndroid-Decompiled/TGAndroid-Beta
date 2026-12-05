package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class soa extends sd9 {
    public final Context c;
    public final bqa d;

    public soa(bqa bqaVar, Context context) {
        this.d = bqaVar;
        this.c = context;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        qpa[] qpaVarArr = this.d.w1;
        if (qpaVarArr[5].a.size() == 0 && !qpaVarArr[5].g) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        qpa[] qpaVarArr = this.d.w1;
        if (qpaVarArr[5].a.size() == 0 && !qpaVarArr[5].g) {
            return 1;
        }
        return qpaVarArr[5].a.size();
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        qpa[] qpaVarArr = this.d.w1;
        if (qpaVarArr[5].a.size() == 0 && !qpaVarArr[5].g) {
            return 11;
        }
        return 12;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        char c;
        if (ue9Var.f == 12) {
            bqa bqaVar = this.d;
            e97 e97Var = (e97) bqaVar.w1[5].a.get(i);
            TLRPC.Document F0 = e97Var.F0();
            if (F0 != null) {
                View view = ue9Var.a;
                if (view instanceof sy2) {
                    sy2 sy2Var = (sy2) view;
                    sy2Var.d(e97Var.k.date, e97Var, F0);
                    boolean z = false;
                    if (bqaVar.F1) {
                        SparseArray[] sparseArrayArr = bqaVar.c1;
                        if (e97.B0(e97Var.k) == bqaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(e97Var.f1()) >= 0) {
                            z = true;
                        }
                        sy2Var.c(z, !bqaVar.e1);
                        return;
                    }
                    sy2Var.c(false, !bqaVar.e1);
                }
            }
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        bqa bqaVar = this.d;
        hvb hvbVar = bqaVar.I1;
        Context context = this.c;
        if (i == 11) {
            ki H = bqa.H(5, bqaVar.m1, hvbVar, context);
            H.setLayoutParams(new ge9(-1, -1));
            return new ue9(H);
        }
        sy2 sy2Var = new sy2(hvbVar, context, true);
        sy2Var.setCanPreviewGif(true);
        return new ue9(sy2Var);
    }

    @Override
    public final void y(ue9 ue9Var) {
        View view = ue9Var.a;
        if (view instanceof sy2) {
            ImageReceiver photoImage = ((sy2) view).getPhotoImage();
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
