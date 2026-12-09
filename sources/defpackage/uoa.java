package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class uoa extends kw1 {
    public boolean Vd;
    public final int Wd;
    public final kra Xd;

    public uoa(kra kraVar, Bundle bundle, int i) {
        super(bundle);
        this.Xd = kraVar;
        this.Wd = i;
        this.Vd = true;
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        kra kraVar = this.Xd;
        wqa wqaVar = kraVar.V;
        if (this.Vd) {
            if (this.k0 != null) {
                Ba("");
                this.k0.P(wqaVar.x, false);
            }
            kt1 kt1Var = this.D1;
            if (kt1Var != null) {
                kt1Var.e(wqaVar.y, false);
            }
            dy6 mediaDataController = kraVar.y1.getMediaDataController();
            int classGuid = getClassGuid();
            bd9 bd9Var = wqaVar.y;
            String str = wqaVar.x;
            ArrayList arrayList = wqaVar.n;
            ArrayList arrayList2 = wqaVar.h;
            int i = wqaVar.w;
            boolean z3 = wqaVar.s;
            mediaDataController.R0 = bd9Var;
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
            mediaDataController.getNotificationCenter().k(dv7.J0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.e0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.f1), Integer.valueOf(mediaDataController.k0()), Boolean.TRUE);
            this.Vd = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
