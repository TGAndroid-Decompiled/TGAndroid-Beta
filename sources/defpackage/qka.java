package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class qka extends oia {
    public final yma m0;

    public qka(yma ymaVar, Context context) {
        super(context);
        this.m0 = ymaVar;
    }

    @Override
    public final boolean d(a77 a77Var) {
        ArrayList arrayList;
        long playlistTopicId;
        yma ymaVar = this.m0;
        nma[] nmaVarArr = ymaVar.w1;
        if (!a77.Q4(a77Var.k) && !a77Var.g4()) {
            if (!a77Var.I3()) {
                return false;
            }
            MediaController z = MediaController.z();
            ArrayList arrayList2 = nmaVarArr[4].a;
            long j = ymaVar.f1;
            playlistTopicId = ymaVar.getPlaylistTopicId();
            return z.q0(arrayList2, a77Var, j, true, null, playlistTopicId);
        }
        boolean V = MediaController.z().V(a77Var);
        MediaController z2 = MediaController.z();
        if (V) {
            arrayList = nmaVarArr[4].a;
        } else {
            arrayList = null;
        }
        z2.u0(arrayList, false);
        return V;
    }
}
