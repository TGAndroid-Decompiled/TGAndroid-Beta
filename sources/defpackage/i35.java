package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class i35 implements cqc {
    public final byte a;
    public final e b;

    public i35(e eVar, byte b) {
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
                        eVar.presentFragment(ProfileActivity.d3(l.longValue()), true);
                        return;
                    } else {
                        bm.g3(new ft6((byte) 16));
                        return;
                    }
                }
                return;
            default:
                if (((Integer) obj).intValue() == 1) {
                    mwa.e0(eVar, new vc((byte) 10));
                    return;
                }
                return;
        }
    }
}
