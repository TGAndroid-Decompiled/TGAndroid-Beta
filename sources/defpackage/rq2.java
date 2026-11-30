package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class rq2 {
    public final byte a;
    public final yq2 b;

    public rq2(yq2 yq2Var, byte b) {
        this.a = b;
        this.b = yq2Var;
    }

    public final void a() {
        byte b = this.a;
        yq2 yq2Var = this.b;
        switch (b) {
            case 0:
                Bundle c = ((oo) yq2Var.e.d).c("android:support:activity-result");
                if (c != null) {
                    sq2 sq2Var = yq2Var.x;
                    HashMap hashMap = sq2Var.b;
                    HashMap hashMap2 = sq2Var.a;
                    Bundle bundle = sq2Var.g;
                    ArrayList<Integer> integerArrayList = c.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        sq2Var.d = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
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
                            sq2Var.b.put(str2, num2);
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                gq4 gq4Var = (gq4) ((hq4) yq2Var).K.b;
                gq4Var.d.b(gq4Var, gq4Var, null);
                return;
        }
    }
}
