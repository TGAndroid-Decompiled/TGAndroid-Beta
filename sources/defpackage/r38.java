package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;
public final class r38 implements ohc {
    public final byte a;
    public final PasskeysActivity b;

    public r38(PasskeysActivity passkeysActivity, byte b) {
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
                qec qecVar = (qec) obj2;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = ue6.M0(2131747343, null);
                hdc hdcVar = new hdc(2);
                hdcVar.m = M0;
                hdcVar.k = 2131624116;
                arrayList.add(hdcVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    yu7 yu7Var = new yu7(passkeysActivity, (byte) 6);
                    int i2 = t38.b;
                    hdc L = hdc.L(t38.class);
                    L.H = (TL_account.Passkey) arrayList2.get(i);
                    L.E = yu7Var;
                    arrayList.add(L);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().l4.F.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    hdc c = hdc.c(-1, 2131231852, ue6.M0(2131747364, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(hdc.D(gl.E2(gl.O2(ue6.M0(2131747349, null), -1, 0, new ja7(passkeysActivity, (byte) 27), null), true)));
                return;
            default:
                passkeysActivity.b0((TL_account.Passkey) obj, (String) obj2);
                return;
        }
    }
}
