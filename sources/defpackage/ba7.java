package defpackage;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class ba7 extends f4b {
    public final st w;

    public ba7(st stVar, Context context, int i, gh0 gh0Var, wue wueVar) {
        super(context, i, gh0Var, wueVar);
        this.w = stVar;
    }

    @Override
    public final void c() {
        int i;
        int i2;
        int i3;
        da7 da7Var = (da7) this.w.e;
        if (this.r.c <= 0) {
            performClick();
            hh0 hh0Var = this.b;
            if (hh0Var.x0.K) {
                long selectedDate = hh0Var.getSelectedDate();
                g4b g4bVar = this.r;
                if (this.s == 4) {
                    g4bVar.e = new nta(g4bVar.d, selectedDate);
                    g(false);
                } else if (g4bVar.g == null) {
                } else {
                    f();
                    String str = this.r.g + "_" + selectedDate;
                    ll1 ll1Var = (ll1) da7Var.w.j(str);
                    if (ll1Var != null) {
                        this.r.e = ll1Var;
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
                    da7Var.x = obj;
                    da7Var.f.getClass();
                    obj.a = RecyclerView.U(this);
                    hh0Var.x0.d(true, false);
                    i = ((e) da7Var).currentAccount;
                    int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ub5(this, str, obj, (byte) 18), null, null, 0, da7Var.a.stats_dc, 1, true);
                    i2 = ((e) da7Var).currentAccount;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i3 = ((e) da7Var).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i3);
                }
            }
        }
    }

    @Override
    public final void f() {
        da7 da7Var = (da7) this.w.e;
        qy qyVar = da7Var.x;
        if (qyVar != null) {
            qyVar.b = true;
        }
        int childCount = da7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = da7Var.f.getChildAt(i);
            if (childAt instanceof f4b) {
                ((f4b) childAt).b.x0.d(false, true);
            }
        }
    }
}
