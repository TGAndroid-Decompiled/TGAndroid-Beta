package defpackage;

import android.content.Context;
import org.telegram.ui.ContactsActivity;
public final class tu2 extends yu2 {
    public final ContactsActivity P;

    public tu2(ContactsActivity contactsActivity, Context context, int i, boolean z, ik6 ik6Var, int i2) {
        super(context, i, z, ik6Var, i2);
        this.P = contactsActivity;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tu2.R():int");
    }

    @Override
    public final void f() {
        boolean z = false;
        X(false);
        ContactsActivity contactsActivity = this.P;
        ra9 ra9Var = contactsActivity.d;
        if (ra9Var != null && ra9Var.getAdapter() == this) {
            int b = b();
            boolean z2 = contactsActivity.G;
            ra9 ra9Var2 = contactsActivity.d;
            if (z2) {
                if (b != 2) {
                    z = true;
                }
                ra9Var2.setFastScrollVisible(z);
                return;
            }
            if (b != 0) {
                z = true;
            }
            ra9Var2.setFastScrollVisible(z);
        }
    }
}
