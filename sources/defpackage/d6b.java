package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
public abstract class d6b extends c6b {
    public final int w;
    public final s6b x;

    public d6b(s6b s6bVar, Context context, int i, int i2, yf0 yf0Var) {
        super(context, i2, yf0Var, null);
        this.x = s6bVar;
        this.w = i;
    }

    @Override
    public final void b(e6b e6bVar) {
        int i;
        s6b s6bVar = this.x;
        i = ((e) s6bVar).classGuid;
        e6bVar.a(this.w, i, s6bVar.a.stats_dc, new jp1(s6bVar, this.r, (byte) 1));
    }

    @Override
    public final void c() {
        int i;
        if (this.r.c <= 0) {
            performClick();
            zf0 zf0Var = this.b;
            if (zf0Var.u0.H) {
                long selectedDate = zf0Var.getSelectedDate();
                e6b e6bVar = this.r;
                if (this.s == 4) {
                    e6bVar.e = new dva(e6bVar.d, selectedDate);
                    g(false);
                } else if (e6bVar.g == null) {
                } else {
                    s6b s6bVar = this.x;
                    s6bVar.b0();
                    String str = this.r.g + "_" + selectedDate;
                    cl1 cl1Var = (cl1) s6bVar.V.i(str);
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
                    s6bVar.Z = obj;
                    s6bVar.T.getClass();
                    obj.a = RecyclerView.S(this);
                    zf0Var.u0.d(true, false);
                    int i2 = this.w;
                    int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_loadAsyncGraph, new zr8(this, str, obj, (byte) 21), null, null, 0, s6bVar.a.stats_dc, 1, true);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i = ((e) s6bVar).classGuid;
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
