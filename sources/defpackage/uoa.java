package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class uoa extends rma {
    public final era m0;

    public uoa(era eraVar, Context context, ewb ewbVar) {
        super(0, ewbVar, context);
        this.m0 = eraVar;
    }

    @Override
    public final boolean d(ca7 ca7Var) {
        ArrayList arrayList;
        long playlistTopicId;
        era eraVar = this.m0;
        tqa[] tqaVarArr = eraVar.w1;
        if (!ca7.R4(ca7Var.k) && !ca7Var.h4()) {
            if (!ca7Var.J3()) {
                return false;
            }
            MediaController y = MediaController.y();
            ArrayList arrayList2 = tqaVarArr[4].a;
            long j = eraVar.f1;
            playlistTopicId = eraVar.getPlaylistTopicId();
            return y.n0(arrayList2, ca7Var, j, true, null, playlistTopicId);
        }
        boolean R = MediaController.y().R(ca7Var);
        MediaController y2 = MediaController.y();
        if (R) {
            arrayList = tqaVarArr[4].a;
        } else {
            arrayList = null;
        }
        y2.r0(arrayList, false);
        return R;
    }
}
