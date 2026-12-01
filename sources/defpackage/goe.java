package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class goe extends bqe {
    public final zvd a;
    public final int b;

    public goe(zvd zvdVar) {
        zvdVar.getClass();
        this.a = zvdVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            zvd zvdVar2 = this.a;
            if (i >= zvdVar2.s) {
                break;
            }
            int a = ((bqe) zvdVar2.get(i)).a();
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
        zvd zvdVar = this.a;
        int i = zvdVar.s;
        bqe bqeVar = (bqe) obj;
        int zza = bqeVar.zza();
        int c = bqe.c(Byte.MIN_VALUE);
        if (c != zza) {
            return c - bqeVar.zza();
        }
        zvd zvdVar2 = ((goe) bqeVar).a;
        int i2 = zvdVar2.s;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int compareTo = ((bqe) zvdVar.get(i3)).compareTo((bqe) zvdVar2.get(i3));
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
        if (obj == null || goe.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((goe) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(bqe.c(Byte.MIN_VALUE)), this.a});
    }

    public final String toString() {
        zvd zvdVar = this.a;
        if (zvdVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = zvdVar.s;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((bqe) zvdVar.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(tmd.a(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(tmd.a(it.next()));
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
