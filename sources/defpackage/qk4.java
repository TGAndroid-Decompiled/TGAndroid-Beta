package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class qk4 extends boa {
    public final byte m0;
    public final zf9 n0;

    public qk4(rk4 rk4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = rk4Var;
    }

    @Override
    public final boolean d(xa7 xa7Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        ArrayList arrayList = null;
        zf9 zf9Var = this.n0;
        switch (b) {
            case 0:
                wk4 wk4Var = ((rk4) zf9Var).w;
                if (!xa7.T4(xa7Var.k) && !xa7Var.i4()) {
                    if (!xa7Var.K3()) {
                        return false;
                    }
                    String str = wk4Var.R;
                    long j = wk4Var.F;
                    long j2 = wk4Var.I;
                    ru6 ru6Var = new ru6(str, j, j2, j2, wk4Var.E);
                    ru6Var.g = wk4Var.O;
                    ru6Var.h = wk4Var.w;
                    ru6Var.f = wk4Var.P;
                    ru6Var.i = wk4Var.K;
                    return MediaController.y().m0(wk4Var.f, xa7Var, 0L, true, ru6Var, 0L);
                }
                boolean Q = MediaController.y().Q(xa7Var);
                MediaController y = MediaController.y();
                if (Q) {
                    arrayList = wk4Var.f;
                }
                y.q0(arrayList, false);
                return Q;
            case 1:
                ira iraVar = (ira) zf9Var;
                if (!xa7.T4(xa7Var.k) && !xa7Var.i4()) {
                    if (!xa7Var.K3()) {
                        return false;
                    }
                    MediaController y2 = MediaController.y();
                    ArrayList arrayList2 = iraVar.d;
                    nsa nsaVar = iraVar.w;
                    long j3 = nsaVar.f1;
                    playlistTopicId = nsaVar.getPlaylistTopicId();
                    return y2.m0(arrayList2, xa7Var, j3, true, null, playlistTopicId);
                }
                boolean Q2 = MediaController.y().Q(xa7Var);
                MediaController y3 = MediaController.y();
                if (Q2) {
                    arrayList = iraVar.d;
                }
                y3.q0(arrayList, false);
                if (xa7Var.i4()) {
                    MediaController.y().i0(false);
                }
                return Q2;
            default:
                asa asaVar = (asa) zf9Var;
                byte b2 = asaVar.d;
                nsa nsaVar2 = asaVar.f;
                if (!xa7.T4(xa7Var.k) && !xa7Var.i4()) {
                    if (!xa7Var.K3()) {
                        return false;
                    }
                    MediaController y4 = MediaController.y();
                    ArrayList arrayList3 = nsaVar2.w1[b2].a;
                    long j4 = nsaVar2.f1;
                    playlistTopicId2 = nsaVar2.getPlaylistTopicId();
                    return y4.m0(arrayList3, xa7Var, j4, true, null, playlistTopicId2);
                }
                boolean Q3 = MediaController.y().Q(xa7Var);
                MediaController y5 = MediaController.y();
                if (Q3) {
                    arrayList = nsaVar2.w1[b2].a;
                }
                y5.q0(arrayList, false);
                return Q3;
        }
    }

    public qk4(zf9 zf9Var, Context context, rxb rxbVar, byte b) {
        super(0, rxbVar, context);
        this.m0 = b;
        this.n0 = zf9Var;
    }
}
