package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class d48 extends an9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public c48 f;
    public final ica h;
    public final NotificationsCustomSettingsActivity n;

    public d48(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        ica icaVar = new ica(true);
        this.h = icaVar;
        icaVar.a = new vw6(this, (byte) 20);
    }

    @Override
    public final boolean D(co9 co9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int l = xv2.l(1, i, this.d);
        if (l >= 0 && l < arrayList.size()) {
            return arrayList.get(l);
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
            ica icaVar = this.h;
            int i = this.n.s;
            if (i != 1 && i != 3) {
                z = true;
            } else {
                z = false;
            }
            icaVar.g(null, true, z, true, false, 0L, false, 0, 0);
            f();
            return;
        }
        iu3 iu3Var = Utilities.g;
        c48 c48Var = new c48(this, str, (byte) 0);
        this.f = c48Var;
        iu3Var.c(c48Var, 300L);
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
    public final void t(co9 co9Var, int i) {
        int i2 = co9Var.f;
        View view = co9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((og5) view).setText(on6.M0(2131754369, "AddToExceptions"));
            return;
        }
        wtc wtcVar = (wtc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < size) {
            g48 g48Var = (g48) arrayList.get(i);
            CharSequence charSequence = (CharSequence) this.e.get(i);
            if (i == this.d.size() - 1) {
                z = false;
            }
            wtcVar.f(g48Var, charSequence, z);
            wtcVar.setAddButtonVisible(false);
            return;
        }
        int l = xv2.l(1, i, arrayList);
        ArrayList arrayList2 = this.h.e;
        TLObject tLObject = (TLObject) arrayList2.get(l);
        String M0 = on6.M0(2131747498, "NotificationsOn");
        if (l != arrayList2.size() - 1) {
            z2 = true;
        }
        wtcVar.d(tLObject, null, M0, z2);
        wtcVar.setAddButtonVisible(true);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View wtcVar;
        if (i != 0) {
            wtcVar = new og5(this.c, null);
            wtcVar.setBackgroundColor(0);
            wtcVar.setTag(-33024);
        } else {
            wtcVar = new wtc(4, 0, null, this.c, false, true);
        }
        return new co9(wtcVar);
    }
}
