package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
public final class lpe extends aqe {
    public final int a;
    public final xtd b;

    public lpe(xtd xtdVar) {
        xtdVar.getClass();
        this.b = xtdVar;
        yec u = xtdVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((aqe) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((aqe) entry.getValue()).a();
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
        aqe aqeVar = (aqe) obj;
        int zza = aqeVar.zza();
        int c = aqe.c((byte) -96);
        if (c != zza) {
            return c - aqeVar.zza();
        }
        xtd xtdVar = ((lpe) aqeVar).b;
        xtd xtdVar2 = this.b;
        if (xtdVar2.d.size() != xtdVar.d.size()) {
            return xtdVar2.d.size() - xtdVar.d.size();
        }
        yec u = xtdVar2.entrySet().u();
        yec u2 = xtdVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((aqe) entry.getKey()).compareTo((aqe) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((aqe) entry.getValue()).compareTo((aqe) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lpe.class != obj.getClass()) {
            return false;
        }
        return this.b.equals(((lpe) obj).b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(aqe.c((byte) -96)), this.b});
    }

    public final String toString() {
        xtd xtdVar = this.b;
        if (xtdVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        yec u = xtdVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((aqe) entry.getKey()).toString().replace("\n", "\n  "), ((aqe) entry.getValue()).toString().replace("\n", "\n  "));
        }
        ?? obj = new Object();
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            paf.a(sb, linkedHashMap.entrySet().iterator(), obj);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            i27.c(e);
            return null;
        }
    }

    @Override
    public final int zza() {
        return aqe.c((byte) -96);
    }
}
