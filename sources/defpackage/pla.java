package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class pla extends ov1 {
    public boolean Nd;
    public final int Od;
    public final foa Pd;

    public pla(foa foaVar, Bundle bundle, int i) {
        super(bundle);
        this.Pd = foaVar;
        this.Od = i;
        this.Nd = true;
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        foa foaVar = this.Pd;
        rna rnaVar = foaVar.V;
        if (this.Nd) {
            if (this.k0 != null) {
                Ba("");
                this.k0.P(rnaVar.x, false);
            }
            ms1 ms1Var = this.D1;
            if (ms1Var != null) {
                ms1Var.e(rnaVar.y, false);
            }
            nv6 mediaDataController = foaVar.y1.getMediaDataController();
            int classGuid = getClassGuid();
            o99 o99Var = rnaVar.y;
            String str = rnaVar.x;
            ArrayList arrayList = rnaVar.n;
            ArrayList arrayList2 = rnaVar.h;
            int i = rnaVar.w;
            boolean z3 = rnaVar.s;
            mediaDataController.R0 = o99Var;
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
            mediaDataController.getNotificationCenter().k(or7.H0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.e0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.f1), Integer.valueOf(mediaDataController.k0()), Boolean.TRUE);
            this.Nd = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
