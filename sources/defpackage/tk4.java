package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class tk4 extends foa {
    public final byte m0;
    public final dg9 n0;

    public tk4(uk4 uk4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = uk4Var;
    }

    @Override
    public final boolean d(bb7 bb7Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        ArrayList arrayList = null;
        dg9 dg9Var = this.n0;
        switch (b) {
            case 0:
                zk4 zk4Var = ((uk4) dg9Var).w;
                if (!bb7.T4(bb7Var.k) && !bb7Var.i4()) {
                    if (!bb7Var.K3()) {
                        return false;
                    }
                    String str = zk4Var.R;
                    long j = zk4Var.F;
                    long j2 = zk4Var.I;
                    vu6 vu6Var = new vu6(str, j, j2, j2, zk4Var.E);
                    vu6Var.g = zk4Var.O;
                    vu6Var.h = zk4Var.w;
                    vu6Var.f = zk4Var.P;
                    vu6Var.i = zk4Var.K;
                    return MediaController.y().m0(zk4Var.f, bb7Var, 0L, true, vu6Var, 0L);
                }
                boolean Q = MediaController.y().Q(bb7Var);
                MediaController y = MediaController.y();
                if (Q) {
                    arrayList = zk4Var.f;
                }
                y.q0(arrayList, false);
                return Q;
            case 1:
                mra mraVar = (mra) dg9Var;
                if (!bb7.T4(bb7Var.k) && !bb7Var.i4()) {
                    if (!bb7Var.K3()) {
                        return false;
                    }
                    MediaController y2 = MediaController.y();
                    ArrayList arrayList2 = mraVar.d;
                    rsa rsaVar = mraVar.w;
                    long j3 = rsaVar.f1;
                    playlistTopicId = rsaVar.getPlaylistTopicId();
                    return y2.m0(arrayList2, bb7Var, j3, true, null, playlistTopicId);
                }
                boolean Q2 = MediaController.y().Q(bb7Var);
                MediaController y3 = MediaController.y();
                if (Q2) {
                    arrayList = mraVar.d;
                }
                y3.q0(arrayList, false);
                if (bb7Var.i4()) {
                    MediaController.y().i0(false);
                }
                return Q2;
            default:
                esa esaVar = (esa) dg9Var;
                byte b2 = esaVar.d;
                rsa rsaVar2 = esaVar.f;
                if (!bb7.T4(bb7Var.k) && !bb7Var.i4()) {
                    if (!bb7Var.K3()) {
                        return false;
                    }
                    MediaController y4 = MediaController.y();
                    ArrayList arrayList3 = rsaVar2.w1[b2].a;
                    long j4 = rsaVar2.f1;
                    playlistTopicId2 = rsaVar2.getPlaylistTopicId();
                    return y4.m0(arrayList3, bb7Var, j4, true, null, playlistTopicId2);
                }
                boolean Q3 = MediaController.y().Q(bb7Var);
                MediaController y5 = MediaController.y();
                if (Q3) {
                    arrayList = rsaVar2.w1[b2].a;
                }
                y5.q0(arrayList, false);
                return Q3;
        }
    }

    public tk4(dg9 dg9Var, Context context, ayb aybVar, byte b) {
        super(0, aybVar, context);
        this.m0 = b;
        this.n0 = dg9Var;
    }
}
