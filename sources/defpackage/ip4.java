package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class ip4 extends nxa {
    public final byte p0;
    public final no9 q0;

    public ip4(jp4 jp4Var, Context context) {
        super(1, null, context);
        this.p0 = (byte) 0;
        this.q0 = jp4Var;
    }

    @Override
    public final boolean d(vh7 vh7Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.p0;
        ArrayList arrayList = null;
        no9 no9Var = this.q0;
        switch (b) {
            case 0:
                op4 op4Var = ((jp4) no9Var).w;
                if (!vh7.d5(vh7Var.k) && !vh7Var.s4()) {
                    if (!vh7Var.U3()) {
                        return false;
                    }
                    String str = op4Var.U;
                    long j = op4Var.I;
                    long j2 = op4Var.L;
                    u17 u17Var = new u17(str, j, j2, j2, op4Var.H);
                    u17Var.g = op4Var.R;
                    u17Var.h = op4Var.w;
                    u17Var.f = op4Var.S;
                    u17Var.i = op4Var.N;
                    return MediaController.x().m0(op4Var.f, vh7Var, 0L, true, u17Var, 0L);
                }
                boolean Q = MediaController.x().Q(vh7Var);
                MediaController x = MediaController.x();
                if (Q) {
                    arrayList = op4Var.f;
                }
                x.q0(arrayList, false);
                return Q;
            case 1:
                p0b p0bVar = (p0b) no9Var;
                if (!vh7.d5(vh7Var.k) && !vh7Var.s4()) {
                    if (!vh7Var.U3()) {
                        return false;
                    }
                    MediaController x2 = MediaController.x();
                    ArrayList arrayList2 = p0bVar.d;
                    s1b s1bVar = p0bVar.w;
                    long j3 = s1bVar.V0;
                    playlistTopicId = s1bVar.getPlaylistTopicId();
                    return x2.m0(arrayList2, vh7Var, j3, true, null, playlistTopicId);
                }
                boolean Q2 = MediaController.x().Q(vh7Var);
                MediaController x3 = MediaController.x();
                if (Q2) {
                    arrayList = p0bVar.d;
                }
                x3.q0(arrayList, false);
                if (vh7Var.s4()) {
                    MediaController.x().i0(false);
                }
                return Q2;
            default:
                f1b f1bVar = (f1b) no9Var;
                byte b2 = f1bVar.d;
                s1b s1bVar2 = f1bVar.f;
                if (!vh7.d5(vh7Var.k) && !vh7Var.s4()) {
                    if (!vh7Var.U3()) {
                        return false;
                    }
                    MediaController x4 = MediaController.x();
                    ArrayList arrayList3 = s1bVar2.i1[b2].a;
                    long j4 = s1bVar2.V0;
                    playlistTopicId2 = s1bVar2.getPlaylistTopicId();
                    return x4.m0(arrayList3, vh7Var, j4, true, null, playlistTopicId2);
                }
                boolean Q3 = MediaController.x().Q(vh7Var);
                MediaController x5 = MediaController.x();
                if (Q3) {
                    arrayList = s1bVar2.i1[b2].a;
                }
                x5.q0(arrayList, false);
                return Q3;
        }
    }

    public ip4(no9 no9Var, Context context, krd krdVar, byte b) {
        super(0, krdVar, context);
        this.p0 = b;
        this.q0 = no9Var;
    }
}
