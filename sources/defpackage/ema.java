package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class ema extends bw1 {
    public boolean Nd;
    public final int Od;
    public final uoa Pd;

    public ema(uoa uoaVar, Bundle bundle, int i) {
        super(bundle);
        this.Pd = uoaVar;
        this.Od = i;
        this.Nd = true;
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        uoa uoaVar = this.Pd;
        goa goaVar = uoaVar.V;
        if (this.Nd) {
            if (this.k0 != null) {
                Ba("");
                this.k0.P(goaVar.x, false);
            }
            zs1 zs1Var = this.D1;
            if (zs1Var != null) {
                zs1Var.e(goaVar.y, false);
            }
            hw6 mediaDataController = uoaVar.y1.getMediaDataController();
            int classGuid = getClassGuid();
            fa9 fa9Var = goaVar.y;
            String str = goaVar.x;
            ArrayList arrayList = goaVar.n;
            ArrayList arrayList2 = goaVar.h;
            int i = goaVar.w;
            boolean z3 = goaVar.s;
            mediaDataController.R0 = fa9Var;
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
            mediaDataController.getNotificationCenter().k(es7.H0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.e0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.f1), Integer.valueOf(mediaDataController.k0()), Boolean.TRUE);
            this.Nd = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
