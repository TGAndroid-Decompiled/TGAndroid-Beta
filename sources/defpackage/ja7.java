package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;
public final class ja7 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final ib7 a;
    public fa7 b;

    public ja7(Context context, String str, ex8 ex8Var, zq9 zq9Var, zq9 zq9Var2, zq9 zq9Var3, q6g q6gVar, Bundle bundle, Bundle bundle2, tm0 tm0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (!hashMap.containsKey(str)) {
                hashMap.put(str, this);
            } else {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
        }
        this.a = new ib7(this, context, str, ex8Var, zq9Var, zq9Var2, zq9Var3, q6gVar, bundle, bundle2, tm0Var);
    }
}
