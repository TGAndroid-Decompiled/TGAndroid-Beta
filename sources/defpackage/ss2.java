package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class ss2 implements s2a {
    public final byte a;
    public final Object b;

    public ss2(Object obj, byte b) {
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
                us2 us2Var = ((at2) obj).x;
                us2Var.getClass();
                HashMap hashMap = us2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(us2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) us2Var.g.clone());
                return bundle;
            case 1:
                ht4 ht4Var = (ht4) obj;
                do {
                } while (ht4.u(ht4Var.t()));
                ht4Var.L.e(o96.ON_STOP);
                return new Bundle();
            case 2:
                return ((iu4) obj).Y();
            default:
                return m2a.a((m2a) obj);
        }
    }
}
