package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public abstract class ebb extends dbb {
    public final int w;
    public final sbb x;

    public ebb(sbb sbbVar, Context context, int i, int i2, mh0 mh0Var) {
        super(context, i2, mh0Var, null);
        this.x = sbbVar;
        this.w = i;
    }

    @Override
    public final void b(fbb fbbVar) {
        int i;
        sbb sbbVar = this.x;
        i = ((e) sbbVar).classGuid;
        fbbVar.a(this.w, i, sbbVar.a.stats_dc, new jq1(sbbVar, this.r, (byte) 1));
    }

    @Override
    public final void c() {
        int i;
        if (this.r.c <= 0) {
            performClick();
            nh0 nh0Var = this.b;
            if (nh0Var.x0.K) {
                long selectedDate = nh0Var.getSelectedDate();
                fbb fbbVar = this.r;
                if (this.s == 4) {
                    fbbVar.e = new f0b(fbbVar.d, selectedDate);
                    g(false);
                } else if (fbbVar.g == null) {
                } else {
                    sbb sbbVar = this.x;
                    sbbVar.k0();
                    String str = this.r.g + "_" + selectedDate;
                    em1 em1Var = (em1) sbbVar.Y.j(str);
                    if (em1Var != null) {
                        this.r.e = em1Var;
                        g(false);
                        return;
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.token = this.r.g;
                    if (selectedDate != 0) {
                        tLMethod.x = selectedDate;
                        tLMethod.flags |= 1;
                    }
                    ?? obj = new Object();
                    sbbVar.c0 = obj;
                    sbbVar.W.getClass();
                    obj.a = RecyclerView.U(this);
                    nh0Var.x0.d(true, false);
                    int i2 = this.w;
                    int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new pc8(this, str, (Object) obj, (byte) 25), null, null, 0, sbbVar.a.stats_dc, 1, true);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i = ((e) sbbVar).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i);
                }
            }
        }
    }

    @Override
    public final void f() {
        this.x.k0();
    }
}
