package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;
public final class h17 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final g27 a;
    public d17 b;

    public h17(Context context, String str, qm8 qm8Var, yf9 yf9Var, yf9 yf9Var2, yf9 yf9Var3, yrf yrfVar, Bundle bundle, Bundle bundle2, wk0 wk0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (!hashMap.containsKey(str)) {
                hashMap.put(str, this);
            } else {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
        }
        this.a = new g27(this, context, str, qm8Var, yf9Var, yf9Var2, yf9Var3, yrfVar, bundle, bundle2, wk0Var);
    }
}
