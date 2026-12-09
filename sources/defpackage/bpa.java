package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class bpa extends yma {
    public final kra m0;

    public bpa(kra kraVar, Context context, iwb iwbVar) {
        super(0, iwbVar, context);
        this.m0 = kraVar;
    }

    @Override
    public final boolean d(pa7 pa7Var) {
        ArrayList arrayList;
        long playlistTopicId;
        kra kraVar = this.m0;
        zqa[] zqaVarArr = kraVar.w1;
        if (!pa7.R4(pa7Var.k) && !pa7Var.h4()) {
            if (!pa7Var.J3()) {
                return false;
            }
            MediaController z = MediaController.z();
            ArrayList arrayList2 = zqaVarArr[4].a;
            long j = kraVar.f1;
            playlistTopicId = kraVar.getPlaylistTopicId();
            return z.q0(arrayList2, pa7Var, j, true, null, playlistTopicId);
        }
        boolean V = MediaController.z().V(pa7Var);
        MediaController z2 = MediaController.z();
        if (V) {
            arrayList = zqaVarArr[4].a;
        } else {
            arrayList = null;
        }
        z2.u0(arrayList, false);
        return V;
    }
}
