package defpackage;

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qb2 implements ve9 {
    public final sb2 a;

    public qb2(sb2 sb2Var) {
        this.a = sb2Var;
    }

    @Override
    public final void d(int i, View view) {
        TLRPC.TL_username tL_username;
        int i2;
        int i3;
        int i4;
        sb2 sb2Var = this.a;
        tb2 tb2Var = sb2Var.j3;
        if ((view instanceof cg1) && (tL_username = ((cg1) view).w) != null) {
            if (tL_username.editable) {
                if (tb2Var.fragmentView instanceof ScrollView) {
                    tb2Var.a.smoothScrollTo(0, tb2Var.E.getTop() - bm.M(128.0f));
                }
                tb2Var.b.requestFocus();
                bm.H3(tb2Var.b);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tb2Var.getResourceProvider(), sb2Var.getContext());
            if (tL_username.active) {
                i2 = 2131743252;
            } else {
                i2 = 2131743259;
            }
            String M0 = kh6.M0(i2, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            if (tL_username.active) {
                i3 = 2131743251;
            } else {
                i3 = 2131743258;
            }
            deVar.U = kh6.M0(i3, null);
            if (tL_username.active) {
                i4 = 2131749063;
            } else {
                i4 = 2131745017;
            }
            alertDialog$Builder.j(kh6.M0(i4, null), new cf(this, tL_username, view, (byte) 27));
            alertDialog$Builder.g(kh6.M0(2131752563, null), new t32((byte) 9));
            alertDialog$Builder.o();
        }
    }
}
