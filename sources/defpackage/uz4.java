package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class uz4 implements phc {
    public final byte a;
    public final e b;

    public uz4(e eVar, byte b) {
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
            default:
                Long l = (Long) obj;
                if (!eVar.isFinished) {
                    if (l != null && l.longValue() != Long.MAX_VALUE) {
                        eVar.presentFragment(ProfileActivity.P2(l.longValue()), true);
                        return;
                    } else {
                        gl.d3(new wj6((byte) 17));
                        return;
                    }
                }
                return;
        }
    }
}
