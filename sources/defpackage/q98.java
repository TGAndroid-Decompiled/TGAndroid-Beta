package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;
public final class q98 implements vpc {
    public final byte a;
    public final PasskeysActivity b;

    public q98(PasskeysActivity passkeysActivity, byte b) {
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
                jmc jmcVar = (jmc) obj2;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = wi6.M0(2131747222, null);
                ykc ykcVar = new ykc(2);
                ykcVar.m = M0;
                ykcVar.k = 2131624118;
                arrayList.add(ykcVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    v17 v17Var = new v17(passkeysActivity, (byte) 11);
                    int i2 = r98.b;
                    ykc M = ykc.M(r98.class);
                    M.H = (TL_account.Passkey) arrayList2.get(i);
                    M.E = v17Var;
                    arrayList.add(M);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().n4.M.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    ykc c = ykc.c(-1, 2131231857, wi6.M0(2131747243, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(ykc.E(bm.H2(bm.R2(wi6.M0(2131747228, null), -1, 0, new a58(passkeysActivity, (byte) 5), null), true)));
                return;
            default:
                passkeysActivity.b0((TL_account.Passkey) obj, (String) obj2);
                return;
        }
    }
}
