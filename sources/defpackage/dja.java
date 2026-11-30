package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class dja extends cv1 {
    public boolean Kd;
    public final int Ld;
    public final sla Md;

    public dja(sla slaVar, Bundle bundle, int i) {
        super(bundle);
        this.Md = slaVar;
        this.Ld = i;
        this.Kd = true;
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        sla slaVar = this.Md;
        ela elaVar = slaVar.V;
        if (this.Kd) {
            if (this.k0 != null) {
                Ba("");
                this.k0.P(elaVar.x, false);
            }
            bs1 bs1Var = this.D1;
            if (bs1Var != null) {
                bs1Var.e(elaVar.y, false);
            }
            ot6 mediaDataController = slaVar.y1.getMediaDataController();
            int classGuid = getClassGuid();
            e79 e79Var = elaVar.y;
            String str = elaVar.x;
            ArrayList arrayList = elaVar.n;
            ArrayList arrayList2 = elaVar.h;
            int i = elaVar.w;
            boolean z3 = elaVar.s;
            mediaDataController.R0 = e79Var;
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
            mediaDataController.f1 = this.Ld;
            mediaDataController.getNotificationCenter().k(ep7.H0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.e0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.f1), Integer.valueOf(mediaDataController.k0()), Boolean.TRUE);
            this.Kd = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
