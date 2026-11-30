package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
public final class bl7 {
    public final LinkedHashMap a;
    public final wj6 b;

    public bl7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new wj6(z);
    }

    public final Map a() {
        oz7 oz7Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = zl6.b(dm2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                oz7Var = new oz7(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                oz7Var = new oz7(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(oz7Var.a, oz7Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (!((AtomicBoolean) this.b.b).get()) {
            return;
        }
        wtb.i("Do mutate preferences once returned to DataStore.");
    }

    public final void c(bm8 bm8Var, Object obj) {
        bm8Var.getClass();
        d(bm8Var, obj);
    }

    public final void d(bm8 bm8Var, Object obj) {
        bm8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(bm8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(bm2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(bm8Var, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(bm8Var, Arrays.copyOf(bArr, bArr.length));
        } else {
            linkedHashMap.put(bm8Var, obj);
        }
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl7.equals(java.lang.Object):boolean");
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
        return bm2.f(this.a.entrySet(), ",\n", "{\n", "\n}", vd4.d, 24);
    }

    public bl7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
