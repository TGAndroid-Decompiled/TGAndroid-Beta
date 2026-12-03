package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class fma extends cw1 {
    public boolean Qd;
    public final int Rd;
    public final uoa Sd;

    public fma(uoa uoaVar, Bundle bundle, int i) {
        super(bundle);
        this.Sd = uoaVar;
        this.Rd = i;
        this.Qd = true;
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        uoa uoaVar = this.Sd;
        goa goaVar = uoaVar.V;
        if (this.Qd) {
            if (this.k0 != null) {
                Ba("");
                this.k0.P(goaVar.x, false);
            }
            at1 at1Var = this.D1;
            if (at1Var != null) {
                at1Var.e(goaVar.y, false);
            }
            iw6 mediaDataController = uoaVar.y1.getMediaDataController();
            int classGuid = getClassGuid();
            ga9 ga9Var = goaVar.y;
            String str = goaVar.x;
            ArrayList arrayList = goaVar.n;
            ArrayList arrayList2 = goaVar.h;
            int i = goaVar.w;
            boolean z3 = goaVar.s;
            mediaDataController.R0 = ga9Var;
            mediaDataController.e1 = str;
            boolean[] zArr = mediaDataController.Y0;
            zArr[0] = z3;
            zArr[1] = true;
            ArrayList arrayList3 = mediaDataController.a1;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            mediaDataController.b1.clear();
            mediaDataController.b1.addAll(arrayList);
            mediaDataController.n2();
            int[] iArr = mediaDataController.X0;
            iArr[0] = i;
            iArr[1] = 0;
            mediaDataController.f1 = this.Rd;
            mediaDataController.getNotificationCenter().k(es7.H0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.e0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.f1), Integer.valueOf(mediaDataController.k0()), Boolean.TRUE);
            this.Qd = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
