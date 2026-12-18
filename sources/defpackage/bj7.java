package defpackage;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
public final class bj7 extends yib {
    public final cj7 w;

    public bj7(cj7 cj7Var, Context context, int i, hh0 hh0Var, f6c f6cVar) {
        super(context, i, hh0Var, f6cVar);
        this.w = cj7Var;
    }

    @Override
    public final void c() {
        int i;
        int i2;
        int i3;
        ej7 ej7Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            ih0 ih0Var = this.b;
            if (ih0Var.x0.K) {
                long selectedDate = ih0Var.getSelectedDate();
                ajb ajbVar = this.r;
                if (this.s == 4) {
                    ajbVar.e = new w7b(ajbVar.d, selectedDate);
                    g(false);
                } else if (ajbVar.g == null) {
                } else {
                    f();
                    String str = this.r.g + "_" + selectedDate;
                    wm1 wm1Var = (wm1) ej7Var.w.j(str);
                    if (wm1Var != null) {
                        this.r.e = wm1Var;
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
                    ej7Var.x = obj;
                    ej7Var.f.getClass();
                    obj.a = RecyclerView.U(this);
                    ih0Var.x0.d(true, false);
                    i = ((e) ej7Var).currentAccount;
                    int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tL_loadAsyncGraph, new sh5(this, str, obj, (byte) 18), null, null, 0, ej7Var.a.stats_dc, 1, true);
                    i2 = ((e) ej7Var).currentAccount;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i3 = ((e) ej7Var).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i3);
                }
            }
        }
    }

    @Override
    public final void f() {
        ej7 ej7Var = this.w.d;
        ly lyVar = ej7Var.x;
        if (lyVar != null) {
            lyVar.b = true;
        }
        int childCount = ej7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ej7Var.f.getChildAt(i);
            if (childAt instanceof yib) {
                ((yib) childAt).b.x0.d(false, true);
            }
        }
    }
}
