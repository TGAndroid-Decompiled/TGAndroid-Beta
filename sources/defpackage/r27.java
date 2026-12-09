package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;
public final class r27 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final q37 a;
    public n27 b;

    public r27(Context context, String str, eo8 eo8Var, mh9 mh9Var, mh9 mh9Var2, mh9 mh9Var3, xsf xsfVar, Bundle bundle, Bundle bundle2, hl0 hl0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (!hashMap.containsKey(str)) {
                hashMap.put(str, this);
            } else {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
        }
        this.a = new q37(this, context, str, eo8Var, mh9Var, mh9Var2, mh9Var3, xsfVar, bundle, bundle2, hl0Var);
    }
}
