package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
public abstract class n9b extends m9b {
    public final int w;
    public final cab x;

    public n9b(cab cabVar, Context context, int i, int i2, wg0 wg0Var) {
        super(context, i2, wg0Var, null);
        this.x = cabVar;
        this.w = i;
    }

    @Override
    public final void b(o9b o9bVar) {
        int i;
        cab cabVar = this.x;
        i = ((e) cabVar).classGuid;
        o9bVar.a(this.w, i, cabVar.a.stats_dc, new fq1(cabVar, this.r, (byte) 1));
    }

    @Override
    public final void c() {
        int i;
        if (this.r.c <= 0) {
            performClick();
            xg0 xg0Var = this.b;
            if (xg0Var.u0.H) {
                long selectedDate = xg0Var.getSelectedDate();
                o9b o9bVar = this.r;
                if (this.s == 4) {
                    o9bVar.e = new mya(o9bVar.d, selectedDate);
                    g(false);
                } else if (o9bVar.g == null) {
                } else {
                    cab cabVar = this.x;
                    cabVar.d0();
                    String str = this.r.g + "_" + selectedDate;
                    xl1 xl1Var = (xl1) cabVar.V.i(str);
                    if (xl1Var != null) {
                        this.r.e = xl1Var;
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
                    cabVar.Z = obj;
                    cabVar.T.getClass();
                    obj.a = RecyclerView.S(this);
                    xg0Var.u0.d(true, false);
                    int i2 = this.w;
                    int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_loadAsyncGraph, new fv8(this, str, obj, (byte) 23), null, null, 0, cabVar.a.stats_dc, 1, true);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i = ((e) cabVar).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i);
                }
            }
        }
    }

    @Override
    public final void f() {
        this.x.d0();
    }
}
