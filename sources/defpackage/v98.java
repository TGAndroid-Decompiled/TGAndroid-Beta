package defpackage;

import java.util.ArrayList;
import org.telegram.ui.PasskeysActivity;
public final class v98 implements nbf {
    public final byte a;
    public final PasskeysActivity b;

    public v98(PasskeysActivity passkeysActivity, byte b) {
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
                f8f f8fVar = (f8f) obj2;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = fj6.M0(2131747161, null);
                v6f v6fVar = new v6f(2);
                v6fVar.m = M0;
                v6fVar.k = 2131624134;
                arrayList.add(v6fVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    cr6 cr6Var = new cr6(passkeysActivity, (byte) 13);
                    int i2 = w98.b;
                    v6f M = v6f.M(w98.class);
                    M.H = (mkc) arrayList2.get(i);
                    M.E = cr6Var;
                    arrayList.add(M);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().r4.M.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    v6f c = v6f.c(-1, 2131231858, fj6.M0(2131747182, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(v6f.E(nm.I2(nm.S2(fj6.M0(2131747167, null), -1, 0, new kv7(passkeysActivity, (byte) 17), null), true)));
                return;
            default:
                passkeysActivity.j0((mkc) obj, (String) obj2);
                return;
        }
    }
}
