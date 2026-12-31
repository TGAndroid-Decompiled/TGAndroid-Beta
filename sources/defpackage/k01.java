package defpackage;

import java.util.ArrayList;
public final class k01 {
    public final byte a;
    public final e11 b;
    public final int c;

    public k01(e11 e11Var, int i, byte b) {
        this.a = b;
        this.b = e11Var;
        this.c = i;
    }

    public final void a(final long j) {
        switch (this.a) {
            case 0:
                final e11 e11Var = this.b;
                t01 t01Var = e11Var.a;
                final int i = this.c;
                t01Var.j(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        int i2 = i;
                        e11 e11Var2 = e11Var;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = e11Var2.P;
                                t01 t01Var2 = e11Var2.a;
                                if (i2 == e11Var2.b && e11Var2.c == 1) {
                                    if (j2 <= 0) {
                                        e11.d(e11Var2.m);
                                        e11Var2.m = t01Var2.j(new n01(e11Var2, (byte) 0), 1000L);
                                        return;
                                    }
                                    e11Var2.j = j2;
                                    e11Var2.k = t01Var2.h();
                                    long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(e11Var2.i * 1000, 1000L) + 3000)), j2 - 1000);
                                    if (min <= 0) {
                                        e11.d(e11Var2.m);
                                        e11Var2.m = t01Var2.j(new n01(e11Var2, (byte) 0), 1000L);
                                        return;
                                    }
                                    e11Var2.c = (byte) 2;
                                    long j3 = e11Var2.f;
                                    if (j3 < 0) {
                                        StringBuilder o = qp8.o(j2, "edge ", ", starting at ");
                                        o.append(min);
                                        t01Var2.d(o.toString());
                                        e11Var2.g = min;
                                        e11Var2.e = e11.m(min);
                                    } else if (!e11Var2.F && j2 < j3 - 30000) {
                                        StringBuilder o2 = qp8.o(j2, "edge ", " behind the buffer at ");
                                        o2.append(e11Var2.f);
                                        o2.append(": a new timeline, starting at ");
                                        o2.append(min);
                                        t01Var2.d(o2.toString());
                                        e11Var2.e(true);
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            e11Var2.f((z01) obj);
                                        }
                                        arrayList.clear();
                                        e11Var2.h = false;
                                        e11Var2.g = min;
                                        e11Var2.e = e11.m(min);
                                    } else if (min <= j3) {
                                        e11Var2.e = Math.max(e11Var2.e, e11Var2.b());
                                        StringBuilder o3 = qp8.o(j2, "edge ", ", anchor ");
                                        o3.append(min);
                                        o3.append(" inside the buffer, continuing at ");
                                        o3.append(e11Var2.e);
                                        t01Var2.d(o3.toString());
                                    } else {
                                        StringBuilder o4 = qp8.o(j2, "edge ", ", jumping to ");
                                        o4.append(min);
                                        t01Var2.d(o4.toString());
                                        e11Var2.e(true);
                                        int size2 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size2) {
                                            Object obj2 = arrayList.get(i4);
                                            i4++;
                                            e11Var2.f((z01) obj2);
                                        }
                                        arrayList.clear();
                                        e11Var2.h = false;
                                        e11Var2.g = min;
                                        e11Var2.e = e11.m(min);
                                    }
                                    e11Var2.w();
                                    return;
                                }
                                return;
                            default:
                                if (i2 == e11Var2.b) {
                                    e11Var2.s = false;
                                    if (e11Var2.c == 2 && j2 > 0) {
                                        e11Var2.j = j2;
                                        e11Var2.k = e11Var2.a.h();
                                        e11Var2.E();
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
                final e11 e11Var2 = this.b;
                t01 t01Var2 = e11Var2.a;
                final int i2 = this.c;
                t01Var2.j(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        int i22 = i2;
                        e11 e11Var22 = e11Var2;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = e11Var22.P;
                                t01 t01Var22 = e11Var22.a;
                                if (i22 == e11Var22.b && e11Var22.c == 1) {
                                    if (j2 <= 0) {
                                        e11.d(e11Var22.m);
                                        e11Var22.m = t01Var22.j(new n01(e11Var22, (byte) 0), 1000L);
                                        return;
                                    }
                                    e11Var22.j = j2;
                                    e11Var22.k = t01Var22.h();
                                    long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(e11Var22.i * 1000, 1000L) + 3000)), j2 - 1000);
                                    if (min <= 0) {
                                        e11.d(e11Var22.m);
                                        e11Var22.m = t01Var22.j(new n01(e11Var22, (byte) 0), 1000L);
                                        return;
                                    }
                                    e11Var22.c = (byte) 2;
                                    long j3 = e11Var22.f;
                                    if (j3 < 0) {
                                        StringBuilder o = qp8.o(j2, "edge ", ", starting at ");
                                        o.append(min);
                                        t01Var22.d(o.toString());
                                        e11Var22.g = min;
                                        e11Var22.e = e11.m(min);
                                    } else if (!e11Var22.F && j2 < j3 - 30000) {
                                        StringBuilder o2 = qp8.o(j2, "edge ", " behind the buffer at ");
                                        o2.append(e11Var22.f);
                                        o2.append(": a new timeline, starting at ");
                                        o2.append(min);
                                        t01Var22.d(o2.toString());
                                        e11Var22.e(true);
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            e11Var22.f((z01) obj);
                                        }
                                        arrayList.clear();
                                        e11Var22.h = false;
                                        e11Var22.g = min;
                                        e11Var22.e = e11.m(min);
                                    } else if (min <= j3) {
                                        e11Var22.e = Math.max(e11Var22.e, e11Var22.b());
                                        StringBuilder o3 = qp8.o(j2, "edge ", ", anchor ");
                                        o3.append(min);
                                        o3.append(" inside the buffer, continuing at ");
                                        o3.append(e11Var22.e);
                                        t01Var22.d(o3.toString());
                                    } else {
                                        StringBuilder o4 = qp8.o(j2, "edge ", ", jumping to ");
                                        o4.append(min);
                                        t01Var22.d(o4.toString());
                                        e11Var22.e(true);
                                        int size2 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size2) {
                                            Object obj2 = arrayList.get(i4);
                                            i4++;
                                            e11Var22.f((z01) obj2);
                                        }
                                        arrayList.clear();
                                        e11Var22.h = false;
                                        e11Var22.g = min;
                                        e11Var22.e = e11.m(min);
                                    }
                                    e11Var22.w();
                                    return;
                                }
                                return;
                            default:
                                if (i22 == e11Var22.b) {
                                    e11Var22.s = false;
                                    if (e11Var22.c == 2 && j2 > 0) {
                                        e11Var22.j = j2;
                                        e11Var22.k = e11Var22.a.h();
                                        e11Var22.E();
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
