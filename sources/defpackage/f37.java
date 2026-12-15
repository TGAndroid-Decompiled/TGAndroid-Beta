package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;
public final class f37 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final g47 a;
    public b37 b;

    public f37(Context context, String str, ap8 ap8Var, li9 li9Var, li9 li9Var2, li9 li9Var3, wuf wufVar, Bundle bundle, Bundle bundle2, il0 il0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (!hashMap.containsKey(str)) {
                hashMap.put(str, this);
            } else {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
        }
        this.a = new g47(this, context, str, ap8Var, li9Var, li9Var2, li9Var3, wufVar, bundle, bundle2, il0Var);
    }
}
