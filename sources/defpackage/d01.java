package defpackage;

import java.util.ArrayList;
public final class d01 {
    public final byte a;
    public final x01 b;
    public final int c;

    public d01(x01 x01Var, int i, byte b) {
        this.a = b;
        this.b = x01Var;
        this.c = i;
    }

    public final void a(final long j) {
        switch (this.a) {
            case 0:
                final x01 x01Var = this.b;
                m01 m01Var = x01Var.a;
                final int i = this.c;
                m01Var.j(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        int i2 = i;
                        x01 x01Var2 = x01Var;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = x01Var2.P;
                                m01 m01Var2 = x01Var2.a;
                                if (i2 == x01Var2.b && x01Var2.c == 1) {
                                    if (j2 <= 0) {
                                        x01.d(x01Var2.m);
                                        x01Var2.m = m01Var2.j(new g01(x01Var2, (byte) 0), 1000L);
                                        return;
                                    }
                                    x01Var2.j = j2;
                                    x01Var2.k = m01Var2.h();
                                    long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(x01Var2.i * 1000, 1000L) + 3000)), j2 - 1000);
                                    if (min <= 0) {
                                        x01.d(x01Var2.m);
                                        x01Var2.m = m01Var2.j(new g01(x01Var2, (byte) 0), 1000L);
                                        return;
                                    }
                                    x01Var2.c = (byte) 2;
                                    long j3 = x01Var2.f;
                                    if (j3 < 0) {
                                        StringBuilder o = um8.o(j2, "edge ", ", starting at ");
                                        o.append(min);
                                        m01Var2.c(o.toString());
                                        x01Var2.g = min;
                                        x01Var2.e = x01.m(min);
                                    } else if (!x01Var2.F && j2 < j3 - 30000) {
                                        StringBuilder o2 = um8.o(j2, "edge ", " behind the buffer at ");
                                        o2.append(x01Var2.f);
                                        o2.append(": a new timeline, starting at ");
                                        o2.append(min);
                                        m01Var2.c(o2.toString());
                                        x01Var2.e(true);
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            x01Var2.f((s01) obj);
                                        }
                                        arrayList.clear();
                                        x01Var2.h = false;
                                        x01Var2.g = min;
                                        x01Var2.e = x01.m(min);
                                    } else if (min <= j3) {
                                        x01Var2.e = Math.max(x01Var2.e, x01Var2.b());
                                        StringBuilder o3 = um8.o(j2, "edge ", ", anchor ");
                                        o3.append(min);
                                        o3.append(" inside the buffer, continuing at ");
                                        o3.append(x01Var2.e);
                                        m01Var2.c(o3.toString());
                                    } else {
                                        StringBuilder o4 = um8.o(j2, "edge ", ", jumping to ");
                                        o4.append(min);
                                        m01Var2.c(o4.toString());
                                        x01Var2.e(true);
                                        int size2 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size2) {
                                            Object obj2 = arrayList.get(i4);
                                            i4++;
                                            x01Var2.f((s01) obj2);
                                        }
                                        arrayList.clear();
                                        x01Var2.h = false;
                                        x01Var2.g = min;
                                        x01Var2.e = x01.m(min);
                                    }
                                    x01Var2.w();
                                    return;
                                }
                                return;
                            default:
                                if (i2 == x01Var2.b) {
                                    x01Var2.s = false;
                                    if (x01Var2.c == 2 && j2 > 0) {
                                        x01Var2.j = j2;
                                        x01Var2.k = x01Var2.a.h();
                                        x01Var2.E();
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
                final x01 x01Var2 = this.b;
                m01 m01Var2 = x01Var2.a;
                final int i2 = this.c;
                m01Var2.j(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        int i22 = i2;
                        x01 x01Var22 = x01Var2;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = x01Var22.P;
                                m01 m01Var22 = x01Var22.a;
                                if (i22 == x01Var22.b && x01Var22.c == 1) {
                                    if (j2 <= 0) {
                                        x01.d(x01Var22.m);
                                        x01Var22.m = m01Var22.j(new g01(x01Var22, (byte) 0), 1000L);
                                        return;
                                    }
                                    x01Var22.j = j2;
                                    x01Var22.k = m01Var22.h();
                                    long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(x01Var22.i * 1000, 1000L) + 3000)), j2 - 1000);
                                    if (min <= 0) {
                                        x01.d(x01Var22.m);
                                        x01Var22.m = m01Var22.j(new g01(x01Var22, (byte) 0), 1000L);
                                        return;
                                    }
                                    x01Var22.c = (byte) 2;
                                    long j3 = x01Var22.f;
                                    if (j3 < 0) {
                                        StringBuilder o = um8.o(j2, "edge ", ", starting at ");
                                        o.append(min);
                                        m01Var22.c(o.toString());
                                        x01Var22.g = min;
                                        x01Var22.e = x01.m(min);
                                    } else if (!x01Var22.F && j2 < j3 - 30000) {
                                        StringBuilder o2 = um8.o(j2, "edge ", " behind the buffer at ");
                                        o2.append(x01Var22.f);
                                        o2.append(": a new timeline, starting at ");
                                        o2.append(min);
                                        m01Var22.c(o2.toString());
                                        x01Var22.e(true);
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            x01Var22.f((s01) obj);
                                        }
                                        arrayList.clear();
                                        x01Var22.h = false;
                                        x01Var22.g = min;
                                        x01Var22.e = x01.m(min);
                                    } else if (min <= j3) {
                                        x01Var22.e = Math.max(x01Var22.e, x01Var22.b());
                                        StringBuilder o3 = um8.o(j2, "edge ", ", anchor ");
                                        o3.append(min);
                                        o3.append(" inside the buffer, continuing at ");
                                        o3.append(x01Var22.e);
                                        m01Var22.c(o3.toString());
                                    } else {
                                        StringBuilder o4 = um8.o(j2, "edge ", ", jumping to ");
                                        o4.append(min);
                                        m01Var22.c(o4.toString());
                                        x01Var22.e(true);
                                        int size2 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size2) {
                                            Object obj2 = arrayList.get(i4);
                                            i4++;
                                            x01Var22.f((s01) obj2);
                                        }
                                        arrayList.clear();
                                        x01Var22.h = false;
                                        x01Var22.g = min;
                                        x01Var22.e = x01.m(min);
                                    }
                                    x01Var22.w();
                                    return;
                                }
                                return;
                            default:
                                if (i22 == x01Var22.b) {
                                    x01Var22.s = false;
                                    if (x01Var22.c == 2 && j2 > 0) {
                                        x01Var22.j = j2;
                                        x01Var22.k = x01Var22.a.h();
                                        x01Var22.E();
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
