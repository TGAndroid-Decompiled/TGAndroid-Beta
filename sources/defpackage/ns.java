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
    public final void t(od9 od9Var, int i) {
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
            int i4 = od9Var.f;
            if (i4 == 0) {
                ((fj5) od9Var.a).setText(msVar.c);
            } else if (i4 == 2) {
                frb frbVar = (frb) od9Var.a;
                if (TextUtils.isEmpty(msVar.c)) {
                    frbVar.setFixedSize(12);
                    frbVar.setText(null);
                    return;
                }
                frbVar.setFixedSize(0);
                frbVar.setText(msVar.c);
            } else if (i4 == 1) {
                tqb tqbVar = (tqb) od9Var.a;
                byte b = msVar.d;
                if (b == 1) {
                    z2 = this.d.d.keep_archived_unmuted;
                    tqbVar.setCheckBoxIcon(0);
                } else if (b == 4) {
                    z2 = this.d.d.keep_archived_folders;
                    tqbVar.setCheckBoxIcon(0);
                } else if (b == 7) {
                    os osVar = this.d;
                    boolean z3 = osVar.d.archive_and_mute_new_noncontact_peers;
                    if (!osVar.getUserConfig().p() && !this.d.getMessagesController().l4.V0.f) {
                        i3 = 2131232533;
                    }
                    tqbVar.setCheckBoxIcon(i3);
                    z2 = z3;
                } else {
                    return;
                }
                tqbVar.f(msVar.c, z2, z);
            }
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View frbVar;
        os osVar = this.d;
        if (i == 0) {
            frbVar = new fj5(osVar.getParentActivity());
        } else if (i == 1) {
            frbVar = new tqb(osVar.getParentActivity());
        } else {
            frbVar = new frb(osVar.getParentActivity());
        }
        return new od9(frbVar);
    }
}
