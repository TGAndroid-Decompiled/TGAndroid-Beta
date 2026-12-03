package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class pu7 extends kc9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ou7 f;
    public final b1a h;
    public final NotificationsCustomSettingsActivity n;

    public pu7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        b1a b1aVar = new b1a(true);
        this.h = b1aVar;
        b1aVar.a = new zp6(this, (byte) 19);
    }

    @Override
    public final boolean D(od9 od9Var) {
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
            b1a b1aVar = this.h;
            int i = this.n.s;
            if (i != 1 && i != 3) {
                z = true;
            } else {
                z = false;
            }
            b1aVar.g(null, true, z, true, false, 0L, false, 0, 0);
            f();
            return;
        }
        uq3 uq3Var = Utilities.g;
        ou7 ou7Var = new ou7(this, str, (byte) 0);
        this.f = ou7Var;
        uq3Var.d(ou7Var, 300L);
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
    public final void t(od9 od9Var, int i) {
        int i2 = od9Var.f;
        View view = od9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((g95) view).setText(of6.M0(2131754369, "AddToExceptions"));
            return;
        }
        ugc ugcVar = (ugc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < size) {
            su7 su7Var = (su7) arrayList.get(i);
            CharSequence charSequence = (CharSequence) this.e.get(i);
            if (i == this.d.size() - 1) {
                z = false;
            }
            ugcVar.f(su7Var, charSequence, z);
            ugcVar.setAddButtonVisible(false);
            return;
        }
        int k = wt2.k(1, i, arrayList);
        ArrayList arrayList2 = this.h.e;
        TLObject tLObject = (TLObject) arrayList2.get(k);
        String M0 = of6.M0(2131747606, "NotificationsOn");
        if (k != arrayList2.size() - 1) {
            z2 = true;
        }
        ugcVar.d(tLObject, null, M0, z2);
        ugcVar.setAddButtonVisible(true);
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View ugcVar;
        if (i != 0) {
            ugcVar = new g95(this.c, null);
            ugcVar.setBackgroundColor(0);
            ugcVar.setTag(-33024);
        } else {
            ugcVar = new ugc(4, 0, null, this.c, false, true);
        }
        return new od9(ugcVar);
    }
}
