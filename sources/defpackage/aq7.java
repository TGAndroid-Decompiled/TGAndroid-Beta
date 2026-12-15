package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
public final class aq7 {
    public final LinkedHashMap a;
    public final ui9 b;

    public aq7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        ?? obj = new Object();
        obj.a = new AtomicBoolean(z);
        this.b = obj;
    }

    public final Map a() {
        c68 c68Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = lr6.b(go2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                c68Var = new c68(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                c68Var = new c68(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(c68Var.a, c68Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (!((AtomicBoolean) this.b.a).get()) {
            return;
        }
        irb.b("Do mutate preferences once returned to DataStore.");
    }

    public final void c(qs8 qs8Var, Object obj) {
        qs8Var.getClass();
        d(qs8Var, obj);
    }

    public final void d(qs8 qs8Var, Object obj) {
        qs8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(qs8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(eo2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(qs8Var, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(qs8Var, Arrays.copyOf(bArr, bArr.length));
        } else {
            linkedHashMap.put(qs8Var, obj);
        }
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aq7.equals(java.lang.Object):boolean");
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
        return eo2.f(this.a.entrySet(), ",\n", "{\n", "\n}", xg4.d, 24);
    }

    public aq7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
