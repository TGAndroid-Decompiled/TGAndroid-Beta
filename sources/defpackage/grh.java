package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class grh extends bth {
    public final czg a;
    public final int b;

    public grh(czg czgVar) {
        czgVar.getClass();
        this.a = czgVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            czg czgVar2 = this.a;
            if (i >= czgVar2.s) {
                break;
            }
            int a = ((bth) czgVar2.get(i)).a();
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
        czg czgVar = this.a;
        int i = czgVar.s;
        bth bthVar = (bth) obj;
        int zza = bthVar.zza();
        int c = bth.c(Byte.MIN_VALUE);
        if (c != zza) {
            return c - bthVar.zza();
        }
        czg czgVar2 = ((grh) bthVar).a;
        int i2 = czgVar2.s;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int compareTo = ((bth) czgVar.get(i3)).compareTo((bth) czgVar2.get(i3));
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
        if (obj == null || grh.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((grh) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(bth.c(Byte.MIN_VALUE)), this.a});
    }

    public final String toString() {
        czg czgVar = this.a;
        if (czgVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = czgVar.s;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((bth) czgVar.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(yof.a(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(yof.a(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            xi7.j(e);
            return null;
        }
    }
}
