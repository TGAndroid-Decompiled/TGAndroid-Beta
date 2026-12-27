package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class rpg extends mrg {
    public final nxf a;
    public final int b;

    public rpg(nxf nxfVar) {
        nxfVar.getClass();
        this.a = nxfVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            nxf nxfVar2 = this.a;
            if (i >= nxfVar2.s) {
                break;
            }
            int a = ((mrg) nxfVar2.get(i)).a();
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
        nxf nxfVar = this.a;
        int i = nxfVar.s;
        mrg mrgVar = (mrg) obj;
        int zza = mrgVar.zza();
        int c = mrg.c(Byte.MIN_VALUE);
        if (c != zza) {
            return c - mrgVar.zza();
        }
        nxf nxfVar2 = ((rpg) mrgVar).a;
        int i2 = nxfVar2.s;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int compareTo = ((mrg) nxfVar.get(i3)).compareTo((mrg) nxfVar2.get(i3));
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
        if (obj == null || rpg.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((rpg) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(mrg.c(Byte.MIN_VALUE)), this.a});
    }

    public final String toString() {
        nxf nxfVar = this.a;
        if (nxfVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = nxfVar.s;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((mrg) nxfVar.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(qff.a(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(qff.a(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            bt7.j(e);
            return null;
        }
    }
}
