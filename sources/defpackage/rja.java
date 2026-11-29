package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class rja extends pha {
    public final zla m0;

    public rja(zla zlaVar, Context context) {
        super(context);
        this.m0 = zlaVar;
    }

    @Override
    public final boolean d(s67 s67Var) {
        ArrayList arrayList;
        long playlistTopicId;
        zla zlaVar = this.m0;
        ola[] olaVarArr = zlaVar.w1;
        if (!s67.Q4(s67Var.k) && !s67Var.g4()) {
            if (!s67Var.I3()) {
                return false;
            }
            MediaController z = MediaController.z();
            ArrayList arrayList2 = olaVarArr[4].a;
            long j = zlaVar.f1;
            playlistTopicId = zlaVar.getPlaylistTopicId();
            return z.q0(arrayList2, s67Var, j, true, null, playlistTopicId);
        }
        boolean V = MediaController.z().V(s67Var);
        MediaController z2 = MediaController.z();
        if (V) {
            arrayList = olaVarArr[4].a;
        } else {
            arrayList = null;
        }
        z2.u0(arrayList, false);
        return V;
    }
}
