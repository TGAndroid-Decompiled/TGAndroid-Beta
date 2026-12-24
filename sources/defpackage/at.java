package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class at extends oa {
    public final bt d;

    public at(bt btVar) {
        this.d = btVar;
    }

    @Override
    public final int b() {
        return this.d.h.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i >= 0 && i < arrayList.size()) {
            return ((zs) arrayList.get(i)).a;
        }
        return 0;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        boolean z2;
        if (i >= 0 && i < this.d.h.size()) {
            zs zsVar = (zs) this.d.h.get(i);
            int i2 = i + 1;
            int i3 = 0;
            if (i2 < this.d.h.size() && ((zs) this.d.h.get(i2)).a == zsVar.a) {
                z = true;
            } else {
                z = false;
            }
            int i4 = cj9Var.f;
            if (i4 == 0) {
                ((jm5) cj9Var.a).setText(zsVar.c);
            } else if (i4 == 2) {
                wxb wxbVar = (wxb) cj9Var.a;
                if (TextUtils.isEmpty(zsVar.c)) {
                    wxbVar.setFixedSize(12);
                    wxbVar.setText(null);
                    return;
                }
                wxbVar.setFixedSize(0);
                wxbVar.setText(zsVar.c);
            } else if (i4 == 1) {
                kxb kxbVar = (kxb) cj9Var.a;
                byte b = zsVar.d;
                if (b == 1) {
                    z2 = this.d.d.keep_archived_unmuted;
                    kxbVar.setCheckBoxIcon(0);
                } else if (b == 4) {
                    z2 = this.d.d.keep_archived_folders;
                    kxbVar.setCheckBoxIcon(0);
                } else if (b == 7) {
                    bt btVar = this.d;
                    boolean z3 = btVar.d.archive_and_mute_new_noncontact_peers;
                    if (!btVar.getUserConfig().p() && !this.d.getMessagesController().n4.a1.f) {
                        i3 = 2131232543;
                    }
                    kxbVar.setCheckBoxIcon(i3);
                    z2 = z3;
                } else {
                    return;
                }
                kxbVar.f(zsVar.c, z2, z);
            }
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View wxbVar;
        bt btVar = this.d;
        if (i == 0) {
            wxbVar = new jm5(btVar.getParentActivity());
        } else if (i == 1) {
            wxbVar = new kxb(btVar.getParentActivity());
        } else {
            wxbVar = new wxb(btVar.getParentActivity());
        }
        return new cj9(wxbVar);
    }
}
