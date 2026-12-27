package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class oza extends nxa {
    public final s1b p0;

    public oza(s1b s1bVar, Context context, krd krdVar) {
        super(0, krdVar, context);
        this.p0 = s1bVar;
    }

    @Override
    public final boolean d(vh7 vh7Var) {
        ArrayList arrayList;
        long playlistTopicId;
        s1b s1bVar = this.p0;
        h1b[] h1bVarArr = s1bVar.i1;
        if (!vh7.d5(vh7Var.k) && !vh7Var.s4()) {
            if (!vh7Var.U3()) {
                return false;
            }
            MediaController x = MediaController.x();
            ArrayList arrayList2 = h1bVarArr[4].a;
            long j = s1bVar.V0;
            playlistTopicId = s1bVar.getPlaylistTopicId();
            return x.m0(arrayList2, vh7Var, j, true, null, playlistTopicId);
        }
        boolean Q = MediaController.x().Q(vh7Var);
        MediaController x2 = MediaController.x();
        if (Q) {
            arrayList = h1bVarArr[4].a;
        } else {
            arrayList = null;
        }
        x2.q0(arrayList, false);
        return Q;
    }
}
