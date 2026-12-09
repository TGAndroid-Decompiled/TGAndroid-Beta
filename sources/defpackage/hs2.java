package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class hs2 implements r1a {
    public final byte a;
    public final Object b;

    public hs2(Object obj, byte b) {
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
                js2 js2Var = ((ps2) obj).x;
                js2Var.getClass();
                HashMap hashMap = js2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(js2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) js2Var.g.clone());
                return bundle;
            case 1:
                ts4 ts4Var = (ts4) obj;
                do {
                } while (ts4.v(ts4Var.t()));
                ts4Var.L.e(r86.ON_STOP);
                return new Bundle();
            case 2:
                return ((ut4) obj).Y();
            default:
                return l1a.a((l1a) obj);
        }
    }
}
