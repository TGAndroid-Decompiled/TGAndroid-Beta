package defpackage;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
public final class ga7 extends f6b {
    public final ha7 w;

    public ga7(ha7 ha7Var, Context context, int i, yf0 yf0Var, ysb ysbVar) {
        super(context, i, yf0Var, ysbVar);
        this.w = ha7Var;
    }

    @Override
    public final void c() {
        int i;
        int i2;
        int i3;
        ja7 ja7Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            zf0 zf0Var = this.b;
            if (zf0Var.u0.H) {
                long selectedDate = zf0Var.getSelectedDate();
                h6b h6bVar = this.r;
                if (this.s == 4) {
                    h6bVar.e = new gva(h6bVar.d, selectedDate);
                    g(false);
                } else if (h6bVar.g == null) {
                } else {
                    f();
                    String str = this.r.g + "_" + selectedDate;
                    cl1 cl1Var = (cl1) ja7Var.w.i(str);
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
                    ja7Var.x = obj;
                    ja7Var.f.getClass();
                    obj.a = RecyclerView.S(this);
                    zf0Var.u0.d(true, false);
                    i = ((e) ja7Var).currentAccount;
                    int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tL_loadAsyncGraph, new l95(this, str, obj, (byte) 15), null, null, 0, ja7Var.a.stats_dc, 1, true);
                    i2 = ((e) ja7Var).currentAccount;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i3 = ((e) ja7Var).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i3);
                }
            }
        }
    }

    @Override
    public final void f() {
        ja7 ja7Var = this.w.d;
        u6b u6bVar = ja7Var.x;
        if (u6bVar != null) {
            u6bVar.b = true;
        }
        int childCount = ja7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ja7Var.f.getChildAt(i);
            if (childAt instanceof f6b) {
                ((f6b) childAt).b.u0.d(false, true);
            }
        }
    }
}
