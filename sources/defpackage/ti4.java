package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class ti4 extends uja {
    public final byte m0;
    public final tb9 n0;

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
        tb9 tb9Var = this.n0;
        switch (b) {
            case 0:
                zi4 zi4Var = ((ui4) tb9Var).w;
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
                bna bnaVar = (bna) tb9Var;
                if (!z77.Q4(z77Var.k) && !z77Var.g4()) {
                    if (!z77Var.I3()) {
                        return false;
                    }
                    MediaController z2 = MediaController.z();
                    ArrayList arrayList2 = bnaVar.d;
                    foa foaVar = bnaVar.w;
                    long j3 = foaVar.f1;
                    playlistTopicId = foaVar.getPlaylistTopicId();
                    return z2.q0(arrayList2, z77Var, j3, true, null, playlistTopicId);
                }
                boolean V2 = MediaController.z().V(z77Var);
                MediaController z3 = MediaController.z();
                if (V2) {
                    arrayList = bnaVar.d;
                }
                z3.u0(arrayList, false);
                if (z77Var.g4()) {
                    MediaController.z().m0(false);
                }
                return V2;
            default:
                sna snaVar = (sna) tb9Var;
                byte b2 = snaVar.d;
                foa foaVar2 = snaVar.f;
                if (!z77.Q4(z77Var.k) && !z77Var.g4()) {
                    if (!z77Var.I3()) {
                        return false;
                    }
                    MediaController z4 = MediaController.z();
                    ArrayList arrayList3 = foaVar2.w1[b2].a;
                    long j4 = foaVar2.f1;
                    playlistTopicId2 = foaVar2.getPlaylistTopicId();
                    return z4.q0(arrayList3, z77Var, j4, true, null, playlistTopicId2);
                }
                boolean V3 = MediaController.z().V(z77Var);
                MediaController z5 = MediaController.z();
                if (V3) {
                    arrayList = foaVar2.w1[b2].a;
                }
                z5.u0(arrayList, false);
                return V3;
        }
    }

    public ti4(tb9 tb9Var, Context context, atb atbVar, byte b) {
        super(0, atbVar, context);
        this.m0 = b;
        this.n0 = tb9Var;
    }
}
