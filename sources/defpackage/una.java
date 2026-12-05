package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class una extends qla {
    public final bqa m0;

    public una(bqa bqaVar, Context context) {
        super(context);
        this.m0 = bqaVar;
    }

    @Override
    public final boolean d(e97 e97Var) {
        ArrayList arrayList;
        long playlistTopicId;
        bqa bqaVar = this.m0;
        qpa[] qpaVarArr = bqaVar.w1;
        if (!e97.R4(e97Var.k) && !e97Var.h4()) {
            if (!e97Var.J3()) {
                return false;
            }
            MediaController z = MediaController.z();
            ArrayList arrayList2 = qpaVarArr[4].a;
            long j = bqaVar.f1;
            playlistTopicId = bqaVar.getPlaylistTopicId();
            return z.q0(arrayList2, e97Var, j, true, null, playlistTopicId);
        }
        boolean V = MediaController.z().V(e97Var);
        MediaController z2 = MediaController.z();
        if (V) {
            arrayList = qpaVarArr[4].a;
        } else {
            arrayList = null;
        }
        z2.u0(arrayList, false);
        return V;
    }
}
