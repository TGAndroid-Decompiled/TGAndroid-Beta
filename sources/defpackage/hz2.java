package defpackage;

import android.content.Context;
import org.telegram.ui.ContactsActivity;
public final class hz2 extends mz2 {
    public final ContactsActivity S;

    public hz2(ContactsActivity contactsActivity, Context context, int i, boolean z, mv6 mv6Var, int i2) {
        super(context, i, z, mv6Var, i2);
        this.S = contactsActivity;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hz2.R():int");
    }

    @Override
    public final void f() {
        boolean z = false;
        X(false);
        ContactsActivity contactsActivity = this.S;
        uo9 uo9Var = contactsActivity.d;
        if (uo9Var != null && uo9Var.getAdapter() == this) {
            int b = b();
            boolean z2 = contactsActivity.J;
            uo9 uo9Var2 = contactsActivity.d;
            if (z2) {
                if (b != 2) {
                    z = true;
                }
                uo9Var2.setFastScrollVisible(z);
                return;
            }
            if (b != 0) {
                z = true;
            }
            uo9Var2.setFastScrollVisible(z);
        }
    }
}
