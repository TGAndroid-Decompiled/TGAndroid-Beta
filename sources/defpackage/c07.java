package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;
public final class c07 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final b17 a;
    public yz6 b;

    public c07(Context context, String str, tk8 tk8Var, de9 de9Var, de9 de9Var2, de9 de9Var3, kpf kpfVar, Bundle bundle, Bundle bundle2, ik0 ik0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (!hashMap.containsKey(str)) {
                hashMap.put(str, this);
            } else {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
        }
        this.a = new b17(this, context, str, tk8Var, de9Var, de9Var2, de9Var3, kpfVar, bundle, bundle2, ik0Var);
    }
}
