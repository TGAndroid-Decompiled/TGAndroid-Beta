package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class coe extends xpe {
    public final vvd a;
    public final int b;

    public coe(vvd vvdVar) {
        vvdVar.getClass();
        this.a = vvdVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            vvd vvdVar2 = this.a;
            if (i >= vvdVar2.s) {
                break;
            }
            int a = ((xpe) vvdVar2.get(i)).a();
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
        vvd vvdVar = this.a;
        int i = vvdVar.s;
        xpe xpeVar = (xpe) obj;
        int zza = xpeVar.zza();
        int c = xpe.c(Byte.MIN_VALUE);
        if (c != zza) {
            return c - xpeVar.zza();
        }
        vvd vvdVar2 = ((coe) xpeVar).a;
        int i2 = vvdVar2.s;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int compareTo = ((xpe) vvdVar.get(i3)).compareTo((xpe) vvdVar2.get(i3));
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
        if (obj == null || coe.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((coe) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(xpe.c(Byte.MIN_VALUE)), this.a});
    }

    public final String toString() {
        vvd vvdVar = this.a;
        if (vvdVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = vvdVar.s;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((xpe) vvdVar.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(pmd.a(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(pmd.a(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            h27.c(e);
            return null;
        }
    }
}
