package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class ds2 {
    public final byte a;
    public final ks2 b;

    public ds2(ks2 ks2Var, byte b) {
        this.a = b;
        this.b = ks2Var;
    }

    public final void a() {
        byte b = this.a;
        ks2 ks2Var = this.b;
        switch (b) {
            case 0:
                Bundle c = ((gp) ks2Var.e.d).c("android:support:activity-result");
                if (c != null) {
                    es2 es2Var = ks2Var.x;
                    HashMap hashMap = es2Var.b;
                    HashMap hashMap2 = es2Var.a;
                    Bundle bundle = es2Var.g;
                    ArrayList<Integer> integerArrayList = c.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        es2Var.d = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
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
                            es2Var.b.put(str2, num2);
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ms4 ms4Var = (ms4) ((ns4) ks2Var).K.b;
                ms4Var.d.b(ms4Var, ms4Var, null);
                return;
        }
    }
}
