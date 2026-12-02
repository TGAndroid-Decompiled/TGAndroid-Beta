package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class lma extends kka {
    public final uoa m0;

    public lma(uoa uoaVar, Context context) {
        super(context);
        this.m0 = uoaVar;
    }

    @Override
    public final boolean d(t87 t87Var) {
        ArrayList arrayList;
        long playlistTopicId;
        uoa uoaVar = this.m0;
        joa[] joaVarArr = uoaVar.w1;
        if (!t87.Q4(t87Var.k) && !t87Var.g4()) {
            if (!t87Var.I3()) {
                return false;
            }
            MediaController y = MediaController.y();
            ArrayList arrayList2 = joaVarArr[4].a;
            long j = uoaVar.f1;
            playlistTopicId = uoaVar.getPlaylistTopicId();
            return y.p0(arrayList2, t87Var, j, true, null, playlistTopicId);
        }
        boolean U = MediaController.y().U(t87Var);
        MediaController y2 = MediaController.y();
        if (U) {
            arrayList = joaVarArr[4].a;
        } else {
            arrayList = null;
        }
        y2.t0(arrayList, false);
        return U;
    }
}
