package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class av2 implements xba {
    public final byte a;
    public final Object b;

    public av2(Object obj, byte b) {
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
                cv2 cv2Var = ((iv2) obj).x;
                cv2Var.getClass();
                HashMap hashMap = cv2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(cv2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) cv2Var.g.clone());
                return bundle;
            case 1:
                hy4 hy4Var = (hy4) obj;
                do {
                } while (hy4.u(hy4Var.s()));
                hy4Var.O.e(dg6.ON_STOP);
                return new Bundle();
            case 2:
                return ((hz4) obj).Y();
            default:
                return rba.a((rba) obj);
        }
    }
}
