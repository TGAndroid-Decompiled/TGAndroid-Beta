package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class dg6 implements wjf, te {
    public final byte a;
    public final ug6 b;

    public dg6(ug6 ug6Var, byte b) {
        this.a = b;
        this.b = ug6Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ug6 ug6Var = this.b;
        aff affVar = (aff) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = affVar.d;
        if (i != 1 && affVar.c != ug6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ug6Var.getParentActivity());
                alertDialog$Builder.a.V = rf6.M0(2131752637, null);
                alertDialog$Builder.a.X = rf6.M0(2131752638, null);
                alertDialog$Builder.j(rf6.M0(2131745852, null), new dg6(ug6Var, (byte) 3));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                ug6Var.showDialog(alertDialog$Builder.a);
            }
        } else if (ug6Var.x != null && affVar.c != ug6Var.f) {
            ug6Var.x = null;
            ug6Var.a.j3.O(true);
        } else {
            vg6 vg6Var = new vg6(8);
            lyb lybVar = ug6Var.x;
            if (lybVar != null) {
                ?? tLObject = new TLObject();
                tLObject.address = ug6Var.y;
                lyb lybVar2 = ug6Var.x;
                tLObject.geo_point = lybVar2;
                vg6Var.L0 = tLObject;
                lybVar = lybVar2;
            }
            vg6Var.P0 = new sv3(ug6Var, vg6Var, (byte) 26);
            if (lybVar == null && !TextUtils.isEmpty(ug6Var.y)) {
                bf bfVar = new bf(3, null, ug6Var.getParentActivity());
                bfVar.m0 = false;
                bfVar.r(200L);
                Utilities.g.b(new eg6(ug6Var, vg6Var, bfVar));
                return;
            }
            ug6Var.presentFragment(vg6Var);
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        ug6 ug6Var = this.b;
        switch (b) {
            case 1:
                ug6Var.i0();
                return;
            case 2:
                ug6Var.finishFragment();
                return;
            default:
                ug6Var.b.b(true);
                t8d c2 = ug6Var.getMessagesController().c2(ug6Var.getUserConfig().e());
                TLMethod<?> tLMethod = new TLMethod<>();
                if (c2 != null) {
                    c2.business_location = null;
                    c2.flags2 &= -3;
                }
                ug6Var.getConnectionsManager().sendRequest(tLMethod, new kg6(ug6Var, (byte) 1));
                return;
        }
    }
}
