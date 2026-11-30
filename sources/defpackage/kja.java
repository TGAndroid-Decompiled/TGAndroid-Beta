package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class kja extends iha {
    public final sla m0;

    public kja(sla slaVar, Context context) {
        super(context);
        this.m0 = slaVar;
    }

    @Override
    public final boolean d(y57 y57Var) {
        ArrayList arrayList;
        long playlistTopicId;
        sla slaVar = this.m0;
        hla[] hlaVarArr = slaVar.w1;
        if (!y57.Q4(y57Var.k) && !y57Var.g4()) {
            if (!y57Var.I3()) {
                return false;
            }
            MediaController z = MediaController.z();
            ArrayList arrayList2 = hlaVarArr[4].a;
            long j = slaVar.f1;
            playlistTopicId = slaVar.getPlaylistTopicId();
            return z.r0(arrayList2, y57Var, j, true, null, playlistTopicId);
        }
        boolean W = MediaController.z().W(y57Var);
        MediaController z2 = MediaController.z();
        if (W) {
            arrayList = hlaVarArr[4].a;
        } else {
            arrayList = null;
        }
        z2.v0(arrayList, false);
        return W;
    }
}
