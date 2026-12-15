package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class dqa extends boa {
    public final nsa m0;

    public dqa(nsa nsaVar, Context context, rxb rxbVar) {
        super(0, rxbVar, context);
        this.m0 = nsaVar;
    }

    @Override
    public final boolean d(xa7 xa7Var) {
        ArrayList arrayList;
        long playlistTopicId;
        nsa nsaVar = this.m0;
        csa[] csaVarArr = nsaVar.w1;
        if (!xa7.T4(xa7Var.k) && !xa7Var.i4()) {
            if (!xa7Var.K3()) {
                return false;
            }
            MediaController y = MediaController.y();
            ArrayList arrayList2 = csaVarArr[4].a;
            long j = nsaVar.f1;
            playlistTopicId = nsaVar.getPlaylistTopicId();
            return y.m0(arrayList2, xa7Var, j, true, null, playlistTopicId);
        }
        boolean Q = MediaController.y().Q(xa7Var);
        MediaController y2 = MediaController.y();
        if (Q) {
            arrayList = csaVarArr[4].a;
        } else {
            arrayList = null;
        }
        y2.q0(arrayList, false);
        return Q;
    }
}
