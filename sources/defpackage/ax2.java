package defpackage;

import android.content.Context;
import org.telegram.ui.ContactsActivity;
public final class ax2 extends fx2 {
    public final ContactsActivity P;

    public ax2(ContactsActivity contactsActivity, Context context, int i, boolean z, ro6 ro6Var, int i2) {
        super(context, i, z, ro6Var, i2);
        this.P = contactsActivity;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ax2.R():int");
    }

    @Override
    public final void f() {
        boolean z = false;
        X(false);
        ContactsActivity contactsActivity = this.P;
        ag9 ag9Var = contactsActivity.d;
        if (ag9Var != null && ag9Var.getAdapter() == this) {
            int b = b();
            boolean z2 = contactsActivity.G;
            ag9 ag9Var2 = contactsActivity.d;
            if (z2) {
                if (b != 2) {
                    z = true;
                }
                ag9Var2.setFastScrollVisible(z);
                return;
            }
            if (b != 0) {
                z = true;
            }
            ag9Var2.setFastScrollVisible(z);
        }
    }
}
