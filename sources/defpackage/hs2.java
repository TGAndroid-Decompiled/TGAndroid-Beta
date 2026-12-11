package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class hs2 {
    public final byte a;
    public final os2 b;

    public hs2(os2 os2Var, byte b) {
        this.a = b;
        this.b = os2Var;
    }

    public final void a() {
        byte b = this.a;
        os2 os2Var = this.b;
        switch (b) {
            case 0:
                Bundle c = ((np) os2Var.e.d).c("android:support:activity-result");
                if (c != null) {
                    is2 is2Var = os2Var.x;
                    HashMap hashMap = is2Var.b;
                    HashMap hashMap2 = is2Var.a;
                    Bundle bundle = is2Var.g;
                    ArrayList<Integer> integerArrayList = c.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        is2Var.d = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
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
                            is2Var.b.put(str2, num2);
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                qs4 qs4Var = (qs4) ((rs4) os2Var).K.a;
                qs4Var.d.b(qs4Var, qs4Var, null);
                return;
        }
    }
}
