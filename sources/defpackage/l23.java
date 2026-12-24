package defpackage;

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
public final class l23 implements c15 {
    public final byte a;

    public l23(fs5 fs5Var) {
        this.a = (byte) 2;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                i23 i23Var = (i23) obj;
                if (!(i23Var instanceof n23)) {
                    return null;
                }
                return (n23) i23Var;
            case 1:
                x23 x23Var = (x23) obj;
                x23Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", x23Var);
                return ho2.e;
            default:
                qx7 qx7Var = (qx7) obj;
                Map a = qx7Var.a();
                LinkedHashMap linkedHashMap = qx7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            a19 a19Var = (a19) entry.getKey();
                            String c = fs5.c(System.currentTimeMillis());
                            if (((Set) entry.getValue()).contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    qx7Var.c(a19Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    wo6.i(obj2, "duplicate element: ");
                                }
                            } else {
                                a19Var.getClass();
                                qx7Var.b();
                                linkedHashMap.remove(a19Var);
                            }
                        }
                    } else {
                        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        a19 a19Var2 = fs5.c;
                        if (i == 0) {
                            a19Var2.getClass();
                            qx7Var.b();
                            linkedHashMap.remove(a19Var2);
                        } else {
                            qx7Var.c(a19Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public l23(byte b) {
        this.a = b;
    }
}
