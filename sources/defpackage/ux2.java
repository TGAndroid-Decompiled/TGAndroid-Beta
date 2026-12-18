package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ux2 extends d6 {
    public final yx2 a;

    public ux2(yx2 yx2Var) {
        this.a = yx2Var;
    }

    @Override
    public final void b(int i) {
        boolean z;
        int i2;
        int i3;
        yx2 yx2Var = this.a;
        if (i == -1) {
            yx2Var.finishFragment();
        } else if (i == 1 && yx2Var.b.getText().length() != 0) {
            TLRPC.User X1 = yx2Var.getMessagesController().X1(Long.valueOf(yx2Var.L));
            TLRPC.UserFull Y1 = yx2Var.getMessagesController().Y1(yx2Var.L);
            X1.first_name = yx2Var.b.getText().toString();
            X1.last_name = yx2Var.c.getText().toString();
            X1.contact = true;
            TLRPC.TL_textWithEntities textWithEntities = yx2Var.d.getTextWithEntities();
            yx2Var.getMessagesController().j4(X1, false, false);
            gz2 contactsController = yx2Var.getContactsController();
            if (yx2Var.O && yx2Var.b0) {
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
            contactsController.getConnectionsManager().sendRequest(tL_contacts_addContact, new lm(contactsController, X1, (byte) 27), 6);
            i2 = ((e) yx2Var).currentAccount;
            ep7.s1(i2).c4.edit().putInt("dialog_bar_vis3" + yx2Var.L, 3).commit();
            yx2Var.getNotificationCenter().k(2, 1);
            yx2Var.getNotificationCenter().k(v18.S0, Long.valueOf(yx2Var.L));
            if (Y1 != null) {
                if (textWithEntities != null && textWithEntities.text.length() > 0) {
                    Y1.flags2 |= 4194304;
                    Y1.note = textWithEntities;
                } else {
                    Y1.flags2 &= -4194305;
                    Y1.note = null;
                }
                i3 = ((e) yx2Var).currentAccount;
                sr7.a0(i3).p2(Y1, true);
                yx2Var.getNotificationCenter().k(v18.G0, Long.valueOf(Y1.id), Y1);
            }
            yx2Var.finishFragment();
            xx2 xx2Var = yx2Var.S;
            if (xx2Var != null) {
                xx2Var.b();
            }
        }
    }
}
