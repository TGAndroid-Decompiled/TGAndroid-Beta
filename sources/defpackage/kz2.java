package defpackage;

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
public final class kz2 implements vu4 {
    public final byte a;

    public kz2(xj5 xj5Var) {
        this.a = (byte) 2;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                hz2 hz2Var = (hz2) obj;
                if (!(hz2Var instanceof mz2)) {
                    return null;
                }
                return (mz2) hz2Var;
            case 1:
                wz2 wz2Var = (wz2) obj;
                wz2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", wz2Var);
                return yrf.e;
            default:
                eo7 eo7Var = (eo7) obj;
                Map a = eo7Var.a();
                LinkedHashMap linkedHashMap = eo7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            oq8 oq8Var = (oq8) entry.getKey();
                            String c = xj5.c(System.currentTimeMillis());
                            if (((Set) entry.getValue()).contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    eo7Var.c(oq8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    zf6.h(obj2, "duplicate element: ");
                                }
                            } else {
                                oq8Var.getClass();
                                eo7Var.b();
                                linkedHashMap.remove(oq8Var);
                            }
                        }
                    } else {
                        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        oq8 oq8Var2 = xj5.c;
                        if (i == 0) {
                            oq8Var2.getClass();
                            eo7Var.b();
                            linkedHashMap.remove(oq8Var2);
                        } else {
                            eo7Var.c(oq8Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public kz2(byte b) {
        this.a = b;
    }
}
