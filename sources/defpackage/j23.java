package defpackage;

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
public final class j23 implements a15 {
    public final byte a;

    public j23(bs5 bs5Var) {
        this.a = (byte) 2;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                g23 g23Var = (g23) obj;
                if (!(g23Var instanceof l23)) {
                    return null;
                }
                return (l23) g23Var;
            case 1:
                v23 v23Var = (v23) obj;
                v23Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", v23Var);
                return fo2.e;
            default:
                cx7 cx7Var = (cx7) obj;
                Map a = cx7Var.a();
                LinkedHashMap linkedHashMap = cx7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            b09 b09Var = (b09) entry.getKey();
                            String c = bs5.c(System.currentTimeMillis());
                            if (((Set) entry.getValue()).contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    cx7Var.c(b09Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    to6.i(obj2, "duplicate element: ");
                                }
                            } else {
                                b09Var.getClass();
                                cx7Var.b();
                                linkedHashMap.remove(b09Var);
                            }
                        }
                    } else {
                        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        b09 b09Var2 = bs5.c;
                        if (i == 0) {
                            b09Var2.getClass();
                            cx7Var.b();
                            linkedHashMap.remove(b09Var2);
                        } else {
                            cx7Var.c(b09Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public j23(byte b) {
        this.a = b;
    }
}
