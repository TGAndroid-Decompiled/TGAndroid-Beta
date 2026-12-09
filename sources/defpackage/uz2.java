package defpackage;

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
public final class uz2 implements fv4 {
    public final byte a;

    public uz2(hl5 hl5Var) {
        this.a = (byte) 2;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                rz2 rz2Var = (rz2) obj;
                if (!(rz2Var instanceof wz2)) {
                    return null;
                }
                return (wz2) rz2Var;
            case 1:
                g03 g03Var = (g03) obj;
                g03Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", g03Var);
                return xsf.e;
            default:
                rp7 rp7Var = (rp7) obj;
                Map a = rp7Var.a();
                LinkedHashMap linkedHashMap = rp7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            as8 as8Var = (as8) entry.getKey();
                            String c = hl5.c(System.currentTimeMillis());
                            if (((Set) entry.getValue()).contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    rp7Var.c(as8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    jh6.i(obj2, "duplicate element: ");
                                }
                            } else {
                                as8Var.getClass();
                                rp7Var.b();
                                linkedHashMap.remove(as8Var);
                            }
                        }
                    } else {
                        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        as8 as8Var2 = hl5.c;
                        if (i == 0) {
                            as8Var2.getClass();
                            rp7Var.b();
                            linkedHashMap.remove(as8Var2);
                        } else {
                            rp7Var.c(as8Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public uz2(byte b) {
        this.a = b;
    }
}
