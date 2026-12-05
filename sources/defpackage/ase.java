package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
public final class ase extends pse {
    public final int a;
    public final mwd b;

    public ase(mwd mwdVar) {
        mwdVar.getClass();
        this.b = mwdVar;
        khc u = mwdVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((pse) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((pse) entry.getValue()).a();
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
        pse pseVar = (pse) obj;
        int zza = pseVar.zza();
        int c = pse.c((byte) -96);
        if (c != zza) {
            return c - pseVar.zza();
        }
        mwd mwdVar = ((ase) pseVar).b;
        mwd mwdVar2 = this.b;
        if (mwdVar2.d.size() != mwdVar.d.size()) {
            return mwdVar2.d.size() - mwdVar.d.size();
        }
        khc u = mwdVar2.entrySet().u();
        khc u2 = mwdVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((pse) entry.getKey()).compareTo((pse) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((pse) entry.getValue()).compareTo((pse) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ase.class != obj.getClass()) {
            return false;
        }
        return this.b.equals(((ase) obj).b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(pse.c((byte) -96)), this.b});
    }

    public final String toString() {
        mwd mwdVar = this.b;
        if (mwdVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        khc u = mwdVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((pse) entry.getKey()).toString().replace("\n", "\n  "), ((pse) entry.getValue()).toString().replace("\n", "\n  "));
        }
        ?? obj = new Object();
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            idf.a(sb, linkedHashMap.entrySet().iterator(), obj);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            m37.b(e);
            return null;
        }
    }

    @Override
    public final int zza() {
        return pse.c((byte) -96);
    }
}
