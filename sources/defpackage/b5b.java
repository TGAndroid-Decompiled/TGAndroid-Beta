package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
public abstract class b5b extends a5b {
    public final int w;
    public final q5b x;

    public b5b(q5b q5bVar, Context context, int i, int i2, of0 of0Var) {
        super(context, i2, of0Var, null);
        this.x = q5bVar;
        this.w = i;
    }

    @Override
    public final void b(c5b c5bVar) {
        int i;
        q5b q5bVar = this.x;
        i = ((e) q5bVar).classGuid;
        c5bVar.a(this.w, i, q5bVar.a.stats_dc, new xo1(q5bVar, this.r, (byte) 1));
    }

    @Override
    public final void c() {
        int i;
        if (this.r.c <= 0) {
            performClick();
            pf0 pf0Var = this.b;
            if (pf0Var.u0.H) {
                long selectedDate = pf0Var.getSelectedDate();
                c5b c5bVar = this.r;
                if (this.s == 4) {
                    c5bVar.e = new cua(c5bVar.d, selectedDate);
                    g(false);
                } else if (c5bVar.g == null) {
                } else {
                    q5b q5bVar = this.x;
                    q5bVar.b0();
                    String str = this.r.g + "_" + selectedDate;
                    qk1 qk1Var = (qk1) q5bVar.V.f(str);
                    if (qk1Var != null) {
                        this.r.e = qk1Var;
                        g(false);
                        return;
                    }
                    TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
                    tL_loadAsyncGraph.token = this.r.g;
                    if (selectedDate != 0) {
                        tL_loadAsyncGraph.x = selectedDate;
                        tL_loadAsyncGraph.flags |= 1;
                    }
                    ?? obj = new Object();
                    q5bVar.Z = obj;
                    q5bVar.T.getClass();
                    obj.a = RecyclerView.S(this);
                    pf0Var.u0.d(true, false);
                    int i2 = this.w;
                    int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_loadAsyncGraph, new yq8(this, str, obj, (byte) 21), null, null, 0, q5bVar.a.stats_dc, 1, true);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i = ((e) q5bVar).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i);
                }
            }
        }
    }

    @Override
    public final void f() {
        this.x.b0();
    }
}
