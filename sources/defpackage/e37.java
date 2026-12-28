package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;
public final class e37 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final d47 a;
    public a37 b;

    public e37(Context context, String str, po8 po8Var, oh9 oh9Var, oh9 oh9Var2, oh9 oh9Var3, dm5 dm5Var, Bundle bundle, Bundle bundle2, ul0 ul0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (!hashMap.containsKey(str)) {
                hashMap.put(str, this);
            } else {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
        }
        this.a = new d47(this, context, str, po8Var, oh9Var, oh9Var2, oh9Var3, dm5Var, bundle, bundle2, ul0Var);
    }
}
