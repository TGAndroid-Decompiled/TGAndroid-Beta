package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
public final class msh extends bth {
    public final int a;
    public final bxg b;

    public msh(bxg bxgVar) {
        bxgVar.getClass();
        this.b = bxgVar;
        vgf u = bxgVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((bth) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((bth) entry.getValue()).a();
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
        bth bthVar = (bth) obj;
        int zza = bthVar.zza();
        int c = bth.c((byte) -96);
        if (c != zza) {
            return c - bthVar.zza();
        }
        bxg bxgVar = ((msh) bthVar).b;
        bxg bxgVar2 = this.b;
        if (bxgVar2.d.size() != bxgVar.d.size()) {
            return bxgVar2.d.size() - bxgVar.d.size();
        }
        vgf u = bxgVar2.entrySet().u();
        vgf u2 = bxgVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((bth) entry.getKey()).compareTo((bth) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((bth) entry.getValue()).compareTo((bth) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || msh.class != obj.getClass()) {
            return false;
        }
        return this.b.equals(((msh) obj).b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(bth.c((byte) -96)), this.b});
    }

    public final String toString() {
        bxg bxgVar = this.b;
        if (bxgVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        vgf u = bxgVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((bth) entry.getKey()).toString().replace("\n", "\n  "), ((bth) entry.getValue()).toString().replace("\n", "\n  "));
        }
        yof yofVar = new yof((byte) 2);
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            agi.a(sb, linkedHashMap.entrySet().iterator(), yofVar);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            xi7.j(e);
            return null;
        }
    }

    @Override
    public final int zza() {
        return bth.c((byte) -96);
    }
}
