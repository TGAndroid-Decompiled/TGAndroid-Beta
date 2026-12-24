package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_stats_loadAsyncGraph;
import org.telegram.ui.ActionBar.e;
public abstract class adb extends zcb {
    public final int w;
    public final pdb x;

    public adb(pdb pdbVar, Context context, int i, int i2, wg0 wg0Var) {
        super(context, i2, wg0Var, null);
        this.x = pdbVar;
        this.w = i;
    }

    @Override
    public final void b(bdb bdbVar) {
        int i;
        pdb pdbVar = this.x;
        i = ((e) pdbVar).classGuid;
        bdbVar.a(this.w, i, pdbVar.a.stats_dc, new bq1(pdbVar, this.r, (byte) 1));
    }

    @Override
    public final void c() {
        int i;
        if (this.r.c <= 0) {
            performClick();
            xg0 xg0Var = this.b;
            if (xg0Var.u0.H) {
                long selectedDate = xg0Var.getSelectedDate();
                bdb bdbVar = this.r;
                if (this.s == 4) {
                    bdbVar.e = new y1b(bdbVar.d, selectedDate);
                    g(false);
                } else if (bdbVar.g == null) {
                } else {
                    pdb pdbVar = this.x;
                    pdbVar.c0();
                    String str = this.r.g + "_" + selectedDate;
                    xl1 xl1Var = (xl1) pdbVar.V.i(str);
                    if (xl1Var != null) {
                        this.r.e = xl1Var;
                        g(false);
                        return;
                    }
                    TLMethod_stats_loadAsyncGraph tLMethod_stats_loadAsyncGraph = new TLMethod_stats_loadAsyncGraph();
                    tLMethod_stats_loadAsyncGraph.token = this.r.g;
                    if (selectedDate != 0) {
                        tLMethod_stats_loadAsyncGraph.x = selectedDate;
                        tLMethod_stats_loadAsyncGraph.flags |= 1;
                    }
                    ?? obj = new Object();
                    pdbVar.Z = obj;
                    pdbVar.T.getClass();
                    obj.a = RecyclerView.U(this);
                    xg0Var.u0.d(true, false);
                    int i2 = this.w;
                    int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tLMethod_stats_loadAsyncGraph, new lc8(this, str, (Object) obj, (byte) 26), null, null, 0, pdbVar.a.stats_dc, 1, true);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i = ((e) pdbVar).classGuid;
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
