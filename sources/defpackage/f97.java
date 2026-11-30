package defpackage;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
public final class f97 extends a5b {
    public final g97 w;

    public f97(g97 g97Var, Context context, int i, of0 of0Var, trb trbVar) {
        super(context, i, of0Var, trbVar);
        this.w = g97Var;
    }

    @Override
    public final void c() {
        int i;
        int i2;
        int i3;
        i97 i97Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            pf0 pf0Var = this.b;
            if (pf0Var.u0.H) {
                long selectedDate = pf0Var.getSelectedDate();
                c5b c5bVar = this.r;
                if (this.s == 4) {
                    c5bVar.e = new cua(c5bVar.d, selectedDate);
                    g(false);
                } else if (c5bVar.g == null) {
                } else {
                    f();
                    String str = this.r.g + "_" + selectedDate;
                    qk1 qk1Var = (qk1) i97Var.w.f(str);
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
                    i97Var.x = obj;
                    i97Var.f.getClass();
                    obj.a = RecyclerView.S(this);
                    pf0Var.u0.d(true, false);
                    i = ((e) i97Var).currentAccount;
                    int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tL_loadAsyncGraph, new n85(this, str, obj, (byte) 15), null, null, 0, i97Var.a.stats_dc, 1, true);
                    i2 = ((e) i97Var).currentAccount;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i3 = ((e) i97Var).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i3);
                }
            }
        }
    }

    @Override
    public final void f() {
        i97 i97Var = this.w.d;
        p5b p5bVar = i97Var.x;
        if (p5bVar != null) {
            p5bVar.b = true;
        }
        int childCount = i97Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = i97Var.f.getChildAt(i);
            if (childAt instanceof a5b) {
                ((a5b) childAt).b.u0.d(false, true);
            }
        }
    }
}
