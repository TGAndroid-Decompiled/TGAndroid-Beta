package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
public final class qse extends fte {
    public final int a;
    public final dxd b;

    public qse(dxd dxdVar) {
        dxdVar.getClass();
        this.b = dxdVar;
        bic u = dxdVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((fte) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((fte) entry.getValue()).a();
            if (i < a2) {
                i = a2;
            }
        }
        int i2 = i + 1;
        this.a = i2;
        if (i2 <= 8) {
            return;
        }
        throw new IOException("Exceeded cutoff limit for max depth of cbor value");
    }

    @Override
    public final int a() {
        return this.a;
    }

    @Override
    public final int compareTo(Object obj) {
        int compareTo;
        fte fteVar = (fte) obj;
        int zza = fteVar.zza();
        int c = fte.c((byte) -96);
        if (c != zza) {
            return c - fteVar.zza();
        }
        dxd dxdVar = ((qse) fteVar).b;
        dxd dxdVar2 = this.b;
        if (dxdVar2.d.size() != dxdVar.d.size()) {
            return dxdVar2.d.size() - dxdVar.d.size();
        }
        bic u = dxdVar2.entrySet().u();
        bic u2 = dxdVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((fte) entry.getKey()).compareTo((fte) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((fte) entry.getValue()).compareTo((fte) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qse.class != obj.getClass()) {
            return false;
        }
        return this.b.equals(((qse) obj).b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(fte.c((byte) -96)), this.b});
    }

    public final String toString() {
        dxd dxdVar = this.b;
        if (dxdVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        bic u = dxdVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((fte) entry.getKey()).toString().replace("\n", "\n  "), ((fte) entry.getValue()).toString().replace("\n", "\n  "));
        }
        ?? obj = new Object();
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            aef.a(sb, linkedHashMap.entrySet().iterator(), obj);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            k47.b(e);
            return null;
        }
    }

    @Override
    public final int zza() {
        return fte.c((byte) -96);
    }
}
