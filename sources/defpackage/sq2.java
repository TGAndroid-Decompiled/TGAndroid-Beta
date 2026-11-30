package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class sq2 {
    public final byte a;
    public final zq2 b;

    public sq2(zq2 zq2Var, byte b) {
        this.a = b;
        this.b = zq2Var;
    }

    public final void a() {
        byte b = this.a;
        zq2 zq2Var = this.b;
        switch (b) {
            case 0:
                Bundle c = ((oo) zq2Var.e.d).c("android:support:activity-result");
                if (c != null) {
                    tq2 tq2Var = zq2Var.x;
                    HashMap hashMap = tq2Var.b;
                    HashMap hashMap2 = tq2Var.a;
                    Bundle bundle = tq2Var.g;
                    ArrayList<Integer> integerArrayList = c.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        tq2Var.d = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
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
                            tq2Var.b.put(str2, num2);
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                lq4 lq4Var = (lq4) ((mq4) zq2Var).K.b;
                lq4Var.d.b(lq4Var, lq4Var, null);
                return;
        }
    }
}
