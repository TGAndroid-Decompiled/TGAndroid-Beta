package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class cy7 extends fg9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public by7 f;
    public final s4a h;
    public final NotificationsCustomSettingsActivity n;

    public cy7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        s4a s4aVar = new s4a(true);
        this.h = s4aVar;
        s4aVar.a = new ws6(this, (byte) 19);
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int i2 = zu2.i(1, i, this.d);
        if (i2 >= 0 && i2 < arrayList.size()) {
            return arrayList.get(i2);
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
            s4a s4aVar = this.h;
            int i = this.n.s;
            if (i != 1 && i != 3) {
                z = true;
            } else {
                z = false;
            }
            s4aVar.g(null, true, z, true, false, 0L, false, 0, 0);
            f();
            return;
        }
        tr3 tr3Var = Utilities.g;
        by7 by7Var = new by7(this, str, (byte) 0);
        this.f = by7Var;
        tr3Var.c(by7Var, 300L);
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
    public final void t(hh9 hh9Var, int i) {
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((yb5) view).setText(ki6.M0(2131754369, "AddToExceptions"));
            return;
        }
        elc elcVar = (elc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < size) {
            fy7 fy7Var = (fy7) arrayList.get(i);
            CharSequence charSequence = (CharSequence) this.e.get(i);
            if (i == this.d.size() - 1) {
                z = false;
            }
            elcVar.f(fy7Var, charSequence, z);
            elcVar.setAddButtonVisible(false);
            return;
        }
        int i3 = zu2.i(1, i, arrayList);
        ArrayList arrayList2 = this.h.e;
        TLObject tLObject = (TLObject) arrayList2.get(i3);
        String M0 = ki6.M0(2131747534, "NotificationsOn");
        if (i3 != arrayList2.size() - 1) {
            z2 = true;
        }
        elcVar.d(tLObject, null, M0, z2);
        elcVar.setAddButtonVisible(true);
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        View elcVar;
        if (i != 0) {
            elcVar = new yb5(this.c, null);
            elcVar.setBackgroundColor(0);
            elcVar.setTag(-33024);
        } else {
            elcVar = new elc(4, 0, null, this.c, false, true);
        }
        return new hh9(elcVar);
    }
}
