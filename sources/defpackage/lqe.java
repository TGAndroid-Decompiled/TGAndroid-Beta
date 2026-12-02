package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
public final class lqe extends are {
    public final int a;
    public final xud b;

    public lqe(xud xudVar) {
        xudVar.getClass();
        this.b = xudVar;
        vfc u = xudVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((are) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((are) entry.getValue()).a();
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
        are areVar = (are) obj;
        int zza = areVar.zza();
        int c = are.c((byte) -96);
        if (c != zza) {
            return c - areVar.zza();
        }
        xud xudVar = ((lqe) areVar).b;
        xud xudVar2 = this.b;
        if (xudVar2.d.size() != xudVar.d.size()) {
            return xudVar2.d.size() - xudVar.d.size();
        }
        vfc u = xudVar2.entrySet().u();
        vfc u2 = xudVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((are) entry.getKey()).compareTo((are) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((are) entry.getValue()).compareTo((are) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lqe.class != obj.getClass()) {
            return false;
        }
        return this.b.equals(((lqe) obj).b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(are.c((byte) -96)), this.b});
    }

    public final String toString() {
        xud xudVar = this.b;
        if (xudVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        vfc u = xudVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((are) entry.getKey()).toString().replace("\n", "\n  "), ((are) entry.getValue()).toString().replace("\n", "\n  "));
        }
        ?? obj = new Object();
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            qbf.a(sb, linkedHashMap.entrySet().iterator(), obj);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            b37.c(e);
            return null;
        }
    }

    @Override
    public final int zza() {
        return are.c((byte) -96);
    }
}
