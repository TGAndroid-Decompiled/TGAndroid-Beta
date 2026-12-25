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
    public final void t(vo9 vo9Var, int i) {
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
            int i4 = vo9Var.f;
            if (i4 == 0) {
                ((tr5) vo9Var.a).setText(buVar.c);
            } else if (i4 == 2) {
                m4c m4cVar = (m4c) vo9Var.a;
                if (TextUtils.isEmpty(buVar.c)) {
                    m4cVar.setFixedSize(12);
                    m4cVar.setText(null);
                    return;
                }
                m4cVar.setFixedSize(0);
                m4cVar.setText(buVar.c);
            } else if (i4 == 1) {
                a4c a4cVar = (a4c) vo9Var.a;
                byte b = buVar.d;
                if (b == 1) {
                    z2 = this.d.d.keep_archived_unmuted;
                    a4cVar.setCheckBoxIcon(0);
                } else if (b == 4) {
                    z2 = this.d.d.keep_archived_folders;
                    a4cVar.setCheckBoxIcon(0);
                } else if (b == 7) {
                    du duVar = this.d;
                    boolean z3 = duVar.d.archive_and_mute_new_noncontact_peers;
                    if (!duVar.getUserConfig().p() && !this.d.getMessagesController().r4.a1.f) {
                        i3 = 2131232544;
                    }
                    a4cVar.setCheckBoxIcon(i3);
                    z2 = z3;
                } else {
                    return;
                }
                a4cVar.f(buVar.c, z2, z);
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View m4cVar;
        du duVar = this.d;
        if (i == 0) {
            m4cVar = new tr5(duVar.getParentActivity());
        } else if (i == 1) {
            m4cVar = new a4c(duVar.getParentActivity());
        } else {
            m4cVar = new m4c(duVar.getParentActivity());
        }
        return new vo9(m4cVar);
    }
}
