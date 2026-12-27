package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class au extends oa {
    public final bu d;

    public au(bu buVar) {
        this.d = buVar;
    }

    @Override
    public final int b() {
        return this.d.h.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i >= 0 && i < arrayList.size()) {
            return ((zt) arrayList.get(i)).a;
        }
        return 0;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        boolean z2;
        if (i >= 0 && i < this.d.h.size()) {
            zt ztVar = (zt) this.d.h.get(i);
            int i2 = i + 1;
            int i3 = 0;
            if (i2 < this.d.h.size() && ((zt) this.d.h.get(i2)).a == ztVar.a) {
                z = true;
            } else {
                z = false;
            }
            int i4 = pp9Var.f;
            if (i4 == 0) {
                ((or5) pp9Var.a).setText(ztVar.c);
            } else if (i4 == 2) {
                xod xodVar = (xod) pp9Var.a;
                if (TextUtils.isEmpty(ztVar.c)) {
                    xodVar.setFixedSize(12);
                    xodVar.setText(null);
                    return;
                }
                xodVar.setFixedSize(0);
                xodVar.setText(ztVar.c);
            } else if (i4 == 1) {
                lod lodVar = (lod) pp9Var.a;
                byte b = ztVar.d;
                if (b == 1) {
                    z2 = this.d.d.keep_archived_unmuted;
                    lodVar.setCheckBoxIcon(0);
                } else if (b == 4) {
                    z2 = this.d.d.keep_archived_folders;
                    lodVar.setCheckBoxIcon(0);
                } else if (b == 7) {
                    bu buVar = this.d;
                    boolean z3 = buVar.d.archive_and_mute_new_noncontact_peers;
                    if (!buVar.getUserConfig().p() && !this.d.getMessagesController().r4.c1.f) {
                        i3 = 2131232544;
                    }
                    lodVar.setCheckBoxIcon(i3);
                    z2 = z3;
                } else {
                    return;
                }
                lodVar.f(ztVar.c, z2, z);
            }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View xodVar;
        bu buVar = this.d;
        if (i == 0) {
            xodVar = new or5(buVar.getParentActivity());
        } else if (i == 1) {
            xodVar = new lod(buVar.getParentActivity());
        } else {
            xodVar = new xod(buVar.getParentActivity());
        }
        return new pp9(xodVar);
    }
}
