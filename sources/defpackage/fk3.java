package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fk3 extends q5a {
    public final h5a[] i2;
    public final jl3 j2;

    public fk3(jl3 jl3Var, jl3 jl3Var2, Activity activity, Integer num, wue wueVar, h5a[] h5aVarArr) {
        super(jl3Var2, activity, true, num, 0, wueVar);
        this.j2 = jl3Var;
        this.i2 = h5aVarArr;
    }

    @Override
    public final boolean E(nxc nxcVar) {
        int i;
        if (nxcVar != null) {
            i = ((e) this.j2).currentAccount;
            if (l0b.v(i, false).k(nxcVar.id) != null && gg7.g1().getInt("statusgiftpage", 0) < 2) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, nxc nxcVar, Integer num) {
        int i;
        int i2;
        int i3;
        wue wueVar;
        rwb rwbVar;
        h5a[] h5aVarArr = this.i2;
        jl3 jl3Var = this.j2;
        if (l == null) {
            rwbVar = new TLObject();
        } else if (nxcVar != null) {
            i = ((e) jl3Var).currentAccount;
            etc k = l0b.v(i, false).k(nxcVar.id);
            if (k != null && gg7.g1().getInt("statusgiftpage", 0) < 2) {
                gg7.g1().edit().putInt("statusgiftpage", gg7.g1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) jl3Var).currentAccount;
                i3 = ((e) jl3Var).currentAccount;
                long e = zhf.h(i3).e();
                wueVar = ((e) jl3Var).resourceProvider;
                zxa zxaVar = new zxa(context, i2, e, wueVar, null);
                zxaVar.n2(k, null);
                zxaVar.u2();
                zxaVar.show();
                h5a h5aVar = h5aVarArr[0];
                if (h5aVar != null) {
                    jl3Var.Q0 = null;
                    h5aVar.dismiss();
                    return;
                }
                return;
            }
            ?? tLObject = new TLObject();
            tLObject.collectible_id = nxcVar.id;
            rwbVar = tLObject;
            if (num != null) {
                tLObject.flags |= 1;
                tLObject.until = num.intValue();
                rwbVar = tLObject;
            }
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.document_id = l.longValue();
            rwbVar = tLObject2;
            if (num != null) {
                tLObject2.flags |= 1;
                tLObject2.until = num.intValue();
                rwbVar = tLObject2;
            }
        }
        jl3Var.getMessagesController().A5(rwbVar, nxcVar);
        if (l != null) {
            ?? r10 = jl3Var.J3;
            ?? obj = new Object();
            long longValue = l.longValue();
            obj.g = longValue;
            obj.h = longValue;
            r10.a(obj);
        }
        h5a h5aVar2 = h5aVarArr[0];
        if (h5aVar2 != null) {
            jl3Var.Q0 = null;
            h5aVar2.dismiss();
        }
    }
}
