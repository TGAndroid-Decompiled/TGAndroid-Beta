package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class cu extends oa {
    public final du d;

    public cu(du duVar) {
        this.d = duVar;
    }

    @Override
    public final int b() {
        return this.d.h.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i >= 0 && i < arrayList.size()) {
            return ((bu) arrayList.get(i)).a;
        }
        return 0;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        boolean z2;
        if (i >= 0 && i < this.d.h.size()) {
            bu buVar = (bu) this.d.h.get(i);
            int i2 = i + 1;
            int i3 = 0;
            if (i2 < this.d.h.size() && ((bu) this.d.h.get(i2)).a == buVar.a) {
                z = true;
            } else {
                z = false;
            }
            int i4 = vp9Var.f;
            if (i4 == 0) {
                ((xr5) vp9Var.a).setText(buVar.c);
            } else if (i4 == 2) {
                s5c s5cVar = (s5c) vp9Var.a;
                if (TextUtils.isEmpty(buVar.c)) {
                    s5cVar.setFixedSize(12);
                    s5cVar.setText(null);
                    return;
                }
                s5cVar.setFixedSize(0);
                s5cVar.setText(buVar.c);
            } else if (i4 == 1) {
                g5c g5cVar = (g5c) vp9Var.a;
                byte b = buVar.d;
                if (b == 1) {
                    z2 = this.d.d.keep_archived_unmuted;
                    g5cVar.setCheckBoxIcon(0);
                } else if (b == 4) {
                    z2 = this.d.d.keep_archived_folders;
                    g5cVar.setCheckBoxIcon(0);
                } else if (b == 7) {
                    du duVar = this.d;
                    boolean z3 = duVar.d.archive_and_mute_new_noncontact_peers;
                    if (!duVar.getUserConfig().p() && !this.d.getMessagesController().r4.a1.f) {
                        i3 = 2131232544;
                    }
                    g5cVar.setCheckBoxIcon(i3);
                    z2 = z3;
                } else {
                    return;
                }
                g5cVar.f(buVar.c, z2, z);
            }
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View s5cVar;
        du duVar = this.d;
        if (i == 0) {
            s5cVar = new xr5(duVar.getParentActivity());
        } else if (i == 1) {
            s5cVar = new g5c(duVar.getParentActivity());
        } else {
            s5cVar = new s5c(duVar.getParentActivity());
        }
        return new vp9(s5cVar);
    }
}
