package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class hqa extends foa {
    public final rsa m0;

    public hqa(rsa rsaVar, Context context, ayb aybVar) {
        super(0, aybVar, context);
        this.m0 = rsaVar;
    }

    @Override
    public final boolean d(bb7 bb7Var) {
        ArrayList arrayList;
        long playlistTopicId;
        rsa rsaVar = this.m0;
        gsa[] gsaVarArr = rsaVar.w1;
        if (!bb7.T4(bb7Var.k) && !bb7Var.i4()) {
            if (!bb7Var.K3()) {
                return false;
            }
            MediaController y = MediaController.y();
            ArrayList arrayList2 = gsaVarArr[4].a;
            long j = rsaVar.f1;
            playlistTopicId = rsaVar.getPlaylistTopicId();
            return y.m0(arrayList2, bb7Var, j, true, null, playlistTopicId);
        }
        boolean Q = MediaController.y().Q(bb7Var);
        MediaController y2 = MediaController.y();
        if (Q) {
            arrayList = gsaVarArr[4].a;
        } else {
            arrayList = null;
        }
        y2.q0(arrayList, false);
        return Q;
    }
}
