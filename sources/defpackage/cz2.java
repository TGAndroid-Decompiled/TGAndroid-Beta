package defpackage;

import org.telegram.ui.ContactsActivity;
public final class cz2 implements xs7 {
    public final byte a;
    public final ContactsActivity b;

    public cz2(ContactsActivity contactsActivity, byte b) {
        this.a = b;
        this.b = contactsActivity;
    }

    @Override
    public final void a(int i) {
        boolean z;
        byte b = this.a;
        ContactsActivity contactsActivity = this.b;
        switch (b) {
            case 0:
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                contactsActivity.b0 = z;
                if (i != 0) {
                    contactsActivity.i0(false);
                    return;
                }
                return;
            default:
                contactsActivity.p0(i);
                return;
        }
    }
}
