package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class rte extends mve {
    public final k1e a;
    public final int b;

    public rte(k1e k1eVar) {
        k1eVar.getClass();
        this.a = k1eVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            k1e k1eVar2 = this.a;
            if (i >= k1eVar2.s) {
                break;
            }
            int a = ((mve) k1eVar2.get(i)).a();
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
        k1e k1eVar = this.a;
        int i = k1eVar.s;
        mve mveVar = (mve) obj;
        int zza = mveVar.zza();
        int c = mve.c(Byte.MIN_VALUE);
        if (c != zza) {
            return c - mveVar.zza();
        }
        k1e k1eVar2 = ((rte) mveVar).a;
        int i2 = k1eVar2.s;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int compareTo = ((mve) k1eVar.get(i3)).compareTo((mve) k1eVar2.get(i3));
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
        if (obj == null || rte.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((rte) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(mve.c(Byte.MIN_VALUE)), this.a});
    }

    public final String toString() {
        k1e k1eVar = this.a;
        if (k1eVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = k1eVar.s;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((mve) k1eVar.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(fsd.a(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(fsd.a(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            l57.a(e);
            return null;
        }
    }
}
