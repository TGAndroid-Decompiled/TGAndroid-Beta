package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class bt extends la {
    public final ct d;

    public bt(ct ctVar) {
        this.d = ctVar;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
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
            return ((at) arrayList.get(i)).a;
        }
        return 0;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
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
            int i4 = xa9Var.f;
            if (i4 == 0) {
                ((fh5) xa9Var.a).setText(atVar.c);
            } else if (i4 == 2) {
                job jobVar = (job) xa9Var.a;
                if (TextUtils.isEmpty(atVar.c)) {
                    jobVar.setFixedSize(12);
                    jobVar.setText(null);
                    return;
                }
                jobVar.setFixedSize(0);
                jobVar.setText(atVar.c);
            } else if (i4 == 1) {
                xnb xnbVar = (xnb) xa9Var.a;
                byte b = atVar.d;
                if (b == 1) {
                    z2 = this.d.d.keep_archived_unmuted;
                    xnbVar.setCheckBoxIcon(0);
                } else if (b == 4) {
                    z2 = this.d.d.keep_archived_folders;
                    xnbVar.setCheckBoxIcon(0);
                } else if (b == 7) {
                    ct ctVar = this.d;
                    boolean z3 = ctVar.d.archive_and_mute_new_noncontact_peers;
                    if (!ctVar.getUserConfig().p() && !this.d.getMessagesController().m4.T0.f) {
                        i3 = 2131232530;
                    }
                    xnbVar.setCheckBoxIcon(i3);
                    z2 = z3;
                } else {
                    return;
                }
                xnbVar.f(atVar.c, z2, z);
            }
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View jobVar;
        ct ctVar = this.d;
        if (i == 0) {
            jobVar = new fh5(ctVar.getParentActivity());
        } else if (i == 1) {
            jobVar = new xnb(ctVar.getParentActivity());
        } else {
            jobVar = new job(ctVar.getParentActivity());
        }
        return new xa9(jobVar);
    }
}
