package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class pte extends kve {
    public final i1e a;
    public final int b;

    public pte(i1e i1eVar) {
        i1eVar.getClass();
        this.a = i1eVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            i1e i1eVar2 = this.a;
            if (i >= i1eVar2.s) {
                break;
            }
            int a = ((kve) i1eVar2.get(i)).a();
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
        i1e i1eVar = this.a;
        int i = i1eVar.s;
        kve kveVar = (kve) obj;
        int zza = kveVar.zza();
        int c = kve.c(Byte.MIN_VALUE);
        if (c != zza) {
            return c - kveVar.zza();
        }
        i1e i1eVar2 = ((pte) kveVar).a;
        int i2 = i1eVar2.s;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int compareTo = ((kve) i1eVar.get(i3)).compareTo((kve) i1eVar2.get(i3));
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
        if (obj == null || pte.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((pte) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(kve.c(Byte.MIN_VALUE)), this.a});
    }

    public final String toString() {
        i1e i1eVar = this.a;
        if (i1eVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = i1eVar.s;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((kve) i1eVar.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(dsd.a(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(dsd.a(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            j57.a(e);
            return null;
        }
    }
}
