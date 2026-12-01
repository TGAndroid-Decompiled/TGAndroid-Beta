package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
public final class dn7 {
    public final LinkedHashMap a;
    public final xl6 b;

    public dn7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new xl6(z);
    }

    public final Map a() {
        a28 a28Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = ao6.b(xm2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                a28Var = new a28(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                a28Var = new a28(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(a28Var.a, a28Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (!((AtomicBoolean) this.b.b).get()) {
            return;
        }
        rmb.g("Do mutate preferences once returned to DataStore.");
    }

    public final void c(qo8 qo8Var, Object obj) {
        qo8Var.getClass();
        d(qo8Var, obj);
    }

    public final void d(qo8 qo8Var, Object obj) {
        qo8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(qo8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(vm2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(qo8Var, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(qo8Var, Arrays.copyOf(bArr, bArr.length));
        } else {
            linkedHashMap.put(qo8Var, obj);
        }
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn7.equals(java.lang.Object):boolean");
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
        return vm2.f(this.a.entrySet(), ",\n", "{\n", "\n}", we4.d, 24);
    }

    public dn7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
