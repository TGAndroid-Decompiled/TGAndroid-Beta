package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class gqa extends eoa {
    public final qsa m0;

    public gqa(qsa qsaVar, Context context, yxb yxbVar) {
        super(0, yxbVar, context);
        this.m0 = qsaVar;
    }

    @Override
    public final boolean d(ab7 ab7Var) {
        ArrayList arrayList;
        long playlistTopicId;
        qsa qsaVar = this.m0;
        fsa[] fsaVarArr = qsaVar.w1;
        if (!ab7.T4(ab7Var.k) && !ab7Var.i4()) {
            if (!ab7Var.K3()) {
                return false;
            }
            MediaController y = MediaController.y();
            ArrayList arrayList2 = fsaVarArr[4].a;
            long j = qsaVar.f1;
            playlistTopicId = qsaVar.getPlaylistTopicId();
            return y.m0(arrayList2, ab7Var, j, true, null, playlistTopicId);
        }
        boolean Q = MediaController.y().Q(ab7Var);
        MediaController y2 = MediaController.y();
        if (Q) {
            arrayList = fsaVarArr[4].a;
        } else {
            arrayList = null;
        }
        y2.q0(arrayList, false);
        return Q;
    }
}
