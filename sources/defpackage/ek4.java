package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class ek4 extends yma {
    public final byte m0;
    public final gf9 n0;

    public ek4(fk4 fk4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = fk4Var;
    }

    @Override
    public final boolean d(pa7 pa7Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        ArrayList arrayList = null;
        gf9 gf9Var = this.n0;
        switch (b) {
            case 0:
                kk4 kk4Var = ((fk4) gf9Var).w;
                if (!pa7.R4(pa7Var.k) && !pa7Var.h4()) {
                    if (!pa7Var.J3()) {
                        return false;
                    }
                    String str = kk4Var.R;
                    long j = kk4Var.F;
                    long j2 = kk4Var.I;
                    iu6 iu6Var = new iu6(str, j, j2, j2, kk4Var.E);
                    iu6Var.g = kk4Var.O;
                    iu6Var.h = kk4Var.w;
                    iu6Var.f = kk4Var.P;
                    iu6Var.i = kk4Var.K;
                    return MediaController.z().q0(kk4Var.f, pa7Var, 0L, true, iu6Var, 0L);
                }
                boolean V = MediaController.z().V(pa7Var);
                MediaController z = MediaController.z();
                if (V) {
                    arrayList = kk4Var.f;
                }
                z.u0(arrayList, false);
                return V;
            case 1:
                gqa gqaVar = (gqa) gf9Var;
                if (!pa7.R4(pa7Var.k) && !pa7Var.h4()) {
                    if (!pa7Var.J3()) {
                        return false;
                    }
                    MediaController z2 = MediaController.z();
                    ArrayList arrayList2 = gqaVar.d;
                    kra kraVar = gqaVar.w;
                    long j3 = kraVar.f1;
                    playlistTopicId = kraVar.getPlaylistTopicId();
                    return z2.q0(arrayList2, pa7Var, j3, true, null, playlistTopicId);
                }
                boolean V2 = MediaController.z().V(pa7Var);
                MediaController z3 = MediaController.z();
                if (V2) {
                    arrayList = gqaVar.d;
                }
                z3.u0(arrayList, false);
                if (pa7Var.h4()) {
                    MediaController.z().m0(false);
                }
                return V2;
            default:
                xqa xqaVar = (xqa) gf9Var;
                byte b2 = xqaVar.d;
                kra kraVar2 = xqaVar.f;
                if (!pa7.R4(pa7Var.k) && !pa7Var.h4()) {
                    if (!pa7Var.J3()) {
                        return false;
                    }
                    MediaController z4 = MediaController.z();
                    ArrayList arrayList3 = kraVar2.w1[b2].a;
                    long j4 = kraVar2.f1;
                    playlistTopicId2 = kraVar2.getPlaylistTopicId();
                    return z4.q0(arrayList3, pa7Var, j4, true, null, playlistTopicId2);
                }
                boolean V3 = MediaController.z().V(pa7Var);
                MediaController z5 = MediaController.z();
                if (V3) {
                    arrayList = kraVar2.w1[b2].a;
                }
                z5.u0(arrayList, false);
                return V3;
        }
    }

    public ek4(gf9 gf9Var, Context context, iwb iwbVar, byte b) {
        super(0, iwbVar, context);
        this.m0 = b;
        this.n0 = gf9Var;
    }
}
