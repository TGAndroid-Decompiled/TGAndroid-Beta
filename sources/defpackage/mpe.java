package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
public final class mpe extends bqe {
    public final int a;
    public final ytd b;

    public mpe(ytd ytdVar) {
        ytdVar.getClass();
        this.b = ytdVar;
        afc u = ytdVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((bqe) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((bqe) entry.getValue()).a();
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
        bqe bqeVar = (bqe) obj;
        int zza = bqeVar.zza();
        int c = bqe.c((byte) -96);
        if (c != zza) {
            return c - bqeVar.zza();
        }
        ytd ytdVar = ((mpe) bqeVar).b;
        ytd ytdVar2 = this.b;
        if (ytdVar2.d.size() != ytdVar.d.size()) {
            return ytdVar2.d.size() - ytdVar.d.size();
        }
        afc u = ytdVar2.entrySet().u();
        afc u2 = ytdVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((bqe) entry.getKey()).compareTo((bqe) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((bqe) entry.getValue()).compareTo((bqe) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mpe.class != obj.getClass()) {
            return false;
        }
        return this.b.equals(((mpe) obj).b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(bqe.c((byte) -96)), this.b});
    }

    public final String toString() {
        ytd ytdVar = this.b;
        if (ytdVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        afc u = ytdVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((bqe) entry.getKey()).toString().replace("\n", "\n  "), ((bqe) entry.getValue()).toString().replace("\n", "\n  "));
        }
        ?? obj = new Object();
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            qaf.a(sb, linkedHashMap.entrySet().iterator(), obj);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            h27.c(e);
            return null;
        }
    }

    @Override
    public final int zza() {
        return bqe.c((byte) -96);
    }
}
