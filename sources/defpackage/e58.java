package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class e58 extends tn9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public d58 f;
    public final wca h;
    public final NotificationsCustomSettingsActivity n;

    public e58(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        wca wcaVar = new wca(true);
        this.h = wcaVar;
        wcaVar.a = new gs6(this, (byte) 23);
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int l = yw2.l(1, i, this.d);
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
            wca wcaVar = this.h;
            int i = this.n.s;
            if (i != 1 && i != 3) {
                z = true;
            } else {
                z = false;
            }
            wcaVar.g(null, true, z, true, false, 0L, false, 0, 0);
            f();
            return;
        }
        nv3 nv3Var = Utilities.g;
        d58 d58Var = new d58(this, str, (byte) 0);
        this.f = d58Var;
        nv3Var.c(d58Var, 300L);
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
    public final void t(vo9 vo9Var, int i) {
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((rh5) view).setText(uo6.M0(2131754369, "AddToExceptions"));
            return;
        }
        vuc vucVar = (vuc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < size) {
            h58 h58Var = (h58) arrayList.get(i);
            CharSequence charSequence = (CharSequence) this.e.get(i);
            if (i == this.d.size() - 1) {
                z = false;
            }
            vucVar.f(h58Var, charSequence, z);
            vucVar.setAddButtonVisible(false);
            return;
        }
        int l = yw2.l(1, i, arrayList);
        ArrayList arrayList2 = this.h.e;
        TLObject tLObject = (TLObject) arrayList2.get(l);
        String M0 = uo6.M0(2131747457, "NotificationsOn");
        if (l != arrayList2.size() - 1) {
            z2 = true;
        }
        vucVar.d(tLObject, null, M0, z2);
        vucVar.setAddButtonVisible(true);
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View vucVar;
        if (i != 0) {
            vucVar = new rh5(this.c, null);
            vucVar.setBackgroundColor(0);
            vucVar.setTag(-33024);
        } else {
            vucVar = new vuc(4, 0, null, this.c, false, true);
        }
        return new vo9(vucVar);
    }
}
