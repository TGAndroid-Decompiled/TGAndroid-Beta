package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ko7 {
    public final LinkedHashMap a;
    public final in6 b;

    public ko7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        ?? obj = new Object();
        obj.a = new AtomicBoolean(z);
        this.b = obj;
    }

    public final Map a() {
        e48 e48Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = lp6.b(pn2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                e48Var = new e48(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                e48Var = new e48(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(e48Var.a, e48Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (!((AtomicBoolean) this.b.a).get()) {
            return;
        }
        fpb.c("Do mutate preferences once returned to DataStore.");
    }

    public final void c(vq8 vq8Var, Object obj) {
        vq8Var.getClass();
        d(vq8Var, obj);
    }

    public final void d(vq8 vq8Var, Object obj) {
        vq8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(vq8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(nn2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(vq8Var, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(vq8Var, Arrays.copyOf(bArr, bArr.length));
        } else {
            linkedHashMap.put(vq8Var, obj);
        }
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ko7.equals(java.lang.Object):boolean");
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
        return nn2.f(this.a.entrySet(), ",\n", "{\n", "\n}", gg4.d, 24);
    }

    public ko7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
