package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class ek4 extends rma {
    public final byte m0;
    public final xe9 n0;

    public ek4(fk4 fk4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = fk4Var;
    }

    @Override
    public final boolean d(ca7 ca7Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        ArrayList arrayList = null;
        xe9 xe9Var = this.n0;
        switch (b) {
            case 0:
                kk4 kk4Var = ((fk4) xe9Var).w;
                if (!ca7.R4(ca7Var.k) && !ca7Var.h4()) {
                    if (!ca7Var.J3()) {
                        return false;
                    }
                    String str = kk4Var.R;
                    long j = kk4Var.F;
                    long j2 = kk4Var.I;
                    wt6 wt6Var = new wt6(str, j, j2, j2, kk4Var.E);
                    wt6Var.g = kk4Var.O;
                    wt6Var.h = kk4Var.w;
                    wt6Var.f = kk4Var.P;
                    wt6Var.i = kk4Var.K;
                    return MediaController.y().n0(kk4Var.f, ca7Var, 0L, true, wt6Var, 0L);
                }
                boolean R = MediaController.y().R(ca7Var);
                MediaController y = MediaController.y();
                if (R) {
                    arrayList = kk4Var.f;
                }
                y.r0(arrayList, false);
                return R;
            case 1:
                aqa aqaVar = (aqa) xe9Var;
                if (!ca7.R4(ca7Var.k) && !ca7Var.h4()) {
                    if (!ca7Var.J3()) {
                        return false;
                    }
                    MediaController y2 = MediaController.y();
                    ArrayList arrayList2 = aqaVar.d;
                    era eraVar = aqaVar.w;
                    long j3 = eraVar.f1;
                    playlistTopicId = eraVar.getPlaylistTopicId();
                    return y2.n0(arrayList2, ca7Var, j3, true, null, playlistTopicId);
                }
                boolean R2 = MediaController.y().R(ca7Var);
                MediaController y3 = MediaController.y();
                if (R2) {
                    arrayList = aqaVar.d;
                }
                y3.r0(arrayList, false);
                if (ca7Var.h4()) {
                    MediaController.y().j0(false);
                }
                return R2;
            default:
                rqa rqaVar = (rqa) xe9Var;
                byte b2 = rqaVar.d;
                era eraVar2 = rqaVar.f;
                if (!ca7.R4(ca7Var.k) && !ca7Var.h4()) {
                    if (!ca7Var.J3()) {
                        return false;
                    }
                    MediaController y4 = MediaController.y();
                    ArrayList arrayList3 = eraVar2.w1[b2].a;
                    long j4 = eraVar2.f1;
                    playlistTopicId2 = eraVar2.getPlaylistTopicId();
                    return y4.n0(arrayList3, ca7Var, j4, true, null, playlistTopicId2);
                }
                boolean R3 = MediaController.y().R(ca7Var);
                MediaController y5 = MediaController.y();
                if (R3) {
                    arrayList = eraVar2.w1[b2].a;
                }
                y5.r0(arrayList, false);
                return R3;
        }
    }

    public ek4(xe9 xe9Var, Context context, ewb ewbVar, byte b) {
        super(0, ewbVar, context);
        this.m0 = b;
        this.n0 = xe9Var;
    }
}
