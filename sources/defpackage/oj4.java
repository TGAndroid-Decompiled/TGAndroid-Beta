package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class oj4 extends kka {
    public final byte m0;
    public final lc9 n0;

    public oj4(pj4 pj4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = pj4Var;
    }

    @Override
    public final boolean d(u87 u87Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        ArrayList arrayList = null;
        lc9 lc9Var = this.n0;
        switch (b) {
            case 0:
                uj4 uj4Var = ((pj4) lc9Var).w;
                if (!u87.R4(u87Var.k) && !u87Var.h4()) {
                    if (!u87Var.J3()) {
                        return false;
                    }
                    String str = uj4Var.R;
                    long j = uj4Var.F;
                    long j2 = uj4Var.I;
                    ns6 ns6Var = new ns6(str, j, j2, j2, uj4Var.E);
                    ns6Var.g = uj4Var.O;
                    ns6Var.h = uj4Var.w;
                    ns6Var.f = uj4Var.P;
                    ns6Var.i = uj4Var.K;
                    return MediaController.z().q0(uj4Var.f, u87Var, 0L, true, ns6Var, 0L);
                }
                boolean V = MediaController.z().V(u87Var);
                MediaController z = MediaController.z();
                if (V) {
                    arrayList = uj4Var.f;
                }
                z.u0(arrayList, false);
                return V;
            case 1:
                qna qnaVar = (qna) lc9Var;
                if (!u87.R4(u87Var.k) && !u87Var.h4()) {
                    if (!u87Var.J3()) {
                        return false;
                    }
                    MediaController z2 = MediaController.z();
                    ArrayList arrayList2 = qnaVar.d;
                    uoa uoaVar = qnaVar.w;
                    long j3 = uoaVar.f1;
                    playlistTopicId = uoaVar.getPlaylistTopicId();
                    return z2.q0(arrayList2, u87Var, j3, true, null, playlistTopicId);
                }
                boolean V2 = MediaController.z().V(u87Var);
                MediaController z3 = MediaController.z();
                if (V2) {
                    arrayList = qnaVar.d;
                }
                z3.u0(arrayList, false);
                if (u87Var.h4()) {
                    MediaController.z().m0(false);
                }
                return V2;
            default:
                hoa hoaVar = (hoa) lc9Var;
                byte b2 = hoaVar.d;
                uoa uoaVar2 = hoaVar.f;
                if (!u87.R4(u87Var.k) && !u87Var.h4()) {
                    if (!u87Var.J3()) {
                        return false;
                    }
                    MediaController z4 = MediaController.z();
                    ArrayList arrayList3 = uoaVar2.w1[b2].a;
                    long j4 = uoaVar2.f1;
                    playlistTopicId2 = uoaVar2.getPlaylistTopicId();
                    return z4.q0(arrayList3, u87Var, j4, true, null, playlistTopicId2);
                }
                boolean V3 = MediaController.z().V(u87Var);
                MediaController z5 = MediaController.z();
                if (V3) {
                    arrayList = uoaVar2.w1[b2].a;
                }
                z5.u0(arrayList, false);
                return V3;
        }
    }

    public oj4(lc9 lc9Var, Context context, stb stbVar, byte b) {
        super(0, stbVar, context);
        this.m0 = b;
        this.n0 = lc9Var;
    }
}
