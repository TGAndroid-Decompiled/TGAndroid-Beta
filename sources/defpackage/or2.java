package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class or2 {
    public final byte a;
    public final vr2 b;

    public or2(vr2 vr2Var, byte b) {
        this.a = b;
        this.b = vr2Var;
    }

    public final void a() {
        byte b = this.a;
        vr2 vr2Var = this.b;
        switch (b) {
            case 0:
                Bundle c = ((op) vr2Var.e.d).c("android:support:activity-result");
                if (c != null) {
                    pr2 pr2Var = vr2Var.x;
                    HashMap hashMap = pr2Var.b;
                    HashMap hashMap2 = pr2Var.a;
                    Bundle bundle = pr2Var.g;
                    ArrayList<Integer> integerArrayList = c.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        pr2Var.d = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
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
                            pr2Var.b.put(str2, num2);
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                lq4 lq4Var = (lq4) ((mq4) vr2Var).K.b;
                lq4Var.d.b(lq4Var, lq4Var, null);
                return;
        }
    }
}
