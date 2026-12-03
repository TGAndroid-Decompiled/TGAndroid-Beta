package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class kna extends lc9 {
    public final Context c;
    public final uoa d;

    public kna(uoa uoaVar, Context context) {
        this.d = uoaVar;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        joa[] joaVarArr = this.d.w1;
        if (joaVarArr[5].a.size() == 0 && !joaVarArr[5].g) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        joa[] joaVarArr = this.d.w1;
        if (joaVarArr[5].a.size() == 0 && !joaVarArr[5].g) {
            return 1;
        }
        return joaVarArr[5].a.size();
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        joa[] joaVarArr = this.d.w1;
        if (joaVarArr[5].a.size() == 0 && !joaVarArr[5].g) {
            return 11;
        }
        return 12;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        char c;
        if (pd9Var.f == 12) {
            uoa uoaVar = this.d;
            u87 u87Var = (u87) uoaVar.w1[5].a.get(i);
            TLRPC.Document F0 = u87Var.F0();
            if (F0 != null) {
                View view = pd9Var.a;
                if (view instanceof ty2) {
                    ty2 ty2Var = (ty2) view;
                    ty2Var.d(u87Var.k.date, u87Var, F0);
                    boolean z = false;
                    if (uoaVar.F1) {
                        SparseArray[] sparseArrayArr = uoaVar.c1;
                        if (u87.B0(u87Var.k) == uoaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(u87Var.f1()) >= 0) {
                            z = true;
                        }
                        ty2Var.c(z, !uoaVar.e1);
                        return;
                    }
                    ty2Var.c(false, !uoaVar.e1);
                }
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        uoa uoaVar = this.d;
        stb stbVar = uoaVar.I1;
        Context context = this.c;
        if (i == 11) {
            ki H = uoa.H(5, uoaVar.m1, stbVar, context);
            H.setLayoutParams(new bd9(-1, -1));
            return new pd9(H);
        }
        ty2 ty2Var = new ty2(stbVar, context, true);
        ty2Var.setCanPreviewGif(true);
        return new pd9(ty2Var);
    }

    @Override
    public final void y(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof ty2) {
            ImageReceiver photoImage = ((ty2) view).getPhotoImage();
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
