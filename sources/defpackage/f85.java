package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class f85 implements qhe {
    public final byte a;
    public final e b;

    public f85(e eVar, byte b) {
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
                        an.h3(new w07((byte) 15));
                        return;
                    }
                }
                return;
            default:
                if (((Integer) obj).intValue() == 1) {
                    w3b.m0(eVar, new wd((byte) 10));
                    return;
                }
                return;
        }
    }
}
