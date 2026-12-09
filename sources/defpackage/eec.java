package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
public final class eec extends a4a {
    public final pec f;

    public eec(pec pecVar, Context context, iwb iwbVar) {
        super(context, 14.0f, iwbVar);
        this.f = pecVar;
    }

    @Override
    public final void a(String str) {
        mdb mdbVar = this.f.w;
        ldb ldbVar = mdbVar.T;
        int i = mdbVar.c;
        if (mdbVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(mdbVar.O, true);
            mdbVar.O = 0;
        }
        if (mdbVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(mdbVar.P, true);
            mdbVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            mdbVar.S = null;
            mdbVar.G.clear();
            mdbVar.J.clear();
            mdbVar.F.clear();
            mdbVar.e.b(false);
            mdbVar.f();
        } else {
            mdbVar.S = str.toLowerCase();
        }
        bm.r(ldbVar);
        bm.g3(ldbVar, 300L);
    }
}
