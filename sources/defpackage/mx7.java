package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class mx7 extends gf9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public lx7 f;
    public final p3a h;
    public final NotificationsCustomSettingsActivity n;

    public mx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        p3a p3aVar = new p3a(true);
        this.h = p3aVar;
        p3aVar.a = new dp6(this, (byte) 20);
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int j = lu2.j(1, i, this.d);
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
            p3a p3aVar = this.h;
            int i = this.n.s;
            if (i != 1 && i != 3) {
                z = true;
            } else {
                z = false;
            }
            p3aVar.g(null, true, z, true, false, 0L, false, 0, 0);
            f();
            return;
        }
        dr3 dr3Var = Utilities.g;
        lx7 lx7Var = new lx7(this, str, (byte) 0);
        this.f = lx7Var;
        dr3Var.c(lx7Var, 300L);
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
    public final void t(ig9 ig9Var, int i) {
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((bb5) view).setText(kh6.M0(2131754369, "AddToExceptions"));
            return;
        }
        kjc kjcVar = (kjc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < size) {
            px7 px7Var = (px7) arrayList.get(i);
            CharSequence charSequence = (CharSequence) this.e.get(i);
            if (i == this.d.size() - 1) {
                z = false;
            }
            kjcVar.f(px7Var, charSequence, z);
            kjcVar.setAddButtonVisible(false);
            return;
        }
        int j = lu2.j(1, i, arrayList);
        ArrayList arrayList2 = this.h.e;
        TLObject tLObject = (TLObject) arrayList2.get(j);
        String M0 = kh6.M0(2131747558, "NotificationsOn");
        if (j != arrayList2.size() - 1) {
            z2 = true;
        }
        kjcVar.d(tLObject, null, M0, z2);
        kjcVar.setAddButtonVisible(true);
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View kjcVar;
        if (i != 0) {
            kjcVar = new bb5(this.c, null);
            kjcVar.setBackgroundColor(0);
            kjcVar.setTag(-33024);
        } else {
            kjcVar = new kjc(4, 0, null, this.c, false, true);
        }
        return new ig9(kjcVar);
    }
}
