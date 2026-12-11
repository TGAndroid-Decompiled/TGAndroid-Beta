package defpackage;

import android.content.Context;
import org.telegram.ui.ContactsActivity;
public final class nw2 extends sw2 {
    public final ContactsActivity P;

    public nw2(ContactsActivity contactsActivity, Context context, int i, boolean z, vn6 vn6Var, int i2) {
        super(context, i, z, vn6Var, i2);
        this.P = contactsActivity;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nw2.R():int");
    }

    @Override
    public final void f() {
        boolean z = false;
        X(false);
        ContactsActivity contactsActivity = this.P;
        ye9 ye9Var = contactsActivity.d;
        if (ye9Var != null && ye9Var.getAdapter() == this) {
            int b = b();
            boolean z2 = contactsActivity.G;
            ye9 ye9Var2 = contactsActivity.d;
            if (z2) {
                if (b != 2) {
                    z = true;
                }
                ye9Var2.setFastScrollVisible(z);
                return;
            }
            if (b != 0) {
                z = true;
            }
            ye9Var2.setFastScrollVisible(z);
        }
    }
}
