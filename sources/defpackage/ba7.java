package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;
public final class ba7 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final ab7 a;
    public x97 b;

    public ba7(Context context, String str, zw8 zw8Var, tq9 tq9Var, tq9 tq9Var2, tq9 tq9Var3, wph wphVar, Bundle bundle, Bundle bundle2, qm0 qm0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (!hashMap.containsKey(str)) {
                hashMap.put(str, this);
            } else {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
        }
        this.a = new ab7(this, context, str, zw8Var, tq9Var, tq9Var2, tq9Var3, wphVar, bundle, bundle2, qm0Var);
    }
}
