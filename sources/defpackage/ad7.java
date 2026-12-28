package defpackage;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class ad7 extends k9b {
    public final bd7 w;

    public ad7(bd7 bd7Var, Context context, int i, mh0 mh0Var, wie wieVar) {
        super(context, i, mh0Var, wieVar);
        this.w = bd7Var;
    }

    @Override
    public final void c() {
        int i;
        int i2;
        int i3;
        dd7 dd7Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            nh0 nh0Var = this.b;
            if (nh0Var.x0.K) {
                long selectedDate = nh0Var.getSelectedDate();
                m9b m9bVar = this.r;
                if (this.s == 4) {
                    m9bVar.e = new kya(m9bVar.d, selectedDate);
                    g(false);
                } else if (m9bVar.g == null) {
                } else {
                    f();
                    String str = this.r.g + "_" + selectedDate;
                    dm1 dm1Var = (dm1) dd7Var.w.j(str);
                    if (dm1Var != null) {
                        this.r.e = dm1Var;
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
                    dd7Var.x = obj;
                    dd7Var.f.getClass();
                    obj.a = RecyclerView.U(this);
                    nh0Var.x0.d(true, false);
                    i = ((e) dd7Var).currentAccount;
                    int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new me5(this, str, obj, (byte) 15), null, null, 0, dd7Var.a.stats_dc, 1, true);
                    i2 = ((e) dd7Var).currentAccount;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i3 = ((e) dd7Var).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i3);
                }
            }
        }
    }

    @Override
    public final void f() {
        dd7 dd7Var = this.w.d;
        uy uyVar = dd7Var.x;
        if (uyVar != null) {
            uyVar.b = true;
        }
        int childCount = dd7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = dd7Var.f.getChildAt(i);
            if (childAt instanceof k9b) {
                ((k9b) childAt).b.x0.d(false, true);
            }
        }
    }
}
