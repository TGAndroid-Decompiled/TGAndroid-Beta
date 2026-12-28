package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class pl4 extends dna {
    public final byte p0;
    public final Object q0;

    public pl4(ql4 ql4Var, Context context) {
        super(1, null, context);
        this.p0 = (byte) 0;
        this.q0 = ql4Var;
    }

    @Override
    public final boolean d(xa7 xa7Var) {
        long playlistTopicId;
        long playlistTopicId2;
        long playlistTopicId3;
        byte b = this.p0;
        ArrayList arrayList = null;
        Object obj = this.q0;
        switch (b) {
            case 0:
                ul4 ul4Var = ((ql4) obj).w;
                if (!xa7.e5(xa7Var.k) && !xa7Var.t4()) {
                    if (!xa7Var.V3()) {
                        return false;
                    }
                    String str = ul4Var.U;
                    long j = ul4Var.I;
                    long j2 = ul4Var.L;
                    vu6 vu6Var = new vu6(str, j, j2, j2, ul4Var.H);
                    vu6Var.g = ul4Var.R;
                    vu6Var.h = ul4Var.w;
                    vu6Var.f = ul4Var.S;
                    vu6Var.i = ul4Var.N;
                    return MediaController.x().m0(ul4Var.f, xa7Var, 0L, true, vu6Var, 0L);
                }
                boolean Q = MediaController.x().Q(xa7Var);
                MediaController x = MediaController.x();
                if (Q) {
                    arrayList = ul4Var.f;
                }
                x.q0(arrayList, false);
                return Q;
            case 1:
                uqa uqaVar = (uqa) obj;
                kqa[] kqaVarArr = uqaVar.i1;
                if (!xa7.e5(xa7Var.k) && !xa7Var.t4()) {
                    if (!xa7Var.V3()) {
                        return false;
                    }
                    MediaController x2 = MediaController.x();
                    ArrayList arrayList2 = kqaVarArr[4].a;
                    long j3 = uqaVar.V0;
                    playlistTopicId = uqaVar.getPlaylistTopicId();
                    return x2.m0(arrayList2, xa7Var, j3, true, null, playlistTopicId);
                }
                boolean Q2 = MediaController.x().Q(xa7Var);
                MediaController x3 = MediaController.x();
                if (Q2) {
                    arrayList = kqaVarArr[4].a;
                }
                x3.q0(arrayList, false);
                return Q2;
            case 2:
                tpa tpaVar = (tpa) obj;
                if (!xa7.e5(xa7Var.k) && !xa7Var.t4()) {
                    if (!xa7Var.V3()) {
                        return false;
                    }
                    MediaController x4 = MediaController.x();
                    ArrayList arrayList3 = tpaVar.d;
                    uqa uqaVar2 = tpaVar.w;
                    long j4 = uqaVar2.V0;
                    playlistTopicId2 = uqaVar2.getPlaylistTopicId();
                    return x4.m0(arrayList3, xa7Var, j4, true, null, playlistTopicId2);
                }
                boolean Q3 = MediaController.x().Q(xa7Var);
                MediaController x5 = MediaController.x();
                if (Q3) {
                    arrayList = tpaVar.d;
                }
                x5.q0(arrayList, false);
                if (xa7Var.t4()) {
                    MediaController.x().i0(false);
                }
                return Q3;
            default:
                iqa iqaVar = (iqa) obj;
                byte b2 = iqaVar.d;
                uqa uqaVar3 = iqaVar.f;
                if (!xa7.e5(xa7Var.k) && !xa7Var.t4()) {
                    if (!xa7Var.V3()) {
                        return false;
                    }
                    MediaController x6 = MediaController.x();
                    ArrayList arrayList4 = uqaVar3.i1[b2].a;
                    long j5 = uqaVar3.V0;
                    playlistTopicId3 = uqaVar3.getPlaylistTopicId();
                    return x6.m0(arrayList4, xa7Var, j5, true, null, playlistTopicId3);
                }
                boolean Q4 = MediaController.x().Q(xa7Var);
                MediaController x7 = MediaController.x();
                if (Q4) {
                    arrayList = uqaVar3.i1[b2].a;
                }
                x7.q0(arrayList, false);
                return Q4;
        }
    }

    public pl4(Object obj, Context context, wie wieVar, byte b) {
        super(0, wieVar, context);
        this.p0 = b;
        this.q0 = obj;
    }
}
