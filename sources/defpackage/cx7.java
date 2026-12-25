package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
public final class cx7 {
    public final LinkedHashMap a;
    public final bw6 b;

    public cx7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new bw6(z);
    }

    public final Map a() {
        ld8 ld8Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = fy6.b(jq2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                ld8Var = new ld8(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                ld8Var = new ld8(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(ld8Var.a, ld8Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (!((AtomicBoolean) this.b.a).get()) {
            return;
        }
        qac.g("Do mutate preferences once returned to DataStore.");
    }

    public final void c(b09 b09Var, Object obj) {
        b09Var.getClass();
        d(b09Var, obj);
    }

    public final void d(b09 b09Var, Object obj) {
        b09Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(b09Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(hq2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(b09Var, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(b09Var, Arrays.copyOf(bArr, bArr.length));
        } else {
            linkedHashMap.put(b09Var, obj);
        }
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cx7.equals(java.lang.Object):boolean");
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
        return hq2.f(this.a.entrySet(), ",\n", "{\n", "\n}", rl4.d, 24);
    }

    public cx7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
