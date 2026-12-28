package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public abstract class l9b extends k9b {
    public final int w;
    public final z9b x;

    public l9b(z9b z9bVar, Context context, int i, int i2, mh0 mh0Var) {
        super(context, i2, mh0Var, null);
        this.x = z9bVar;
        this.w = i;
    }

    @Override
    public final void b(m9b m9bVar) {
        int i;
        z9b z9bVar = this.x;
        i = ((e) z9bVar).classGuid;
        m9bVar.a(this.w, i, z9bVar.a.stats_dc, new hq1(z9bVar, this.r, (byte) 1));
    }

    @Override
    public final void c() {
        int i;
        if (this.r.c <= 0) {
            performClick();
            nh0 nh0Var = this.b;
            if (nh0Var.x0.K) {
                long selectedDate = nh0Var.getSelectedDate();
                m9b m9bVar = this.r;
                if (this.s == 4) {
                    m9bVar.e = new kya(m9bVar.d, selectedDate);
                    g(false);
                } else if (m9bVar.g == null) {
                } else {
                    z9b z9bVar = this.x;
                    z9bVar.k0();
                    String str = this.r.g + "_" + selectedDate;
                    dm1 dm1Var = (dm1) z9bVar.Y.j(str);
                    if (dm1Var != null) {
                        this.r.e = dm1Var;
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
                    z9bVar.c0 = obj;
                    z9bVar.W.getClass();
                    obj.a = RecyclerView.U(this);
                    nh0Var.x0.d(true, false);
                    int i2 = this.w;
                    int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new zv8(this, str, obj, (byte) 22), null, null, 0, z9bVar.a.stats_dc, 1, true);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i = ((e) z9bVar).classGuid;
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
