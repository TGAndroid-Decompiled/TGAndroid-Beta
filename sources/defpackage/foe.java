package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class foe extends aqe {
    public final yvd a;
    public final int b;

    public foe(yvd yvdVar) {
        yvdVar.getClass();
        this.a = yvdVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            yvd yvdVar2 = this.a;
            if (i >= yvdVar2.s) {
                break;
            }
            int a = ((aqe) yvdVar2.get(i)).a();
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
        yvd yvdVar = this.a;
        int i = yvdVar.s;
        aqe aqeVar = (aqe) obj;
        int zza = aqeVar.zza();
        int c = aqe.c(Byte.MIN_VALUE);
        if (c != zza) {
            return c - aqeVar.zza();
        }
        yvd yvdVar2 = ((foe) aqeVar).a;
        int i2 = yvdVar2.s;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int compareTo = ((aqe) yvdVar.get(i3)).compareTo((aqe) yvdVar2.get(i3));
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
        if (obj == null || foe.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((foe) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(aqe.c(Byte.MIN_VALUE)), this.a});
    }

    public final String toString() {
        yvd yvdVar = this.a;
        if (yvdVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = yvdVar.s;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((aqe) yvdVar.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(smd.a(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(smd.a(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            i27.c(e);
            return null;
        }
    }
}
