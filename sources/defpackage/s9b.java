package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
public abstract class s9b extends r9b {
    public final int w;
    public final hab x;

    public s9b(hab habVar, Context context, int i, int i2, wg0 wg0Var) {
        super(context, i2, wg0Var, null);
        this.x = habVar;
        this.w = i;
    }

    @Override
    public final void b(t9b t9bVar) {
        int i;
        hab habVar = this.x;
        i = ((e) habVar).classGuid;
        t9bVar.a(this.w, i, habVar.a.stats_dc, new iq1(habVar, this.r, (byte) 1));
    }

    @Override
    public final void c() {
        int i;
        if (this.r.c <= 0) {
            performClick();
            xg0 xg0Var = this.b;
            if (xg0Var.u0.H) {
                long selectedDate = xg0Var.getSelectedDate();
                t9b t9bVar = this.r;
                if (this.s == 4) {
                    t9bVar.e = new sya(t9bVar.d, selectedDate);
                    g(false);
                } else if (t9bVar.g == null) {
                } else {
                    hab habVar = this.x;
                    habVar.c0();
                    String str = this.r.g + "_" + selectedDate;
                    am1 am1Var = (am1) habVar.V.i(str);
                    if (am1Var != null) {
                        this.r.e = am1Var;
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
                    habVar.Z = obj;
                    habVar.T.getClass();
                    obj.a = RecyclerView.S(this);
                    xg0Var.u0.d(true, false);
                    int i2 = this.w;
                    int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_loadAsyncGraph, new ov8(this, str, obj, (byte) 23), null, null, 0, habVar.a.stats_dc, 1, true);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i = ((e) habVar).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i);
                }
            }
        }
    }

    @Override
    public final void f() {
        this.x.c0();
    }
}
