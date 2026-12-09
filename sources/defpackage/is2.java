package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class is2 {
    public final byte a;
    public final ps2 b;

    public is2(ps2 ps2Var, byte b) {
        this.a = b;
        this.b = ps2Var;
    }

    public final void a() {
        byte b = this.a;
        ps2 ps2Var = this.b;
        switch (b) {
            case 0:
                Bundle c = ((np) ps2Var.e.d).c("android:support:activity-result");
                if (c != null) {
                    js2 js2Var = ps2Var.x;
                    HashMap hashMap = js2Var.b;
                    HashMap hashMap2 = js2Var.a;
                    Bundle bundle = js2Var.g;
                    ArrayList<Integer> integerArrayList = c.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        js2Var.d = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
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
                            js2Var.b.put(str2, num2);
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ss4 ss4Var = (ss4) ((ts4) ps2Var).K.b;
                ss4Var.d.b(ss4Var, ss4Var, null);
                return;
        }
    }
}
