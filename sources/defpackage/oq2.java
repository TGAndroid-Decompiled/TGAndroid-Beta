package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class oq2 implements wx9 {
    public final byte a;
    public final Object b;

    public oq2(Object obj, byte b) {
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
                qq2 qq2Var = ((wq2) obj).x;
                qq2Var.getClass();
                HashMap hashMap = qq2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(qq2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) qq2Var.g.clone());
                return bundle;
            case 1:
                pr4 pr4Var = (pr4) obj;
                do {
                } while (pr4.u(pr4Var.s()));
                pr4Var.O.e(m66.ON_STOP);
                return new Bundle();
            case 2:
                return ((os4) obj).Y();
            default:
                return qx9.a((qx9) obj);
        }
    }
}
