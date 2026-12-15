package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;
public final class d37 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final e47 a;
    public z27 b;

    public d37(Context context, String str, yo8 yo8Var, ji9 ji9Var, ji9 ji9Var2, ji9 ji9Var3, uuf uufVar, Bundle bundle, Bundle bundle2, il0 il0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (!hashMap.containsKey(str)) {
                hashMap.put(str, this);
            } else {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
        }
        this.a = new e47(this, context, str, yo8Var, ji9Var, ji9Var2, ji9Var3, uufVar, bundle, bundle2, il0Var);
    }
}
