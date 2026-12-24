package defpackage;

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qb2 implements ph9 {
    public final sb2 a;

    public qb2(sb2 sb2Var) {
        this.a = sb2Var;
    }

    @Override
    public final void e(int i, View view) {
        TLRPC.TL_username tL_username;
        int i2;
        int i3;
        int i4;
        sb2 sb2Var = this.a;
        tb2 tb2Var = sb2Var.i3;
        if ((view instanceof bg1) && (tL_username = ((bg1) view).w) != null) {
            if (tL_username.editable) {
                if (tb2Var.fragmentView instanceof ScrollView) {
                    tb2Var.a.smoothScrollTo(0, tb2Var.E.getTop() - bm.M(128.0f));
                }
                tb2Var.b.requestFocus();
                bm.I3(tb2Var.b);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tb2Var.getResourceProvider(), sb2Var.getContext());
            if (tL_username.active) {
                i2 = 2131743141;
            } else {
                i2 = 2131743148;
            }
            String M0 = wi6.M0(i2, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            if (tL_username.active) {
                i3 = 2131743140;
            } else {
                i3 = 2131743147;
            }
            deVar.U = wi6.M0(i3, null);
            if (tL_username.active) {
                i4 = 2131748997;
            } else {
                i4 = 2131744937;
            }
            alertDialog$Builder.j(wi6.M0(i4, null), new cf(this, tL_username, view, (byte) 27));
            alertDialog$Builder.g(wi6.M0(2131752564, null), new i32((byte) 9));
            alertDialog$Builder.o();
        }
    }
}
