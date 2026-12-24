package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
public final class qx7 {
    public final LinkedHashMap a;
    public final ew6 b;

    public qx7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new ew6(z);
    }

    public final Map a() {
        le8 le8Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = uy6.b(lq2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                le8Var = new le8(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                le8Var = new le8(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(le8Var.a, le8Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (!((AtomicBoolean) this.b.a).get()) {
            return;
        }
        w5c.h("Do mutate preferences once returned to DataStore.");
    }

    public final void c(a19 a19Var, Object obj) {
        a19Var.getClass();
        d(a19Var, obj);
    }

    public final void d(a19 a19Var, Object obj) {
        a19Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(a19Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(jq2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(a19Var, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(a19Var, Arrays.copyOf(bArr, bArr.length));
        } else {
            linkedHashMap.put(a19Var, obj);
        }
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qx7.equals(java.lang.Object):boolean");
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
        return jq2.f(this.a.entrySet(), ",\n", "{\n", "\n}", tl4.d, 24);
    }

    public qx7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
