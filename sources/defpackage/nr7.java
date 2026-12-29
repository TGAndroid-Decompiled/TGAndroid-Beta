package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
public final class nr7 {
    public final LinkedHashMap a;
    public final oag b;

    public nr7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new oag(z);
    }

    public final Map a() {
        e88 e88Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = ws6.b(pn2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                e88Var = new e88(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                e88Var = new e88(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(e88Var.a, e88Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (!((AtomicBoolean) this.b.a).get()) {
            return;
        }
        rfe.b("Do mutate preferences once returned to DataStore.");
    }

    public final void c(eu8 eu8Var, Object obj) {
        eu8Var.getClass();
        d(eu8Var, obj);
    }

    public final void d(eu8 eu8Var, Object obj) {
        eu8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(eu8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(nn2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(eu8Var, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(eu8Var, Arrays.copyOf(bArr, bArr.length));
        } else {
            linkedHashMap.put(eu8Var, obj);
        }
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nr7.equals(java.lang.Object):boolean");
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
        return nn2.f(this.a.entrySet(), ",\n", "{\n", "\n}", uh4.d, 24);
    }

    public nr7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
