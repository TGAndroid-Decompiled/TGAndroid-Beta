package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
public final class rp7 {
    public final LinkedHashMap a;
    public final oo6 b;

    public rp7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        ?? obj = new Object();
        obj.a = new AtomicBoolean(z);
        this.b = obj;
    }

    public final Map a() {
        m58 m58Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = sq6.b(un2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                m58Var = new m58(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                m58Var = new m58(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(m58Var.a, m58Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (!((AtomicBoolean) this.b.a).get()) {
            return;
        }
        bqb.d("Do mutate preferences once returned to DataStore.");
    }

    public final void c(as8 as8Var, Object obj) {
        as8Var.getClass();
        d(as8Var, obj);
    }

    public final void d(as8 as8Var, Object obj) {
        as8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(as8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(sn2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(as8Var, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(as8Var, Arrays.copyOf(bArr, bArr.length));
        } else {
            linkedHashMap.put(as8Var, obj);
        }
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rp7.equals(java.lang.Object):boolean");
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
        return sn2.f(this.a.entrySet(), ",\n", "{\n", "\n}", kg4.d, 24);
    }

    public rp7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
