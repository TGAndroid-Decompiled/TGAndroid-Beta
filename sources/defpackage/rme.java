package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
public final class rme extends gne {
    public final int a;
    public final brd b;

    public rme(brd brdVar) {
        brdVar.getClass();
        this.b = brdVar;
        mcc u = brdVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((gne) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((gne) entry.getValue()).a();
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
        gne gneVar = (gne) obj;
        int zza = gneVar.zza();
        int c = gne.c((byte) -96);
        if (c != zza) {
            return c - gneVar.zza();
        }
        brd brdVar = ((rme) gneVar).b;
        brd brdVar2 = this.b;
        if (brdVar2.d.size() != brdVar.d.size()) {
            return brdVar2.d.size() - brdVar.d.size();
        }
        mcc u = brdVar2.entrySet().u();
        mcc u2 = brdVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((gne) entry.getKey()).compareTo((gne) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((gne) entry.getValue()).compareTo((gne) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rme.class != obj.getClass()) {
            return false;
        }
        return this.b.equals(((rme) obj).b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(gne.c((byte) -96)), this.b});
    }

    public final String toString() {
        brd brdVar = this.b;
        if (brdVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        mcc u = brdVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((gne) entry.getKey()).toString().replace("\n", "\n  "), ((gne) entry.getValue()).toString().replace("\n", "\n  "));
        }
        ?? obj = new Object();
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            h7f.a(sb, linkedHashMap.entrySet().iterator(), obj);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            l07.e(e);
            return null;
        }
    }

    @Override
    public final int zza() {
        return gne.c((byte) -96);
    }
}
