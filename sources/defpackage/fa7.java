package defpackage;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
public final class fa7 extends c6b {
    public final ga7 w;

    public fa7(ga7 ga7Var, Context context, int i, yf0 yf0Var, vsb vsbVar) {
        super(context, i, yf0Var, vsbVar);
        this.w = ga7Var;
    }

    @Override
    public final void c() {
        int i;
        int i2;
        int i3;
        ia7 ia7Var = this.w.d;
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
                    f();
                    String str = this.r.g + "_" + selectedDate;
                    cl1 cl1Var = (cl1) ia7Var.w.i(str);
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
                    ia7Var.x = obj;
                    ia7Var.f.getClass();
                    obj.a = RecyclerView.S(this);
                    zf0Var.u0.d(true, false);
                    i = ((e) ia7Var).currentAccount;
                    int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tL_loadAsyncGraph, new k95(this, str, obj, (byte) 15), null, null, 0, ia7Var.a.stats_dc, 1, true);
                    i2 = ((e) ia7Var).currentAccount;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i3 = ((e) ia7Var).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i3);
                }
            }
        }
    }

    @Override
    public final void f() {
        ia7 ia7Var = this.w.d;
        r6b r6bVar = ia7Var.x;
        if (r6bVar != null) {
            r6bVar.b = true;
        }
        int childCount = ia7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ia7Var.f.getChildAt(i);
            if (childAt instanceof c6b) {
                ((c6b) childAt).b.u0.d(false, true);
            }
        }
    }
}
