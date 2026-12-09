package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ew2 extends d6 {
    public final iw2 a;

    public ew2(iw2 iw2Var) {
        this.a = iw2Var;
    }

    @Override
    public final void b(int i) {
        boolean z;
        int i2;
        int i3;
        iw2 iw2Var = this.a;
        if (i == -1) {
            iw2Var.finishFragment();
        } else if (i == 1 && iw2Var.b.getText().length() != 0) {
            TLRPC.User X1 = iw2Var.getMessagesController().X1(Long.valueOf(iw2Var.I));
            TLRPC.UserFull Y1 = iw2Var.getMessagesController().Y1(iw2Var.I);
            X1.first_name = iw2Var.b.getText().toString();
            X1.last_name = iw2Var.c.getText().toString();
            X1.contact = true;
            TLRPC.TL_textWithEntities textWithEntities = iw2Var.d.getTextWithEntities();
            iw2Var.getMessagesController().j4(X1, false, false);
            sx2 contactsController = iw2Var.getContactsController();
            if (iw2Var.L && iw2Var.Y) {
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
            contactsController.getConnectionsManager().sendRequest(tL_contacts_addContact, new km(contactsController, X1, (byte) 27), 6);
            i2 = ((e) iw2Var).currentAccount;
            xi7.s1(i2).Z3.edit().putInt("dialog_bar_vis3" + iw2Var.I, 3).commit();
            iw2Var.getNotificationCenter().k(2, 1);
            iw2Var.getNotificationCenter().k(dv7.S0, Long.valueOf(iw2Var.I));
            if (Y1 != null) {
                if (textWithEntities != null && textWithEntities.text.length() > 0) {
                    Y1.flags2 |= 4194304;
                    Y1.note = textWithEntities;
                } else {
                    Y1.flags2 &= -4194305;
                    Y1.note = null;
                }
                i3 = ((e) iw2Var).currentAccount;
                ml7.a0(i3).m2(Y1, true);
                iw2Var.getNotificationCenter().k(dv7.G0, Long.valueOf(Y1.id), Y1);
            }
            iw2Var.finishFragment();
            hw2 hw2Var = iw2Var.P;
            if (hw2Var != null) {
                hw2Var.a();
            }
        }
    }
}
