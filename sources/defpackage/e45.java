package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class e45 implements ubf {
    public final byte a;
    public final e b;

    public e45(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                ?? obj2 = new Object();
                obj2.a = true;
                eVar.showAsSheet((e) obj, obj2);
                return;
            case 1:
                Long l = (Long) obj;
                if (!eVar.isFinished) {
                    if (l != null && l.longValue() != Long.MAX_VALUE) {
                        eVar.presentFragment(ProfileActivity.m3(l.longValue()), true);
                        return;
                    } else {
                        nm.h3(new ln6((byte) 19));
                        return;
                    }
                }
                return;
            default:
                if (((Integer) obj).intValue() == 1) {
                    rua.m0(eVar, new sd((byte) 10));
                    return;
                }
                return;
        }
    }
}
