package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class mla extends ov1 {
    public boolean Nd;
    public final int Od;
    public final coa Pd;

    public mla(coa coaVar, Bundle bundle, int i) {
        super(bundle);
        this.Pd = coaVar;
        this.Od = i;
        this.Nd = true;
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        coa coaVar = this.Pd;
        ona onaVar = coaVar.V;
        if (this.Nd) {
            if (this.k0 != null) {
                Aa("");
                this.k0.P(onaVar.x, false);
            }
            ms1 ms1Var = this.D1;
            if (ms1Var != null) {
                ms1Var.e(onaVar.y, false);
            }
            nv6 mediaDataController = coaVar.y1.getMediaDataController();
            int classGuid = getClassGuid();
            k99 k99Var = onaVar.y;
            String str = onaVar.x;
            ArrayList arrayList = onaVar.n;
            ArrayList arrayList2 = onaVar.h;
            int i = onaVar.w;
            boolean z3 = onaVar.s;
            mediaDataController.R0 = k99Var;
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
            mediaDataController.f1 = this.Od;
            mediaDataController.getNotificationCenter().k(kr7.H0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.e0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.f1), Integer.valueOf(mediaDataController.k0()), Boolean.TRUE);
            this.Nd = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
