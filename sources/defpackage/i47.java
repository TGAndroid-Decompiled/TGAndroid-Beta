package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;
public final class i47 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final i57 a;
    public e47 b;

    public i47(Context context, String str, qq8 qq8Var, gk9 gk9Var, gk9 gk9Var2, gk9 gk9Var3, eyf eyfVar, Bundle bundle, Bundle bundle2, hl0 hl0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (!hashMap.containsKey(str)) {
                hashMap.put(str, this);
            } else {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
        }
        this.a = new i57(this, context, str, qq8Var, gk9Var, gk9Var2, gk9Var3, eyfVar, bundle, bundle2, hl0Var);
    }
}
