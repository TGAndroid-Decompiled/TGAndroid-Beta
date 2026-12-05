package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;
public final class q58 implements yjc {
    public final byte a;
    public final PasskeysActivity b;

    public q58(PasskeysActivity passkeysActivity, byte b) {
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
                ahc ahcVar = (ahc) obj2;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = ag6.M0(2131747303, null);
                rfc rfcVar = new rfc(2);
                rfcVar.m = M0;
                rfcVar.k = 2131624116;
                arrayList.add(rfcVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    is7 is7Var = new is7(passkeysActivity, (byte) 7);
                    int i2 = t58.b;
                    rfc L = rfc.L(t58.class);
                    L.H = (TL_account.Passkey) arrayList2.get(i);
                    L.E = is7Var;
                    arrayList.add(L);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().n4.H.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    rfc c = rfc.c(-1, 2131231852, ag6.M0(2131747324, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(rfc.D(pl.F2(pl.P2(ag6.M0(2131747309, null), -1, 0, new s58(passkeysActivity, (byte) 0), null), true)));
                return;
            default:
                passkeysActivity.b0((TL_account.Passkey) obj, (String) obj2);
                return;
        }
    }
}
