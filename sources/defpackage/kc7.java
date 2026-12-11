package defpackage;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
public final class kc7 extends m9b {
    public final lc7 w;

    public kc7(lc7 lc7Var, Context context, int i, wg0 wg0Var, ewb ewbVar) {
        super(context, i, wg0Var, ewbVar);
        this.w = lc7Var;
    }

    @Override
    public final void c() {
        int i;
        int i2;
        int i3;
        nc7 nc7Var = this.w.d;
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
                    f();
                    String str = this.r.g + "_" + selectedDate;
                    xl1 xl1Var = (xl1) nc7Var.w.i(str);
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
                    nc7Var.x = obj;
                    nc7Var.f.getClass();
                    obj.a = RecyclerView.S(this);
                    xg0Var.u0.d(true, false);
                    i = ((e) nc7Var).currentAccount;
                    int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tL_loadAsyncGraph, new zb5(this, str, obj, (byte) 15), null, null, 0, nc7Var.a.stats_dc, 1, true);
                    i2 = ((e) nc7Var).currentAccount;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i3 = ((e) nc7Var).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i3);
                }
            }
        }
    }

    @Override
    public final void f() {
        nc7 nc7Var = this.w.d;
        bab babVar = nc7Var.x;
        if (babVar != null) {
            babVar.b = true;
        }
        int childCount = nc7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = nc7Var.f.getChildAt(i);
            if (childAt instanceof m9b) {
                ((m9b) childAt).b.u0.d(false, true);
            }
        }
    }
}
