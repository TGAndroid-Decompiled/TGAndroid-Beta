package defpackage;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
public final class id7 extends cbb {
    public final jd7 w;

    public id7(jd7 jd7Var, Context context, int i, wg0 wg0Var, yxb yxbVar) {
        super(context, i, wg0Var, yxbVar);
        this.w = jd7Var;
    }

    @Override
    public final void c() {
        int i;
        int i2;
        int i3;
        ld7 ld7Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            xg0 xg0Var = this.b;
            if (xg0Var.u0.H) {
                long selectedDate = xg0Var.getSelectedDate();
                ebb ebbVar = this.r;
                if (this.s == 4) {
                    ebbVar.e = new zza(ebbVar.d, selectedDate);
                    g(false);
                } else if (ebbVar.g == null) {
                } else {
                    f();
                    String str = this.r.g + "_" + selectedDate;
                    am1 am1Var = (am1) ld7Var.w.i(str);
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
                    ld7Var.x = obj;
                    ld7Var.f.getClass();
                    obj.a = RecyclerView.T(this);
                    xg0Var.u0.d(true, false);
                    i = ((e) ld7Var).currentAccount;
                    int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tL_loadAsyncGraph, new wc5(this, str, obj, (byte) 15), null, null, 0, ld7Var.a.stats_dc, 1, true);
                    i2 = ((e) ld7Var).currentAccount;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i3 = ((e) ld7Var).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i3);
                }
            }
        }
    }

    @Override
    public final void f() {
        ld7 ld7Var = this.w.d;
        rbb rbbVar = ld7Var.x;
        if (rbbVar != null) {
            rbbVar.b = true;
        }
        int childCount = ld7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ld7Var.f.getChildAt(i);
            if (childAt instanceof cbb) {
                ((cbb) childAt).b.u0.d(false, true);
            }
        }
    }
}
