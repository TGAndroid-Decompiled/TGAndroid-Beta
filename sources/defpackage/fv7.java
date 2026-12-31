package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class fv7 extends qb9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ev7 f;
    public final sz9 h;
    public final NotificationsCustomSettingsActivity n;

    public fv7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        sz9 sz9Var = new sz9(true);
        this.h = sz9Var;
        sz9Var.a = new q56(this, (byte) 28);
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int l = os2.l(1, i, this.d);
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
            sz9 sz9Var = this.h;
            int i = this.n.s;
            if (i != 1 && i != 3) {
                z = true;
            } else {
                z = false;
            }
            sz9Var.g(null, true, z, true, false, 0L, false, 0, 0);
            f();
            return;
        }
        tq3 tq3Var = Utilities.g;
        ev7 ev7Var = new ev7(this, str, (byte) 0);
        this.f = ev7Var;
        tq3Var.c(ev7Var, 300L);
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
    public final void t(rc9 rc9Var, int i) {
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((qa5) view).setText(rf6.M0(2131754369, "AddToExceptions"));
            return;
        }
        whf whfVar = (whf) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < size) {
            iv7 iv7Var = (iv7) arrayList.get(i);
            CharSequence charSequence = (CharSequence) this.e.get(i);
            if (i == this.d.size() - 1) {
                z = false;
            }
            whfVar.f(iv7Var, charSequence, z);
            whfVar.setAddButtonVisible(false);
            return;
        }
        int l = os2.l(1, i, arrayList);
        ArrayList arrayList2 = this.h.e;
        TLObject tLObject = (TLObject) arrayList2.get(l);
        String M0 = rf6.M0(2131747424, "NotificationsOn");
        if (l != arrayList2.size() - 1) {
            z2 = true;
        }
        whfVar.e(tLObject, null, M0, z2);
        whfVar.setAddButtonVisible(true);
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        View whfVar;
        if (i != 0) {
            whfVar = new qa5(this.c, null);
            whfVar.setBackgroundColor(0);
            whfVar.setTag(-33024);
        } else {
            whfVar = new whf(4, 0, null, this.c, false, true);
        }
        return new rc9(whfVar);
    }
}
