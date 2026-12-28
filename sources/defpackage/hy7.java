package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class hy7 extends jf9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public gy7 f;
    public final v3a h;
    public final NotificationsCustomSettingsActivity n;

    public hy7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        v3a v3aVar = new v3a(true);
        this.h = v3aVar;
        v3aVar.a = new vl6(this, (byte) 23);
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int l = du2.l(1, i, this.d);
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
            v3a v3aVar = this.h;
            int i = this.n.s;
            if (i != 1 && i != 3) {
                z = true;
            } else {
                z = false;
            }
            v3aVar.g(null, true, z, true, false, 0L, false, 0, 0);
            f();
            return;
        }
        is3 is3Var = Utilities.g;
        gy7 gy7Var = new gy7(this, str, (byte) 0);
        this.f = gy7Var;
        is3Var.c(gy7Var, 300L);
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
    public final void t(kg9 kg9Var, int i) {
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((id5) view).setText(ki6.M0(2131754369, "AddToExceptions"));
            return;
        }
        y5f y5fVar = (y5f) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < size) {
            ky7 ky7Var = (ky7) arrayList.get(i);
            CharSequence charSequence = (CharSequence) this.e.get(i);
            if (i == this.d.size() - 1) {
                z = false;
            }
            y5fVar.f(ky7Var, charSequence, z);
            y5fVar.setAddButtonVisible(false);
            return;
        }
        int l = du2.l(1, i, arrayList);
        ArrayList arrayList2 = this.h.e;
        TLObject tLObject = (TLObject) arrayList2.get(l);
        String M0 = ki6.M0(2131747457, "NotificationsOn");
        if (l != arrayList2.size() - 1) {
            z2 = true;
        }
        y5fVar.e(tLObject, null, M0, z2);
        y5fVar.setAddButtonVisible(true);
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View y5fVar;
        if (i != 0) {
            y5fVar = new id5(this.c, null);
            y5fVar.setBackgroundColor(0);
            y5fVar.setTag(-33024);
        } else {
            y5fVar = new y5f(4, 0, null, this.c, false, true);
        }
        return new kg9(y5fVar);
    }
}
