package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;
public final class n28 implements ggc {
    public final byte a;
    public final PasskeysActivity b;

    public n28(PasskeysActivity passkeysActivity, byte b) {
        this.a = b;
        this.b = passkeysActivity;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        PasskeysActivity passkeysActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                jdc jdcVar = (jdc) obj2;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = xd6.M0(2131747348, null);
                acc accVar = new acc(2);
                accVar.m = M0;
                accVar.k = 2131624116;
                arrayList.add(accVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    tt7 tt7Var = new tt7(passkeysActivity, (byte) 6);
                    int i2 = p28.b;
                    acc K = acc.K(p28.class);
                    K.H = (TL_account.Passkey) arrayList2.get(i);
                    K.E = tt7Var;
                    arrayList.add(K);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().l4.F.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    acc c = acc.c(-1, 2131231852, xd6.M0(2131747369, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(acc.C(hl.E2(hl.O2(xd6.M0(2131747354, null), -1, 0, new qg7(passkeysActivity, (byte) 23), null), true)));
                return;
            default:
                passkeysActivity.a0((TL_account.Passkey) obj, (String) obj2);
                return;
        }
    }
}
