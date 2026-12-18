package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
public final class fw7 {
    public final LinkedHashMap a;
    public final uu6 b;

    public fw7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new uu6(z);
    }

    public final Map a() {
        wc8 wc8Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = kx6.b(jp2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                wc8Var = new wc8(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                wc8Var = new wc8(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(wc8Var.a, wc8Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (!((AtomicBoolean) this.b.a).get()) {
            return;
        }
        wzb.b("Do mutate preferences once returned to DataStore.");
    }

    public final void c(nz8 nz8Var, Object obj) {
        nz8Var.getClass();
        d(nz8Var, obj);
    }

    public final void d(nz8 nz8Var, Object obj) {
        nz8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(nz8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(hp2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(nz8Var, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(nz8Var, Arrays.copyOf(bArr, bArr.length));
        } else {
            linkedHashMap.put(nz8Var, obj);
        }
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw7.equals(java.lang.Object):boolean");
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
        return hp2.f(this.a.entrySet(), ",\n", "{\n", "\n}", pk4.d, 24);
    }

    public fw7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
