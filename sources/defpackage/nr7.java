package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class nr7 extends k99 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public mr7 f;
    public final cy9 h;
    public final NotificationsCustomSettingsActivity n;

    public nr7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        cy9 cy9Var = new cy9(true);
        this.h = cy9Var;
        cy9Var.a = new gn6(this, (byte) 20);
    }

    @Override
    public final boolean D(na9 na9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int k = ks2.k(1, i, this.d);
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
            cy9 cy9Var = this.h;
            int i = this.n.s;
            if (i != 1 && i != 3) {
                z = true;
            } else {
                z = false;
            }
            cy9Var.g(null, true, z, true, false, 0L, false, 0, 0);
            f();
            return;
        }
        dp3 dp3Var = Utilities.g;
        mr7 mr7Var = new mr7(this, str, (byte) 0);
        this.f = mr7Var;
        dp3Var.d(mr7Var, 300L);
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
    public final void t(na9 na9Var, int i) {
        int i2 = na9Var.f;
        View view = na9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((m65) view).setText(sc6.M0(2131754369, "AddToExceptions"));
            return;
        }
        mdc mdcVar = (mdc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < size) {
            qr7 qr7Var = (qr7) arrayList.get(i);
            CharSequence charSequence = (CharSequence) this.e.get(i);
            if (i == this.d.size() - 1) {
                z = false;
            }
            mdcVar.f(qr7Var, charSequence, z);
            mdcVar.setAddButtonVisible(false);
            return;
        }
        int k = ks2.k(1, i, arrayList);
        ArrayList arrayList2 = this.h.e;
        TLObject tLObject = (TLObject) arrayList2.get(k);
        String M0 = sc6.M0(2131747611, "NotificationsOn");
        if (k != arrayList2.size() - 1) {
            z2 = true;
        }
        mdcVar.d(tLObject, null, M0, z2);
        mdcVar.setAddButtonVisible(true);
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View mdcVar;
        if (i != 0) {
            mdcVar = new m65(this.c, null);
            mdcVar.setBackgroundColor(0);
            mdcVar.setTag(-33024);
        } else {
            mdcVar = new mdc(4, 0, null, this.c, false, true);
        }
        return new na9(mdcVar);
    }
}
