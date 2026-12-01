package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class ti4 extends qja {
    public final byte m0;
    public final pb9 n0;

    public ti4(ui4 ui4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = ui4Var;
    }

    @Override
    public final boolean d(z77 z77Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        ArrayList arrayList = null;
        pb9 pb9Var = this.n0;
        switch (b) {
            case 0:
                zi4 zi4Var = ((ui4) pb9Var).w;
                if (!z77.Q4(z77Var.k) && !z77Var.g4()) {
                    if (!z77Var.I3()) {
                        return false;
                    }
                    String str = zi4Var.R;
                    long j = zi4Var.F;
                    long j2 = zi4Var.I;
                    sr6 sr6Var = new sr6(str, j, j2, j2, zi4Var.E);
                    sr6Var.g = zi4Var.O;
                    sr6Var.h = zi4Var.w;
                    sr6Var.f = zi4Var.P;
                    sr6Var.i = zi4Var.K;
                    return MediaController.z().q0(zi4Var.f, z77Var, 0L, true, sr6Var, 0L);
                }
                boolean V = MediaController.z().V(z77Var);
                MediaController z = MediaController.z();
                if (V) {
                    arrayList = zi4Var.f;
                }
                z.u0(arrayList, false);
                return V;
            case 1:
                yma ymaVar = (yma) pb9Var;
                if (!z77.Q4(z77Var.k) && !z77Var.g4()) {
                    if (!z77Var.I3()) {
                        return false;
                    }
                    MediaController z2 = MediaController.z();
                    ArrayList arrayList2 = ymaVar.d;
                    coa coaVar = ymaVar.w;
                    long j3 = coaVar.f1;
                    playlistTopicId = coaVar.getPlaylistTopicId();
                    return z2.q0(arrayList2, z77Var, j3, true, null, playlistTopicId);
                }
                boolean V2 = MediaController.z().V(z77Var);
                MediaController z3 = MediaController.z();
                if (V2) {
                    arrayList = ymaVar.d;
                }
                z3.u0(arrayList, false);
                if (z77Var.g4()) {
                    MediaController.z().m0(false);
                }
                return V2;
            default:
                pna pnaVar = (pna) pb9Var;
                byte b2 = pnaVar.d;
                coa coaVar2 = pnaVar.f;
                if (!z77.Q4(z77Var.k) && !z77Var.g4()) {
                    if (!z77Var.I3()) {
                        return false;
                    }
                    MediaController z4 = MediaController.z();
                    ArrayList arrayList3 = coaVar2.w1[b2].a;
                    long j4 = coaVar2.f1;
                    playlistTopicId2 = coaVar2.getPlaylistTopicId();
                    return z4.q0(arrayList3, z77Var, j4, true, null, playlistTopicId2);
                }
                boolean V3 = MediaController.z().V(z77Var);
                MediaController z5 = MediaController.z();
                if (V3) {
                    arrayList = coaVar2.w1[b2].a;
                }
                z5.u0(arrayList, false);
                return V3;
        }
    }

    public ti4(pb9 pb9Var, Context context, vsb vsbVar, byte b) {
        super(0, vsbVar, context);
        this.m0 = b;
        this.n0 = pb9Var;
    }
}
