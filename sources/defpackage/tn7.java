package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
public final class tn7 {
    public final LinkedHashMap a;
    public final if9 b;

    public tn7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new if9(z);
    }

    public final Map a() {
        q28 q28Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = uo6.b(ln2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                q28Var = new q28(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                q28Var = new q28(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(q28Var.a, q28Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (!((AtomicBoolean) this.b.b).get()) {
            return;
        }
        knb.g("Do mutate preferences once returned to DataStore.");
    }

    public final void c(fp8 fp8Var, Object obj) {
        fp8Var.getClass();
        d(fp8Var, obj);
    }

    public final void d(fp8 fp8Var, Object obj) {
        fp8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(fp8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(jn2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(fp8Var, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(fp8Var, Arrays.copyOf(bArr, bArr.length));
        } else {
            linkedHashMap.put(fp8Var, obj);
        }
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tn7.equals(java.lang.Object):boolean");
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
        return jn2.f(this.a.entrySet(), ",\n", "{\n", "\n}", sf4.d, 24);
    }

    public tn7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
