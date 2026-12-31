package defpackage;

import java.util.ArrayList;
import org.telegram.ui.PasskeysActivity;
public final class k58 implements rjf {
    public final byte a;
    public final PasskeysActivity b;

    public k58(PasskeysActivity passkeysActivity, byte b) {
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
                kgf kgfVar = (kgf) obj2;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = rf6.M0(2131747161, null);
                aff affVar = new aff(2);
                affVar.m = M0;
                affVar.k = 2131624134;
                arrayList.add(affVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    ln6 ln6Var = new ln6(passkeysActivity, (byte) 13);
                    int i2 = l58.b;
                    aff M = aff.M(l58.class);
                    M.H = (tmc) arrayList2.get(i);
                    M.E = ln6Var;
                    arrayList.add(M);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().r4.M.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    aff c = aff.c(-1, 2131231858, rf6.M0(2131747182, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(aff.E(pm.I2(pm.S2(rf6.M0(2131747167, null), -1, 0, new sr7(passkeysActivity, (byte) 14), null), true)));
                return;
            default:
                passkeysActivity.i0((tmc) obj, (String) obj2);
                return;
        }
    }
}
