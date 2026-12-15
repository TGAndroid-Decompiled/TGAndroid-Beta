package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class jqa extends hoa {
    public final tsa m0;

    public jqa(tsa tsaVar, Context context, cyb cybVar) {
        super(0, cybVar, context);
        this.m0 = tsaVar;
    }

    @Override
    public final boolean d(db7 db7Var) {
        ArrayList arrayList;
        long playlistTopicId;
        tsa tsaVar = this.m0;
        isa[] isaVarArr = tsaVar.w1;
        if (!db7.T4(db7Var.k) && !db7Var.i4()) {
            if (!db7Var.K3()) {
                return false;
            }
            MediaController y = MediaController.y();
            ArrayList arrayList2 = isaVarArr[4].a;
            long j = tsaVar.f1;
            playlistTopicId = tsaVar.getPlaylistTopicId();
            return y.m0(arrayList2, db7Var, j, true, null, playlistTopicId);
        }
        boolean Q = MediaController.y().Q(db7Var);
        MediaController y2 = MediaController.y();
        if (Q) {
            arrayList = isaVarArr[4].a;
        } else {
            arrayList = null;
        }
        y2.q0(arrayList, false);
        return Q;
    }
}
