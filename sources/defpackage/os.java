package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class os extends la {
    public final ps d;

    public os(ps psVar) {
        this.d = psVar;
    }

    @Override
    public final int b() {
        return this.d.h.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i >= 0 && i < arrayList.size()) {
            return ((ns) arrayList.get(i)).a;
        }
        return 0;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        boolean z2;
        if (i >= 0 && i < this.d.h.size()) {
            ns nsVar = (ns) this.d.h.get(i);
            int i2 = i + 1;
            int i3 = 0;
            if (i2 < this.d.h.size() && ((ns) this.d.h.get(i2)).a == nsVar.a) {
                z = true;
            } else {
                z = false;
            }
            int i4 = pd9Var.f;
            if (i4 == 0) {
                ((hj5) pd9Var.a).setText(nsVar.c);
            } else if (i4 == 2) {
                grb grbVar = (grb) pd9Var.a;
                if (TextUtils.isEmpty(nsVar.c)) {
                    grbVar.setFixedSize(12);
                    grbVar.setText(null);
                    return;
                }
                grbVar.setFixedSize(0);
                grbVar.setText(nsVar.c);
            } else if (i4 == 1) {
                uqb uqbVar = (uqb) pd9Var.a;
                byte b = nsVar.d;
                if (b == 1) {
                    z2 = this.d.d.keep_archived_unmuted;
                    uqbVar.setCheckBoxIcon(0);
                } else if (b == 4) {
                    z2 = this.d.d.keep_archived_folders;
                    uqbVar.setCheckBoxIcon(0);
                } else if (b == 7) {
                    ps psVar = this.d;
                    boolean z3 = psVar.d.archive_and_mute_new_noncontact_peers;
                    if (!psVar.getUserConfig().p() && !this.d.getMessagesController().n4.V0.f) {
                        i3 = 2131232533;
                    }
                    uqbVar.setCheckBoxIcon(i3);
                    z2 = z3;
                } else {
                    return;
                }
                uqbVar.f(nsVar.c, z2, z);
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View grbVar;
        ps psVar = this.d;
        if (i == 0) {
            grbVar = new hj5(psVar.getParentActivity());
        } else if (i == 1) {
            grbVar = new uqb(psVar.getParentActivity());
        } else {
            grbVar = new grb(psVar.getParentActivity());
        }
        return new pd9(grbVar);
    }
}
