package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
public final class dn7 {
    public final LinkedHashMap a;
    public final yl6 b;

    public dn7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new yl6(z);
    }

    public final Map a() {
        z18 z18Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = bo6.b(xm2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                z18Var = new z18(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                z18Var = new z18(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(z18Var.a, z18Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (!((AtomicBoolean) this.b.b).get()) {
            return;
        }
        qmb.g("Do mutate preferences once returned to DataStore.");
    }

    public final void c(po8 po8Var, Object obj) {
        po8Var.getClass();
        d(po8Var, obj);
    }

    public final void d(po8 po8Var, Object obj) {
        po8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(po8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(vm2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(po8Var, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(po8Var, Arrays.copyOf(bArr, bArr.length));
        } else {
            linkedHashMap.put(po8Var, obj);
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
        return vm2.f(this.a.entrySet(), ",\n", "{\n", "\n}", xe4.d, 24);
    }

    public dn7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
