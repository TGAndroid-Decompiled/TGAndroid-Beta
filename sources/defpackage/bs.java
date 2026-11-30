package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class bs extends ka {
    public final cs d;

    public bs(cs csVar) {
        this.d = csVar;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        if (i != 2 && i != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.h.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i >= 0 && i < arrayList.size()) {
            return ((as) arrayList.get(i)).a;
        }
        return 0;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        boolean z;
        boolean z2;
        if (i >= 0 && i < this.d.h.size()) {
            as asVar = (as) this.d.h.get(i);
            int i2 = i + 1;
            int i3 = 0;
            if (i2 < this.d.h.size() && ((as) this.d.h.get(i2)).a == asVar.a) {
                z = true;
            } else {
                z = false;
            }
            int i4 = na9Var.f;
            if (i4 == 0) {
                ((kg5) na9Var.a).setText(asVar.c);
            } else if (i4 == 2) {
                xnb xnbVar = (xnb) na9Var.a;
                if (TextUtils.isEmpty(asVar.c)) {
                    xnbVar.setFixedSize(12);
                    xnbVar.setText(null);
                    return;
                }
                xnbVar.setFixedSize(0);
                xnbVar.setText(asVar.c);
            } else if (i4 == 1) {
                lnb lnbVar = (lnb) na9Var.a;
                byte b = asVar.d;
                if (b == 1) {
                    z2 = this.d.d.keep_archived_unmuted;
                    lnbVar.setCheckBoxIcon(0);
                } else if (b == 4) {
                    z2 = this.d.d.keep_archived_folders;
                    lnbVar.setCheckBoxIcon(0);
                } else if (b == 7) {
                    cs csVar = this.d;
                    boolean z3 = csVar.d.archive_and_mute_new_noncontact_peers;
                    if (!csVar.getUserConfig().p() && !this.d.getMessagesController().l4.T0.f) {
                        i3 = 2131232532;
                    }
                    lnbVar.setCheckBoxIcon(i3);
                    z2 = z3;
                } else {
                    return;
                }
                lnbVar.f(asVar.c, z2, z);
            }
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View xnbVar;
        cs csVar = this.d;
        if (i == 0) {
            xnbVar = new kg5(csVar.getParentActivity());
        } else if (i == 1) {
            xnbVar = new lnb(csVar.getParentActivity());
        } else {
            xnbVar = new xnb(csVar.getParentActivity());
        }
        return new na9(xnbVar);
    }
}
