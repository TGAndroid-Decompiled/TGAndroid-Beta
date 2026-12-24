package defpackage;

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
public final class b03 implements aw4 {
    public final byte a;

    public b03(rm5 rm5Var) {
        this.a = (byte) 2;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                yz2 yz2Var = (yz2) obj;
                if (!(yz2Var instanceof d03)) {
                    return null;
                }
                return (d03) yz2Var;
            case 1:
                n03 n03Var = (n03) obj;
                n03Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", n03Var);
                return eyf.e;
            default:
                ir7 ir7Var = (ir7) obj;
                Map a = ir7Var.a();
                LinkedHashMap linkedHashMap = ir7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            mu8 mu8Var = (mu8) entry.getKey();
                            String c = rm5.c(System.currentTimeMillis());
                            if (((Set) entry.getValue()).contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    ir7Var.c(mu8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    vi6.h(obj2, "duplicate element: ");
                                }
                            } else {
                                mu8Var.getClass();
                                ir7Var.b();
                                linkedHashMap.remove(mu8Var);
                            }
                        }
                    } else {
                        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        mu8 mu8Var2 = rm5.c;
                        if (i == 0) {
                            mu8Var2.getClass();
                            ir7Var.b();
                            linkedHashMap.remove(mu8Var2);
                        } else {
                            ir7Var.c(mu8Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public b03(byte b) {
        this.a = b;
    }
}
