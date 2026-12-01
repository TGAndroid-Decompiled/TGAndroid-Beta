package defpackage;

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
public final class ry2 implements st4 {
    public final byte a;

    public ry2(ti5 ti5Var) {
        this.a = (byte) 2;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                oy2 oy2Var = (oy2) obj;
                if (!(oy2Var instanceof ty2)) {
                    return null;
                }
                return (ty2) oy2Var;
            case 1:
                dz2 dz2Var = (dz2) obj;
                dz2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", dz2Var);
                return gpf.e;
            default:
                cn7 cn7Var = (cn7) obj;
                Map a = cn7Var.a();
                LinkedHashMap linkedHashMap = cn7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            mo8 mo8Var = (mo8) entry.getKey();
                            String c = ti5.c(System.currentTimeMillis());
                            if (((Set) entry.getValue()).contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    cn7Var.c(mo8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    te6.h(obj2, "duplicate element: ");
                                }
                            } else {
                                mo8Var.getClass();
                                cn7Var.b();
                                linkedHashMap.remove(mo8Var);
                            }
                        }
                    } else {
                        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        mo8 mo8Var2 = ti5.c;
                        if (i == 0) {
                            mo8Var2.getClass();
                            cn7Var.b();
                            linkedHashMap.remove(mo8Var2);
                        } else {
                            cn7Var.c(mo8Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public ry2(byte b) {
        this.a = b;
    }
}
