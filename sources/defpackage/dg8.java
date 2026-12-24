package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;
public final class dg8 implements dyc {
    public final byte a;
    public final PasskeysActivity b;

    public dg8(PasskeysActivity passkeysActivity, byte b) {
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
                suc sucVar = (suc) obj2;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = xo6.M0(2131747191, null);
                htc htcVar = new htc(2);
                htcVar.m = M0;
                htcVar.k = 2131624134;
                arrayList.add(htcVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    jx6 jx6Var = new jx6(passkeysActivity, (byte) 12);
                    int i2 = eg8.b;
                    htc M = htc.M(eg8.class);
                    M.H = (TL_account.Passkey) arrayList2.get(i);
                    M.E = jx6Var;
                    arrayList.add(M);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().r4.M.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    htc c = htc.c(-1, 2131231858, xo6.M0(2131747212, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(htc.E(cn.H2(cn.R2(xo6.M0(2131747197, null), -1, 0, new x28(passkeysActivity, (byte) 13), null), true)));
                return;
            default:
                passkeysActivity.i0((TL_account.Passkey) obj, (String) obj2);
                return;
        }
    }
}
