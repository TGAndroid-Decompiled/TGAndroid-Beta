package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class fpe extends are {
    public final ywd a;
    public final int b;

    public fpe(ywd ywdVar) {
        ywdVar.getClass();
        this.a = ywdVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            ywd ywdVar2 = this.a;
            if (i >= ywdVar2.s) {
                break;
            }
            int a = ((are) ywdVar2.get(i)).a();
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
        ywd ywdVar = this.a;
        int i = ywdVar.s;
        are areVar = (are) obj;
        int zza = areVar.zza();
        int c = are.c(Byte.MIN_VALUE);
        if (c != zza) {
            return c - areVar.zza();
        }
        ywd ywdVar2 = ((fpe) areVar).a;
        int i2 = ywdVar2.s;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int compareTo = ((are) ywdVar.get(i3)).compareTo((are) ywdVar2.get(i3));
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
        if (obj == null || fpe.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((fpe) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(are.c(Byte.MIN_VALUE)), this.a});
    }

    public final String toString() {
        ywd ywdVar = this.a;
        if (ywdVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = ywdVar.s;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((are) ywdVar.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(tnd.a(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(tnd.a(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            b37.c(e);
            return null;
        }
    }
}
