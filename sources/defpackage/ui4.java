package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class ui4 extends tja {
    public final byte m0;
    public final sb9 n0;

    public ui4(vi4 vi4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = vi4Var;
    }

    @Override
    public final boolean d(a87 a87Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        ArrayList arrayList = null;
        sb9 sb9Var = this.n0;
        switch (b) {
            case 0:
                aj4 aj4Var = ((vi4) sb9Var).w;
                if (!a87.Q4(a87Var.k) && !a87Var.g4()) {
                    if (!a87Var.I3()) {
                        return false;
                    }
                    String str = aj4Var.R;
                    long j = aj4Var.F;
                    long j2 = aj4Var.I;
                    tr6 tr6Var = new tr6(str, j, j2, j2, aj4Var.E);
                    tr6Var.g = aj4Var.O;
                    tr6Var.h = aj4Var.w;
                    tr6Var.f = aj4Var.P;
                    tr6Var.i = aj4Var.K;
                    return MediaController.z().q0(aj4Var.f, a87Var, 0L, true, tr6Var, 0L);
                }
                boolean V = MediaController.z().V(a87Var);
                MediaController z = MediaController.z();
                if (V) {
                    arrayList = aj4Var.f;
                }
                z.u0(arrayList, false);
                return V;
            case 1:
                bna bnaVar = (bna) sb9Var;
                if (!a87.Q4(a87Var.k) && !a87Var.g4()) {
                    if (!a87Var.I3()) {
                        return false;
                    }
                    MediaController z2 = MediaController.z();
                    ArrayList arrayList2 = bnaVar.d;
                    eoa eoaVar = bnaVar.w;
                    long j3 = eoaVar.f1;
                    playlistTopicId = eoaVar.getPlaylistTopicId();
                    return z2.q0(arrayList2, a87Var, j3, true, null, playlistTopicId);
                }
                boolean V2 = MediaController.z().V(a87Var);
                MediaController z3 = MediaController.z();
                if (V2) {
                    arrayList = bnaVar.d;
                }
                z3.u0(arrayList, false);
                if (a87Var.g4()) {
                    MediaController.z().m0(false);
                }
                return V2;
            default:
                rna rnaVar = (rna) sb9Var;
                byte b2 = rnaVar.d;
                eoa eoaVar2 = rnaVar.f;
                if (!a87.Q4(a87Var.k) && !a87Var.g4()) {
                    if (!a87Var.I3()) {
                        return false;
                    }
                    MediaController z4 = MediaController.z();
                    ArrayList arrayList3 = eoaVar2.w1[b2].a;
                    long j4 = eoaVar2.f1;
                    playlistTopicId2 = eoaVar2.getPlaylistTopicId();
                    return z4.q0(arrayList3, a87Var, j4, true, null, playlistTopicId2);
                }
                boolean V3 = MediaController.z().V(a87Var);
                MediaController z5 = MediaController.z();
                if (V3) {
                    arrayList = eoaVar2.w1[b2].a;
                }
                z5.u0(arrayList, false);
                return V3;
        }
    }

    public ui4(sb9 sb9Var, Context context, ysb ysbVar, byte b) {
        super(0, ysbVar, context);
        this.m0 = b;
        this.n0 = sb9Var;
    }
}
