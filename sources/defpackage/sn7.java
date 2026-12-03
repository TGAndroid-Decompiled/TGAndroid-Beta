package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
public final class sn7 {
    public final LinkedHashMap a;
    public final hf9 b;

    public sn7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new hf9(z);
    }

    public final Map a() {
        p28 p28Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = to6.b(ln2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                p28Var = new p28(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                p28Var = new p28(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(p28Var.a, p28Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (!((AtomicBoolean) this.b.b).get()) {
            return;
        }
        jnb.g("Do mutate preferences once returned to DataStore.");
    }

    public final void c(ep8 ep8Var, Object obj) {
        ep8Var.getClass();
        d(ep8Var, obj);
    }

    public final void d(ep8 ep8Var, Object obj) {
        ep8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(ep8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(jn2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(ep8Var, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(ep8Var, Arrays.copyOf(bArr, bArr.length));
        } else {
            linkedHashMap.put(ep8Var, obj);
        }
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sn7.equals(java.lang.Object):boolean");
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
        return jn2.f(this.a.entrySet(), ",\n", "{\n", "\n}", rf4.d, 24);
    }

    public sn7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
