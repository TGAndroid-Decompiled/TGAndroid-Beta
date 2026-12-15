package defpackage;

import java.util.ArrayList;
public final class jpc {
    public final boolean a;
    public final int b;
    public final int c;
    public final ArrayList d;

    public jpc(lpc lpcVar) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.a = lpcVar.b;
        this.b = lpcVar.i;
        this.c = lpcVar.j;
        arrayList.add(lpcVar);
    }

    public final lpc a() {
        ArrayList arrayList = this.d;
        lpc lpcVar = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            lpc lpcVar2 = (lpc) obj;
            if (lpcVar2.b()) {
                return lpcVar2;
            }
        }
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            lpc lpcVar3 = (lpc) arrayList.get(i2);
            if (lpcVar3.k < j && mpc.C0(lpcVar3.m)) {
                j = lpcVar3.k;
                lpcVar = lpcVar3;
            }
        }
        if (lpcVar != null) {
            return lpcVar;
        }
        return (lpc) arrayList.get(0);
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
        boolean z = doa.N0;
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
                str = " (" + fi6.M0(2131746092, null) + ")";
            }
            sb.append(str);
            sb.append("\n");
            ArrayList arrayList = this.d;
            sb.append(bm.j0((long) ((lpc) arrayList.get(0)).l, false, false).replace(" ", ""));
            sb.append("/s");
            if (((lpc) arrayList.get(0)).m != null) {
                str2 = ", " + ((lpc) arrayList.get(0)).m;
            }
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b());
        sb2.append("p");
        if (z2) {
            str2 = " (" + fi6.M0(2131746092, null) + ")";
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
