package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class qu7 extends lc9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public pu7 f;
    public final c1a h;
    public final NotificationsCustomSettingsActivity n;

    public qu7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        c1a c1aVar = new c1a(true);
        this.h = c1aVar;
        c1aVar.a = new aq6(this, (byte) 19);
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int k = wt2.k(1, i, this.d);
        if (k >= 0 && k < arrayList.size()) {
            return arrayList.get(k);
        }
        return null;
    }

    public final void F(String str) {
        boolean z;
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            this.h.f(null, null);
            c1a c1aVar = this.h;
            int i = this.n.s;
            if (i != 1 && i != 3) {
                z = true;
            } else {
                z = false;
            }
            c1aVar.g(null, true, z, true, false, 0L, false, 0, 0);
            f();
            return;
        }
        uq3 uq3Var = Utilities.g;
        pu7 pu7Var = new pu7(this, str, (byte) 0);
        this.f = pu7Var;
        uq3Var.d(pu7Var, 300L);
    }

    @Override
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        if (!arrayList.isEmpty()) {
            return arrayList.size() + 1 + size;
        }
        return size;
    }

    @Override
    public final int d(int i) {
        if (i == this.d.size()) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((h95) view).setText(pf6.M0(2131754369, "AddToExceptions"));
            return;
        }
        vgc vgcVar = (vgc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < size) {
            tu7 tu7Var = (tu7) arrayList.get(i);
            CharSequence charSequence = (CharSequence) this.e.get(i);
            if (i == this.d.size() - 1) {
                z = false;
            }
            vgcVar.f(tu7Var, charSequence, z);
            vgcVar.setAddButtonVisible(false);
            return;
        }
        int k = wt2.k(1, i, arrayList);
        ArrayList arrayList2 = this.h.e;
        TLObject tLObject = (TLObject) arrayList2.get(k);
        String M0 = pf6.M0(2131747606, "NotificationsOn");
        if (k != arrayList2.size() - 1) {
            z2 = true;
        }
        vgcVar.d(tLObject, null, M0, z2);
        vgcVar.setAddButtonVisible(true);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View vgcVar;
        if (i != 0) {
            vgcVar = new h95(this.c, null);
            vgcVar.setBackgroundColor(0);
            vgcVar.setTag(-33024);
        } else {
            vgcVar = new vgc(4, 0, null, this.c, false, true);
        }
        return new pd9(vgcVar);
    }
}
