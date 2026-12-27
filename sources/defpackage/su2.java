package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class su2 implements pba {
    public final byte a;
    public final Object b;

    public su2(Object obj, byte b) {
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
                uu2 uu2Var = ((av2) obj).x;
                uu2Var.getClass();
                HashMap hashMap = uu2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(uu2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) uu2Var.g.clone());
                return bundle;
            case 1:
                by4 by4Var = (by4) obj;
                do {
                } while (by4.u(by4Var.t()));
                by4Var.O.e(vf6.ON_STOP);
                return new Bundle();
            case 2:
                return ((bz4) obj).Y();
            default:
                return jba.a((jba) obj);
        }
    }
}
