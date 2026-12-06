package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class hw7 extends be9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public gw7 f;
    public final u2a h;
    public final NotificationsCustomSettingsActivity n;

    public hw7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        u2a u2aVar = new u2a(true);
        this.h = u2aVar;
        u2aVar.a = new sq6(this, (byte) 19);
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int j = gu2.j(1, i, this.d);
        if (j >= 0 && j < arrayList.size()) {
            return arrayList.get(j);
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
            u2a u2aVar = this.h;
            int i = this.n.s;
            if (i != 1 && i != 3) {
                z = true;
            } else {
                z = false;
            }
            u2aVar.g(null, true, z, true, false, 0L, false, 0, 0);
            f();
            return;
        }
        ar3 ar3Var = Utilities.g;
        gw7 gw7Var = new gw7(this, str, (byte) 0);
        this.f = gw7Var;
        ar3Var.c(gw7Var, 300L);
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
    public final void t(ef9 ef9Var, int i) {
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((w95) view).setText(fg6.M0(2131754369, "AddToExceptions"));
            return;
        }
        ric ricVar = (ric) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < size) {
            kw7 kw7Var = (kw7) arrayList.get(i);
            CharSequence charSequence = (CharSequence) this.e.get(i);
            if (i == this.d.size() - 1) {
                z = false;
            }
            ricVar.f(kw7Var, charSequence, z);
            ricVar.setAddButtonVisible(false);
            return;
        }
        int j = gu2.j(1, i, arrayList);
        ArrayList arrayList2 = this.h.e;
        TLObject tLObject = (TLObject) arrayList2.get(j);
        String M0 = fg6.M0(2131747567, "NotificationsOn");
        if (j != arrayList2.size() - 1) {
            z2 = true;
        }
        ricVar.d(tLObject, null, M0, z2);
        ricVar.setAddButtonVisible(true);
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View ricVar;
        if (i != 0) {
            ricVar = new w95(this.c, null);
            ricVar.setBackgroundColor(0);
            ricVar.setTag(-33024);
        } else {
            ricVar = new ric(4, 0, null, this.c, false, true);
        }
        return new ef9(ricVar);
    }
}
