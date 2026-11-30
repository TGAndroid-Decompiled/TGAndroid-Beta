package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
public final class joe extends yoe {
    public final int a;
    public final tsd b;

    public joe(tsd tsdVar) {
        tsdVar.getClass();
        this.b = tsdVar;
        tdc u = tsdVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((yoe) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((yoe) entry.getValue()).a();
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
        yoe yoeVar = (yoe) obj;
        int zza = yoeVar.zza();
        int c = yoe.c((byte) -96);
        if (c != zza) {
            return c - yoeVar.zza();
        }
        tsd tsdVar = ((joe) yoeVar).b;
        tsd tsdVar2 = this.b;
        if (tsdVar2.d.size() != tsdVar.d.size()) {
            return tsdVar2.d.size() - tsdVar.d.size();
        }
        tdc u = tsdVar2.entrySet().u();
        tdc u2 = tsdVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((yoe) entry.getKey()).compareTo((yoe) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((yoe) entry.getValue()).compareTo((yoe) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || joe.class != obj.getClass()) {
            return false;
        }
        return this.b.equals(((joe) obj).b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(yoe.c((byte) -96)), this.b});
    }

    public final String toString() {
        tsd tsdVar = this.b;
        if (tsdVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        tdc u = tsdVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((yoe) entry.getKey()).toString().replace("\n", "\n  "), ((yoe) entry.getValue()).toString().replace("\n", "\n  "));
        }
        ?? obj = new Object();
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            b9f.a(sb, linkedHashMap.entrySet().iterator(), obj);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            j17.c(e);
            return null;
        }
    }

    @Override
    public final int zza() {
        return yoe.c((byte) -96);
    }
}
