package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
public final class dm7 {
    public final LinkedHashMap a;
    public final al6 b;

    public dm7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new al6(z);
    }

    public final Map a() {
        v08 v08Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = dn6.b(em2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                v08Var = new v08(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                v08Var = new v08(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(v08Var.a, v08Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (!((AtomicBoolean) this.b.b).get()) {
            return;
        }
        llb.g("Do mutate preferences once returned to DataStore.");
    }

    public final void c(kn8 kn8Var, Object obj) {
        kn8Var.getClass();
        d(kn8Var, obj);
    }

    public final void d(kn8 kn8Var, Object obj) {
        kn8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(kn8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(cm2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(kn8Var, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(kn8Var, Arrays.copyOf(bArr, bArr.length));
        } else {
            linkedHashMap.put(kn8Var, obj);
        }
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dm7.equals(java.lang.Object):boolean");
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
        return cm2.f(this.a.entrySet(), ",\n", "{\n", "\n}", be4.d, 24);
    }

    public dm7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
