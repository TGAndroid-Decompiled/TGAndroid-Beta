package defpackage;

import java.util.ArrayList;
public final class lkc {
    public final boolean a;
    public final int b;
    public final int c;
    public final ArrayList d;

    public lkc(nkc nkcVar) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.a = nkcVar.b;
        this.b = nkcVar.i;
        this.c = nkcVar.j;
        arrayList.add(nkcVar);
    }

    public final nkc a() {
        ArrayList arrayList = this.d;
        nkc nkcVar = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            nkc nkcVar2 = (nkc) obj;
            if (nkcVar2.b()) {
                return nkcVar2;
            }
        }
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            nkc nkcVar3 = (nkc) arrayList.get(i2);
            if (nkcVar3.k < j && okc.C0(nkcVar3.m)) {
                j = nkcVar3.k;
                nkcVar = nkcVar3;
            }
        }
        if (nkcVar != null) {
            return nkcVar;
        }
        return (nkc) arrayList.get(0);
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
        boolean z = vja.N0;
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
                str = " (" + ve6.M0(2131746169, null) + ")";
            }
            sb.append(str);
            sb.append("\n");
            ArrayList arrayList = this.d;
            sb.append(gl.j0((long) ((nkc) arrayList.get(0)).l, false, false).replace(" ", ""));
            sb.append("/s");
            if (((nkc) arrayList.get(0)).m != null) {
                str2 = ", " + ((nkc) arrayList.get(0)).m;
            }
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b());
        sb2.append("p");
        if (z2) {
            str2 = " (" + ve6.M0(2131746169, null) + ")";
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
