package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
public final class tue extends ive {
    public final int a;
    public final fzd b;

    public tue(fzd fzdVar) {
        fzdVar.getClass();
        this.b = fzdVar;
        bkc u = fzdVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((ive) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((ive) entry.getValue()).a();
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
        ive iveVar = (ive) obj;
        int zza = iveVar.zza();
        int c = ive.c((byte) -96);
        if (c != zza) {
            return c - iveVar.zza();
        }
        fzd fzdVar = ((tue) iveVar).b;
        fzd fzdVar2 = this.b;
        if (fzdVar2.d.size() != fzdVar.d.size()) {
            return fzdVar2.d.size() - fzdVar.d.size();
        }
        bkc u = fzdVar2.entrySet().u();
        bkc u2 = fzdVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((ive) entry.getKey()).compareTo((ive) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((ive) entry.getValue()).compareTo((ive) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tue.class != obj.getClass()) {
            return false;
        }
        return this.b.equals(((tue) obj).b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(ive.c((byte) -96)), this.b});
    }

    public final String toString() {
        fzd fzdVar = this.b;
        if (fzdVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        bkc u = fzdVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((ive) entry.getKey()).toString().replace("\n", "\n  "), ((ive) entry.getValue()).toString().replace("\n", "\n  "));
        }
        ?? obj = new Object();
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            dgf.a(sb, linkedHashMap.entrySet().iterator(), obj);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            i57.a(e);
            return null;
        }
    }

    @Override
    public final int zza() {
        return ive.c((byte) -96);
    }
}
