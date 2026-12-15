package defpackage;

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
public final class e03 implements vv4 {
    public final byte a;

    public e03(gm5 gm5Var) {
        this.a = (byte) 2;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                b03 b03Var = (b03) obj;
                if (!(b03Var instanceof g03)) {
                    return null;
                }
                return (g03) b03Var;
            case 1:
                q03 q03Var = (q03) obj;
                q03Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", q03Var);
                return wuf.e;
            default:
                gq7 gq7Var = (gq7) obj;
                Map a = gq7Var.a();
                LinkedHashMap linkedHashMap = gq7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            ws8 ws8Var = (ws8) entry.getKey();
                            String c = gm5.c(System.currentTimeMillis());
                            if (((Set) entry.getValue()).contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    gq7Var.c(ws8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    ji6.i(obj2, "duplicate element: ");
                                }
                            } else {
                                ws8Var.getClass();
                                gq7Var.b();
                                linkedHashMap.remove(ws8Var);
                            }
                        }
                    } else {
                        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        ws8 ws8Var2 = gm5.c;
                        if (i == 0) {
                            ws8Var2.getClass();
                            gq7Var.b();
                            linkedHashMap.remove(ws8Var2);
                        } else {
                            gq7Var.c(ws8Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public e03(byte b) {
        this.a = b;
    }
}
