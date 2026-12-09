package defpackage;

import android.content.Context;
import org.telegram.ui.ContactsActivity;
public final class pw2 extends uw2 {
    public final ContactsActivity P;

    public pw2(ContactsActivity contactsActivity, Context context, int i, boolean z, wn6 wn6Var, int i2) {
        super(context, i, z, wn6Var, i2);
        this.P = contactsActivity;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pw2.R():int");
    }

    @Override
    public final void f() {
        boolean z = false;
        X(false);
        ContactsActivity contactsActivity = this.P;
        hf9 hf9Var = contactsActivity.d;
        if (hf9Var != null && hf9Var.getAdapter() == this) {
            int b = b();
            boolean z2 = contactsActivity.G;
            hf9 hf9Var2 = contactsActivity.d;
            if (z2) {
                if (b != 2) {
                    z = true;
                }
                hf9Var2.setFastScrollVisible(z);
                return;
            }
            if (b != 0) {
                z = true;
            }
            hf9Var2.setFastScrollVisible(z);
        }
    }
}
