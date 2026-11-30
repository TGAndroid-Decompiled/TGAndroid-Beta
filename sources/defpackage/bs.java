package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class bs extends la {
    public final cs d;

    public bs(cs csVar) {
        this.d = csVar;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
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
    public final void t(ub9 ub9Var, int i) {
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
            int i4 = ub9Var.f;
            if (i4 == 0) {
                ((oh5) ub9Var.a).setText(asVar.c);
            } else if (i4 == 2) {
                fpb fpbVar = (fpb) ub9Var.a;
                if (TextUtils.isEmpty(asVar.c)) {
                    fpbVar.setFixedSize(12);
                    fpbVar.setText(null);
                    return;
                }
                fpbVar.setFixedSize(0);
                fpbVar.setText(asVar.c);
            } else if (i4 == 1) {
                tob tobVar = (tob) ub9Var.a;
                byte b = asVar.d;
                if (b == 1) {
                    z2 = this.d.d.keep_archived_unmuted;
                    tobVar.setCheckBoxIcon(0);
                } else if (b == 4) {
                    z2 = this.d.d.keep_archived_folders;
                    tobVar.setCheckBoxIcon(0);
                } else if (b == 7) {
                    cs csVar = this.d;
                    boolean z3 = csVar.d.archive_and_mute_new_noncontact_peers;
                    if (!csVar.getUserConfig().p() && !this.d.getMessagesController().l4.U0.f) {
                        i3 = 2131232532;
                    }
                    tobVar.setCheckBoxIcon(i3);
                    z2 = z3;
                } else {
                    return;
                }
                tobVar.f(asVar.c, z2, z);
            }
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View fpbVar;
        cs csVar = this.d;
        if (i == 0) {
            fpbVar = new oh5(csVar.getParentActivity());
        } else if (i == 1) {
            fpbVar = new tob(csVar.getParentActivity());
        } else {
            fpbVar = new fpb(csVar.getParentActivity());
        }
        return new ub9(fpbVar);
    }
}
