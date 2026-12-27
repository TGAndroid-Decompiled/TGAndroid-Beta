package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
public final class mx7 {
    public final LinkedHashMap a;
    public final xv6 b;

    public mx7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        ?? obj = new Object();
        obj.a = new AtomicBoolean(z);
        this.b = obj;
    }

    public final Map a() {
        ge8 ge8Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = ny6.b(dq2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                ge8Var = new ge8(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                ge8Var = new ge8(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(ge8Var.a, ge8Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (!((AtomicBoolean) this.b.a).get()) {
            return;
        }
        dld.b("Do mutate preferences once returned to DataStore.");
    }

    public final void c(x09 x09Var, Object obj) {
        x09Var.getClass();
        d(x09Var, obj);
    }

    public final void d(x09 x09Var, Object obj) {
        x09Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(x09Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(bq2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(x09Var, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(x09Var, Arrays.copyOf(bArr, bArr.length));
        } else {
            linkedHashMap.put(x09Var, obj);
        }
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mx7.equals(java.lang.Object):boolean");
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
        return bq2.f(this.a.entrySet(), ",\n", "{\n", "\n}", ml4.d, 24);
    }

    public mx7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
