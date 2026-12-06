package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class goa extends cma {
    public final oqa m0;

    public goa(oqa oqaVar, Context context, nvb nvbVar) {
        super(0, nvbVar, context);
        this.m0 = oqaVar;
    }

    @Override
    public final boolean d(k97 k97Var) {
        ArrayList arrayList;
        long playlistTopicId;
        oqa oqaVar = this.m0;
        dqa[] dqaVarArr = oqaVar.w1;
        if (!k97.R4(k97Var.k) && !k97Var.h4()) {
            if (!k97Var.J3()) {
                return false;
            }
            MediaController z = MediaController.z();
            ArrayList arrayList2 = dqaVarArr[4].a;
            long j = oqaVar.f1;
            playlistTopicId = oqaVar.getPlaylistTopicId();
            return z.q0(arrayList2, k97Var, j, true, null, playlistTopicId);
        }
        boolean V = MediaController.z().V(k97Var);
        MediaController z2 = MediaController.z();
        if (V) {
            arrayList = dqaVarArr[4].a;
        } else {
            arrayList = null;
        }
        z2.u0(arrayList, false);
        return V;
    }
}
