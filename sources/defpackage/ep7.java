package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ep7 {
    public final LinkedHashMap a;
    public final no6 b;

    public ep7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new no6(z);
    }

    public final Map a() {
        b58 b58Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = rq6.b(un2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                b58Var = new b58(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                b58Var = new b58(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(b58Var.a, b58Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (!((AtomicBoolean) this.b.a).get()) {
            return;
        }
        xpb.d("Do mutate preferences once returned to DataStore.");
    }

    public final void c(qr8 qr8Var, Object obj) {
        qr8Var.getClass();
        d(qr8Var, obj);
    }

    public final void d(qr8 qr8Var, Object obj) {
        qr8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(qr8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(sn2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(qr8Var, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(qr8Var, Arrays.copyOf(bArr, bArr.length));
        } else {
            linkedHashMap.put(qr8Var, obj);
        }
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep7.equals(java.lang.Object):boolean");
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
        return sn2.f(this.a.entrySet(), ",\n", "{\n", "\n}", jg4.d, 24);
    }

    public ep7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
