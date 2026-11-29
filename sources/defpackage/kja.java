package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class kja extends zv1 {
    public boolean Md;
    public final int Nd;
    public final zla Od;

    public kja(zla zlaVar, Bundle bundle, int i) {
        super(bundle);
        this.Od = zlaVar;
        this.Nd = i;
        this.Md = true;
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        zla zlaVar = this.Od;
        lla llaVar = zlaVar.V;
        if (this.Md) {
            if (this.k0 != null) {
                Ca("");
                this.k0.P(llaVar.x, false);
            }
            zs1 zs1Var = this.D1;
            if (zs1Var != null) {
                zs1Var.e(llaVar.y, false);
            }
            iu6 mediaDataController = zlaVar.y1.getMediaDataController();
            int classGuid = getClassGuid();
            l79 l79Var = llaVar.y;
            String str = llaVar.x;
            ArrayList arrayList = llaVar.n;
            ArrayList arrayList2 = llaVar.h;
            int i = llaVar.w;
            boolean z3 = llaVar.s;
            mediaDataController.R0 = l79Var;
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
            mediaDataController.f1 = this.Nd;
            mediaDataController.getNotificationCenter().k(op7.H0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.e0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.f1), Integer.valueOf(mediaDataController.k0()), Boolean.TRUE);
            this.Md = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
