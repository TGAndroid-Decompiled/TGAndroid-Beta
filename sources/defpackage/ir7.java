package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ir7 {
    public final LinkedHashMap a;
    public final cq6 b;

    public ir7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new cq6(z);
    }

    public final Map a() {
        z78 z78Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = ss6.b(eo2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                z78Var = new z78(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                z78Var = new z78(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(z78Var.a, z78Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (!((AtomicBoolean) this.b.b).get()) {
            return;
        }
        cub.b("Do mutate preferences once returned to DataStore.");
    }

    public final void c(mu8 mu8Var, Object obj) {
        mu8Var.getClass();
        d(mu8Var, obj);
    }

    public final void d(mu8 mu8Var, Object obj) {
        mu8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(mu8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(co2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(mu8Var, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(mu8Var, Arrays.copyOf(bArr, bArr.length));
        } else {
            linkedHashMap.put(mu8Var, obj);
        }
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ir7.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int hashCode;
        int i = 0;
        for (Map.Entry entry : this.a.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                hashCode = Arrays.hashCode((byte[]) value);
            } else {
                hashCode = value.hashCode();
            }
            i += hashCode;
        }
        return i;
    }

    public final String toString() {
        return co2.f(this.a.entrySet(), ",\n", "{\n", "\n}", xg4.d, 24);
    }

    public ir7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
