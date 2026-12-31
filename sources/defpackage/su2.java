package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;
public final class su2 extends lz9 {
    public final ContactsActivity O;

    public su2(ContactsActivity contactsActivity, Context context, bm6 bm6Var, boolean z, boolean z2, boolean z3) {
        this.O = contactsActivity;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.L = new ArrayList();
        this.c = context;
        this.h = bm6Var;
        this.r = z;
        this.s = z2;
        this.y = 0L;
        this.w = z3;
        this.x = true;
        sz9 sz9Var = new sz9(true);
        this.f = sz9Var;
        sz9Var.a = new m59(this, (byte) 10);
    }

    @Override
    public final void F() {
        if (!this.H && !this.f.e() && b() == 0) {
            this.O.c.e(false, true);
        }
    }
}
