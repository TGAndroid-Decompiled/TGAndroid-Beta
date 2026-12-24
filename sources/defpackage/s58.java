package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class s58 extends to9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public r58 f;
    public final wda h;
    public final NotificationsCustomSettingsActivity n;

    public s58(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        wda wdaVar = new wda(true);
        this.h = wdaVar;
        wdaVar.a = new xs6(this, (byte) 23);
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int l = ax2.l(1, i, this.d);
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
            wda wdaVar = this.h;
            int i = this.n.s;
            if (i != 1 && i != 3) {
                z = true;
            } else {
                z = false;
            }
            wdaVar.g(null, true, z, true, false, 0L, false, 0, 0);
            f();
            return;
        }
        pv3 pv3Var = Utilities.g;
        r58 r58Var = new r58(this, str, (byte) 0);
        this.f = r58Var;
        pv3Var.c(r58Var, 300L);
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
    public final void t(vp9 vp9Var, int i) {
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((vh5) view).setText(xo6.M0(2131754369, "AddToExceptions"));
            return;
        }
        ewc ewcVar = (ewc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < size) {
            v58 v58Var = (v58) arrayList.get(i);
            CharSequence charSequence = (CharSequence) this.e.get(i);
            if (i == this.d.size() - 1) {
                z = false;
            }
            ewcVar.f(v58Var, charSequence, z);
            ewcVar.setAddButtonVisible(false);
            return;
        }
        int l = ax2.l(1, i, arrayList);
        ArrayList arrayList2 = this.h.e;
        TLObject tLObject = (TLObject) arrayList2.get(l);
        String M0 = xo6.M0(2131747454, "NotificationsOn");
        if (l != arrayList2.size() - 1) {
            z2 = true;
        }
        ewcVar.d(tLObject, null, M0, z2);
        ewcVar.setAddButtonVisible(true);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View ewcVar;
        if (i != 0) {
            ewcVar = new vh5(this.c, null);
            ewcVar.setBackgroundColor(0);
            ewcVar.setTag(-33024);
        } else {
            ewcVar = new ewc(4, 0, null, this.c, false, true);
        }
        return new vp9(ewcVar);
    }
}
