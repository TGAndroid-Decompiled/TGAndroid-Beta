package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class oqa extends yv1 {
    public boolean je;
    public final int ke;
    public final nsa le;

    public oqa(nsa nsaVar, Bundle bundle, int i) {
        super(bundle);
        this.le = nsaVar;
        this.ke = i;
        this.je = true;
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        nsa nsaVar = this.le;
        asa asaVar = nsaVar.L;
        if (this.je) {
            if (this.o0 != null) {
                Ma("");
                this.o0.Q(asaVar.x, false);
            }
            dt1 dt1Var = this.H1;
            if (dt1Var != null) {
                dt1Var.e(asaVar.y, false);
            }
            zz6 mediaDataController = nsaVar.k1.getMediaDataController();
            int classGuid = getClassGuid();
            af9 af9Var = asaVar.y;
            String str = asaVar.x;
            ArrayList arrayList = asaVar.n;
            ArrayList arrayList2 = asaVar.h;
            int i = asaVar.w;
            boolean z3 = asaVar.s;
            mediaDataController.U0 = af9Var;
            mediaDataController.h1 = str;
            boolean[] zArr = mediaDataController.b1;
            zArr[0] = z3;
            zArr[1] = true;
            ArrayList arrayList3 = mediaDataController.d1;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            mediaDataController.e1.clear();
            mediaDataController.e1.addAll(arrayList);
            mediaDataController.o2();
            int[] iArr = mediaDataController.a1;
            iArr[0] = i;
            iArr[1] = 0;
            mediaDataController.i1 = this.ke;
            mediaDataController.getNotificationCenter().k(ex7.J0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.f0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.i1), Integer.valueOf(mediaDataController.l0()), Boolean.TRUE);
            this.je = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
