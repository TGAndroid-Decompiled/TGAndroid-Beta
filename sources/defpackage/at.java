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
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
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
            return ((zs) arrayList.get(i)).a;
        }
        return 0;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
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
            int i4 = hh9Var.f;
            if (i4 == 0) {
                ((yl5) hh9Var.a).setText(zsVar.c);
            } else if (i4 == 2) {
                qvb qvbVar = (qvb) hh9Var.a;
                if (TextUtils.isEmpty(zsVar.c)) {
                    qvbVar.setFixedSize(12);
                    qvbVar.setText(null);
                    return;
                }
                qvbVar.setFixedSize(0);
                qvbVar.setText(zsVar.c);
            } else if (i4 == 1) {
                evb evbVar = (evb) hh9Var.a;
                byte b = zsVar.d;
                if (b == 1) {
                    z2 = this.d.d.keep_archived_unmuted;
                    evbVar.setCheckBoxIcon(0);
                } else if (b == 4) {
                    z2 = this.d.d.keep_archived_folders;
                    evbVar.setCheckBoxIcon(0);
                } else if (b == 7) {
                    bt btVar = this.d;
                    boolean z3 = btVar.d.archive_and_mute_new_noncontact_peers;
                    if (!btVar.getUserConfig().p() && !this.d.getMessagesController().n4.U0.f) {
                        i3 = 2131232539;
                    }
                    evbVar.setCheckBoxIcon(i3);
                    z2 = z3;
                } else {
                    return;
                }
                evbVar.f(zsVar.c, z2, z);
            }
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        View qvbVar;
        bt btVar = this.d;
        if (i == 0) {
            qvbVar = new yl5(btVar.getParentActivity());
        } else if (i == 1) {
            qvbVar = new evb(btVar.getParentActivity());
        } else {
            qvbVar = new qvb(btVar.getParentActivity());
        }
        return new hh9(qvbVar);
    }
}
