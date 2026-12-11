package defpackage;

import java.util.ArrayList;
public final class qnc {
    public final boolean a;
    public final int b;
    public final int c;
    public final ArrayList d;

    public qnc(snc sncVar) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.a = sncVar.b;
        this.b = sncVar.i;
        this.c = sncVar.j;
        arrayList.add(sncVar);
    }

    public final snc a() {
        ArrayList arrayList = this.d;
        snc sncVar = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            snc sncVar2 = (snc) obj;
            if (sncVar2.b()) {
                return sncVar2;
            }
        }
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            snc sncVar3 = (snc) arrayList.get(i2);
            if (sncVar3.k < j && tnc.C0(sncVar3.m)) {
                j = sncVar3.k;
                sncVar = sncVar3;
            }
        }
        if (sncVar != null) {
            return sncVar;
        }
        return (snc) arrayList.get(0);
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
        boolean z = uma.M0;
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
                str = " (" + jh6.M0(2131746108, null) + ")";
            }
            sb.append(str);
            sb.append("\n");
            ArrayList arrayList = this.d;
            sb.append(am.j0((long) ((snc) arrayList.get(0)).l, false, false).replace(" ", ""));
            sb.append("/s");
            if (((snc) arrayList.get(0)).m != null) {
                str2 = ", " + ((snc) arrayList.get(0)).m;
            }
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b());
        sb2.append("p");
        if (z2) {
            str2 = " (" + jh6.M0(2131746108, null) + ")";
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
