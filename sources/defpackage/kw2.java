package defpackage;

import android.content.Context;
import org.telegram.ui.ContactsActivity;
public final class kw2 extends pw2 {
    public final ContactsActivity P;

    public kw2(ContactsActivity contactsActivity, Context context, int i, boolean z, qm6 qm6Var, int i2) {
        super(context, i, z, qm6Var, i2);
        this.P = contactsActivity;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw2.R():int");
    }

    @Override
    public final void f() {
        boolean z = false;
        X(false);
        ContactsActivity contactsActivity = this.P;
        ce9 ce9Var = contactsActivity.d;
        if (ce9Var != null && ce9Var.getAdapter() == this) {
            int b = b();
            boolean z2 = contactsActivity.G;
            ce9 ce9Var2 = contactsActivity.d;
            if (z2) {
                if (b != 2) {
                    z = true;
                }
                ce9Var2.setFastScrollVisible(z);
                return;
            }
            if (b != 0) {
                z = true;
            }
            ce9Var2.setFastScrollVisible(z);
        }
    }
}
