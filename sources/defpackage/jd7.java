package defpackage;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
public final class jd7 extends dbb {
    public final kd7 w;

    public jd7(kd7 kd7Var, Context context, int i, wg0 wg0Var, ayb aybVar) {
        super(context, i, wg0Var, aybVar);
        this.w = kd7Var;
    }

    @Override
    public final void c() {
        int i;
        int i2;
        int i3;
        md7 md7Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            xg0 xg0Var = this.b;
            if (xg0Var.u0.H) {
                long selectedDate = xg0Var.getSelectedDate();
                fbb fbbVar = this.r;
                if (this.s == 4) {
                    fbbVar.e = new a0b(fbbVar.d, selectedDate);
                    g(false);
                } else if (fbbVar.g == null) {
                } else {
                    f();
                    String str = this.r.g + "_" + selectedDate;
                    am1 am1Var = (am1) md7Var.w.i(str);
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
                    md7Var.x = obj;
                    md7Var.f.getClass();
                    obj.a = RecyclerView.T(this);
                    xg0Var.u0.d(true, false);
                    i = ((e) md7Var).currentAccount;
                    int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tL_loadAsyncGraph, new xc5(this, str, obj, (byte) 15), null, null, 0, md7Var.a.stats_dc, 1, true);
                    i2 = ((e) md7Var).currentAccount;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i3 = ((e) md7Var).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i3);
                }
            }
        }
    }

    @Override
    public final void f() {
        md7 md7Var = this.w.d;
        sbb sbbVar = md7Var.x;
        if (sbbVar != null) {
            sbbVar.b = true;
        }
        int childCount = md7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = md7Var.f.getChildAt(i);
            if (childAt instanceof dbb) {
                ((dbb) childAt).b.u0.d(false, true);
            }
        }
    }
}
