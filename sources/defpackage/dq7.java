package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
public final class dq7 {
    public final LinkedHashMap a;
    public final xi9 b;

    public dq7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        ?? obj = new Object();
        obj.a = new AtomicBoolean(z);
        this.b = obj;
    }

    public final Map a() {
        f68 f68Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = nr6.b(go2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                f68Var = new f68(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                f68Var = new f68(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(f68Var.a, f68Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (!((AtomicBoolean) this.b.a).get()) {
            return;
        }
        prb.b("Do mutate preferences once returned to DataStore.");
    }

    public final void c(ts8 ts8Var, Object obj) {
        ts8Var.getClass();
        d(ts8Var, obj);
    }

    public final void d(ts8 ts8Var, Object obj) {
        ts8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(ts8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(eo2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(ts8Var, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(ts8Var, Arrays.copyOf(bArr, bArr.length));
        } else {
            linkedHashMap.put(ts8Var, obj);
        }
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dq7.equals(java.lang.Object):boolean");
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
        return eo2.f(this.a.entrySet(), ",\n", "{\n", "\n}", zg4.d, 24);
    }

    public dq7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
