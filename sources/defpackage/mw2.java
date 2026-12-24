package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_addContact;
import org.telegram.ui.ActionBar.e;
public final class mw2 extends d6 {
    public final qw2 a;

    public mw2(qw2 qw2Var) {
        this.a = qw2Var;
    }

    @Override
    public final void b(int i) {
        boolean z;
        int i2;
        int i3;
        qw2 qw2Var = this.a;
        if (i == -1) {
            qw2Var.finishFragment();
        } else if (i == 1 && qw2Var.b.getText().length() != 0) {
            TLRPC.User Z1 = qw2Var.getMessagesController().Z1(Long.valueOf(qw2Var.I));
            TLRPC.UserFull a2 = qw2Var.getMessagesController().a2(qw2Var.I);
            Z1.first_name = qw2Var.b.getText().toString();
            Z1.last_name = qw2Var.c.getText().toString();
            Z1.contact = true;
            TLRPC.TL_textWithEntities textWithEntities = qw2Var.d.getTextWithEntities();
            qw2Var.getMessagesController().l4(Z1, false, false);
            yx2 contactsController = qw2Var.getContactsController();
            if (qw2Var.L && qw2Var.Y) {
                z = true;
            } else {
                z = false;
            }
            contactsController.getClass();
            TLMethod_contacts_addContact tLMethod_contacts_addContact = new TLMethod_contacts_addContact();
            tLMethod_contacts_addContact.id = contactsController.getMessagesController().s1(Z1);
            tLMethod_contacts_addContact.first_name = Z1.first_name;
            tLMethod_contacts_addContact.last_name = Z1.last_name;
            String str = Z1.phone;
            tLMethod_contacts_addContact.phone = str;
            tLMethod_contacts_addContact.add_phone_privacy_exception = z;
            if (str == null) {
                tLMethod_contacts_addContact.phone = "";
            } else if (str.length() > 0 && !tLMethod_contacts_addContact.phone.startsWith("+")) {
                tLMethod_contacts_addContact.phone = "+" + tLMethod_contacts_addContact.phone;
            }
            if (textWithEntities != null) {
                tLMethod_contacts_addContact.note = textWithEntities;
            }
            contactsController.getConnectionsManager().sendRequest(tLMethod_contacts_addContact, new km(contactsController, Z1, (byte) 27), 6);
            i2 = ((e) qw2Var).currentAccount;
            pk7.u1(i2).Z3.edit().putInt("dialog_bar_vis3" + qw2Var.I, 3).commit();
            qw2Var.getNotificationCenter().k(2, 1);
            qw2Var.getNotificationCenter().k(xw7.S0, Long.valueOf(qw2Var.I));
            if (a2 != null) {
                if (textWithEntities != null && textWithEntities.text.length() > 0) {
                    a2.flags2 |= 4194304;
                    a2.note = textWithEntities;
                } else {
                    a2.flags2 &= -4194305;
                    a2.note = null;
                }
                i3 = ((e) qw2Var).currentAccount;
                en7.a0(i3).p2(a2, true);
                qw2Var.getNotificationCenter().k(xw7.G0, Long.valueOf(a2.id), a2);
            }
            qw2Var.finishFragment();
            pw2 pw2Var = qw2Var.P;
            if (pw2Var != null) {
                pw2Var.b();
            }
        }
    }
}
