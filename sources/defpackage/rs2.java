package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class rs2 {
    public final byte a;
    public final ys2 b;

    public rs2(ys2 ys2Var, byte b) {
        this.a = b;
        this.b = ys2Var;
    }

    public final void a() {
        byte b = this.a;
        ys2 ys2Var = this.b;
        switch (b) {
            case 0:
                Bundle c = ((op) ys2Var.e.d).c("android:support:activity-result");
                if (c != null) {
                    ss2 ss2Var = ys2Var.x;
                    HashMap hashMap = ss2Var.b;
                    HashMap hashMap2 = ss2Var.a;
                    Bundle bundle = ss2Var.g;
                    ArrayList<Integer> integerArrayList = c.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        ss2Var.d = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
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
                            ss2Var.b.put(str2, num2);
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                gt4 gt4Var = (gt4) ((ht4) ys2Var).K.a;
                gt4Var.d.b(gt4Var, gt4Var, null);
                return;
        }
    }
}
