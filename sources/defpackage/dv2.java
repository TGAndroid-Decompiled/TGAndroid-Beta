package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class dv2 extends d6 {
    public final hv2 a;

    public dv2(hv2 hv2Var) {
        this.a = hv2Var;
    }

    @Override
    public final void b(int i) {
        boolean z;
        int i2;
        int i3;
        hv2 hv2Var = this.a;
        if (i == -1) {
            hv2Var.finishFragment();
        } else if (i == 1 && hv2Var.b.getText().length() != 0) {
            TLRPC.User Y1 = hv2Var.getMessagesController().Y1(Long.valueOf(hv2Var.I));
            TLRPC.UserFull Z1 = hv2Var.getMessagesController().Z1(hv2Var.I);
            Y1.first_name = hv2Var.b.getText().toString();
            Y1.last_name = hv2Var.c.getText().toString();
            Y1.contact = true;
            TLRPC.TL_textWithEntities textWithEntities = hv2Var.d.getTextWithEntities();
            hv2Var.getMessagesController().j4(Y1, false, false);
            rw2 contactsController = hv2Var.getContactsController();
            if (hv2Var.L && hv2Var.Y) {
                z = true;
            } else {
                z = false;
            }
            contactsController.getClass();
            TLRPC.TL_contacts_addContact tL_contacts_addContact = new TLRPC.TL_contacts_addContact();
            tL_contacts_addContact.id = contactsController.getMessagesController().r1(Y1);
            tL_contacts_addContact.first_name = Y1.first_name;
            tL_contacts_addContact.last_name = Y1.last_name;
            String str = Y1.phone;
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
            contactsController.getConnectionsManager().sendRequest(tL_contacts_addContact, new qm(contactsController, Y1, (byte) 27), 6);
            i2 = ((e) hv2Var).currentAccount;
            ye7.t1(i2).X3.edit().putInt("dialog_bar_vis3" + hv2Var.I, 3).commit();
            hv2Var.getNotificationCenter().k(2, 1);
            hv2Var.getNotificationCenter().k(op7.Q0, Long.valueOf(hv2Var.I));
            if (Z1 != null) {
                if (textWithEntities != null && textWithEntities.text.length() > 0) {
                    Z1.flags2 |= 4194304;
                    Z1.note = textWithEntities;
                } else {
                    Z1.flags2 &= -4194305;
                    Z1.note = null;
                }
                i3 = ((e) hv2Var).currentAccount;
                nh7.a0(i3).l2(Z1, true);
                hv2Var.getNotificationCenter().k(op7.E0, Long.valueOf(Z1.id), Z1);
            }
            hv2Var.finishFragment();
            gv2 gv2Var = hv2Var.P;
            if (gv2Var != null) {
                gv2Var.a();
            }
        }
    }
}
