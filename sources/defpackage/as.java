package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class as extends ka {
    public final bs d;

    public as(bs bsVar) {
        this.d = bsVar;
    }

    @Override
    public final int b() {
        return this.d.h.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i >= 0 && i < arrayList.size()) {
            return ((zr) arrayList.get(i)).a;
        }
        return 0;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        boolean z;
        boolean z2;
        if (i >= 0 && i < this.d.h.size()) {
            zr zrVar = (zr) this.d.h.get(i);
            int i2 = i + 1;
            int i3 = 0;
            if (i2 < this.d.h.size() && ((zr) this.d.h.get(i2)).a == zrVar.a) {
                z = true;
            } else {
                z = false;
            }
            int i4 = zc9Var.f;
            if (i4 == 0) {
                ((li5) zc9Var.a).setText(zrVar.c);
            } else if (i4 == 2) {
                nqb nqbVar = (nqb) zc9Var.a;
                if (TextUtils.isEmpty(zrVar.c)) {
                    nqbVar.setFixedSize(12);
                    nqbVar.setText(null);
                    return;
                }
                nqbVar.setFixedSize(0);
                nqbVar.setText(zrVar.c);
            } else if (i4 == 1) {
                bqb bqbVar = (bqb) zc9Var.a;
                byte b = zrVar.d;
                if (b == 1) {
                    z2 = this.d.d.keep_archived_unmuted;
                    bqbVar.setCheckBoxIcon(0);
                } else if (b == 4) {
                    z2 = this.d.d.keep_archived_folders;
                    bqbVar.setCheckBoxIcon(0);
                } else if (b == 7) {
                    bs bsVar = this.d;
                    boolean z3 = bsVar.d.archive_and_mute_new_noncontact_peers;
                    if (!bsVar.getUserConfig().p() && !this.d.getMessagesController().l4.U0.f) {
                        i3 = 2131232533;
                    }
                    bqbVar.setCheckBoxIcon(i3);
                    z2 = z3;
                } else {
                    return;
                }
                bqbVar.f(zrVar.c, z2, z);
            }
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        View nqbVar;
        bs bsVar = this.d;
        if (i == 0) {
            nqbVar = new li5(bsVar.getParentActivity());
        } else if (i == 1) {
            nqbVar = new bqb(bsVar.getParentActivity());
        } else {
            nqbVar = new nqb(bsVar.getParentActivity());
        }
        return new zc9(nqbVar);
    }
}
