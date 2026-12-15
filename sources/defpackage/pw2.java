package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class pw2 extends d6 {
    public final tw2 a;

    public pw2(tw2 tw2Var) {
        this.a = tw2Var;
    }

    @Override
    public final void b(int i) {
        boolean z;
        int i2;
        int i3;
        tw2 tw2Var = this.a;
        if (i == -1) {
            tw2Var.finishFragment();
        } else if (i == 1 && tw2Var.b.getText().length() != 0) {
            TLRPC.User X1 = tw2Var.getMessagesController().X1(Long.valueOf(tw2Var.I));
            TLRPC.UserFull Y1 = tw2Var.getMessagesController().Y1(tw2Var.I);
            X1.first_name = tw2Var.b.getText().toString();
            X1.last_name = tw2Var.c.getText().toString();
            X1.contact = true;
            TLRPC.TL_textWithEntities textWithEntities = tw2Var.d.getTextWithEntities();
            tw2Var.getMessagesController().j4(X1, false, false);
            by2 contactsController = tw2Var.getContactsController();
            if (tw2Var.L && tw2Var.Y) {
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
            i2 = ((e) tw2Var).currentAccount;
            lj7.s1(i2).Z3.edit().putInt("dialog_bar_vis3" + tw2Var.I, 3).commit();
            tw2Var.getNotificationCenter().k(2, 1);
            tw2Var.getNotificationCenter().k(rv7.S0, Long.valueOf(tw2Var.I));
            if (Y1 != null) {
                if (textWithEntities != null && textWithEntities.text.length() > 0) {
                    Y1.flags2 |= 4194304;
                    Y1.note = textWithEntities;
                } else {
                    Y1.flags2 &= -4194305;
                    Y1.note = null;
                }
                i3 = ((e) tw2Var).currentAccount;
                zl7.a0(i3).p2(Y1, true);
                tw2Var.getNotificationCenter().k(rv7.G0, Long.valueOf(Y1.id), Y1);
            }
            tw2Var.finishFragment();
            sw2 sw2Var = tw2Var.P;
            if (sw2Var != null) {
                sw2Var.a();
            }
        }
    }
}
