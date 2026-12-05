package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class uqe extends pse {
    public final nyd a;
    public final int b;

    public uqe(nyd nydVar) {
        nydVar.getClass();
        this.a = nydVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            nyd nydVar2 = this.a;
            if (i >= nydVar2.s) {
                break;
            }
            int a = ((pse) nydVar2.get(i)).a();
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
        nyd nydVar = this.a;
        int i = nydVar.s;
        pse pseVar = (pse) obj;
        int zza = pseVar.zza();
        int c = pse.c(Byte.MIN_VALUE);
        if (c != zza) {
            return c - pseVar.zza();
        }
        nyd nydVar2 = ((uqe) pseVar).a;
        int i2 = nydVar2.s;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int compareTo = ((pse) nydVar.get(i3)).compareTo((pse) nydVar2.get(i3));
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
        if (obj == null || uqe.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((uqe) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(pse.c(Byte.MIN_VALUE)), this.a});
    }

    public final String toString() {
        nyd nydVar = this.a;
        if (nydVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = nydVar.s;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((pse) nydVar.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(ipd.a(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(ipd.a(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            m37.b(e);
            return null;
        }
    }
}
