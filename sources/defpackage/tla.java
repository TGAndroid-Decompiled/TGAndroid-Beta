package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class tla extends qja {
    public final coa m0;

    public tla(coa coaVar, Context context) {
        super(context);
        this.m0 = coaVar;
    }

    @Override
    public final boolean d(z77 z77Var) {
        ArrayList arrayList;
        long playlistTopicId;
        coa coaVar = this.m0;
        rna[] rnaVarArr = coaVar.w1;
        if (!z77.Q4(z77Var.k) && !z77Var.g4()) {
            if (!z77Var.I3()) {
                return false;
            }
            MediaController z = MediaController.z();
            ArrayList arrayList2 = rnaVarArr[4].a;
            long j = coaVar.f1;
            playlistTopicId = coaVar.getPlaylistTopicId();
            return z.q0(arrayList2, z77Var, j, true, null, playlistTopicId);
        }
        boolean V = MediaController.z().V(z77Var);
        MediaController z2 = MediaController.z();
        if (V) {
            arrayList = rnaVarArr[4].a;
        } else {
            arrayList = null;
        }
        z2.u0(arrayList, false);
        return V;
    }
}
