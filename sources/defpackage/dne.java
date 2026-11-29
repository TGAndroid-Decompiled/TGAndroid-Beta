package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
public final class dne extends sne {
    public final int a;
    public final nrd b;

    public dne(nrd nrdVar) {
        nrdVar.getClass();
        this.b = nrdVar;
        xcc u = nrdVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((sne) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((sne) entry.getValue()).a();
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
        sne sneVar = (sne) obj;
        int zza = sneVar.zza();
        int c = sne.c((byte) -96);
        if (c != zza) {
            return c - sneVar.zza();
        }
        nrd nrdVar = ((dne) sneVar).b;
        nrd nrdVar2 = this.b;
        if (nrdVar2.d.size() != nrdVar.d.size()) {
            return nrdVar2.d.size() - nrdVar.d.size();
        }
        xcc u = nrdVar2.entrySet().u();
        xcc u2 = nrdVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((sne) entry.getKey()).compareTo((sne) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((sne) entry.getValue()).compareTo((sne) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dne.class != obj.getClass()) {
            return false;
        }
        return this.b.equals(((dne) obj).b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(sne.c((byte) -96)), this.b});
    }

    public final String toString() {
        nrd nrdVar = this.b;
        if (nrdVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        xcc u = nrdVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((sne) entry.getKey()).toString().replace("\n", "\n  "), ((sne) entry.getValue()).toString().replace("\n", "\n  "));
        }
        ?? obj = new Object();
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            t7f.a(sb, linkedHashMap.entrySet().iterator(), obj);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            c17.c(e);
            return null;
        }
    }

    @Override
    public final int zza() {
        return sne.c((byte) -96);
    }
}
