package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
public final class ipe extends xpe {
    public final int a;
    public final utd b;

    public ipe(utd utdVar) {
        utdVar.getClass();
        this.b = utdVar;
        vec u = utdVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((xpe) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((xpe) entry.getValue()).a();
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
        xpe xpeVar = (xpe) obj;
        int zza = xpeVar.zza();
        int c = xpe.c((byte) -96);
        if (c != zza) {
            return c - xpeVar.zza();
        }
        utd utdVar = ((ipe) xpeVar).b;
        utd utdVar2 = this.b;
        if (utdVar2.d.size() != utdVar.d.size()) {
            return utdVar2.d.size() - utdVar.d.size();
        }
        vec u = utdVar2.entrySet().u();
        vec u2 = utdVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((xpe) entry.getKey()).compareTo((xpe) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((xpe) entry.getValue()).compareTo((xpe) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ipe.class != obj.getClass()) {
            return false;
        }
        return this.b.equals(((ipe) obj).b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(xpe.c((byte) -96)), this.b});
    }

    public final String toString() {
        utd utdVar = this.b;
        if (utdVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        vec u = utdVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((xpe) entry.getKey()).toString().replace("\n", "\n  "), ((xpe) entry.getValue()).toString().replace("\n", "\n  "));
        }
        ?? obj = new Object();
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            maf.a(sb, linkedHashMap.entrySet().iterator(), obj);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            h27.c(e);
            return null;
        }
    }

    @Override
    public final int zza() {
        return xpe.c((byte) -96);
    }
}
