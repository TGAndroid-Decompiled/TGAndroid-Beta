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
                return kpf.e;
            default:
                dn7 dn7Var = (dn7) obj;
                Map a = dn7Var.a();
                LinkedHashMap linkedHashMap = dn7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            qo8 qo8Var = (qo8) entry.getKey();
                            String c = ti5.c(System.currentTimeMillis());
                            if (((Set) entry.getValue()).contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    dn7Var.c(qo8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    te6.h(obj2, "duplicate element: ");
                                }
                            } else {
                                qo8Var.getClass();
                                dn7Var.b();
                                linkedHashMap.remove(qo8Var);
                            }
                        }
                    } else {
                        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        qo8 qo8Var2 = ti5.c;
                        if (i == 0) {
                            qo8Var2.getClass();
                            dn7Var.b();
                            linkedHashMap.remove(qo8Var2);
                        } else {
                            dn7Var.c(qo8Var2, Long.valueOf(j));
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
