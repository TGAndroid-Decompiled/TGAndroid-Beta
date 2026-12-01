package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class lr2 {
    public final byte a;
    public final sr2 b;

    public lr2(sr2 sr2Var, byte b) {
        this.a = b;
        this.b = sr2Var;
    }

    public final void a() {
        byte b = this.a;
        sr2 sr2Var = this.b;
        switch (b) {
            case 0:
                Bundle c = ((no) sr2Var.e.d).c("android:support:activity-result");
                if (c != null) {
                    mr2 mr2Var = sr2Var.x;
                    HashMap hashMap = mr2Var.b;
                    HashMap hashMap2 = mr2Var.a;
                    Bundle bundle = mr2Var.g;
                    ArrayList<Integer> integerArrayList = c.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        mr2Var.d = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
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
                            mr2Var.b.put(str2, num2);
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ir4 ir4Var = (ir4) ((jr4) sr2Var).K.b;
                ir4Var.d.b(ir4Var, ir4Var, null);
                return;
        }
    }
}
