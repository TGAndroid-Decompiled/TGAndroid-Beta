package defpackage;

import android.content.Context;
import org.telegram.ui.ContactsActivity;
public final class ru2 extends wu2 {
    public final ContactsActivity P;

    public ru2(ContactsActivity contactsActivity, Context context, int i, boolean z, ej6 ej6Var, int i2) {
        super(context, i, z, ej6Var, i2);
        this.P = contactsActivity;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru2.R():int");
    }

    @Override
    public final void f() {
        boolean z = false;
        X(false);
        ContactsActivity contactsActivity = this.P;
        l99 l99Var = contactsActivity.d;
        if (l99Var != null && l99Var.getAdapter() == this) {
            int b = b();
            boolean z2 = contactsActivity.G;
            l99 l99Var2 = contactsActivity.d;
            if (z2) {
                if (b != 2) {
                    z = true;
                }
                l99Var2.setFastScrollVisible(z);
                return;
            }
            if (b != 0) {
                z = true;
            }
            l99Var2.setFastScrollVisible(z);
        }
    }
}
