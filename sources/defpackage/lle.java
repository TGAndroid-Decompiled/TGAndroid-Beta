package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class lle extends gne {
    public final ctd a;
    public final int b;

    public lle(ctd ctdVar) {
        ctdVar.getClass();
        this.a = ctdVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            ctd ctdVar2 = this.a;
            if (i >= ctdVar2.s) {
                break;
            }
            int a = ((gne) ctdVar2.get(i)).a();
            if (i2 < a) {
                i2 = a;
            }
            i++;
        }
        int i3 = i2 + 1;
        this.b = i3;
        if (i3 <= 8) {
            return;
        }
        throw new IOException("Exceeded cutoff limit for max depth of cbor value");
    }

    @Override
    public final int a() {
        return this.b;
    }

    @Override
    public final int compareTo(Object obj) {
        ctd ctdVar = this.a;
        int i = ctdVar.s;
        gne gneVar = (gne) obj;
        int zza = gneVar.zza();
        int c = gne.c(Byte.MIN_VALUE);
        if (c != zza) {
            return c - gneVar.zza();
        }
        ctd ctdVar2 = ((lle) gneVar).a;
        int i2 = ctdVar2.s;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int compareTo = ((gne) ctdVar.get(i3)).compareTo((gne) ctdVar2.get(i3));
            if (compareTo != 0) {
                return compareTo;
            }
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lle.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((lle) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(gne.c(Byte.MIN_VALUE)), this.a});
    }

    public final String toString() {
        ctd ctdVar = this.a;
        if (ctdVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = ctdVar.s;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((gne) ctdVar.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(xjd.a(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(xjd.a(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            l07.e(e);
            return null;
        }
    }
}
