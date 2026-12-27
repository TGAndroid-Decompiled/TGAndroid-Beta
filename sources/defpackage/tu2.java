package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class tu2 {
    public final byte a;
    public final av2 b;

    public tu2(av2 av2Var, byte b) {
        this.a = b;
        this.b = av2Var;
    }

    public final void a() {
        byte b = this.a;
        av2 av2Var = this.b;
        switch (b) {
            case 0:
                Bundle c = ((nq) av2Var.e.d).c("android:support:activity-result");
                if (c != null) {
                    uu2 uu2Var = av2Var.x;
                    HashMap hashMap = uu2Var.b;
                    HashMap hashMap2 = uu2Var.a;
                    Bundle bundle = uu2Var.g;
                    ArrayList<Integer> integerArrayList = c.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        uu2Var.d = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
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
                            uu2Var.b.put(str2, num2);
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ay4 ay4Var = (ay4) ((by4) av2Var).N.b;
                ay4Var.d.b(ay4Var, ay4Var, null);
                return;
        }
    }
}
