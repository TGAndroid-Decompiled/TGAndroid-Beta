package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class gs2 implements i1a {
    public final byte a;
    public final Object b;

    public gs2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Bundle c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                is2 is2Var = ((os2) obj).x;
                is2Var.getClass();
                HashMap hashMap = is2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(is2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) is2Var.g.clone());
                return bundle;
            case 1:
                rs4 rs4Var = (rs4) obj;
                do {
                } while (rs4.v(rs4Var.s()));
                rs4Var.L.e(p86.ON_STOP);
                return new Bundle();
            case 2:
                return ((st4) obj).Y();
            default:
                return c1a.a((c1a) obj);
        }
    }
}
