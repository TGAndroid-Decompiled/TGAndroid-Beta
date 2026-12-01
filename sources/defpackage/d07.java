package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;
public final class d07 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final c17 a;
    public zz6 b;

    public d07(Context context, String str, rk8 rk8Var, ce9 ce9Var, ce9 ce9Var2, ce9 ce9Var3, jpf jpfVar, Bundle bundle, Bundle bundle2, ik0 ik0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (!hashMap.containsKey(str)) {
                hashMap.put(str, this);
            } else {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
        }
        this.a = new c17(this, context, str, rk8Var, ce9Var, ce9Var2, ce9Var3, jpfVar, bundle, bundle2, ik0Var);
    }
}
