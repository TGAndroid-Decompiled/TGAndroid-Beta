package defpackage;

import java.util.ArrayList;
public final class ikc {
    public final boolean a;
    public final int b;
    public final int c;
    public final ArrayList d;

    public ikc(kkc kkcVar) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.a = kkcVar.b;
        this.b = kkcVar.i;
        this.c = kkcVar.j;
        arrayList.add(kkcVar);
    }

    public final kkc a() {
        ArrayList arrayList = this.d;
        kkc kkcVar = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            kkc kkcVar2 = (kkc) obj;
            if (kkcVar2.b()) {
                return kkcVar2;
            }
        }
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            kkc kkcVar3 = (kkc) arrayList.get(i2);
            if (kkcVar3.k < j && lkc.C0(kkcVar3.m)) {
                j = kkcVar3.k;
                kkcVar = kkcVar3;
            }
        }
        if (kkcVar != null) {
            return kkcVar;
        }
        return (kkc) arrayList.get(0);
    }

    public final int b() {
        int min = Math.min(this.b, this.c);
        if (Math.abs(min - 2160) < 55) {
            return 2160;
        }
        if (Math.abs(min - 1440) < 55) {
            return 1440;
        }
        if (Math.abs(min - 1080) < 55) {
            return 1080;
        }
        if (Math.abs(min - 720) < 55) {
            return 720;
        }
        if (Math.abs(min - 480) < 55) {
            return 480;
        }
        if (Math.abs(min - 360) < 55) {
            return 360;
        }
        if (Math.abs(min - 240) < 55) {
            return 240;
        }
        if (Math.abs(min - 144) < 55) {
            return 144;
        }
        return min;
    }

    public final String toString() {
        String str;
        boolean z = sja.N0;
        boolean z2 = this.a;
        String str2 = "";
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.b);
            sb.append("x");
            sb.append(this.c);
            if (!z2) {
                str = "";
            } else {
                str = " (" + ue6.M0(2131746169, null) + ")";
            }
            sb.append(str);
            sb.append("\n");
            ArrayList arrayList = this.d;
            sb.append(gl.j0((long) ((kkc) arrayList.get(0)).l, false, false).replace(" ", ""));
            sb.append("/s");
            if (((kkc) arrayList.get(0)).m != null) {
                str2 = ", " + ((kkc) arrayList.get(0)).m;
            }
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b());
        sb2.append("p");
        if (z2) {
            str2 = " (" + ue6.M0(2131746169, null) + ")";
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
