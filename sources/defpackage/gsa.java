package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class gsa extends fqa {
    public final kua m0;

    public gsa(kua kuaVar, Context context, k0c k0cVar) {
        super(0, k0cVar, context);
        this.m0 = kuaVar;
    }

    @Override
    public final boolean d(fc7 fc7Var) {
        ArrayList arrayList;
        long playlistTopicId;
        kua kuaVar = this.m0;
        zta[] ztaVarArr = kuaVar.f1;
        if (!fc7.b5(fc7Var.k) && !fc7Var.q4()) {
            if (!fc7Var.S3()) {
                return false;
            }
            MediaController y = MediaController.y();
            ArrayList arrayList2 = ztaVarArr[4].a;
            long j = kuaVar.S0;
            playlistTopicId = kuaVar.getPlaylistTopicId();
            return y.m0(arrayList2, fc7Var, j, true, null, playlistTopicId);
        }
        boolean Q = MediaController.y().Q(fc7Var);
        MediaController y2 = MediaController.y();
        if (Q) {
            arrayList = ztaVarArr[4].a;
        } else {
            arrayList = null;
        }
        y2.q0(arrayList, false);
        return Q;
    }
}
