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
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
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
            return ((ns) arrayList.get(i)).a;
        }
        return 0;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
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
            int i4 = ue9Var.f;
            if (i4 == 0) {
                ((pj5) ue9Var.a).setText(nsVar.c);
            } else if (i4 == 2) {
                tsb tsbVar = (tsb) ue9Var.a;
                if (TextUtils.isEmpty(nsVar.c)) {
                    tsbVar.setFixedSize(12);
                    tsbVar.setText(null);
                    return;
                }
                tsbVar.setFixedSize(0);
                tsbVar.setText(nsVar.c);
            } else if (i4 == 1) {
                hsb hsbVar = (hsb) ue9Var.a;
                byte b = nsVar.d;
                if (b == 1) {
                    z2 = this.d.d.keep_archived_unmuted;
                    hsbVar.setCheckBoxIcon(0);
                } else if (b == 4) {
                    z2 = this.d.d.keep_archived_folders;
                    hsbVar.setCheckBoxIcon(0);
                } else if (b == 7) {
                    ps psVar = this.d;
                    boolean z3 = psVar.d.archive_and_mute_new_noncontact_peers;
                    if (!psVar.getUserConfig().p() && !this.d.getMessagesController().n4.W0.f) {
                        i3 = 2131232537;
                    }
                    hsbVar.setCheckBoxIcon(i3);
                    z2 = z3;
                } else {
                    return;
                }
                hsbVar.f(nsVar.c, z2, z);
            }
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View tsbVar;
        ps psVar = this.d;
        if (i == 0) {
            tsbVar = new pj5(psVar.getParentActivity());
        } else if (i == 1) {
            tsbVar = new hsb(psVar.getParentActivity());
        } else {
            tsbVar = new tsb(psVar.getParentActivity());
        }
        return new ue9(tsbVar);
    }
}
