package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class pk4 extends fqa {
    public final byte m0;
    public final ai9 n0;

    public pk4(qk4 qk4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = qk4Var;
    }

    @Override
    public final boolean d(fc7 fc7Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        ArrayList arrayList = null;
        ai9 ai9Var = this.n0;
        switch (b) {
            case 0:
                vk4 vk4Var = ((qk4) ai9Var).w;
                if (!fc7.b5(fc7Var.k) && !fc7Var.q4()) {
                    if (!fc7Var.S3()) {
                        return false;
                    }
                    String str = vk4Var.R;
                    long j = vk4Var.F;
                    long j2 = vk4Var.I;
                    yv6 yv6Var = new yv6(str, j, j2, j2, vk4Var.E);
                    yv6Var.g = vk4Var.O;
                    yv6Var.h = vk4Var.w;
                    yv6Var.f = vk4Var.P;
                    yv6Var.i = vk4Var.K;
                    return MediaController.y().m0(vk4Var.f, fc7Var, 0L, true, yv6Var, 0L);
                }
                boolean Q = MediaController.y().Q(fc7Var);
                MediaController y = MediaController.y();
                if (Q) {
                    arrayList = vk4Var.f;
                }
                y.q0(arrayList, false);
                return Q;
            case 1:
                hta htaVar = (hta) ai9Var;
                if (!fc7.b5(fc7Var.k) && !fc7Var.q4()) {
                    if (!fc7Var.S3()) {
                        return false;
                    }
                    MediaController y2 = MediaController.y();
                    ArrayList arrayList2 = htaVar.d;
                    kua kuaVar = htaVar.w;
                    long j3 = kuaVar.S0;
                    playlistTopicId = kuaVar.getPlaylistTopicId();
                    return y2.m0(arrayList2, fc7Var, j3, true, null, playlistTopicId);
                }
                boolean Q2 = MediaController.y().Q(fc7Var);
                MediaController y3 = MediaController.y();
                if (Q2) {
                    arrayList = htaVar.d;
                }
                y3.q0(arrayList, false);
                if (fc7Var.q4()) {
                    MediaController.y().i0(false);
                }
                return Q2;
            default:
                xta xtaVar = (xta) ai9Var;
                byte b2 = xtaVar.d;
                kua kuaVar2 = xtaVar.f;
                if (!fc7.b5(fc7Var.k) && !fc7Var.q4()) {
                    if (!fc7Var.S3()) {
                        return false;
                    }
                    MediaController y4 = MediaController.y();
                    ArrayList arrayList3 = kuaVar2.f1[b2].a;
                    long j4 = kuaVar2.S0;
                    playlistTopicId2 = kuaVar2.getPlaylistTopicId();
                    return y4.m0(arrayList3, fc7Var, j4, true, null, playlistTopicId2);
                }
                boolean Q3 = MediaController.y().Q(fc7Var);
                MediaController y5 = MediaController.y();
                if (Q3) {
                    arrayList = kuaVar2.f1[b2].a;
                }
                y5.q0(arrayList, false);
                return Q3;
        }
    }

    public pk4(ai9 ai9Var, Context context, k0c k0cVar, byte b) {
        super(0, k0cVar, context);
        this.m0 = b;
        this.n0 = ai9Var;
    }
}
