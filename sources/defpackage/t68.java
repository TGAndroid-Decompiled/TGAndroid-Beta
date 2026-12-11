package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;
public final class t68 implements qkc {
    public final byte a;
    public final PasskeysActivity b;

    public t68(PasskeysActivity passkeysActivity, byte b) {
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
                rhc rhcVar = (rhc) obj2;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = jh6.M0(2131747287, null);
                ggc ggcVar = new ggc(2);
                ggcVar.m = M0;
                ggcVar.k = 2131624117;
                arrayList.add(ggcVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    fb7 fb7Var = new fb7(passkeysActivity, (byte) 10);
                    int i2 = u68.b;
                    ggc L = ggc.L(u68.class);
                    L.H = (TL_account.Passkey) arrayList2.get(i);
                    L.E = fb7Var;
                    arrayList.add(L);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().n4.H.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    ggc c = ggc.c(-1, 2131231853, jh6.M0(2131747308, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(ggc.D(am.G2(am.Q2(jh6.M0(2131747293, null), -1, 0, new w48(passkeysActivity, (byte) 3), null), true)));
                return;
            default:
                passkeysActivity.c0((TL_account.Passkey) obj, (String) obj2);
                return;
        }
    }
}
