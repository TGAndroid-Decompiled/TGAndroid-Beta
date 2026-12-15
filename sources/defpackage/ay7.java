package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class ay7 extends dg9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public zx7 f;
    public final q4a h;
    public final NotificationsCustomSettingsActivity n;

    public ay7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        q4a q4aVar = new q4a(true);
        this.h = q4aVar;
        q4aVar.a = new us6(this, (byte) 19);
    }

    @Override
    public final boolean D(fh9 fh9Var) {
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
            q4a q4aVar = this.h;
            int i = this.n.s;
            if (i != 1 && i != 3) {
                z = true;
            } else {
                z = false;
            }
            q4aVar.g(null, true, z, true, false, 0L, false, 0, 0);
            f();
            return;
        }
        tr3 tr3Var = Utilities.g;
        zx7 zx7Var = new zx7(this, str, (byte) 0);
        this.f = zx7Var;
        tr3Var.c(zx7Var, 300L);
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
    public final void t(fh9 fh9Var, int i) {
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((vb5) view).setText(ii6.M0(2131754369, "AddToExceptions"));
            return;
        }
        clc clcVar = (clc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < size) {
            dy7 dy7Var = (dy7) arrayList.get(i);
            CharSequence charSequence = (CharSequence) this.e.get(i);
            if (i == this.d.size() - 1) {
                z = false;
            }
            clcVar.f(dy7Var, charSequence, z);
            clcVar.setAddButtonVisible(false);
            return;
        }
        int i3 = zu2.i(1, i, arrayList);
        ArrayList arrayList2 = this.h.e;
        TLObject tLObject = (TLObject) arrayList2.get(i3);
        String M0 = ii6.M0(2131747534, "NotificationsOn");
        if (i3 != arrayList2.size() - 1) {
            z2 = true;
        }
        clcVar.d(tLObject, null, M0, z2);
        clcVar.setAddButtonVisible(true);
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        View clcVar;
        if (i != 0) {
            clcVar = new vb5(this.c, null);
            clcVar.setBackgroundColor(0);
            clcVar.setTag(-33024);
        } else {
            clcVar = new clc(4, 0, null, this.c, false, true);
        }
        return new fh9(clcVar);
    }
}
