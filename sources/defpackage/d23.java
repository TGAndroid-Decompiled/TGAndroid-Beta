package defpackage;

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
public final class d23 implements w05 {
    public final byte a;

    public d23(wr5 wr5Var) {
        this.a = (byte) 2;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                a23 a23Var = (a23) obj;
                if (!(a23Var instanceof f23)) {
                    return null;
                }
                return (f23) a23Var;
            case 1:
                p23 p23Var = (p23) obj;
                p23Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", p23Var);
                return zn2.e;
            default:
                mx7 mx7Var = (mx7) obj;
                Map a = mx7Var.a();
                LinkedHashMap linkedHashMap = mx7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            x09 x09Var = (x09) entry.getKey();
                            String c = wr5.c(System.currentTimeMillis());
                            if (((Set) entry.getValue()).contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    mx7Var.c(x09Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    po6.i(obj2, "duplicate element: ");
                                }
                            } else {
                                x09Var.getClass();
                                mx7Var.b();
                                linkedHashMap.remove(x09Var);
                            }
                        }
                    } else {
                        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        x09 x09Var2 = wr5.c;
                        if (i == 0) {
                            x09Var2.getClass();
                            mx7Var.b();
                            linkedHashMap.remove(x09Var2);
                        } else {
                            mx7Var.c(x09Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public d23(byte b) {
        this.a = b;
    }
}
