package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;
public final class dy6 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final cz6 a;
    public zx6 b;

    public dy6(Context context, String str, fi8 fi8Var, rb9 rb9Var, rb9 rb9Var2, rb9 rb9Var3, pmf pmfVar, Bundle bundle, Bundle bundle2, xj0 xj0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (!hashMap.containsKey(str)) {
                hashMap.put(str, this);
            } else {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
        }
        this.a = new cz6(this, context, str, fi8Var, rb9Var, rb9Var2, rb9Var3, pmfVar, bundle, bundle2, xj0Var);
    }
}
