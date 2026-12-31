package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;
public final class n07 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final n17 a;
    public j07 b;

    public n07(Context context, String str, nl8 nl8Var, wd9 wd9Var, wd9 wd9Var2, wd9 wd9Var3, fk7 fk7Var, Bundle bundle, Bundle bundle2, ol0 ol0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (!hashMap.containsKey(str)) {
                hashMap.put(str, this);
            } else {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
        }
        this.a = new n17(this, context, str, nl8Var, wd9Var, wd9Var2, wd9Var3, fk7Var, bundle, bundle2, ol0Var);
    }
}
