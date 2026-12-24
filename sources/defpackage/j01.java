package defpackage;

import java.util.ArrayList;
public final class j01 {
    public final byte a;
    public final d11 b;
    public final int c;

    public j01(d11 d11Var, int i, byte b) {
        this.a = b;
        this.b = d11Var;
        this.c = i;
    }

    public final void a(final long j) {
        switch (this.a) {
            case 0:
                final d11 d11Var = this.b;
                s01 s01Var = d11Var.a;
                final int i = this.c;
                s01Var.j(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        int i2 = i;
                        d11 d11Var2 = d11Var;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = d11Var2.P;
                                s01 s01Var2 = d11Var2.a;
                                if (i2 == d11Var2.b && d11Var2.c == 1) {
                                    if (j2 <= 0) {
                                        d11.d(d11Var2.m);
                                        d11Var2.m = s01Var2.j(new m01(d11Var2, (byte) 0), 1000L);
                                        return;
                                    }
                                    d11Var2.j = j2;
                                    d11Var2.k = s01Var2.h();
                                    long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(d11Var2.i * 1000, 1000L) + 3000)), j2 - 1000);
                                    if (min <= 0) {
                                        d11.d(d11Var2.m);
                                        d11Var2.m = s01Var2.j(new m01(d11Var2, (byte) 0), 1000L);
                                        return;
                                    }
                                    d11Var2.c = (byte) 2;
                                    long j3 = d11Var2.f;
                                    if (j3 < 0) {
                                        StringBuilder o = vu8.o(j2, "edge ", ", starting at ");
                                        o.append(min);
                                        s01Var2.a(o.toString());
                                        d11Var2.g = min;
                                        d11Var2.e = d11.m(min);
                                    } else if (!d11Var2.F && j2 < j3 - 30000) {
                                        StringBuilder o2 = vu8.o(j2, "edge ", " behind the buffer at ");
                                        o2.append(d11Var2.f);
                                        o2.append(": a new timeline, starting at ");
                                        o2.append(min);
                                        s01Var2.a(o2.toString());
                                        d11Var2.e(true);
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            d11Var2.f((y01) obj);
                                        }
                                        arrayList.clear();
                                        d11Var2.h = false;
                                        d11Var2.g = min;
                                        d11Var2.e = d11.m(min);
                                    } else if (min <= j3) {
                                        d11Var2.e = Math.max(d11Var2.e, d11Var2.b());
                                        StringBuilder o3 = vu8.o(j2, "edge ", ", anchor ");
                                        o3.append(min);
                                        o3.append(" inside the buffer, continuing at ");
                                        o3.append(d11Var2.e);
                                        s01Var2.a(o3.toString());
                                    } else {
                                        StringBuilder o4 = vu8.o(j2, "edge ", ", jumping to ");
                                        o4.append(min);
                                        s01Var2.a(o4.toString());
                                        d11Var2.e(true);
                                        int size2 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size2) {
                                            Object obj2 = arrayList.get(i4);
                                            i4++;
                                            d11Var2.f((y01) obj2);
                                        }
                                        arrayList.clear();
                                        d11Var2.h = false;
                                        d11Var2.g = min;
                                        d11Var2.e = d11.m(min);
                                    }
                                    d11Var2.w();
                                    return;
                                }
                                return;
                            default:
                                if (i2 == d11Var2.b) {
                                    d11Var2.s = false;
                                    if (d11Var2.c == 2 && j2 > 0) {
                                        d11Var2.j = j2;
                                        d11Var2.k = d11Var2.a.h();
                                        d11Var2.E();
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                }, 0L);
                return;
            default:
                final d11 d11Var2 = this.b;
                s01 s01Var2 = d11Var2.a;
                final int i2 = this.c;
                s01Var2.j(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        int i22 = i2;
                        d11 d11Var22 = d11Var2;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = d11Var22.P;
                                s01 s01Var22 = d11Var22.a;
                                if (i22 == d11Var22.b && d11Var22.c == 1) {
                                    if (j2 <= 0) {
                                        d11.d(d11Var22.m);
                                        d11Var22.m = s01Var22.j(new m01(d11Var22, (byte) 0), 1000L);
                                        return;
                                    }
                                    d11Var22.j = j2;
                                    d11Var22.k = s01Var22.h();
                                    long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(d11Var22.i * 1000, 1000L) + 3000)), j2 - 1000);
                                    if (min <= 0) {
                                        d11.d(d11Var22.m);
                                        d11Var22.m = s01Var22.j(new m01(d11Var22, (byte) 0), 1000L);
                                        return;
                                    }
                                    d11Var22.c = (byte) 2;
                                    long j3 = d11Var22.f;
                                    if (j3 < 0) {
                                        StringBuilder o = vu8.o(j2, "edge ", ", starting at ");
                                        o.append(min);
                                        s01Var22.a(o.toString());
                                        d11Var22.g = min;
                                        d11Var22.e = d11.m(min);
                                    } else if (!d11Var22.F && j2 < j3 - 30000) {
                                        StringBuilder o2 = vu8.o(j2, "edge ", " behind the buffer at ");
                                        o2.append(d11Var22.f);
                                        o2.append(": a new timeline, starting at ");
                                        o2.append(min);
                                        s01Var22.a(o2.toString());
                                        d11Var22.e(true);
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            d11Var22.f((y01) obj);
                                        }
                                        arrayList.clear();
                                        d11Var22.h = false;
                                        d11Var22.g = min;
                                        d11Var22.e = d11.m(min);
                                    } else if (min <= j3) {
                                        d11Var22.e = Math.max(d11Var22.e, d11Var22.b());
                                        StringBuilder o3 = vu8.o(j2, "edge ", ", anchor ");
                                        o3.append(min);
                                        o3.append(" inside the buffer, continuing at ");
                                        o3.append(d11Var22.e);
                                        s01Var22.a(o3.toString());
                                    } else {
                                        StringBuilder o4 = vu8.o(j2, "edge ", ", jumping to ");
                                        o4.append(min);
                                        s01Var22.a(o4.toString());
                                        d11Var22.e(true);
                                        int size2 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size2) {
                                            Object obj2 = arrayList.get(i4);
                                            i4++;
                                            d11Var22.f((y01) obj2);
                                        }
                                        arrayList.clear();
                                        d11Var22.h = false;
                                        d11Var22.g = min;
                                        d11Var22.e = d11.m(min);
                                    }
                                    d11Var22.w();
                                    return;
                                }
                                return;
                            default:
                                if (i22 == d11Var22.b) {
                                    d11Var22.s = false;
                                    if (d11Var22.c == 2 && j2 > 0) {
                                        d11Var22.j = j2;
                                        d11Var22.k = d11Var22.a.h();
                                        d11Var22.E();
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                }, 0L);
                return;
        }
    }
}
