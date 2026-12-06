package defpackage;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
public final class qb7 extends v8b {
    public final rb7 w;

    public qb7(rb7 rb7Var, Context context, int i, rg0 rg0Var, nvb nvbVar) {
        super(context, i, rg0Var, nvbVar);
        this.w = rb7Var;
    }

    @Override
    public final void c() {
        int i;
        int i2;
        int i3;
        tb7 tb7Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            sg0 sg0Var = this.b;
            if (sg0Var.u0.H) {
                long selectedDate = sg0Var.getSelectedDate();
                x8b x8bVar = this.r;
                if (this.s == 4) {
                    x8bVar.e = new wxa(x8bVar.d, selectedDate);
                    g(false);
                } else if (x8bVar.g == null) {
                } else {
                    f();
                    String str = this.r.g + "_" + selectedDate;
                    vl1 vl1Var = (vl1) tb7Var.w.i(str);
                    if (vl1Var != null) {
                        this.r.e = vl1Var;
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
                    tb7Var.x = obj;
                    tb7Var.f.getClass();
                    obj.a = RecyclerView.S(this);
                    sg0Var.u0.d(true, false);
                    i = ((e) tb7Var).currentAccount;
                    int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tL_loadAsyncGraph, new ua5(this, str, obj, (byte) 15), null, null, 0, tb7Var.a.stats_dc, 1, true);
                    i2 = ((e) tb7Var).currentAccount;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i3 = ((e) tb7Var).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i3);
                }
            }
        }
    }

    @Override
    public final void f() {
        tb7 tb7Var = this.w.d;
        k9b k9bVar = tb7Var.x;
        if (k9bVar != null) {
            k9bVar.b = true;
        }
        int childCount = tb7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = tb7Var.f.getChildAt(i);
            if (childAt instanceof v8b) {
                ((v8b) childAt).b.u0.d(false, true);
            }
        }
    }
}
