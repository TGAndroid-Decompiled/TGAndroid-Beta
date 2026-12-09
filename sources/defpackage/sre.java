package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class sre extends nte {
    public final lzd a;
    public final int b;

    public sre(lzd lzdVar) {
        lzdVar.getClass();
        this.a = lzdVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            lzd lzdVar2 = this.a;
            if (i >= lzdVar2.s) {
                break;
            }
            int a = ((nte) lzdVar2.get(i)).a();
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
        lzd lzdVar = this.a;
        int i = lzdVar.s;
        nte nteVar = (nte) obj;
        int zza = nteVar.zza();
        int c = nte.c(Byte.MIN_VALUE);
        if (c != zza) {
            return c - nteVar.zza();
        }
        lzd lzdVar2 = ((sre) nteVar).a;
        int i2 = lzdVar2.s;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int compareTo = ((nte) lzdVar.get(i3)).compareTo((nte) lzdVar2.get(i3));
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
        if (obj == null || sre.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((sre) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(nte.c(Byte.MIN_VALUE)), this.a});
    }

    public final String toString() {
        lzd lzdVar = this.a;
        if (lzdVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = lzdVar.s;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((nte) lzdVar.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(gqd.a(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(gqd.a(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            w47.b(e);
            return null;
        }
    }
}
