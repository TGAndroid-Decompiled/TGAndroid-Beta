package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class fza extends rx1 {
    public boolean je;
    public final int ke;
    public final s1b le;

    public fza(s1b s1bVar, Bundle bundle, int i) {
        super(bundle);
        this.le = s1bVar;
        this.ke = i;
        this.je = true;
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        s1b s1bVar = this.le;
        e1b e1bVar = s1bVar.L;
        if (this.je) {
            if (this.o0 != null) {
                Ma("");
                this.o0.P(e1bVar.x, false);
            }
            pu1 pu1Var = this.H1;
            if (pu1Var != null) {
                pu1Var.e(e1bVar.y, false);
            }
            q57 mediaDataController = s1bVar.k1.getMediaDataController();
            int classGuid = getClassGuid();
            jm9 jm9Var = e1bVar.y;
            String str = e1bVar.x;
            ArrayList arrayList = e1bVar.n;
            ArrayList arrayList2 = e1bVar.h;
            int i = e1bVar.w;
            boolean z3 = e1bVar.s;
            mediaDataController.U0 = jm9Var;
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
            mediaDataController.getNotificationCenter().k(e38.J0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.f0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.i1), Integer.valueOf(mediaDataController.l0()), Boolean.TRUE);
            this.je = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
