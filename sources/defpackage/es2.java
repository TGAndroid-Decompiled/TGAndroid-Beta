package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class es2 {
    public final byte a;
    public final ls2 b;

    public es2(ls2 ls2Var, byte b) {
        this.a = b;
        this.b = ls2Var;
    }

    public final void a() {
        byte b = this.a;
        ls2 ls2Var = this.b;
        switch (b) {
            case 0:
                Bundle c = ((aq) ls2Var.e.d).c("android:support:activity-result");
                if (c != null) {
                    fs2 fs2Var = ls2Var.x;
                    HashMap hashMap = fs2Var.b;
                    HashMap hashMap2 = fs2Var.a;
                    Bundle bundle = fs2Var.g;
                    ArrayList<Integer> integerArrayList = c.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        fs2Var.d = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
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
                            fs2Var.b.put(str2, num2);
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                bu4 bu4Var = (bu4) ((cu4) ls2Var).N.b;
                bu4Var.d.b(bu4Var, bu4Var, null);
                return;
        }
    }
}
