package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class nr2 implements nw9 {
    public final byte a;
    public final Object b;

    public nr2(Object obj, byte b) {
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
                pr2 pr2Var = ((vr2) obj).x;
                pr2Var.getClass();
                HashMap hashMap = pr2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(pr2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) pr2Var.g.clone());
                return bundle;
            case 1:
                mq4 mq4Var = (mq4) obj;
                do {
                } while (mq4.v(mq4Var.u()));
                mq4Var.L.e(v46.ON_STOP);
                return new Bundle();
            case 2:
                return ((mr4) obj).Y();
            default:
                return hw9.a((hw9) obj);
        }
    }
}
