package defpackage;

import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ju2 extends e6 {
    public final nu2 a;

    public ju2(nu2 nu2Var) {
        this.a = nu2Var;
    }

    @Override
    public final void b(int i) {
        boolean z;
        int i2;
        int i3;
        nu2 nu2Var = this.a;
        if (i == -1) {
            nu2Var.finishFragment();
        } else if (i == 1 && nu2Var.b.getText().length() != 0) {
            s8d b2 = nu2Var.getMessagesController().b2(Long.valueOf(nu2Var.L));
            t8d c2 = nu2Var.getMessagesController().c2(nu2Var.L);
            b2.first_name = nu2Var.b.getText().toString();
            b2.last_name = nu2Var.c.getText().toString();
            b2.contact = true;
            TLRPC.TL_textWithEntities textWithEntities = nu2Var.d.getTextWithEntities();
            nu2Var.getMessagesController().n4(b2, false, false);
            uv2 contactsController = nu2Var.getContactsController();
            if (nu2Var.O && nu2Var.b0) {
                z = true;
            } else {
                z = false;
            }
            contactsController.getClass();
            ?? tLMethod = new TLMethod();
            tLMethod.id = contactsController.getMessagesController().u1(b2);
            tLMethod.first_name = b2.first_name;
            tLMethod.last_name = b2.last_name;
            String str = b2.phone;
            tLMethod.phone = str;
            tLMethod.add_phone_privacy_exception = z;
            if (str == null) {
                tLMethod.phone = "";
            } else if (str.length() > 0 && !tLMethod.phone.startsWith("+")) {
                tLMethod.phone = "+" + tLMethod.phone;
            }
            if (textWithEntities != null) {
                tLMethod.note = textWithEntities;
            }
            contactsController.getConnectionsManager().sendRequest(tLMethod, new ym(contactsController, b2, (byte) 27), 6);
            i2 = ((e) nu2Var).currentAccount;
            gg7.w1(i2).c4.edit().putInt("dialog_bar_vis3" + nu2Var.L, 3).commit();
            nu2Var.getNotificationCenter().k(2, 1);
            nu2Var.getNotificationCenter().k(ws7.S0, Long.valueOf(nu2Var.L));
            if (c2 != null) {
                if (textWithEntities != null && textWithEntities.text.length() > 0) {
                    c2.flags2 |= 4194304;
                    c2.note = textWithEntities;
                } else {
                    c2.flags2 &= -4194305;
                    c2.note = null;
                }
                i3 = ((e) nu2Var).currentAccount;
                wi7.c0(i3).r2(c2, true);
                nu2Var.getNotificationCenter().k(ws7.G0, Long.valueOf(c2.id), c2);
            }
            nu2Var.finishFragment();
            mu2 mu2Var = nu2Var.S;
            if (mu2Var != null) {
                mu2Var.b();
            }
        }
    }
}
