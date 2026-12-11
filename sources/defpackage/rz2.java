package defpackage;

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
public final class rz2 implements dv4 {
    public final byte a;

    public rz2(gl5 gl5Var) {
        this.a = (byte) 2;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                oz2 oz2Var = (oz2) obj;
                if (!(oz2Var instanceof tz2)) {
                    return null;
                }
                return (tz2) oz2Var;
            case 1:
                d03 d03Var = (d03) obj;
                d03Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", d03Var);
                return psf.e;
            default:
                ep7 ep7Var = (ep7) obj;
                Map a = ep7Var.a();
                LinkedHashMap linkedHashMap = ep7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            qr8 qr8Var = (qr8) entry.getKey();
                            String c = gl5.c(System.currentTimeMillis());
                            if (((Set) entry.getValue()).contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    ep7Var.c(qr8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    ih6.h(obj2, "duplicate element: ");
                                }
                            } else {
                                qr8Var.getClass();
                                ep7Var.b();
                                linkedHashMap.remove(qr8Var);
                            }
                        }
                    } else {
                        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        qr8 qr8Var2 = gl5.c;
                        if (i == 0) {
                            qr8Var2.getClass();
                            ep7Var.b();
                            linkedHashMap.remove(qr8Var2);
                        } else {
                            ep7Var.c(qr8Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public rz2(byte b) {
        this.a = b;
    }
}
