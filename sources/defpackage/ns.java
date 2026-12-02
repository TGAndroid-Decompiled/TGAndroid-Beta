package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ns extends la {
    public final os d;

    public ns(os osVar) {
        this.d = osVar;
    }

    @Override
    public final int b() {
        return this.d.h.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i >= 0 && i < arrayList.size()) {
            return ((ms) arrayList.get(i)).a;
        }
        return 0;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        boolean z2;
        if (i >= 0 && i < this.d.h.size()) {
            ms msVar = (ms) this.d.h.get(i);
            int i2 = i + 1;
            int i3 = 0;
            if (i2 < this.d.h.size() && ((ms) this.d.h.get(i2)).a == msVar.a) {
                z = true;
            } else {
                z = false;
            }
            int i4 = pd9Var.f;
            if (i4 == 0) {
                ((gj5) pd9Var.a).setText(msVar.c);
            } else if (i4 == 2) {
                grb grbVar = (grb) pd9Var.a;
                if (TextUtils.isEmpty(msVar.c)) {
                    grbVar.setFixedSize(12);
                    grbVar.setText(null);
                    return;
                }
                grbVar.setFixedSize(0);
                grbVar.setText(msVar.c);
            } else if (i4 == 1) {
                uqb uqbVar = (uqb) pd9Var.a;
                byte b = msVar.d;
                if (b == 1) {
                    z2 = this.d.d.keep_archived_unmuted;
                    uqbVar.setCheckBoxIcon(0);
                } else if (b == 4) {
                    z2 = this.d.d.keep_archived_folders;
                    uqbVar.setCheckBoxIcon(0);
                } else if (b == 7) {
                    os osVar = this.d;
                    boolean z3 = osVar.d.archive_and_mute_new_noncontact_peers;
                    if (!osVar.getUserConfig().p() && !this.d.getMessagesController().l4.U0.f) {
                        i3 = 2131232533;
                    }
                    uqbVar.setCheckBoxIcon(i3);
                    z2 = z3;
                } else {
                    return;
                }
                uqbVar.f(msVar.c, z2, z);
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View grbVar;
        os osVar = this.d;
        if (i == 0) {
            grbVar = new gj5(osVar.getParentActivity());
        } else if (i == 1) {
            grbVar = new uqb(osVar.getParentActivity());
        } else {
            grbVar = new grb(osVar.getParentActivity());
        }
        return new pd9(grbVar);
    }
}
