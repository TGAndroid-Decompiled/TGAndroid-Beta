package defpackage;

import java.util.ArrayList;
public final class b01 {
    public final byte a;
    public final v01 b;
    public final int c;

    public b01(v01 v01Var, int i, byte b) {
        this.a = b;
        this.b = v01Var;
        this.c = i;
    }

    public final void a(final long j) {
        switch (this.a) {
            case 0:
                final v01 v01Var = this.b;
                k01 k01Var = v01Var.a;
                final int i = this.c;
                k01Var.j(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        int i2 = i;
                        v01 v01Var2 = v01Var;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = v01Var2.P;
                                k01 k01Var2 = v01Var2.a;
                                if (i2 == v01Var2.b && v01Var2.c == 1) {
                                    if (j2 <= 0) {
                                        v01.d(v01Var2.m);
                                        v01Var2.m = k01Var2.j(new e01(v01Var2, (byte) 0), 1000L);
                                        return;
                                    }
                                    v01Var2.j = j2;
                                    v01Var2.k = k01Var2.h();
                                    long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(v01Var2.i * 1000, 1000L) + 3000)), j2 - 1000);
                                    if (min <= 0) {
                                        v01.d(v01Var2.m);
                                        v01Var2.m = k01Var2.j(new e01(v01Var2, (byte) 0), 1000L);
                                        return;
                                    }
                                    v01Var2.c = (byte) 2;
                                    long j3 = v01Var2.f;
                                    if (j3 < 0) {
                                        StringBuilder o = np8.o(j2, "edge ", ", starting at ");
                                        o.append(min);
                                        k01Var2.c(o.toString());
                                        v01Var2.g = min;
                                        v01Var2.e = v01.m(min);
                                    } else if (!v01Var2.F && j2 < j3 - 30000) {
                                        StringBuilder o2 = np8.o(j2, "edge ", " behind the buffer at ");
                                        o2.append(v01Var2.f);
                                        o2.append(": a new timeline, starting at ");
                                        o2.append(min);
                                        k01Var2.c(o2.toString());
                                        v01Var2.e(true);
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            v01Var2.f((q01) obj);
                                        }
                                        arrayList.clear();
                                        v01Var2.h = false;
                                        v01Var2.g = min;
                                        v01Var2.e = v01.m(min);
                                    } else if (min <= j3) {
                                        v01Var2.e = Math.max(v01Var2.e, v01Var2.b());
                                        StringBuilder o3 = np8.o(j2, "edge ", ", anchor ");
                                        o3.append(min);
                                        o3.append(" inside the buffer, continuing at ");
                                        o3.append(v01Var2.e);
                                        k01Var2.c(o3.toString());
                                    } else {
                                        StringBuilder o4 = np8.o(j2, "edge ", ", jumping to ");
                                        o4.append(min);
                                        k01Var2.c(o4.toString());
                                        v01Var2.e(true);
                                        int size2 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size2) {
                                            Object obj2 = arrayList.get(i4);
                                            i4++;
                                            v01Var2.f((q01) obj2);
                                        }
                                        arrayList.clear();
                                        v01Var2.h = false;
                                        v01Var2.g = min;
                                        v01Var2.e = v01.m(min);
                                    }
                                    v01Var2.w();
                                    return;
                                }
                                return;
                            default:
                                if (i2 == v01Var2.b) {
                                    v01Var2.s = false;
                                    if (v01Var2.c == 2 && j2 > 0) {
                                        v01Var2.j = j2;
                                        v01Var2.k = v01Var2.a.h();
                                        v01Var2.E();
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
                final v01 v01Var2 = this.b;
                k01 k01Var2 = v01Var2.a;
                final int i2 = this.c;
                k01Var2.j(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        int i22 = i2;
                        v01 v01Var22 = v01Var2;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = v01Var22.P;
                                k01 k01Var22 = v01Var22.a;
                                if (i22 == v01Var22.b && v01Var22.c == 1) {
                                    if (j2 <= 0) {
                                        v01.d(v01Var22.m);
                                        v01Var22.m = k01Var22.j(new e01(v01Var22, (byte) 0), 1000L);
                                        return;
                                    }
                                    v01Var22.j = j2;
                                    v01Var22.k = k01Var22.h();
                                    long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(v01Var22.i * 1000, 1000L) + 3000)), j2 - 1000);
                                    if (min <= 0) {
                                        v01.d(v01Var22.m);
                                        v01Var22.m = k01Var22.j(new e01(v01Var22, (byte) 0), 1000L);
                                        return;
                                    }
                                    v01Var22.c = (byte) 2;
                                    long j3 = v01Var22.f;
                                    if (j3 < 0) {
                                        StringBuilder o = np8.o(j2, "edge ", ", starting at ");
                                        o.append(min);
                                        k01Var22.c(o.toString());
                                        v01Var22.g = min;
                                        v01Var22.e = v01.m(min);
                                    } else if (!v01Var22.F && j2 < j3 - 30000) {
                                        StringBuilder o2 = np8.o(j2, "edge ", " behind the buffer at ");
                                        o2.append(v01Var22.f);
                                        o2.append(": a new timeline, starting at ");
                                        o2.append(min);
                                        k01Var22.c(o2.toString());
                                        v01Var22.e(true);
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            v01Var22.f((q01) obj);
                                        }
                                        arrayList.clear();
                                        v01Var22.h = false;
                                        v01Var22.g = min;
                                        v01Var22.e = v01.m(min);
                                    } else if (min <= j3) {
                                        v01Var22.e = Math.max(v01Var22.e, v01Var22.b());
                                        StringBuilder o3 = np8.o(j2, "edge ", ", anchor ");
                                        o3.append(min);
                                        o3.append(" inside the buffer, continuing at ");
                                        o3.append(v01Var22.e);
                                        k01Var22.c(o3.toString());
                                    } else {
                                        StringBuilder o4 = np8.o(j2, "edge ", ", jumping to ");
                                        o4.append(min);
                                        k01Var22.c(o4.toString());
                                        v01Var22.e(true);
                                        int size2 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size2) {
                                            Object obj2 = arrayList.get(i4);
                                            i4++;
                                            v01Var22.f((q01) obj2);
                                        }
                                        arrayList.clear();
                                        v01Var22.h = false;
                                        v01Var22.g = min;
                                        v01Var22.e = v01.m(min);
                                    }
                                    v01Var22.w();
                                    return;
                                }
                                return;
                            default:
                                if (i22 == v01Var22.b) {
                                    v01Var22.s = false;
                                    if (v01Var22.c == 2 && j2 > 0) {
                                        v01Var22.j = j2;
                                        v01Var22.k = v01Var22.a.h();
                                        v01Var22.E();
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
