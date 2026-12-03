package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class mma extends kka {
    public final uoa m0;

    public mma(uoa uoaVar, Context context) {
        super(context);
        this.m0 = uoaVar;
    }

    @Override
    public final boolean d(u87 u87Var) {
        ArrayList arrayList;
        long playlistTopicId;
        uoa uoaVar = this.m0;
        joa[] joaVarArr = uoaVar.w1;
        if (!u87.R4(u87Var.k) && !u87Var.h4()) {
            if (!u87Var.J3()) {
                return false;
            }
            MediaController z = MediaController.z();
            ArrayList arrayList2 = joaVarArr[4].a;
            long j = uoaVar.f1;
            playlistTopicId = uoaVar.getPlaylistTopicId();
            return z.q0(arrayList2, u87Var, j, true, null, playlistTopicId);
        }
        boolean V = MediaController.z().V(u87Var);
        MediaController z2 = MediaController.z();
        if (V) {
            arrayList = joaVarArr[4].a;
        } else {
            arrayList = null;
        }
        z2.u0(arrayList, false);
        return V;
    }
}
