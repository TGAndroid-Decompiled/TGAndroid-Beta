package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class rj6 implements sbf, re {
    public final byte a;
    public final kk6 b;

    public rj6(kk6 kk6Var, byte b) {
        this.a = b;
        this.b = kk6Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        kk6 kk6Var = this.b;
        v6f v6fVar = (v6f) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = v6fVar.d;
        if (i != 1 && v6fVar.c != kk6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kk6Var.getParentActivity());
                alertDialog$Builder.a.V = fj6.M0(2131752637, null);
                alertDialog$Builder.a.X = fj6.M0(2131752638, null);
                alertDialog$Builder.j(fj6.M0(2131745852, null), new rj6(kk6Var, (byte) 3));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                kk6Var.showDialog(alertDialog$Builder.a);
            }
        } else if (kk6Var.x != null && v6fVar.c != kk6Var.f) {
            kk6Var.x = null;
            kk6Var.a.j3.O(true);
        } else {
            lk6 lk6Var = new lk6(8);
            k3c k3cVar = kk6Var.x;
            if (k3cVar != null) {
                ?? tLObject = new TLObject();
                tLObject.address = kk6Var.y;
                k3c k3cVar2 = kk6Var.x;
                tLObject.geo_point = k3cVar2;
                lk6Var.L0 = tLObject;
                k3cVar = k3cVar2;
            }
            lk6Var.P0 = new jx3(kk6Var, lk6Var, (byte) 26);
            if (k3cVar == null && !TextUtils.isEmpty(kk6Var.y)) {
                ze zeVar = new ze(3, null, kk6Var.getParentActivity());
                zeVar.m0 = false;
                zeVar.r(200L);
                Utilities.g.b(new pj6(kk6Var, lk6Var, zeVar));
                return;
            }
            kk6Var.presentFragment(lk6Var);
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        kk6 kk6Var = this.b;
        switch (b) {
            case 1:
                kk6Var.j0();
                return;
            case 2:
                kk6Var.finishFragment();
                return;
            default:
                kk6Var.b.b(true);
                l2d c2 = kk6Var.getMessagesController().c2(kk6Var.getUserConfig().e());
                TLMethod<?> tLMethod = new TLMethod<>();
                if (c2 != null) {
                    c2.business_location = null;
                    c2.flags2 &= -3;
                }
                kk6Var.getConnectionsManager().sendRequest(tLMethod, new yj6(kk6Var, (byte) 1));
                return;
        }
    }
}
