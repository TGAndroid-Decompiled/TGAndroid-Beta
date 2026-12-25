package defpackage;

import android.content.Context;
import org.telegram.ui.ContactsActivity;
public final class fz2 extends kz2 {
    public final ContactsActivity S;

    public fz2(ContactsActivity contactsActivity, Context context, int i, boolean z, jv6 jv6Var, int i2) {
        super(context, i, z, jv6Var, i2);
        this.S = contactsActivity;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fz2.R():int");
    }

    @Override
    public final void f() {
        boolean z = false;
        X(false);
        ContactsActivity contactsActivity = this.S;
        un9 un9Var = contactsActivity.d;
        if (un9Var != null && un9Var.getAdapter() == this) {
            int b = b();
            boolean z2 = contactsActivity.J;
            un9 un9Var2 = contactsActivity.d;
            if (z2) {
                if (b != 2) {
                    z = true;
                }
                un9Var2.setFastScrollVisible(z);
                return;
            }
            if (b != 0) {
                z = true;
            }
            un9Var2.setFastScrollVisible(z);
        }
    }
}
