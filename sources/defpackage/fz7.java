package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class fz7 extends ai9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ez7 f;
    public final m6a h;
    public final NotificationsCustomSettingsActivity n;

    public fz7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        m6a m6aVar = new m6a(true);
        this.h = m6aVar;
        m6aVar.a = new rq6(this, (byte) 21);
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int i2 = xu2.i(1, i, this.d);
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
            m6a m6aVar = this.h;
            int i = this.n.s;
            if (i != 1 && i != 3) {
                z = true;
            } else {
                z = false;
            }
            m6aVar.g(null, true, z, true, false, 0L, false, 0, 0);
            f();
            return;
        }
        wr3 wr3Var = Utilities.g;
        ez7 ez7Var = new ez7(this, str, (byte) 0);
        this.f = ez7Var;
        wr3Var.c(ez7Var, 300L);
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
    public final void t(cj9 cj9Var, int i) {
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((ec5) view).setText(wi6.M0(2131754369, "AddToExceptions"));
            return;
        }
        wnc wncVar = (wnc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < size) {
            iz7 iz7Var = (iz7) arrayList.get(i);
            CharSequence charSequence = (CharSequence) this.e.get(i);
            if (i == this.d.size() - 1) {
                z = false;
            }
            wncVar.f(iz7Var, charSequence, z);
            wncVar.setAddButtonVisible(false);
            return;
        }
        int i3 = xu2.i(1, i, arrayList);
        ArrayList arrayList2 = this.h.e;
        TLObject tLObject = (TLObject) arrayList2.get(i3);
        String M0 = wi6.M0(2131747485, "NotificationsOn");
        if (i3 != arrayList2.size() - 1) {
            z2 = true;
        }
        wncVar.d(tLObject, null, M0, z2);
        wncVar.setAddButtonVisible(true);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View wncVar;
        if (i != 0) {
            wncVar = new ec5(this.c, null);
            wncVar.setBackgroundColor(0);
            wncVar.setTag(-33024);
        } else {
            wncVar = new wnc(4, 0, null, this.c, false, true);
        }
        return new cj9(wncVar);
    }
}
