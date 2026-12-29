package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class es2 implements u3a {
    public final byte a;
    public final Object b;

    public es2(Object obj, byte b) {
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
                gs2 gs2Var = ((ms2) obj).x;
                gs2Var.getClass();
                HashMap hashMap = gs2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(gs2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) gs2Var.g.clone());
                return bundle;
            case 1:
                du4 du4Var = (du4) obj;
                do {
                } while (du4.u(du4Var.s()));
                du4Var.O.e(x96.ON_STOP);
                return new Bundle();
            case 2:
                return ((cv4) obj).Y();
            default:
                return o3a.a((o3a) obj);
        }
    }
}
