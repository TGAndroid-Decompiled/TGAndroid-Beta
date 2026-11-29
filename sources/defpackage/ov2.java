package defpackage;

import android.content.Context;
import org.telegram.ui.ContactsActivity;
public final class ov2 extends tv2 {
    public final ContactsActivity P;

    public ov2(ContactsActivity contactsActivity, Context context, int i, boolean z, zj6 zj6Var, int i2) {
        super(context, i, z, zj6Var, i2);
        this.P = contactsActivity;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov2.R():int");
    }

    @Override
    public final void f() {
        boolean z = false;
        X(false);
        ContactsActivity contactsActivity = this.P;
        u99 u99Var = contactsActivity.d;
        if (u99Var != null && u99Var.getAdapter() == this) {
            int b = b();
            boolean z2 = contactsActivity.G;
            u99 u99Var2 = contactsActivity.d;
            if (z2) {
                if (b != 2) {
                    z = true;
                }
                u99Var2.setFastScrollVisible(z);
                return;
            }
            if (b != 0) {
                z = true;
            }
            u99Var2.setFastScrollVisible(z);
        }
    }
}
