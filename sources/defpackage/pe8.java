package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;
public final class pe8 implements rvc {
    public final byte a;
    public final PasskeysActivity b;

    public pe8(PasskeysActivity passkeysActivity, byte b) {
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
                ksc kscVar = (ksc) obj2;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = on6.M0(2131747235, null);
                zqc zqcVar = new zqc(2);
                zqcVar.m = M0;
                zqcVar.k = 2131624133;
                arrayList.add(zqcVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    k67 k67Var = new k67(passkeysActivity, (byte) 11);
                    int i2 = qe8.b;
                    zqc M = zqc.M(qe8.class);
                    M.H = (TL_account.Passkey) arrayList2.get(i);
                    M.E = k67Var;
                    arrayList.add(M);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().q4.I.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    zqc c = zqc.c(-1, 2131231857, on6.M0(2131747256, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(zqc.E(cm.G2(cm.Q2(on6.M0(2131747241, null), -1, 0, new p88(passkeysActivity, (byte) 7), null), true)));
                return;
            default:
                passkeysActivity.i0((TL_account.Passkey) obj, (String) obj2);
                return;
        }
    }
}
