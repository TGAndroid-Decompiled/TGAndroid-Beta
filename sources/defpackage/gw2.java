package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;
public final class gw2 extends o3a {
    public final ContactsActivity O;

    public gw2(ContactsActivity contactsActivity, Context context, xo6 xo6Var, boolean z, boolean z2, boolean z3) {
        this.O = contactsActivity;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.L = new ArrayList();
        this.c = context;
        this.h = xo6Var;
        this.r = z;
        this.s = z2;
        this.y = 0L;
        this.w = z3;
        this.x = true;
        v3a v3aVar = new v3a(true);
        this.f = v3aVar;
        v3aVar.a = new q19(this, (byte) 11);
    }

    @Override
    public final void F() {
        if (!this.H && !this.f.e() && b() == 0) {
            this.O.c.e(false, true);
        }
    }
}
