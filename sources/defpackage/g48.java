package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;
public final class g48 implements iic {
    public final byte a;
    public final PasskeysActivity b;

    public g48(PasskeysActivity passkeysActivity, byte b) {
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
                kfc kfcVar = (kfc) obj2;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = of6.M0(2131747343, null);
                bec becVar = new bec(2);
                becVar.m = M0;
                becVar.k = 2131624116;
                arrayList.add(becVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    nv7 nv7Var = new nv7(passkeysActivity, (byte) 6);
                    int i2 = i48.b;
                    bec L = bec.L(i48.class);
                    L.H = (TL_account.Passkey) arrayList2.get(i);
                    L.E = nv7Var;
                    arrayList.add(L);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().l4.G.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    bec c = bec.c(-1, 2131231852, of6.M0(2131747364, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(bec.D(ol.E2(ol.O2(of6.M0(2131747349, null), -1, 0, new nf7(passkeysActivity, (byte) 26), null), true)));
                return;
            default:
                passkeysActivity.b0((TL_account.Passkey) obj, (String) obj2);
                return;
        }
    }
}
