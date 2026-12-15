package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
public final class jue extends yue {
    public final int a;
    public final vyd b;

    public jue(vyd vydVar) {
        vydVar.getClass();
        this.b = vydVar;
        ujc u = vydVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((yue) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((yue) entry.getValue()).a();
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
        yue yueVar = (yue) obj;
        int zza = yueVar.zza();
        int c = yue.c((byte) -96);
        if (c != zza) {
            return c - yueVar.zza();
        }
        vyd vydVar = ((jue) yueVar).b;
        vyd vydVar2 = this.b;
        if (vydVar2.d.size() != vydVar.d.size()) {
            return vydVar2.d.size() - vydVar.d.size();
        }
        ujc u = vydVar2.entrySet().u();
        ujc u2 = vydVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((yue) entry.getKey()).compareTo((yue) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((yue) entry.getValue()).compareTo((yue) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jue.class != obj.getClass()) {
            return false;
        }
        return this.b.equals(((jue) obj).b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(yue.c((byte) -96)), this.b});
    }

    public final String toString() {
        vyd vydVar = this.b;
        if (vydVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ujc u = vydVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((yue) entry.getKey()).toString().replace("\n", "\n  "), ((yue) entry.getValue()).toString().replace("\n", "\n  "));
        }
        ?? obj = new Object();
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            tff.a(sb, linkedHashMap.entrySet().iterator(), obj);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            f57.a(e);
            return null;
        }
    }

    @Override
    public final int zza() {
        return yue.c((byte) -96);
    }
}
