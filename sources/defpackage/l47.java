package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;
public final class l47 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final l57 a;
    public h47 b;

    public l47(Context context, String str, hq8 hq8Var, gj9 gj9Var, gj9 gj9Var2, gj9 gj9Var3, fm5 fm5Var, Bundle bundle, Bundle bundle2, ul0 ul0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (!hashMap.containsKey(str)) {
                hashMap.put(str, this);
            } else {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
        }
        this.a = new l57(this, context, str, hq8Var, gj9Var, gj9Var2, gj9Var3, fm5Var, bundle, bundle2, ul0Var);
    }
}
