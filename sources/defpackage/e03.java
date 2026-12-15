package defpackage;

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
public final class e03 implements sv4 {
    public final byte a;

    public e03(dm5 dm5Var) {
        this.a = (byte) 2;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                b03 b03Var = (b03) obj;
                if (!(b03Var instanceof g03)) {
                    return null;
                }
                return (g03) b03Var;
            case 1:
                q03 q03Var = (q03) obj;
                q03Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", q03Var);
                return suf.e;
            default:
                dq7 dq7Var = (dq7) obj;
                Map a = dq7Var.a();
                LinkedHashMap linkedHashMap = dq7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            ts8 ts8Var = (ts8) entry.getKey();
                            String c = dm5.c(System.currentTimeMillis());
                            if (((Set) entry.getValue()).contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    dq7Var.c(ts8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    gi6.i(obj2, "duplicate element: ");
                                }
                            } else {
                                ts8Var.getClass();
                                dq7Var.b();
                                linkedHashMap.remove(ts8Var);
                            }
                        }
                    } else {
                        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        ts8 ts8Var2 = dm5.c;
                        if (i == 0) {
                            ts8Var2.getClass();
                            dq7Var.b();
                            linkedHashMap.remove(ts8Var2);
                        } else {
                            dq7Var.c(ts8Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public e03(byte b) {
        this.a = b;
    }
}
