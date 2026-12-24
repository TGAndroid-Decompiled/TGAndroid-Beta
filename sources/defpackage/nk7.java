package defpackage;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_stats_loadAsyncGraph;
import org.telegram.ui.ActionBar.e;
public final class nk7 extends wkb {
    public final ok7 w;

    public nk7(ok7 ok7Var, Context context, int i, ii0 ii0Var, h8c h8cVar) {
        super(context, i, ii0Var, h8cVar);
        this.w = ok7Var;
    }

    @Override
    public final void c() {
        int i;
        int i2;
        int i3;
        qk7 qk7Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            ji0 ji0Var = this.b;
            if (ji0Var.x0.K) {
                long selectedDate = ji0Var.getSelectedDate();
                ykb ykbVar = this.r;
                if (this.s == 4) {
                    ykbVar.e = new t9b(ykbVar.d, selectedDate);
                    g(false);
                } else if (ykbVar.g == null) {
                } else {
                    f();
                    String str = this.r.g + "_" + selectedDate;
                    un1 un1Var = (un1) qk7Var.w.j(str);
                    if (un1Var != null) {
                        this.r.e = un1Var;
                        g(false);
                        return;
                    }
                    TLMethod_stats_loadAsyncGraph tLMethod_stats_loadAsyncGraph = new TLMethod_stats_loadAsyncGraph();
                    tLMethod_stats_loadAsyncGraph.token = this.r.g;
                    if (selectedDate != 0) {
                        tLMethod_stats_loadAsyncGraph.x = selectedDate;
                        tLMethod_stats_loadAsyncGraph.flags |= 1;
                    }
                    ?? obj = new Object();
                    qk7Var.x = obj;
                    qk7Var.f.getClass();
                    obj.a = RecyclerView.U(this);
                    ji0Var.x0.d(true, false);
                    i = ((e) qk7Var).currentAccount;
                    int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tLMethod_stats_loadAsyncGraph, new zi5(this, str, obj, (byte) 18), null, null, 0, qk7Var.a.stats_dc, 1, true);
                    i2 = ((e) qk7Var).currentAccount;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i3 = ((e) qk7Var).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i3);
                }
            }
        }
    }

    @Override
    public final void f() {
        qk7 qk7Var = this.w.d;
        lz lzVar = qk7Var.x;
        if (lzVar != null) {
            lzVar.b = true;
        }
        int childCount = qk7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = qk7Var.f.getChildAt(i);
            if (childAt instanceof wkb) {
                ((wkb) childAt).b.x0.d(false, true);
            }
        }
    }
}
