package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;
public final class c37 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final d47 a;
    public y27 b;

    public c37(Context context, String str, xo8 xo8Var, ii9 ii9Var, ii9 ii9Var2, ii9 ii9Var3, suf sufVar, Bundle bundle, Bundle bundle2, il0 il0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (!hashMap.containsKey(str)) {
                hashMap.put(str, this);
            } else {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
        }
        this.a = new d47(this, context, str, xo8Var, ii9Var, ii9Var2, ii9Var3, sufVar, bundle, bundle2, il0Var);
    }
}
