package defpackage;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
public final class d87 extends u3b {
    public final e87 w;

    public d87(e87 e87Var, Context context, int i, of0 of0Var, kqb kqbVar) {
        super(context, i, of0Var, kqbVar);
        this.w = e87Var;
    }

    @Override
    public final void c() {
        int i;
        int i2;
        int i3;
        g87 g87Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            pf0 pf0Var = this.b;
            if (pf0Var.u0.H) {
                long selectedDate = pf0Var.getSelectedDate();
                w3b w3bVar = this.r;
                if (this.s == 4) {
                    w3bVar.e = new usa(w3bVar.d, selectedDate);
                    g(false);
                } else if (w3bVar.g == null) {
                } else {
                    f();
                    String str = this.r.g + "_" + selectedDate;
                    qk1 qk1Var = (qk1) g87Var.w.f(str);
                    if (qk1Var != null) {
                        this.r.e = qk1Var;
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
                    g87Var.x = obj;
                    g87Var.f.getClass();
                    obj.a = RecyclerView.S(this);
                    pf0Var.u0.d(true, false);
                    i = ((e) g87Var).currentAccount;
                    int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tL_loadAsyncGraph, new j75(this, str, obj, (byte) 15), null, null, 0, g87Var.a.stats_dc, 1, true);
                    i2 = ((e) g87Var).currentAccount;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i3 = ((e) g87Var).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i3);
                }
            }
        }
    }

    @Override
    public final void f() {
        g87 g87Var = this.w.d;
        j4b j4bVar = g87Var.x;
        if (j4bVar != null) {
            j4bVar.b = true;
        }
        int childCount = g87Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = g87Var.f.getChildAt(i);
            if (childAt instanceof u3b) {
                ((u3b) childAt).b.u0.d(false, true);
            }
        }
    }
}
