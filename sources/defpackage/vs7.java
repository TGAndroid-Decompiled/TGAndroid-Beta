package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class vs7 extends qa9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public us7 f;
    public final jz9 h;
    public final NotificationsCustomSettingsActivity n;

    public vs7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        jz9 jz9Var = new jz9(true);
        this.h = jz9Var;
        jz9Var.a = new fp6(this, (byte) 19);
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int k = ls2.k(1, i, this.d);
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
            jz9 jz9Var = this.h;
            int i = this.n.s;
            if (i != 1 && i != 3) {
                z = true;
            } else {
                z = false;
            }
            jz9Var.g(null, true, z, true, false, 0L, false, 0, 0);
            f();
            return;
        }
        gp3 gp3Var = Utilities.g;
        us7 us7Var = new us7(this, str, (byte) 0);
        this.f = us7Var;
        gp3Var.d(us7Var, 300L);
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
    public final void t(ub9 ub9Var, int i) {
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((p75) view).setText(xd6.M0(2131754369, "AddToExceptions"));
            return;
        }
        tec tecVar = (tec) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < size) {
            ys7 ys7Var = (ys7) arrayList.get(i);
            CharSequence charSequence = (CharSequence) this.e.get(i);
            if (i == this.d.size() - 1) {
                z = false;
            }
            tecVar.f(ys7Var, charSequence, z);
            tecVar.setAddButtonVisible(false);
            return;
        }
        int k = ls2.k(1, i, arrayList);
        ArrayList arrayList2 = this.h.e;
        TLObject tLObject = (TLObject) arrayList2.get(k);
        String M0 = xd6.M0(2131747611, "NotificationsOn");
        if (k != arrayList2.size() - 1) {
            z2 = true;
        }
        tecVar.d(tLObject, null, M0, z2);
        tecVar.setAddButtonVisible(true);
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View tecVar;
        if (i != 0) {
            tecVar = new p75(this.c, null);
            tecVar.setBackgroundColor(0);
            tecVar.setTag(-33024);
        } else {
            tecVar = new tec(4, 0, null, this.c, false, true);
        }
        return new ub9(tecVar);
    }
}
