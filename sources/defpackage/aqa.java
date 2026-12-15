package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class aqa extends gw1 {
    public boolean Yd;
    public final int Zd;
    public final rsa ae;

    public aqa(rsa rsaVar, Bundle bundle, int i) {
        super(bundle);
        this.ae = rsaVar;
        this.Zd = i;
        this.Yd = true;
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        rsa rsaVar = this.ae;
        dsa dsaVar = rsaVar.V;
        if (this.Yd) {
            if (this.k0 != null) {
                ya("");
                this.k0.P(dsaVar.x, false);
            }
            ht1 ht1Var = this.D1;
            if (ht1Var != null) {
                ht1Var.e(dsaVar.y, false);
            }
            qy6 mediaDataController = rsaVar.y1.getMediaDataController();
            int classGuid = getClassGuid();
            yd9 yd9Var = dsaVar.y;
            String str = dsaVar.x;
            ArrayList arrayList = dsaVar.n;
            ArrayList arrayList2 = dsaVar.h;
            int i = dsaVar.w;
            boolean z3 = dsaVar.s;
            mediaDataController.R0 = yd9Var;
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
            mediaDataController.f1 = this.Zd;
            mediaDataController.getNotificationCenter().k(sv7.J0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.e0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.f1), Integer.valueOf(mediaDataController.k0()), Boolean.TRUE);
            this.Yd = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
