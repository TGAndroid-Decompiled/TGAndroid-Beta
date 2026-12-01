package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
public final class cn7 {
    public final LinkedHashMap a;
    public final xl6 b;

    public cn7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new xl6(z);
    }

    public final Map a() {
        w18 w18Var;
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
                w18Var = new w18(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                w18Var = new w18(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(w18Var.a, w18Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (!((AtomicBoolean) this.b.b).get()) {
            return;
        }
        nmb.g("Do mutate preferences once returned to DataStore.");
    }

    public final void c(mo8 mo8Var, Object obj) {
        mo8Var.getClass();
        d(mo8Var, obj);
    }

    public final void d(mo8 mo8Var, Object obj) {
        mo8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(mo8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(vm2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(mo8Var, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(mo8Var, Arrays.copyOf(bArr, bArr.length));
        } else {
            linkedHashMap.put(mo8Var, obj);
        }
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.equals(java.lang.Object):boolean");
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

    public cn7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
