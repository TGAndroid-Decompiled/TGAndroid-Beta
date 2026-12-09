package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;
public final class e78 implements zkc {
    public final byte a;
    public final PasskeysActivity b;

    public e78(PasskeysActivity passkeysActivity, byte b) {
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
                bic bicVar = (bic) obj2;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = kh6.M0(2131747295, null);
                sgc sgcVar = new sgc(2);
                sgcVar.m = M0;
                sgcVar.k = 2131624117;
                arrayList.add(sgcVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    sc7 sc7Var = new sc7(passkeysActivity, (byte) 9);
                    int i2 = f78.b;
                    sgc L = sgc.L(f78.class);
                    L.H = (TL_account.Passkey) arrayList2.get(i);
                    L.E = sc7Var;
                    arrayList.add(L);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().n4.H.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    sgc c = sgc.c(-1, 2131231853, kh6.M0(2131747316, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(sgc.D(bm.G2(bm.Q2(kh6.M0(2131747301, null), -1, 0, new o28(passkeysActivity, (byte) 5), null), true)));
                return;
            default:
                passkeysActivity.b0((TL_account.Passkey) obj, (String) obj2);
                return;
        }
    }
}
