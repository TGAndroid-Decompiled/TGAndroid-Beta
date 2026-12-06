package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class ak4 extends cma {
    public final byte m0;
    public final be9 n0;

    public ak4(bk4 bk4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = bk4Var;
    }

    @Override
    public final boolean d(k97 k97Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        ArrayList arrayList = null;
        be9 be9Var = this.n0;
        switch (b) {
            case 0:
                gk4 gk4Var = ((bk4) be9Var).w;
                if (!k97.R4(k97Var.k) && !k97Var.h4()) {
                    if (!k97Var.J3()) {
                        return false;
                    }
                    String str = gk4Var.R;
                    long j = gk4Var.F;
                    long j2 = gk4Var.I;
                    dt6 dt6Var = new dt6(str, j, j2, j2, gk4Var.E);
                    dt6Var.g = gk4Var.O;
                    dt6Var.h = gk4Var.w;
                    dt6Var.f = gk4Var.P;
                    dt6Var.i = gk4Var.K;
                    return MediaController.z().q0(gk4Var.f, k97Var, 0L, true, dt6Var, 0L);
                }
                boolean V = MediaController.z().V(k97Var);
                MediaController z = MediaController.z();
                if (V) {
                    arrayList = gk4Var.f;
                }
                z.u0(arrayList, false);
                return V;
            case 1:
                kpa kpaVar = (kpa) be9Var;
                if (!k97.R4(k97Var.k) && !k97Var.h4()) {
                    if (!k97Var.J3()) {
                        return false;
                    }
                    MediaController z2 = MediaController.z();
                    ArrayList arrayList2 = kpaVar.d;
                    oqa oqaVar = kpaVar.w;
                    long j3 = oqaVar.f1;
                    playlistTopicId = oqaVar.getPlaylistTopicId();
                    return z2.q0(arrayList2, k97Var, j3, true, null, playlistTopicId);
                }
                boolean V2 = MediaController.z().V(k97Var);
                MediaController z3 = MediaController.z();
                if (V2) {
                    arrayList = kpaVar.d;
                }
                z3.u0(arrayList, false);
                if (k97Var.h4()) {
                    MediaController.z().m0(false);
                }
                return V2;
            default:
                bqa bqaVar = (bqa) be9Var;
                byte b2 = bqaVar.d;
                oqa oqaVar2 = bqaVar.f;
                if (!k97.R4(k97Var.k) && !k97Var.h4()) {
                    if (!k97Var.J3()) {
                        return false;
                    }
                    MediaController z4 = MediaController.z();
                    ArrayList arrayList3 = oqaVar2.w1[b2].a;
                    long j4 = oqaVar2.f1;
                    playlistTopicId2 = oqaVar2.getPlaylistTopicId();
                    return z4.q0(arrayList3, k97Var, j4, true, null, playlistTopicId2);
                }
                boolean V3 = MediaController.z().V(k97Var);
                MediaController z5 = MediaController.z();
                if (V3) {
                    arrayList = oqaVar2.w1[b2].a;
                }
                z5.u0(arrayList, false);
                return V3;
        }
    }

    public ak4(be9 be9Var, Context context, nvb nvbVar, byte b) {
        super(0, nvbVar, context);
        this.m0 = b;
        this.n0 = be9Var;
    }
}
