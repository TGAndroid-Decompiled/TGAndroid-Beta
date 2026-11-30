package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class rq2 implements lx9 {
    public final byte a;
    public final Object b;

    public rq2(Object obj, byte b) {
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
                tq2 tq2Var = ((zq2) obj).x;
                tq2Var.getClass();
                HashMap hashMap = tq2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(tq2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) tq2Var.g.clone());
                return bundle;
            case 1:
                mq4 mq4Var = (mq4) obj;
                do {
                } while (mq4.v(mq4Var.u()));
                mq4Var.L.e(d56.ON_STOP);
                return new Bundle();
            case 2:
                return ((mr4) obj).Y();
            default:
                return fx9.a((fx9) obj);
        }
    }
}
