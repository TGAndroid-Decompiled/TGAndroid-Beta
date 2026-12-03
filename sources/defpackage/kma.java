package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class kma extends jka {
    public final toa m0;

    public kma(toa toaVar, Context context) {
        super(context);
        this.m0 = toaVar;
    }

    @Override
    public final boolean d(s87 s87Var) {
        ArrayList arrayList;
        long playlistTopicId;
        toa toaVar = this.m0;
        ioa[] ioaVarArr = toaVar.w1;
        if (!s87.Q4(s87Var.k) && !s87Var.g4()) {
            if (!s87Var.I3()) {
                return false;
            }
            MediaController y = MediaController.y();
            ArrayList arrayList2 = ioaVarArr[4].a;
            long j = toaVar.f1;
            playlistTopicId = toaVar.getPlaylistTopicId();
            return y.p0(arrayList2, s87Var, j, true, null, playlistTopicId);
        }
        boolean U = MediaController.y().U(s87Var);
        MediaController y2 = MediaController.y();
        if (U) {
            arrayList = ioaVarArr[4].a;
        } else {
            arrayList = null;
        }
        y2.t0(arrayList, false);
        return U;
    }
}
