package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
public final class in7 {
    public final LinkedHashMap a;
    public final dig b;

    public in7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new dig(z);
    }

    public final Map a() {
        u38 u38Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = bp6.b(bm2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                u38Var = new u38(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                u38Var = new u38(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(u38Var.a, u38Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (!((AtomicBoolean) this.b.a).get()) {
            return;
        }
        une.b("Do mutate preferences once returned to DataStore.");
    }

    public final void c(hp8 hp8Var, Object obj) {
        hp8Var.getClass();
        d(hp8Var, obj);
    }

    public final void d(hp8 hp8Var, Object obj) {
        hp8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(hp8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(zl2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(hp8Var, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(hp8Var, Arrays.copyOf(bArr, bArr.length));
        } else {
            linkedHashMap.put(hp8Var, obj);
        }
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in7.equals(java.lang.Object):boolean");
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
        return zl2.f(this.a.entrySet(), ",\n", "{\n", "\n}", qf4.d, 24);
    }

    public in7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
