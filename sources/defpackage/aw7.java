package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class aw7 extends sd9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public zv7 f;
    public final j2a h;
    public final NotificationsCustomSettingsActivity n;

    public aw7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        j2a j2aVar = new j2a(true);
        this.h = j2aVar;
        j2aVar.a = new mq6(this, (byte) 19);
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int k = zt2.k(1, i, this.d);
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
            j2a j2aVar = this.h;
            int i = this.n.s;
            if (i != 1 && i != 3) {
                z = true;
            } else {
                z = false;
            }
            j2aVar.g(null, true, z, true, false, 0L, false, 0, 0);
            f();
            return;
        }
        vq3 vq3Var = Utilities.g;
        zv7 zv7Var = new zv7(this, str, (byte) 0);
        this.f = zv7Var;
        vq3Var.c(zv7Var, 300L);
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
    public final void t(ue9 ue9Var, int i) {
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((q95) view).setText(ag6.M0(2131754369, "AddToExceptions"));
            return;
        }
        kic kicVar = (kic) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < size) {
            dw7 dw7Var = (dw7) arrayList.get(i);
            CharSequence charSequence = (CharSequence) this.e.get(i);
            if (i == this.d.size() - 1) {
                z = false;
            }
            kicVar.f(dw7Var, charSequence, z);
            kicVar.setAddButtonVisible(false);
            return;
        }
        int k = zt2.k(1, i, arrayList);
        ArrayList arrayList2 = this.h.e;
        TLObject tLObject = (TLObject) arrayList2.get(k);
        String M0 = ag6.M0(2131747566, "NotificationsOn");
        if (k != arrayList2.size() - 1) {
            z2 = true;
        }
        kicVar.d(tLObject, null, M0, z2);
        kicVar.setAddButtonVisible(true);
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View kicVar;
        if (i != 0) {
            kicVar = new q95(this.c, null);
            kicVar.setBackgroundColor(0);
            kicVar.setTag(-33024);
        } else {
            kicVar = new kic(4, 0, null, this.c, false, true);
        }
        return new ue9(kicVar);
    }
}
