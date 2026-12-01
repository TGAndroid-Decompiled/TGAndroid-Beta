package defpackage;

import android.content.Context;
import org.telegram.ui.ContactsActivity;
public final class mv2 extends rv2 {
    public final ContactsActivity P;

    public mv2(ContactsActivity contactsActivity, Context context, int i, boolean z, gl6 gl6Var, int i2) {
        super(context, i, z, gl6Var, i2);
        this.P = contactsActivity;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv2.R():int");
    }

    @Override
    public final void f() {
        boolean z = false;
        X(false);
        ContactsActivity contactsActivity = this.P;
        tb9 tb9Var = contactsActivity.d;
        if (tb9Var != null && tb9Var.getAdapter() == this) {
            int b = b();
            boolean z2 = contactsActivity.G;
            tb9 tb9Var2 = contactsActivity.d;
            if (z2) {
                if (b != 2) {
                    z = true;
                }
                tb9Var2.setFastScrollVisible(z);
                return;
            }
            if (b != 0) {
                z = true;
            }
            tb9Var2.setFastScrollVisible(z);
        }
    }
}
