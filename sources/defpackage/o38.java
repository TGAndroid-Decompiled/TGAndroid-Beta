package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;
public final class o38 implements ihc {
    public final byte a;
    public final PasskeysActivity b;

    public o38(PasskeysActivity passkeysActivity, byte b) {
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
                lec lecVar = (lec) obj2;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = ue6.M0(2131747348, null);
                cdc cdcVar = new cdc(2);
                cdcVar.m = M0;
                cdcVar.k = 2131624116;
                arrayList.add(cdcVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    uu7 uu7Var = new uu7(passkeysActivity, (byte) 6);
                    int i2 = p38.b;
                    cdc K = cdc.K(p38.class);
                    K.H = (TL_account.Passkey) arrayList2.get(i);
                    K.E = uu7Var;
                    arrayList.add(K);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().l4.F.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    cdc c = cdc.c(-1, 2131231852, ue6.M0(2131747369, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(cdc.C(gl.E2(gl.O2(ue6.M0(2131747354, null), -1, 0, new ja7(passkeysActivity, (byte) 26), null), true)));
                return;
            default:
                passkeysActivity.a0((TL_account.Passkey) obj, (String) obj2);
                return;
        }
    }
}
