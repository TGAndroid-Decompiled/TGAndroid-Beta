package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class nna extends bw1 {
    public boolean Vd;
    public final int Wd;
    public final bqa Xd;

    public nna(bqa bqaVar, Bundle bundle, int i) {
        super(bundle);
        this.Xd = bqaVar;
        this.Wd = i;
        this.Vd = true;
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        bqa bqaVar = this.Xd;
        npa npaVar = bqaVar.V;
        if (this.Vd) {
            if (this.k0 != null) {
                Ba("");
                this.k0.P(npaVar.x, false);
            }
            zs1 zs1Var = this.D1;
            if (zs1Var != null) {
                zs1Var.e(npaVar.y, false);
            }
            sw6 mediaDataController = bqaVar.y1.getMediaDataController();
            int classGuid = getClassGuid();
            nb9 nb9Var = npaVar.y;
            String str = npaVar.x;
            ArrayList arrayList = npaVar.n;
            ArrayList arrayList2 = npaVar.h;
            int i = npaVar.w;
            boolean z3 = npaVar.s;
            mediaDataController.R0 = nb9Var;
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
            mediaDataController.f1 = this.Wd;
            mediaDataController.getNotificationCenter().k(rt7.J0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.e0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.f1), Integer.valueOf(mediaDataController.k0()), Boolean.TRUE);
            this.Vd = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
