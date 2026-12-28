package defpackage;

import java.util.ArrayList;
import org.telegram.ui.PasskeysActivity;
public final class d88 implements w7f {
    public final byte a;
    public final PasskeysActivity b;

    public d88(PasskeysActivity passkeysActivity, byte b) {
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
                o4f o4fVar = (o4f) obj2;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = ki6.M0(2131747194, null);
                d3f d3fVar = new d3f(2);
                d3fVar.m = M0;
                d3fVar.k = 2131624134;
                arrayList.add(d3fVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    hq6 hq6Var = new hq6(passkeysActivity, (byte) 13);
                    int i2 = e88.b;
                    d3f M = d3f.M(e88.class);
                    M.H = (uhc) arrayList2.get(i);
                    M.E = hq6Var;
                    arrayList.add(M);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().r4.L.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    d3f c = d3f.c(-1, 2131231858, ki6.M0(2131747215, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(d3f.E(nm.I2(nm.S2(ki6.M0(2131747200, null), -1, 0, new su7(passkeysActivity, (byte) 15), null), true)));
                return;
            default:
                passkeysActivity.j0((uhc) obj, (String) obj2);
                return;
        }
    }
}
