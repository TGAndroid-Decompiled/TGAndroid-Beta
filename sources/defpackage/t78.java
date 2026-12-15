package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;
public final class t78 implements jmc {
    public final byte a;
    public final PasskeysActivity b;

    public t78(PasskeysActivity passkeysActivity, byte b) {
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
                kjc kjcVar = (kjc) obj2;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = fi6.M0(2131747271, null);
                zhc zhcVar = new zhc(2);
                zhcVar.m = M0;
                zhcVar.k = 2131624117;
                arrayList.add(zhcVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    zb7 zb7Var = new zb7(passkeysActivity, (byte) 10);
                    int i2 = v78.b;
                    zhc M = zhc.M(v78.class);
                    M.H = (TL_account.Passkey) arrayList2.get(i);
                    M.E = zb7Var;
                    arrayList.add(M);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().n4.H.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    zhc c = zhc.c(-1, 2131231853, fi6.M0(2131747292, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(zhc.E(bm.G2(bm.Q2(fi6.M0(2131747277, null), -1, 0, new e38(passkeysActivity, (byte) 5), null), true)));
                return;
            default:
                passkeysActivity.c0((TL_account.Passkey) obj, (String) obj2);
                return;
        }
    }
}
