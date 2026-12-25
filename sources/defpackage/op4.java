package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class op4 extends vwa {
    public final byte p0;
    public final tn9 q0;

    public op4(pp4 pp4Var, Context context) {
        super(1, null, context);
        this.p0 = (byte) 0;
        this.q0 = pp4Var;
    }

    @Override
    public final boolean d(qh7 qh7Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.p0;
        ArrayList arrayList = null;
        tn9 tn9Var = this.q0;
        switch (b) {
            case 0:
                vp4 vp4Var = ((pp4) tn9Var).w;
                if (!qh7.d5(qh7Var.k) && !qh7Var.s4()) {
                    if (!qh7Var.U3()) {
                        return false;
                    }
                    String str = vp4Var.U;
                    long j = vp4Var.I;
                    long j2 = vp4Var.L;
                    m17 m17Var = new m17(str, j, j2, j2, vp4Var.H);
                    m17Var.g = vp4Var.R;
                    m17Var.h = vp4Var.w;
                    m17Var.f = vp4Var.S;
                    m17Var.i = vp4Var.N;
                    return MediaController.x().m0(vp4Var.f, qh7Var, 0L, true, m17Var, 0L);
                }
                boolean Q = MediaController.x().Q(qh7Var);
                MediaController x = MediaController.x();
                if (Q) {
                    arrayList = vp4Var.f;
                }
                x.q0(arrayList, false);
                return Q;
            case 1:
                xza xzaVar = (xza) tn9Var;
                if (!qh7.d5(qh7Var.k) && !qh7Var.s4()) {
                    if (!qh7Var.U3()) {
                        return false;
                    }
                    MediaController x2 = MediaController.x();
                    ArrayList arrayList2 = xzaVar.d;
                    a1b a1bVar = xzaVar.w;
                    long j3 = a1bVar.V0;
                    playlistTopicId = a1bVar.getPlaylistTopicId();
                    return x2.m0(arrayList2, qh7Var, j3, true, null, playlistTopicId);
                }
                boolean Q2 = MediaController.x().Q(qh7Var);
                MediaController x3 = MediaController.x();
                if (Q2) {
                    arrayList = xzaVar.d;
                }
                x3.q0(arrayList, false);
                if (qh7Var.s4()) {
                    MediaController.x().i0(false);
                }
                return Q2;
            default:
                n0b n0bVar = (n0b) tn9Var;
                byte b2 = n0bVar.d;
                a1b a1bVar2 = n0bVar.f;
                if (!qh7.d5(qh7Var.k) && !qh7Var.s4()) {
                    if (!qh7Var.U3()) {
                        return false;
                    }
                    MediaController x4 = MediaController.x();
                    ArrayList arrayList3 = a1bVar2.i1[b2].a;
                    long j4 = a1bVar2.V0;
                    playlistTopicId2 = a1bVar2.getPlaylistTopicId();
                    return x4.m0(arrayList3, qh7Var, j4, true, null, playlistTopicId2);
                }
                boolean Q3 = MediaController.x().Q(qh7Var);
                MediaController x5 = MediaController.x();
                if (Q3) {
                    arrayList = a1bVar2.i1[b2].a;
                }
                x5.q0(arrayList, false);
                return Q3;
        }
    }

    public op4(tn9 tn9Var, Context context, z6c z6cVar, byte b) {
        super(0, z6cVar, context);
        this.p0 = b;
        this.q0 = tn9Var;
    }
}
