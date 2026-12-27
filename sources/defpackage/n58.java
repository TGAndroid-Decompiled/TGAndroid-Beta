package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class n58 extends no9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public m58 f;
    public final oda h;
    public final NotificationsCustomSettingsActivity n;

    public n58(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        oda odaVar = new oda(true);
        this.h = odaVar;
        odaVar.a = new cs6(this, (byte) 24);
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int l = sw2.l(1, i, this.d);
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
            oda odaVar = this.h;
            int i = this.n.s;
            if (i != 1 && i != 3) {
                z = true;
            } else {
                z = false;
            }
            odaVar.g(null, true, z, true, false, 0L, false, 0, 0);
            f();
            return;
        }
        jv3 jv3Var = Utilities.g;
        m58 m58Var = new m58(this, str, (byte) 0);
        this.f = m58Var;
        jv3Var.c(m58Var, 300L);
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
    public final void t(pp9 pp9Var, int i) {
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((mh5) view).setText(qo6.M0(2131754369, "AddToExceptions"));
            return;
        }
        jfe jfeVar = (jfe) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < size) {
            q58 q58Var = (q58) arrayList.get(i);
            CharSequence charSequence = (CharSequence) this.e.get(i);
            if (i == this.d.size() - 1) {
                z = false;
            }
            jfeVar.f(q58Var, charSequence, z);
            jfeVar.setAddButtonVisible(false);
            return;
        }
        int l = sw2.l(1, i, arrayList);
        ArrayList arrayList2 = this.h.e;
        TLObject tLObject = (TLObject) arrayList2.get(l);
        String M0 = qo6.M0(2131747457, "NotificationsOn");
        if (l != arrayList2.size() - 1) {
            z2 = true;
        }
        jfeVar.d(tLObject, null, M0, z2);
        jfeVar.setAddButtonVisible(true);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View jfeVar;
        if (i != 0) {
            jfeVar = new mh5(this.c, null);
            jfeVar.setBackgroundColor(0);
            jfeVar.setTag(-33024);
        } else {
            jfeVar = new jfe(4, 0, null, this.c, false, true);
        }
        return new pp9(jfeVar);
    }
}
