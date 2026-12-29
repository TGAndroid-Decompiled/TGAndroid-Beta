package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class nz7 extends bh9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public mz7 f;
    public final q5a h;
    public final NotificationsCustomSettingsActivity n;

    public nz7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        q5a q5aVar = new q5a(true);
        this.h = q5aVar;
        q5aVar.a = new b96(this, (byte) 26);
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int l = eu2.l(1, i, this.d);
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
            q5a q5aVar = this.h;
            int i = this.n.s;
            if (i != 1 && i != 3) {
                z = true;
            } else {
                z = false;
            }
            q5aVar.g(null, true, z, true, false, 0L, false, 0, 0);
            f();
            return;
        }
        js3 js3Var = Utilities.g;
        mz7 mz7Var = new mz7(this, str, (byte) 0);
        this.f = mz7Var;
        js3Var.c(mz7Var, 300L);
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
    public final void t(ci9 ci9Var, int i) {
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((kd5) view).setText(fj6.M0(2131754369, "AddToExceptions"));
            return;
        }
        q9f q9fVar = (q9f) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < size) {
            qz7 qz7Var = (qz7) arrayList.get(i);
            CharSequence charSequence = (CharSequence) this.e.get(i);
            if (i == this.d.size() - 1) {
                z = false;
            }
            q9fVar.f(qz7Var, charSequence, z);
            q9fVar.setAddButtonVisible(false);
            return;
        }
        int l = eu2.l(1, i, arrayList);
        ArrayList arrayList2 = this.h.e;
        TLObject tLObject = (TLObject) arrayList2.get(l);
        String M0 = fj6.M0(2131747424, "NotificationsOn");
        if (l != arrayList2.size() - 1) {
            z2 = true;
        }
        q9fVar.e(tLObject, null, M0, z2);
        q9fVar.setAddButtonVisible(true);
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View q9fVar;
        if (i != 0) {
            q9fVar = new kd5(this.c, null);
            q9fVar.setBackgroundColor(0);
            q9fVar.setTag(-33024);
        } else {
            q9fVar = new q9f(4, 0, null, this.c, false, true);
        }
        return new ci9(q9fVar);
    }
}
