package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class gya extends fwa {
    public final m0b p0;

    public gya(m0b m0bVar, Context context, f6c f6cVar) {
        super(0, f6cVar, context);
        this.p0 = m0bVar;
    }

    @Override
    public final boolean d(ug7 ug7Var) {
        ArrayList arrayList;
        long playlistTopicId;
        m0b m0bVar = this.p0;
        b0b[] b0bVarArr = m0bVar.g1;
        if (!ug7.W4(ug7Var.k) && !ug7Var.l4()) {
            if (!ug7Var.N3()) {
                return false;
            }
            MediaController x = MediaController.x();
            ArrayList arrayList2 = b0bVarArr[4].a;
            long j = m0bVar.T0;
            playlistTopicId = m0bVar.getPlaylistTopicId();
            return x.m0(arrayList2, ug7Var, j, true, null, playlistTopicId);
        }
        boolean Q = MediaController.x().Q(ug7Var);
        MediaController x2 = MediaController.x();
        if (Q) {
            arrayList = b0bVarArr[4].a;
        } else {
            arrayList = null;
        }
        x2.q0(arrayList, false);
        return Q;
    }
}
