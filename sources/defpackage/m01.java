package defpackage;

import java.util.ArrayList;
public final class m01 {
    public final byte a;
    public final g11 b;
    public final int c;

    public m01(g11 g11Var, int i, byte b) {
        this.a = b;
        this.b = g11Var;
        this.c = i;
    }

    public final void a(final long j) {
        switch (this.a) {
            case 0:
                final g11 g11Var = this.b;
                v01 v01Var = g11Var.a;
                final int i = this.c;
                v01Var.j(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        int i2 = i;
                        g11 g11Var2 = g11Var;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = g11Var2.P;
                                v01 v01Var2 = g11Var2.a;
                                if (i2 == g11Var2.b && g11Var2.c == 1) {
                                    if (j2 <= 0) {
                                        g11.d(g11Var2.m);
                                        g11Var2.m = v01Var2.j(new p01(g11Var2, (byte) 0), 1000L);
                                        return;
                                    }
                                    g11Var2.j = j2;
                                    g11Var2.k = v01Var2.h();
                                    long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(g11Var2.i * 1000, 1000L) + 3000)), j2 - 1000);
                                    if (min <= 0) {
                                        g11.d(g11Var2.m);
                                        g11Var2.m = v01Var2.j(new p01(g11Var2, (byte) 0), 1000L);
                                        return;
                                    }
                                    g11Var2.c = (byte) 2;
                                    long j3 = g11Var2.f;
                                    if (j3 < 0) {
                                        StringBuilder o = dt8.o(j2, "edge ", ", starting at ");
                                        o.append(min);
                                        v01Var2.a(o.toString());
                                        g11Var2.g = min;
                                        g11Var2.e = g11.m(min);
                                    } else if (!g11Var2.F && j2 < j3 - 30000) {
                                        StringBuilder o2 = dt8.o(j2, "edge ", " behind the buffer at ");
                                        o2.append(g11Var2.f);
                                        o2.append(": a new timeline, starting at ");
                                        o2.append(min);
                                        v01Var2.a(o2.toString());
                                        g11Var2.e(true);
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            g11Var2.f((b11) obj);
                                        }
                                        arrayList.clear();
                                        g11Var2.h = false;
                                        g11Var2.g = min;
                                        g11Var2.e = g11.m(min);
                                    } else if (min <= j3) {
                                        g11Var2.e = Math.max(g11Var2.e, g11Var2.b());
                                        StringBuilder o3 = dt8.o(j2, "edge ", ", anchor ");
                                        o3.append(min);
                                        o3.append(" inside the buffer, continuing at ");
                                        o3.append(g11Var2.e);
                                        v01Var2.a(o3.toString());
                                    } else {
                                        StringBuilder o4 = dt8.o(j2, "edge ", ", jumping to ");
                                        o4.append(min);
                                        v01Var2.a(o4.toString());
                                        g11Var2.e(true);
                                        int size2 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size2) {
                                            Object obj2 = arrayList.get(i4);
                                            i4++;
                                            g11Var2.f((b11) obj2);
                                        }
                                        arrayList.clear();
                                        g11Var2.h = false;
                                        g11Var2.g = min;
                                        g11Var2.e = g11.m(min);
                                    }
                                    g11Var2.w();
                                    return;
                                }
                                return;
                            default:
                                if (i2 == g11Var2.b) {
                                    g11Var2.s = false;
                                    if (g11Var2.c == 2 && j2 > 0) {
                                        g11Var2.j = j2;
                                        g11Var2.k = g11Var2.a.h();
                                        g11Var2.E();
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
                final g11 g11Var2 = this.b;
                v01 v01Var2 = g11Var2.a;
                final int i2 = this.c;
                v01Var2.j(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        int i22 = i2;
                        g11 g11Var22 = g11Var2;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = g11Var22.P;
                                v01 v01Var22 = g11Var22.a;
                                if (i22 == g11Var22.b && g11Var22.c == 1) {
                                    if (j2 <= 0) {
                                        g11.d(g11Var22.m);
                                        g11Var22.m = v01Var22.j(new p01(g11Var22, (byte) 0), 1000L);
                                        return;
                                    }
                                    g11Var22.j = j2;
                                    g11Var22.k = v01Var22.h();
                                    long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(g11Var22.i * 1000, 1000L) + 3000)), j2 - 1000);
                                    if (min <= 0) {
                                        g11.d(g11Var22.m);
                                        g11Var22.m = v01Var22.j(new p01(g11Var22, (byte) 0), 1000L);
                                        return;
                                    }
                                    g11Var22.c = (byte) 2;
                                    long j3 = g11Var22.f;
                                    if (j3 < 0) {
                                        StringBuilder o = dt8.o(j2, "edge ", ", starting at ");
                                        o.append(min);
                                        v01Var22.a(o.toString());
                                        g11Var22.g = min;
                                        g11Var22.e = g11.m(min);
                                    } else if (!g11Var22.F && j2 < j3 - 30000) {
                                        StringBuilder o2 = dt8.o(j2, "edge ", " behind the buffer at ");
                                        o2.append(g11Var22.f);
                                        o2.append(": a new timeline, starting at ");
                                        o2.append(min);
                                        v01Var22.a(o2.toString());
                                        g11Var22.e(true);
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            g11Var22.f((b11) obj);
                                        }
                                        arrayList.clear();
                                        g11Var22.h = false;
                                        g11Var22.g = min;
                                        g11Var22.e = g11.m(min);
                                    } else if (min <= j3) {
                                        g11Var22.e = Math.max(g11Var22.e, g11Var22.b());
                                        StringBuilder o3 = dt8.o(j2, "edge ", ", anchor ");
                                        o3.append(min);
                                        o3.append(" inside the buffer, continuing at ");
                                        o3.append(g11Var22.e);
                                        v01Var22.a(o3.toString());
                                    } else {
                                        StringBuilder o4 = dt8.o(j2, "edge ", ", jumping to ");
                                        o4.append(min);
                                        v01Var22.a(o4.toString());
                                        g11Var22.e(true);
                                        int size2 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size2) {
                                            Object obj2 = arrayList.get(i4);
                                            i4++;
                                            g11Var22.f((b11) obj2);
                                        }
                                        arrayList.clear();
                                        g11Var22.h = false;
                                        g11Var22.g = min;
                                        g11Var22.e = g11.m(min);
                                    }
                                    g11Var22.w();
                                    return;
                                }
                                return;
                            default:
                                if (i22 == g11Var22.b) {
                                    g11Var22.s = false;
                                    if (g11Var22.c == 2 && j2 > 0) {
                                        g11Var22.j = j2;
                                        g11Var22.k = g11Var22.a.h();
                                        g11Var22.E();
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
