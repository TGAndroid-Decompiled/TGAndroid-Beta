package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
public abstract class gbb extends fbb {
    public final int w;
    public final vbb x;

    public gbb(vbb vbbVar, Context context, int i, int i2, wg0 wg0Var) {
        super(context, i2, wg0Var, null);
        this.x = vbbVar;
        this.w = i;
    }

    @Override
    public final void b(hbb hbbVar) {
        int i;
        vbb vbbVar = this.x;
        i = ((e) vbbVar).classGuid;
        hbbVar.a(this.w, i, vbbVar.a.stats_dc, new eq1(vbbVar, this.r, (byte) 1));
    }

    @Override
    public final void c() {
        int i;
        if (this.r.c <= 0) {
            performClick();
            xg0 xg0Var = this.b;
            if (xg0Var.u0.H) {
                long selectedDate = xg0Var.getSelectedDate();
                hbb hbbVar = this.r;
                if (this.s == 4) {
                    hbbVar.e = new c0b(hbbVar.d, selectedDate);
                    g(false);
                } else if (hbbVar.g == null) {
                } else {
                    vbb vbbVar = this.x;
                    vbbVar.d0();
                    String str = this.r.g + "_" + selectedDate;
                    am1 am1Var = (am1) vbbVar.V.i(str);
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
                    vbbVar.Z = obj;
                    vbbVar.T.getClass();
                    obj.a = RecyclerView.T(this);
                    xg0Var.u0.d(true, false);
                    int i2 = this.w;
                    int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_loadAsyncGraph, new kw8(this, str, obj, (byte) 23), null, null, 0, vbbVar.a.stats_dc, 1, true);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i = ((e) vbbVar).classGuid;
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
