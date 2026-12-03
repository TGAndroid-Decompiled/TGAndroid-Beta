package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
public final class kqe extends zqe {
    public final int a;
    public final wud b;

    public kqe(wud wudVar) {
        wudVar.getClass();
        this.b = wudVar;
        ufc u = wudVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((zqe) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((zqe) entry.getValue()).a();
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
        zqe zqeVar = (zqe) obj;
        int zza = zqeVar.zza();
        int c = zqe.c((byte) -96);
        if (c != zza) {
            return c - zqeVar.zza();
        }
        wud wudVar = ((kqe) zqeVar).b;
        wud wudVar2 = this.b;
        if (wudVar2.d.size() != wudVar.d.size()) {
            return wudVar2.d.size() - wudVar.d.size();
        }
        ufc u = wudVar2.entrySet().u();
        ufc u2 = wudVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((zqe) entry.getKey()).compareTo((zqe) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((zqe) entry.getValue()).compareTo((zqe) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kqe.class != obj.getClass()) {
            return false;
        }
        return this.b.equals(((kqe) obj).b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zqe.c((byte) -96)), this.b});
    }

    public final String toString() {
        wud wudVar = this.b;
        if (wudVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ufc u = wudVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((zqe) entry.getKey()).toString().replace("\n", "\n  "), ((zqe) entry.getValue()).toString().replace("\n", "\n  "));
        }
        ?? obj = new Object();
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            pbf.a(sb, linkedHashMap.entrySet().iterator(), obj);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            a37.c(e);
            return null;
        }
    }

    @Override
    public final int zza() {
        return zqe.c((byte) -96);
    }
}
