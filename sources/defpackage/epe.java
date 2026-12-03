package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class epe extends zqe {
    public final xwd a;
    public final int b;

    public epe(xwd xwdVar) {
        xwdVar.getClass();
        this.a = xwdVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            xwd xwdVar2 = this.a;
            if (i >= xwdVar2.s) {
                break;
            }
            int a = ((zqe) xwdVar2.get(i)).a();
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
        xwd xwdVar = this.a;
        int i = xwdVar.s;
        zqe zqeVar = (zqe) obj;
        int zza = zqeVar.zza();
        int c = zqe.c(Byte.MIN_VALUE);
        if (c != zza) {
            return c - zqeVar.zza();
        }
        xwd xwdVar2 = ((epe) zqeVar).a;
        int i2 = xwdVar2.s;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int compareTo = ((zqe) xwdVar.get(i3)).compareTo((zqe) xwdVar2.get(i3));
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
        if (obj == null || epe.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((epe) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zqe.c(Byte.MIN_VALUE)), this.a});
    }

    public final String toString() {
        xwd xwdVar = this.a;
        if (xwdVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = xwdVar.s;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((zqe) xwdVar.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(snd.a(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(snd.a(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            c37.c(e);
            return null;
        }
    }
}
