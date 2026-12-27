package defpackage;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class dk7 extends pkb {
    public final ek7 w;

    public dk7(ek7 ek7Var, Context context, int i, fi0 fi0Var, krd krdVar) {
        super(context, i, fi0Var, krdVar);
        this.w = ek7Var;
    }

    @Override
    public final void c() {
        int i;
        int i2;
        int i3;
        gk7 gk7Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            gi0 gi0Var = this.b;
            if (gi0Var.x0.K) {
                long selectedDate = gi0Var.getSelectedDate();
                rkb rkbVar = this.r;
                if (this.s == 4) {
                    rkbVar.e = new m9b(rkbVar.d, selectedDate);
                    g(false);
                } else if (rkbVar.g == null) {
                } else {
                    f();
                    String str = this.r.g + "_" + selectedDate;
                    on1 on1Var = (on1) gk7Var.w.j(str);
                    if (on1Var != null) {
                        this.r.e = on1Var;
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
                    gk7Var.x = obj;
                    gk7Var.f.getClass();
                    obj.a = RecyclerView.U(this);
                    gi0Var.x0.d(true, false);
                    i = ((e) gk7Var).currentAccount;
                    int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new qi5(this, str, obj, (byte) 18), null, null, 0, gk7Var.a.stats_dc, 1, true);
                    i2 = ((e) gk7Var).currentAccount;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i3 = ((e) gk7Var).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i3);
                }
            }
        }
    }

    @Override
    public final void f() {
        gk7 gk7Var = this.w.d;
        jz jzVar = gk7Var.x;
        if (jzVar != null) {
            jzVar.b = true;
        }
        int childCount = gk7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = gk7Var.f.getChildAt(i);
            if (childAt instanceof pkb) {
                ((pkb) childAt).b.x0.d(false, true);
            }
        }
    }
}
