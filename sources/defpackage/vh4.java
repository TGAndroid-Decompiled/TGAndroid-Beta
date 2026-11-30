package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class vh4 extends oia {
    public final byte m0;
    public final qa9 n0;

    public vh4(wh4 wh4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = wh4Var;
    }

    @Override
    public final boolean d(a77 a77Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        ArrayList arrayList = null;
        qa9 qa9Var = this.n0;
        switch (b) {
            case 0:
                ci4 ci4Var = ((wh4) qa9Var).w;
                if (!a77.Q4(a77Var.k) && !a77Var.g4()) {
                    if (!a77Var.I3()) {
                        return false;
                    }
                    String str = ci4Var.R;
                    long j = ci4Var.F;
                    long j2 = ci4Var.I;
                    vq6 vq6Var = new vq6(str, j, j2, j2, ci4Var.E);
                    vq6Var.g = ci4Var.O;
                    vq6Var.h = ci4Var.w;
                    vq6Var.f = ci4Var.P;
                    vq6Var.i = ci4Var.K;
                    return MediaController.z().q0(ci4Var.f, a77Var, 0L, true, vq6Var, 0L);
                }
                boolean V = MediaController.z().V(a77Var);
                MediaController z = MediaController.z();
                if (V) {
                    arrayList = ci4Var.f;
                }
                z.u0(arrayList, false);
                return V;
            case 1:
                vla vlaVar = (vla) qa9Var;
                if (!a77.Q4(a77Var.k) && !a77Var.g4()) {
                    if (!a77Var.I3()) {
                        return false;
                    }
                    MediaController z2 = MediaController.z();
                    ArrayList arrayList2 = vlaVar.d;
                    yma ymaVar = vlaVar.w;
                    long j3 = ymaVar.f1;
                    playlistTopicId = ymaVar.getPlaylistTopicId();
                    return z2.q0(arrayList2, a77Var, j3, true, null, playlistTopicId);
                }
                boolean V2 = MediaController.z().V(a77Var);
                MediaController z3 = MediaController.z();
                if (V2) {
                    arrayList = vlaVar.d;
                }
                z3.u0(arrayList, false);
                if (a77Var.g4()) {
                    MediaController.z().m0(false);
                }
                return V2;
            default:
                lma lmaVar = (lma) qa9Var;
                byte b2 = lmaVar.d;
                yma ymaVar2 = lmaVar.f;
                if (!a77.Q4(a77Var.k) && !a77Var.g4()) {
                    if (!a77Var.I3()) {
                        return false;
                    }
                    MediaController z4 = MediaController.z();
                    ArrayList arrayList3 = ymaVar2.w1[b2].a;
                    long j4 = ymaVar2.f1;
                    playlistTopicId2 = ymaVar2.getPlaylistTopicId();
                    return z4.q0(arrayList3, a77Var, j4, true, null, playlistTopicId2);
                }
                boolean V3 = MediaController.z().V(a77Var);
                MediaController z5 = MediaController.z();
                if (V3) {
                    arrayList = ymaVar2.w1[b2].a;
                }
                z5.u0(arrayList, false);
                return V3;
        }
    }

    public vh4(qa9 qa9Var, Context context, trb trbVar, byte b) {
        super(0, trbVar, context);
        this.m0 = b;
        this.n0 = qa9Var;
    }
}
