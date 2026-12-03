package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ina extends kc9 {
    public final Context c;
    public final toa d;

    public ina(toa toaVar, Context context) {
        this.d = toaVar;
        this.c = context;
    }

    @Override
    public final boolean D(od9 od9Var) {
        ioa[] ioaVarArr = this.d.w1;
        if (ioaVarArr[5].a.size() == 0 && !ioaVarArr[5].g) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        ioa[] ioaVarArr = this.d.w1;
        if (ioaVarArr[5].a.size() == 0 && !ioaVarArr[5].g) {
            return 1;
        }
        return ioaVarArr[5].a.size();
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        ioa[] ioaVarArr = this.d.w1;
        if (ioaVarArr[5].a.size() == 0 && !ioaVarArr[5].g) {
            return 11;
        }
        return 12;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        char c;
        if (od9Var.f == 12) {
            toa toaVar = this.d;
            s87 s87Var = (s87) toaVar.w1[5].a.get(i);
            TLRPC.Document F0 = s87Var.F0();
            if (F0 != null) {
                View view = od9Var.a;
                if (view instanceof sy2) {
                    sy2 sy2Var = (sy2) view;
                    sy2Var.d(s87Var.k.date, s87Var, F0);
                    boolean z = false;
                    if (toaVar.F1) {
                        SparseArray[] sparseArrayArr = toaVar.c1;
                        if (s87.B0(s87Var.k) == toaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(s87Var.e1()) >= 0) {
                            z = true;
                        }
                        sy2Var.c(z, !toaVar.e1);
                        return;
                    }
                    sy2Var.c(false, !toaVar.e1);
                }
            }
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        toa toaVar = this.d;
        rtb rtbVar = toaVar.I1;
        Context context = this.c;
        if (i == 11) {
            ji G = toa.G(5, toaVar.m1, rtbVar, context);
            G.setLayoutParams(new ad9(-1, -1));
            return new od9(G);
        }
        sy2 sy2Var = new sy2(rtbVar, context, true);
        sy2Var.setCanPreviewGif(true);
        return new od9(sy2Var);
    }

    @Override
    public final void y(od9 od9Var) {
        View view = od9Var.a;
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
