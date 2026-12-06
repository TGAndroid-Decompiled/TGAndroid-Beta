package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ts extends na {
    public final us d;

    public ts(us usVar) {
        this.d = usVar;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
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
            return ((ss) arrayList.get(i)).a;
        }
        return 0;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        boolean z2;
        if (i >= 0 && i < this.d.h.size()) {
            ss ssVar = (ss) this.d.h.get(i);
            int i2 = i + 1;
            int i3 = 0;
            if (i2 < this.d.h.size() && ((ss) this.d.h.get(i2)).a == ssVar.a) {
                z = true;
            } else {
                z = false;
            }
            int i4 = ef9Var.f;
            if (i4 == 0) {
                ((vj5) ef9Var.a).setText(ssVar.c);
            } else if (i4 == 2) {
                atb atbVar = (atb) ef9Var.a;
                if (TextUtils.isEmpty(ssVar.c)) {
                    atbVar.setFixedSize(12);
                    atbVar.setText(null);
                    return;
                }
                atbVar.setFixedSize(0);
                atbVar.setText(ssVar.c);
            } else if (i4 == 1) {
                osb osbVar = (osb) ef9Var.a;
                byte b = ssVar.d;
                if (b == 1) {
                    z2 = this.d.d.keep_archived_unmuted;
                    osbVar.setCheckBoxIcon(0);
                } else if (b == 4) {
                    z2 = this.d.d.keep_archived_folders;
                    osbVar.setCheckBoxIcon(0);
                } else if (b == 7) {
                    us usVar = this.d;
                    boolean z3 = usVar.d.archive_and_mute_new_noncontact_peers;
                    if (!usVar.getUserConfig().p() && !this.d.getMessagesController().n4.W0.f) {
                        i3 = 2131232537;
                    }
                    osbVar.setCheckBoxIcon(i3);
                    z2 = z3;
                } else {
                    return;
                }
                osbVar.f(ssVar.c, z2, z);
            }
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View atbVar;
        us usVar = this.d;
        if (i == 0) {
            atbVar = new vj5(usVar.getParentActivity());
        } else if (i == 1) {
            atbVar = new osb(usVar.getParentActivity());
        } else {
            atbVar = new atb(usVar.getParentActivity());
        }
        return new ef9(atbVar);
    }
}
