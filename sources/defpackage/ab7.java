package defpackage;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
public final class ab7 extends z6b {
    public final bb7 w;

    public ab7(bb7 bb7Var, Context context, int i, mg0 mg0Var, stb stbVar) {
        super(context, i, mg0Var, stbVar);
        this.w = bb7Var;
    }

    @Override
    public final void c() {
        int i;
        int i2;
        int i3;
        db7 db7Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            ng0 ng0Var = this.b;
            if (ng0Var.u0.H) {
                long selectedDate = ng0Var.getSelectedDate();
                b7b b7bVar = this.r;
                if (this.s == 4) {
                    b7bVar.e = new awa(b7bVar.d, selectedDate);
                    g(false);
                } else if (b7bVar.g == null) {
                } else {
                    f();
                    String str = this.r.g + "_" + selectedDate;
                    ql1 ql1Var = (ql1) db7Var.w.i(str);
                    if (ql1Var != null) {
                        this.r.e = ql1Var;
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
                    db7Var.x = obj;
                    db7Var.f.getClass();
                    obj.a = RecyclerView.S(this);
                    ng0Var.u0.d(true, false);
                    i = ((e) db7Var).currentAccount;
                    int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tL_loadAsyncGraph, new ga5(this, str, obj, (byte) 15), null, null, 0, db7Var.a.stats_dc, 1, true);
                    i2 = ((e) db7Var).currentAccount;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i3 = ((e) db7Var).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i3);
                }
            }
        }
    }

    @Override
    public final void f() {
        db7 db7Var = this.w.d;
        o7b o7bVar = db7Var.x;
        if (o7bVar != null) {
            o7bVar.b = true;
        }
        int childCount = db7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = db7Var.f.getChildAt(i);
            if (childAt instanceof z6b) {
                ((z6b) childAt).b.u0.d(false, true);
            }
        }
    }
}
