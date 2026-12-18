package defpackage;

import android.content.Context;
import org.telegram.ui.ContactsActivity;
public final class ey2 extends jy2 {
    public final ContactsActivity S;

    public ey2(ContactsActivity contactsActivity, Context context, int i, boolean z, cu6 cu6Var, int i2) {
        super(context, i, z, cu6Var, i2);
        this.S = contactsActivity;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ey2.R():int");
    }

    @Override
    public final void f() {
        boolean z = false;
        X(false);
        ContactsActivity contactsActivity = this.S;
        bn9 bn9Var = contactsActivity.d;
        if (bn9Var != null && bn9Var.getAdapter() == this) {
            int b = b();
            boolean z2 = contactsActivity.J;
            bn9 bn9Var2 = contactsActivity.d;
            if (z2) {
                if (b != 2) {
                    z = true;
                }
                bn9Var2.setFastScrollVisible(z);
                return;
            }
            if (b != 0) {
                z = true;
            }
            bn9Var2.setFastScrollVisible(z);
        }
    }
}
