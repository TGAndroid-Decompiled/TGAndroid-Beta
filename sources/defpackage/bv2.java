package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class bv2 {
    public final byte a;
    public final iv2 b;

    public bv2(iv2 iv2Var, byte b) {
        this.a = b;
        this.b = iv2Var;
    }

    public final void a() {
        byte b = this.a;
        iv2 iv2Var = this.b;
        switch (b) {
            case 0:
                Bundle c = ((pq) iv2Var.e.d).c("android:support:activity-result");
                if (c != null) {
                    cv2 cv2Var = iv2Var.x;
                    HashMap hashMap = cv2Var.b;
                    HashMap hashMap2 = cv2Var.a;
                    Bundle bundle = cv2Var.g;
                    ArrayList<Integer> integerArrayList = c.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        cv2Var.d = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                        bundle.putAll(c.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
                        for (int i = 0; i < stringArrayList.size(); i++) {
                            String str = stringArrayList.get(i);
                            if (hashMap.containsKey(str)) {
                                Integer num = (Integer) hashMap.remove(str);
                                if (!bundle.containsKey(str)) {
                                    hashMap2.remove(num);
                                }
                            }
                            Integer num2 = integerArrayList.get(i);
                            num2.intValue();
                            String str2 = stringArrayList.get(i);
                            hashMap2.put(num2, str2);
                            cv2Var.b.put(str2, num2);
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                gy4 gy4Var = (gy4) ((hy4) iv2Var).N.a;
                gy4Var.d.b(gy4Var, gy4Var, null);
                return;
        }
    }
}
