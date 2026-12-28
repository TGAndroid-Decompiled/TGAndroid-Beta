package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
public final class iq7 {
    public final LinkedHashMap a;
    public final u6g b;

    public iq7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new u6g(z);
    }

    public final Map a() {
        m68 m68Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = pr6.b(on2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                m68Var = new m68(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                m68Var = new m68(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(m68Var.a, m68Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (!((AtomicBoolean) this.b.a).get()) {
            return;
        }
        vce.b("Do mutate preferences once returned to DataStore.");
    }

    public final void c(ms8 ms8Var, Object obj) {
        ms8Var.getClass();
        d(ms8Var, obj);
    }

    public final void d(ms8 ms8Var, Object obj) {
        ms8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(ms8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(mn2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(ms8Var, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(ms8Var, Arrays.copyOf(bArr, bArr.length));
        } else {
            linkedHashMap.put(ms8Var, obj);
        }
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iq7.equals(java.lang.Object):boolean");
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
        return mn2.f(this.a.entrySet(), ",\n", "{\n", "\n}", th4.d, 24);
    }

    public iq7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
