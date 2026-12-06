package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
public final class fse extends use {
    public final int a;
    public final rwd b;

    public fse(rwd rwdVar) {
        rwdVar.getClass();
        this.b = rwdVar;
        rhc u = rwdVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((use) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((use) entry.getValue()).a();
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
        use useVar = (use) obj;
        int zza = useVar.zza();
        int c = use.c((byte) -96);
        if (c != zza) {
            return c - useVar.zza();
        }
        rwd rwdVar = ((fse) useVar).b;
        rwd rwdVar2 = this.b;
        if (rwdVar2.d.size() != rwdVar.d.size()) {
            return rwdVar2.d.size() - rwdVar.d.size();
        }
        rhc u = rwdVar2.entrySet().u();
        rhc u2 = rwdVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((use) entry.getKey()).compareTo((use) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((use) entry.getValue()).compareTo((use) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fse.class != obj.getClass()) {
            return false;
        }
        return this.b.equals(((fse) obj).b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(use.c((byte) -96)), this.b});
    }

    public final String toString() {
        rwd rwdVar = this.b;
        if (rwdVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        rhc u = rwdVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((use) entry.getKey()).toString().replace("\n", "\n  "), ((use) entry.getValue()).toString().replace("\n", "\n  "));
        }
        ?? obj = new Object();
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            odf.a(sb, linkedHashMap.entrySet().iterator(), obj);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            s37.b(e);
            return null;
        }
    }

    @Override
    public final int zza() {
        return use.c((byte) -96);
    }
}
