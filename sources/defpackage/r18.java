package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;
public final class r18 implements kfc {
    public final byte a;
    public final PasskeysActivity b;

    public r18(PasskeysActivity passkeysActivity, byte b) {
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
                ncc nccVar = (ncc) obj2;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = nd6.M0(2131747324, null);
                ebc ebcVar = new ebc(2);
                ebcVar.m = M0;
                ebcVar.k = 2131624114;
                arrayList.add(ebcVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    b97 b97Var = new b97(passkeysActivity, (byte) 8);
                    int i2 = s18.b;
                    ebc K = ebc.K(s18.class);
                    K.H = (TL_account.Passkey) arrayList2.get(i);
                    K.E = b97Var;
                    arrayList.add(K);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().m4.F.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    ebc c = ebc.c(-1, 2131231850, nd6.M0(2131747345, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(ebc.C(hm.D2(hm.N2(nd6.M0(2131747330, null), -1, 0, new c97(passkeysActivity, (byte) 24), null), true)));
                return;
            default:
                passkeysActivity.b0((TL_account.Passkey) obj, (String) obj2);
                return;
        }
    }
}
