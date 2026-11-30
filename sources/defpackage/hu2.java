package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class hu2 extends d6 {
    public final lu2 a;

    public hu2(lu2 lu2Var) {
        this.a = lu2Var;
    }

    @Override
    public final void b(int i) {
        boolean z;
        int i2;
        int i3;
        lu2 lu2Var = this.a;
        if (i == -1) {
            lu2Var.finishFragment();
        } else if (i == 1 && lu2Var.b.getText().length() != 0) {
            TLRPC.User X1 = lu2Var.getMessagesController().X1(Long.valueOf(lu2Var.I));
            TLRPC.UserFull Y1 = lu2Var.getMessagesController().Y1(lu2Var.I);
            X1.first_name = lu2Var.b.getText().toString();
            X1.last_name = lu2Var.c.getText().toString();
            X1.contact = true;
            TLRPC.TL_textWithEntities textWithEntities = lu2Var.d.getTextWithEntities();
            lu2Var.getMessagesController().i4(X1, false, false);
            uv2 contactsController = lu2Var.getContactsController();
            if (lu2Var.L && lu2Var.Y) {
                z = true;
            } else {
                z = false;
            }
            contactsController.getClass();
            TLRPC.TL_contacts_addContact tL_contacts_addContact = new TLRPC.TL_contacts_addContact();
            tL_contacts_addContact.id = contactsController.getMessagesController().q1(X1);
            tL_contacts_addContact.first_name = X1.first_name;
            tL_contacts_addContact.last_name = X1.last_name;
            String str = X1.phone;
            tL_contacts_addContact.phone = str;
            tL_contacts_addContact.add_phone_privacy_exception = z;
            if (str == null) {
                tL_contacts_addContact.phone = "";
            } else if (str.length() > 0 && !tL_contacts_addContact.phone.startsWith("+")) {
                tL_contacts_addContact.phone = "+" + tL_contacts_addContact.phone;
            }
            if (textWithEntities != null) {
                tL_contacts_addContact.flags |= 2;
                tL_contacts_addContact.note = textWithEntities;
            }
            contactsController.getConnectionsManager().sendRequest(tL_contacts_addContact, new pl(contactsController, X1, (byte) 27), 6);
            i2 = ((e) lu2Var).currentAccount;
            ce7.s1(i2).X3.edit().putInt("dialog_bar_vis3" + lu2Var.I, 3).commit();
            lu2Var.getNotificationCenter().k(2, 1);
            lu2Var.getNotificationCenter().k(ep7.Q0, Long.valueOf(lu2Var.I));
            if (Y1 != null) {
                if (textWithEntities != null && textWithEntities.text.length() > 0) {
                    Y1.flags2 |= 4194304;
                    Y1.note = textWithEntities;
                } else {
                    Y1.flags2 &= -4194305;
                    Y1.note = null;
                }
                i3 = ((e) lu2Var).currentAccount;
                rg7.a0(i3).l2(Y1, true);
                lu2Var.getNotificationCenter().k(ep7.E0, Long.valueOf(Y1.id), Y1);
            }
            lu2Var.finishFragment();
            ku2 ku2Var = lu2Var.P;
            if (ku2Var != null) {
                ku2Var.a();
            }
        }
    }
}
