package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;
public final class ez2 extends pca {
    public final ContactsActivity O;

    public ez2(ContactsActivity contactsActivity, Context context, jv6 jv6Var, boolean z, boolean z2, boolean z3) {
        this.O = contactsActivity;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.L = new ArrayList();
        this.c = context;
        this.h = jv6Var;
        this.r = z;
        this.s = z2;
        this.y = 0L;
        this.w = z3;
        this.x = true;
        wca wcaVar = new wca(true);
        this.f = wcaVar;
        wcaVar.a = new nca(this);
    }

    @Override
    public final void F() {
        if (!this.H && !this.f.e() && b() == 0) {
            this.O.c.e(false, true);
        }
    }
}
