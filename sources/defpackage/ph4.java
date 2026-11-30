package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class ph4 extends iha {
    public final byte m0;
    public final k99 n0;

    public ph4(qh4 qh4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = qh4Var;
    }

    @Override
    public final boolean d(y57 y57Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        ArrayList arrayList = null;
        k99 k99Var = this.n0;
        switch (b) {
            case 0:
                vh4 vh4Var = ((qh4) k99Var).w;
                if (!y57.Q4(y57Var.k) && !y57Var.g4()) {
                    if (!y57Var.I3()) {
                        return false;
                    }
                    String str = vh4Var.R;
                    long j = vh4Var.F;
                    long j2 = vh4Var.I;
                    sp6 sp6Var = new sp6(str, j, j2, j2, vh4Var.E);
                    sp6Var.g = vh4Var.O;
                    sp6Var.h = vh4Var.w;
                    sp6Var.f = vh4Var.P;
                    sp6Var.i = vh4Var.K;
                    return MediaController.z().r0(vh4Var.f, y57Var, 0L, true, sp6Var, 0L);
                }
                boolean W = MediaController.z().W(y57Var);
                MediaController z = MediaController.z();
                if (W) {
                    arrayList = vh4Var.f;
                }
                z.v0(arrayList, false);
                return W;
            case 1:
                pka pkaVar = (pka) k99Var;
                if (!y57.Q4(y57Var.k) && !y57Var.g4()) {
                    if (!y57Var.I3()) {
                        return false;
                    }
                    MediaController z2 = MediaController.z();
                    ArrayList arrayList2 = pkaVar.d;
                    sla slaVar = pkaVar.w;
                    long j3 = slaVar.f1;
                    playlistTopicId = slaVar.getPlaylistTopicId();
                    return z2.r0(arrayList2, y57Var, j3, true, null, playlistTopicId);
                }
                boolean W2 = MediaController.z().W(y57Var);
                MediaController z3 = MediaController.z();
                if (W2) {
                    arrayList = pkaVar.d;
                }
                z3.v0(arrayList, false);
                if (y57Var.g4()) {
                    MediaController.z().n0(false);
                }
                return W2;
            default:
                fla flaVar = (fla) k99Var;
                byte b2 = flaVar.d;
                sla slaVar2 = flaVar.f;
                if (!y57.Q4(y57Var.k) && !y57Var.g4()) {
                    if (!y57Var.I3()) {
                        return false;
                    }
                    MediaController z4 = MediaController.z();
                    ArrayList arrayList3 = slaVar2.w1[b2].a;
                    long j4 = slaVar2.f1;
                    playlistTopicId2 = slaVar2.getPlaylistTopicId();
                    return z4.r0(arrayList3, y57Var, j4, true, null, playlistTopicId2);
                }
                boolean W3 = MediaController.z().W(y57Var);
                MediaController z5 = MediaController.z();
                if (W3) {
                    arrayList = slaVar2.w1[b2].a;
                }
                z5.v0(arrayList, false);
                return W3;
        }
    }

    public ph4(k99 k99Var, Context context, kqb kqbVar, byte b) {
        super(0, kqbVar, context);
        this.m0 = b;
        this.n0 = k99Var;
    }
}
