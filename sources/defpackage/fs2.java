package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class fs2 {
    public final byte a;
    public final ms2 b;

    public fs2(ms2 ms2Var, byte b) {
        this.a = b;
        this.b = ms2Var;
    }

    public final void a() {
        byte b = this.a;
        ms2 ms2Var = this.b;
        switch (b) {
            case 0:
                Bundle c = ((aq) ms2Var.e.d).c("android:support:activity-result");
                if (c != null) {
                    gs2 gs2Var = ms2Var.x;
                    HashMap hashMap = gs2Var.b;
                    HashMap hashMap2 = gs2Var.a;
                    Bundle bundle = gs2Var.g;
                    ArrayList<Integer> integerArrayList = c.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        gs2Var.d = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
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
                            gs2Var.b.put(str2, num2);
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                cu4 cu4Var = (cu4) ((du4) ms2Var).N.b;
                cu4Var.d.b(cu4Var, cu4Var, null);
                return;
        }
    }
}
