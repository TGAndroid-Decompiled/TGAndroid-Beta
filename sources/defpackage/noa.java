package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class noa extends hw1 {
    public boolean Zd;
    public final int ae;
    public final era be;

    public noa(era eraVar, Bundle bundle, int i) {
        super(bundle);
        this.be = eraVar;
        this.ae = i;
        this.Zd = true;
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        era eraVar = this.be;
        qqa qqaVar = eraVar.V;
        if (this.Zd) {
            if (this.k0 != null) {
                Ca("");
                this.k0.P(qqaVar.x, false);
            }
            ht1 ht1Var = this.D1;
            if (ht1Var != null) {
                ht1Var.e(qqaVar.y, false);
            }
            rx6 mediaDataController = eraVar.y1.getMediaDataController();
            int classGuid = getClassGuid();
            sc9 sc9Var = qqaVar.y;
            String str = qqaVar.x;
            ArrayList arrayList = qqaVar.n;
            ArrayList arrayList2 = qqaVar.h;
            int i = qqaVar.w;
            boolean z3 = qqaVar.s;
            mediaDataController.R0 = sc9Var;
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
            mediaDataController.f1 = this.ae;
            mediaDataController.getNotificationCenter().k(ru7.J0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.e0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.f1), Integer.valueOf(mediaDataController.k0()), Boolean.TRUE);
            this.Zd = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
