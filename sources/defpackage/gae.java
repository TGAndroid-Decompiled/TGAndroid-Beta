package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class gae extends fp9 {
    public final nae a;

    public gae(nae naeVar) {
        this.a = naeVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        fp9 fp9Var = this.a.H;
        if (fp9Var != null) {
            fp9Var.a(recyclerView, i);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        nae naeVar = this.a;
        mae maeVar = naeVar.s;
        dae daeVar = naeVar.n;
        fp9 fp9Var = naeVar.H;
        if (fp9Var != null) {
            fp9Var.b(daeVar, i, i2);
        }
        if (i2 > 0 && daeVar.getAdapter() == maeVar && naeVar.N && !maeVar.r && !maeVar.s) {
            if (naeVar.r.M0() >= ((maeVar.x + 1) - ((maeVar.w + 1) * 10)) - 1) {
                nae naeVar2 = maeVar.y;
                if (naeVar2.N && !maeVar.r && !maeVar.s) {
                    maeVar.r = true;
                    ?? tLMethod = new TLMethod();
                    tLMethod.offset = maeVar.n.size();
                    tLMethod.limit = 40;
                    ConnectionsManager.getInstance(naeVar2.a).sendRequest(tLMethod, new sja(maeVar, (byte) 17));
                }
            }
        }
    }
}
