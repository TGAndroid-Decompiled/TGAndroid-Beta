package defpackage;

import android.content.Context;
import org.telegram.ui.ContactsActivity;
public final class fw2 extends kw2 {
    public final ContactsActivity P;

    public fw2(ContactsActivity contactsActivity, Context context, int i, boolean z, zl6 zl6Var, int i2) {
        super(context, i, z, zl6Var, i2);
        this.P = contactsActivity;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw2.R():int");
    }

    @Override
    public final void f() {
        boolean z = false;
        X(false);
        ContactsActivity contactsActivity = this.P;
        lc9 lc9Var = contactsActivity.d;
        if (lc9Var != null && lc9Var.getAdapter() == this) {
            int b = b();
            boolean z2 = contactsActivity.G;
            lc9 lc9Var2 = contactsActivity.d;
            if (z2) {
                if (b != 2) {
                    z = true;
                }
                lc9Var2.setFastScrollVisible(z);
                return;
            }
            if (b != 0) {
                z = true;
            }
            lc9Var2.setFastScrollVisible(z);
        }
    }
}
