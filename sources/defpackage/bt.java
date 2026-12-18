package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class bt extends oa {
    public final ct d;

    public bt(ct ctVar) {
        this.d = ctVar;
    }

    @Override
    public final int b() {
        return this.d.h.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i >= 0 && i < arrayList.size()) {
            return ((at) arrayList.get(i)).a;
        }
        return 0;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        boolean z;
        boolean z2;
        if (i >= 0 && i < this.d.h.size()) {
            at atVar = (at) this.d.h.get(i);
            int i2 = i + 1;
            int i3 = 0;
            if (i2 < this.d.h.size() && ((at) this.d.h.get(i2)).a == atVar.a) {
                z = true;
            } else {
                z = false;
            }
            int i4 = co9Var.f;
            if (i4 == 0) {
                ((qq5) co9Var.a).setText(atVar.c);
            } else if (i4 == 2) {
                r3c r3cVar = (r3c) co9Var.a;
                if (TextUtils.isEmpty(atVar.c)) {
                    r3cVar.setFixedSize(12);
                    r3cVar.setText(null);
                    return;
                }
                r3cVar.setFixedSize(0);
                r3cVar.setText(atVar.c);
            } else if (i4 == 1) {
                f3c f3cVar = (f3c) co9Var.a;
                byte b = atVar.d;
                if (b == 1) {
                    z2 = this.d.d.keep_archived_unmuted;
                    f3cVar.setCheckBoxIcon(0);
                } else if (b == 4) {
                    z2 = this.d.d.keep_archived_folders;
                    f3cVar.setCheckBoxIcon(0);
                } else if (b == 7) {
                    ct ctVar = this.d;
                    boolean z3 = ctVar.d.archive_and_mute_new_noncontact_peers;
                    if (!ctVar.getUserConfig().p() && !this.d.getMessagesController().q4.V0.f) {
                        i3 = 2131232543;
                    }
                    f3cVar.setCheckBoxIcon(i3);
                    z2 = z3;
                } else {
                    return;
                }
                f3cVar.f(atVar.c, z2, z);
            }
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View r3cVar;
        ct ctVar = this.d;
        if (i == 0) {
            r3cVar = new qq5(ctVar.getParentActivity());
        } else if (i == 1) {
            r3cVar = new f3c(ctVar.getParentActivity());
        } else {
            r3cVar = new r3c(ctVar.getParentActivity());
        }
        return new co9(r3cVar);
    }
}
