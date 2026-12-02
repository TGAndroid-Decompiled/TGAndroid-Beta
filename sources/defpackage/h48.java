package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;
public final class h48 implements jic {
    public final byte a;
    public final PasskeysActivity b;

    public h48(PasskeysActivity passkeysActivity, byte b) {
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
                lfc lfcVar = (lfc) obj2;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = pf6.M0(2131747343, null);
                cec cecVar = new cec(2);
                cecVar.m = M0;
                cecVar.k = 2131624116;
                arrayList.add(cecVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    ov7 ov7Var = new ov7(passkeysActivity, (byte) 6);
                    int i2 = j48.b;
                    cec L = cec.L(j48.class);
                    L.H = (TL_account.Passkey) arrayList2.get(i);
                    L.E = ov7Var;
                    arrayList.add(L);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().l4.F.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    cec c = cec.c(-1, 2131231852, pf6.M0(2131747364, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(cec.D(ol.E2(ol.O2(pf6.M0(2131747349, null), -1, 0, new of7(passkeysActivity, (byte) 26), null), true)));
                return;
            default:
                passkeysActivity.b0((TL_account.Passkey) obj, (String) obj2);
                return;
        }
    }
}
