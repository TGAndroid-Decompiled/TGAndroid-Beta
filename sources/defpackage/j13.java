package defpackage;

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
public final class j13 implements xz4 {
    public final byte a;

    public j13(yq5 yq5Var) {
        this.a = (byte) 2;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                g13 g13Var = (g13) obj;
                if (!(g13Var instanceof l13)) {
                    return null;
                }
                return (l13) g13Var;
            case 1:
                v13 v13Var = (v13) obj;
                v13Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", v13Var);
                return en2.e;
            default:
                fw7 fw7Var = (fw7) obj;
                Map a = fw7Var.a();
                LinkedHashMap linkedHashMap = fw7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            nz8 nz8Var = (nz8) entry.getKey();
                            String c = yq5.c(System.currentTimeMillis());
                            if (((Set) entry.getValue()).contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    fw7Var.c(nz8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    nn6.j(obj2, "duplicate element: ");
                                }
                            } else {
                                nz8Var.getClass();
                                fw7Var.b();
                                linkedHashMap.remove(nz8Var);
                            }
                        }
                    } else {
                        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        nz8 nz8Var2 = yq5.c;
                        if (i == 0) {
                            nz8Var2.getClass();
                            fw7Var.b();
                            linkedHashMap.remove(nz8Var2);
                        } else {
                            fw7Var.c(nz8Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public j13(byte b) {
        this.a = b;
    }
}
