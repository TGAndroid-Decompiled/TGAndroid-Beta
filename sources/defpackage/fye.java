package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
public final class fye extends uye {
    public final int a;
    public final t2e b;

    public fye(t2e t2eVar) {
        t2eVar.getClass();
        this.b = t2eVar;
        xmc u = t2eVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((uye) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((uye) entry.getValue()).a();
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
        uye uyeVar = (uye) obj;
        int zza = uyeVar.zza();
        int c = uye.c((byte) -96);
        if (c != zza) {
            return c - uyeVar.zza();
        }
        t2e t2eVar = ((fye) uyeVar).b;
        t2e t2eVar2 = this.b;
        if (t2eVar2.d.size() != t2eVar.d.size()) {
            return t2eVar2.d.size() - t2eVar.d.size();
        }
        xmc u = t2eVar2.entrySet().u();
        xmc u2 = t2eVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((uye) entry.getKey()).compareTo((uye) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((uye) entry.getValue()).compareTo((uye) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fye.class != obj.getClass()) {
            return false;
        }
        return this.b.equals(((fye) obj).b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(uye.c((byte) -96)), this.b});
    }

    public final String toString() {
        t2e t2eVar = this.b;
        if (t2eVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        xmc u = t2eVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((uye) entry.getKey()).toString().replace("\n", "\n  "), ((uye) entry.getValue()).toString().replace("\n", "\n  "));
        }
        ?? obj = new Object();
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            ojf.a(sb, linkedHashMap.entrySet().iterator(), obj);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            o67.b(e);
            return null;
        }
    }

    @Override
    public final int zza() {
        return uye.c((byte) -96);
    }
}
