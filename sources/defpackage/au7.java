package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class au7 extends tb9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public zt7 f;
    public final m0a h;
    public final NotificationsCustomSettingsActivity n;

    public au7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        m0a m0aVar = new m0a(true);
        this.h = m0aVar;
        m0aVar.a = new gp6(this, (byte) 19);
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int k = et2.k(1, i, this.d);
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
            m0a m0aVar = this.h;
            int i = this.n.s;
            if (i != 1 && i != 3) {
                z = true;
            } else {
                z = false;
            }
            m0aVar.g(null, true, z, true, false, 0L, false, 0, 0);
            f();
            return;
        }
        zp3 zp3Var = Utilities.g;
        zt7 zt7Var = new zt7(this, str, (byte) 0);
        this.f = zt7Var;
        zp3Var.d(zt7Var, 300L);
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
    public final void t(zc9 zc9Var, int i) {
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((m85) view).setText(ue6.M0(2131754369, "AddToExceptions"));
            return;
        }
        agc agcVar = (agc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < size) {
            du7 du7Var = (du7) arrayList.get(i);
            CharSequence charSequence = (CharSequence) this.e.get(i);
            if (i == this.d.size() - 1) {
                z = false;
            }
            agcVar.f(du7Var, charSequence, z);
            agcVar.setAddButtonVisible(false);
            return;
        }
        int k = et2.k(1, i, arrayList);
        ArrayList arrayList2 = this.h.e;
        TLObject tLObject = (TLObject) arrayList2.get(k);
        String M0 = ue6.M0(2131747606, "NotificationsOn");
        if (k != arrayList2.size() - 1) {
            z2 = true;
        }
        agcVar.d(tLObject, null, M0, z2);
        agcVar.setAddButtonVisible(true);
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        View agcVar;
        if (i != 0) {
            agcVar = new m85(this.c, null);
            agcVar.setBackgroundColor(0);
            agcVar.setTag(-33024);
        } else {
            agcVar = new agc(4, 0, null, this.c, false, true);
        }
        return new zc9(agcVar);
    }
}
