package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
public abstract class g6b extends f6b {
    public final int w;
    public final v6b x;

    public g6b(v6b v6bVar, Context context, int i, int i2, yf0 yf0Var) {
        super(context, i2, yf0Var, null);
        this.x = v6bVar;
        this.w = i;
    }

    @Override
    public final void b(h6b h6bVar) {
        int i;
        v6b v6bVar = this.x;
        i = ((e) v6bVar).classGuid;
        h6bVar.a(this.w, i, v6bVar.a.stats_dc, new jp1(v6bVar, this.r, (byte) 1));
    }

    @Override
    public final void c() {
        int i;
        if (this.r.c <= 0) {
            performClick();
            zf0 zf0Var = this.b;
            if (zf0Var.u0.H) {
                long selectedDate = zf0Var.getSelectedDate();
                h6b h6bVar = this.r;
                if (this.s == 4) {
                    h6bVar.e = new gva(h6bVar.d, selectedDate);
                    g(false);
                } else if (h6bVar.g == null) {
                } else {
                    v6b v6bVar = this.x;
                    v6bVar.b0();
                    String str = this.r.g + "_" + selectedDate;
                    cl1 cl1Var = (cl1) v6bVar.V.i(str);
                    if (cl1Var != null) {
                        this.r.e = cl1Var;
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
                    v6bVar.Z = obj;
                    v6bVar.T.getClass();
                    obj.a = RecyclerView.S(this);
                    zf0Var.u0.d(true, false);
                    int i2 = this.w;
                    int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_loadAsyncGraph, new cs8(this, str, obj, (byte) 21), null, null, 0, v6bVar.a.stats_dc, 1, true);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i = ((e) v6bVar).classGuid;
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
