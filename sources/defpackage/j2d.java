package defpackage;

import java.util.ArrayList;
public final class j2d {
    public final boolean a;
    public final int b;
    public final int c;
    public final ArrayList d;

    public j2d(l2d l2dVar) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.a = l2dVar.b;
        this.b = l2dVar.i;
        this.c = l2dVar.j;
        arrayList.add(l2dVar);
    }

    public final l2d a() {
        ArrayList arrayList = this.d;
        l2d l2dVar = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l2d l2dVar2 = (l2d) obj;
            if (l2dVar2.b()) {
                return l2dVar2;
            }
        }
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            l2d l2dVar3 = (l2d) arrayList.get(i2);
            if (l2dVar3.k < j && m2d.D0(l2dVar3.m)) {
                j = l2dVar3.k;
                l2dVar = l2dVar3;
            }
        }
        if (l2dVar != null) {
            return l2dVar;
        }
        return (l2d) arrayList.get(0);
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
        boolean z = yxa.N0;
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
                str = " (" + xo6.M0(2131746011, null) + ")";
            }
            sb.append(str);
            sb.append("\n");
            ArrayList arrayList = this.d;
            sb.append(cn.j0((long) ((l2d) arrayList.get(0)).l, false, false).replace(" ", ""));
            sb.append("/s");
            if (((l2d) arrayList.get(0)).m != null) {
                str2 = ", " + ((l2d) arrayList.get(0)).m;
            }
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b());
        sb2.append("p");
        if (z2) {
            str2 = " (" + xo6.M0(2131746011, null) + ")";
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
