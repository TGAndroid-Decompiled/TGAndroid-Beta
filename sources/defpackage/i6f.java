package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
public final class i6f extends x6f {
    public final int a;
    public final wae b;

    public i6f(wae waeVar) {
        waeVar.getClass();
        this.b = waeVar;
        wtc u = waeVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((x6f) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((x6f) entry.getValue()).a();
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
        x6f x6fVar = (x6f) obj;
        int zza = x6fVar.zza();
        int c = x6f.c((byte) -96);
        if (c != zza) {
            return c - x6fVar.zza();
        }
        wae waeVar = ((i6f) x6fVar).b;
        wae waeVar2 = this.b;
        if (waeVar2.d.size() != waeVar.d.size()) {
            return waeVar2.d.size() - waeVar.d.size();
        }
        wtc u = waeVar2.entrySet().u();
        wtc u2 = waeVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((x6f) entry.getKey()).compareTo((x6f) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((x6f) entry.getValue()).compareTo((x6f) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i6f.class != obj.getClass()) {
            return false;
        }
        return this.b.equals(((i6f) obj).b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(x6f.c((byte) -96)), this.b});
    }

    public final String toString() {
        wae waeVar = this.b;
        if (waeVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        wtc u = waeVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((x6f) entry.getKey()).toString().replace("\n", "\n  "), ((x6f) entry.getValue()).toString().replace("\n", "\n  "));
        }
        bvd bvdVar = new bvd((byte) 1);
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            fsf.a(sb, linkedHashMap.entrySet().iterator(), bvdVar);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            rs7.h(e);
            return null;
        }
    }

    @Override
    public final int zza() {
        return x6f.c((byte) -96);
    }
}
