package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class ts2 {
    public final byte a;
    public final at2 b;

    public ts2(at2 at2Var, byte b) {
        this.a = b;
        this.b = at2Var;
    }

    public final void a() {
        byte b = this.a;
        at2 at2Var = this.b;
        switch (b) {
            case 0:
                Bundle c = ((op) at2Var.e.d).c("android:support:activity-result");
                if (c != null) {
                    us2 us2Var = at2Var.x;
                    HashMap hashMap = us2Var.b;
                    HashMap hashMap2 = us2Var.a;
                    Bundle bundle = us2Var.g;
                    ArrayList<Integer> integerArrayList = c.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        us2Var.d = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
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
                            us2Var.b.put(str2, num2);
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ft4 ft4Var = (ft4) ((gt4) at2Var).K.a;
                ft4Var.d.b(ft4Var, ft4Var, null);
                return;
        }
    }
}
