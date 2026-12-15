package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class tk4 extends hoa {
    public final byte m0;
    public final fg9 n0;

    public tk4(uk4 uk4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = uk4Var;
    }

    @Override
    public final boolean d(db7 db7Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        ArrayList arrayList = null;
        fg9 fg9Var = this.n0;
        switch (b) {
            case 0:
                zk4 zk4Var = ((uk4) fg9Var).w;
                if (!db7.T4(db7Var.k) && !db7Var.i4()) {
                    if (!db7Var.K3()) {
                        return false;
                    }
                    String str = zk4Var.R;
                    long j = zk4Var.F;
                    long j2 = zk4Var.I;
                    xu6 xu6Var = new xu6(str, j, j2, j2, zk4Var.E);
                    xu6Var.g = zk4Var.O;
                    xu6Var.h = zk4Var.w;
                    xu6Var.f = zk4Var.P;
                    xu6Var.i = zk4Var.K;
                    return MediaController.y().m0(zk4Var.f, db7Var, 0L, true, xu6Var, 0L);
                }
                boolean Q = MediaController.y().Q(db7Var);
                MediaController y = MediaController.y();
                if (Q) {
                    arrayList = zk4Var.f;
                }
                y.q0(arrayList, false);
                return Q;
            case 1:
                ora oraVar = (ora) fg9Var;
                if (!db7.T4(db7Var.k) && !db7Var.i4()) {
                    if (!db7Var.K3()) {
                        return false;
                    }
                    MediaController y2 = MediaController.y();
                    ArrayList arrayList2 = oraVar.d;
                    tsa tsaVar = oraVar.w;
                    long j3 = tsaVar.f1;
                    playlistTopicId = tsaVar.getPlaylistTopicId();
                    return y2.m0(arrayList2, db7Var, j3, true, null, playlistTopicId);
                }
                boolean Q2 = MediaController.y().Q(db7Var);
                MediaController y3 = MediaController.y();
                if (Q2) {
                    arrayList = oraVar.d;
                }
                y3.q0(arrayList, false);
                if (db7Var.i4()) {
                    MediaController.y().i0(false);
                }
                return Q2;
            default:
                gsa gsaVar = (gsa) fg9Var;
                byte b2 = gsaVar.d;
                tsa tsaVar2 = gsaVar.f;
                if (!db7.T4(db7Var.k) && !db7Var.i4()) {
                    if (!db7Var.K3()) {
                        return false;
                    }
                    MediaController y4 = MediaController.y();
                    ArrayList arrayList3 = tsaVar2.w1[b2].a;
                    long j4 = tsaVar2.f1;
                    playlistTopicId2 = tsaVar2.getPlaylistTopicId();
                    return y4.m0(arrayList3, db7Var, j4, true, null, playlistTopicId2);
                }
                boolean Q3 = MediaController.y().Q(db7Var);
                MediaController y5 = MediaController.y();
                if (Q3) {
                    arrayList = tsaVar2.w1[b2].a;
                }
                y5.q0(arrayList, false);
                return Q3;
        }
    }

    public tk4(fg9 fg9Var, Context context, cyb cybVar, byte b) {
        super(0, cybVar, context);
        this.m0 = b;
        this.n0 = fg9Var;
    }
}
