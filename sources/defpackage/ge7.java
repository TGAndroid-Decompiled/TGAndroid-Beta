package defpackage;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class ge7 extends dbb {
    public final he7 w;

    public ge7(he7 he7Var, Context context, int i, mh0 mh0Var, ule uleVar) {
        super(context, i, mh0Var, uleVar);
        this.w = he7Var;
    }

    @Override
    public final void c() {
        int i;
        int i2;
        int i3;
        je7 je7Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            nh0 nh0Var = this.b;
            if (nh0Var.x0.K) {
                long selectedDate = nh0Var.getSelectedDate();
                fbb fbbVar = this.r;
                if (this.s == 4) {
                    fbbVar.e = new f0b(fbbVar.d, selectedDate);
                    g(false);
                } else if (fbbVar.g == null) {
                } else {
                    f();
                    String str = this.r.g + "_" + selectedDate;
                    em1 em1Var = (em1) je7Var.w.j(str);
                    if (em1Var != null) {
                        this.r.e = em1Var;
                        g(false);
                        return;
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.token = this.r.g;
                    if (selectedDate != 0) {
                        tLMethod.x = selectedDate;
                        tLMethod.flags |= 1;
                    }
                    ?? obj = new Object();
                    je7Var.x = obj;
                    je7Var.f.getClass();
                    obj.a = RecyclerView.U(this);
                    nh0Var.x0.d(true, false);
                    i = ((e) je7Var).currentAccount;
                    int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new oe5(this, str, obj, (byte) 18), null, null, 0, je7Var.a.stats_dc, 1, true);
                    i2 = ((e) je7Var).currentAccount;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i3 = ((e) je7Var).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i3);
                }
            }
        }
    }

    @Override
    public final void f() {
        je7 je7Var = this.w.d;
        uy uyVar = je7Var.x;
        if (uyVar != null) {
            uyVar.b = true;
        }
        int childCount = je7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = je7Var.f.getChildAt(i);
            if (childAt instanceof dbb) {
                ((dbb) childAt).b.x0.d(false, true);
            }
        }
    }
}
