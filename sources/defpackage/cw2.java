package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class cw2 extends d6 {
    public final gw2 a;

    public cw2(gw2 gw2Var) {
        this.a = gw2Var;
    }

    @Override
    public final void b(int i) {
        boolean z;
        int i2;
        int i3;
        gw2 gw2Var = this.a;
        if (i == -1) {
            gw2Var.finishFragment();
        } else if (i == 1 && gw2Var.b.getText().length() != 0) {
            TLRPC.User X1 = gw2Var.getMessagesController().X1(Long.valueOf(gw2Var.I));
            TLRPC.UserFull Y1 = gw2Var.getMessagesController().Y1(gw2Var.I);
            X1.first_name = gw2Var.b.getText().toString();
            X1.last_name = gw2Var.c.getText().toString();
            X1.contact = true;
            TLRPC.TL_textWithEntities textWithEntities = gw2Var.d.getTextWithEntities();
            gw2Var.getMessagesController().j4(X1, false, false);
            px2 contactsController = gw2Var.getContactsController();
            if (gw2Var.L && gw2Var.Y) {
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
            contactsController.getConnectionsManager().sendRequest(tL_contacts_addContact, new jm(contactsController, X1, (byte) 27), 6);
            i2 = ((e) gw2Var).currentAccount;
            li7.s1(i2).Z3.edit().putInt("dialog_bar_vis3" + gw2Var.I, 3).commit();
            gw2Var.getNotificationCenter().k(2, 1);
            gw2Var.getNotificationCenter().k(ru7.S0, Long.valueOf(gw2Var.I));
            if (Y1 != null) {
                if (textWithEntities != null && textWithEntities.text.length() > 0) {
                    Y1.flags2 |= 4194304;
                    Y1.note = textWithEntities;
                } else {
                    Y1.flags2 &= -4194305;
                    Y1.note = null;
                }
                i3 = ((e) gw2Var).currentAccount;
                zk7.a0(i3).m2(Y1, true);
                gw2Var.getNotificationCenter().k(ru7.G0, Long.valueOf(Y1.id), Y1);
            }
            gw2Var.finishFragment();
            fw2 fw2Var = gw2Var.P;
            if (fw2Var != null) {
                fw2Var.a();
            }
        }
    }
}
