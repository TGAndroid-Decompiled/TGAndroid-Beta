package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
public final class eq7 {
    public final LinkedHashMap a;
    public final yi9 b;

    public eq7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        ?? obj = new Object();
        obj.a = new AtomicBoolean(z);
        this.b = obj;
    }

    public final Map a() {
        g68 g68Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = or6.b(go2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                g68Var = new g68(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                g68Var = new g68(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(g68Var.a, g68Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (!((AtomicBoolean) this.b.a).get()) {
            return;
        }
        trb.b("Do mutate preferences once returned to DataStore.");
    }

    public final void c(us8 us8Var, Object obj) {
        us8Var.getClass();
        d(us8Var, obj);
    }

    public final void d(us8 us8Var, Object obj) {
        us8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(us8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(eo2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(us8Var, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(us8Var, Arrays.copyOf(bArr, bArr.length));
        } else {
            linkedHashMap.put(us8Var, obj);
        }
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eq7.equals(java.lang.Object):boolean");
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
        return eo2.f(this.a.entrySet(), ",\n", "{\n", "\n}", ah4.d, 24);
    }

    public eq7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
