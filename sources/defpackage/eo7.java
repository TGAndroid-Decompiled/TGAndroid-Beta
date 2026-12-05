package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
public final class eo7 {
    public final LinkedHashMap a;
    public final ng9 b;

    public eo7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new ng9(z);
    }

    public final Map a() {
        y38 y38Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = fp6.b(ln2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                y38Var = new y38(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                y38Var = new y38(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(y38Var.a, y38Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (!((AtomicBoolean) this.b.b).get()) {
            return;
        }
        xob.c("Do mutate preferences once returned to DataStore.");
    }

    public final void c(oq8 oq8Var, Object obj) {
        oq8Var.getClass();
        d(oq8Var, obj);
    }

    public final void d(oq8 oq8Var, Object obj) {
        oq8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(oq8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(jn2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(oq8Var, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(oq8Var, Arrays.copyOf(bArr, bArr.length));
        } else {
            linkedHashMap.put(oq8Var, obj);
        }
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eo7.equals(java.lang.Object):boolean");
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
        return jn2.f(this.a.entrySet(), ",\n", "{\n", "\n}", cg4.d, 24);
    }

    public eo7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
