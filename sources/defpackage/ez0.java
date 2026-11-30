package defpackage;

import java.util.ArrayList;
public final class ez0 {
    public final byte a;
    public final yz0 b;
    public final int c;

    public ez0(yz0 yz0Var, int i, byte b) {
        this.a = b;
        this.b = yz0Var;
        this.c = i;
    }

    public final void a(final long j) {
        switch (this.a) {
            case 0:
                final yz0 yz0Var = this.b;
                nz0 nz0Var = yz0Var.a;
                final int i = this.c;
                nz0Var.j(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        int i2 = i;
                        yz0 yz0Var2 = yz0Var;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = yz0Var2.P;
                                nz0 nz0Var2 = yz0Var2.a;
                                if (i2 == yz0Var2.b && yz0Var2.c == 1) {
                                    if (j2 <= 0) {
                                        yz0.d(yz0Var2.m);
                                        yz0Var2.m = nz0Var2.j(new hz0(yz0Var2, (byte) 0), 1000L);
                                        return;
                                    }
                                    yz0Var2.j = j2;
                                    yz0Var2.k = nz0Var2.h();
                                    long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(yz0Var2.i * 1000, 1000L) + 3000)), j2 - 1000);
                                    if (min <= 0) {
                                        yz0.d(yz0Var2.m);
                                        yz0Var2.m = nz0Var2.j(new hz0(yz0Var2, (byte) 0), 1000L);
                                        return;
                                    }
                                    yz0Var2.c = (byte) 2;
                                    long j3 = yz0Var2.f;
                                    if (j3 < 0) {
                                        StringBuilder o = tn8.o(j2, "edge ", ", starting at ");
                                        o.append(min);
                                        nz0Var2.c(o.toString());
                                        yz0Var2.g = min;
                                        yz0Var2.e = yz0.m(min);
                                    } else if (!yz0Var2.F && j2 < j3 - 30000) {
                                        StringBuilder o2 = tn8.o(j2, "edge ", " behind the buffer at ");
                                        o2.append(yz0Var2.f);
                                        o2.append(": a new timeline, starting at ");
                                        o2.append(min);
                                        nz0Var2.c(o2.toString());
                                        yz0Var2.e(true);
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            yz0Var2.f((tz0) obj);
                                        }
                                        arrayList.clear();
                                        yz0Var2.h = false;
                                        yz0Var2.g = min;
                                        yz0Var2.e = yz0.m(min);
                                    } else if (min <= j3) {
                                        yz0Var2.e = Math.max(yz0Var2.e, yz0Var2.b());
                                        StringBuilder o3 = tn8.o(j2, "edge ", ", anchor ");
                                        o3.append(min);
                                        o3.append(" inside the buffer, continuing at ");
                                        o3.append(yz0Var2.e);
                                        nz0Var2.c(o3.toString());
                                    } else {
                                        StringBuilder o4 = tn8.o(j2, "edge ", ", jumping to ");
                                        o4.append(min);
                                        nz0Var2.c(o4.toString());
                                        yz0Var2.e(true);
                                        int size2 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size2) {
                                            Object obj2 = arrayList.get(i4);
                                            i4++;
                                            yz0Var2.f((tz0) obj2);
                                        }
                                        arrayList.clear();
                                        yz0Var2.h = false;
                                        yz0Var2.g = min;
                                        yz0Var2.e = yz0.m(min);
                                    }
                                    yz0Var2.w();
                                    return;
                                }
                                return;
                            default:
                                if (i2 == yz0Var2.b) {
                                    yz0Var2.s = false;
                                    if (yz0Var2.c == 2 && j2 > 0) {
                                        yz0Var2.j = j2;
                                        yz0Var2.k = yz0Var2.a.h();
                                        yz0Var2.E();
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
                final yz0 yz0Var2 = this.b;
                nz0 nz0Var2 = yz0Var2.a;
                final int i2 = this.c;
                nz0Var2.j(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        int i22 = i2;
                        yz0 yz0Var22 = yz0Var2;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = yz0Var22.P;
                                nz0 nz0Var22 = yz0Var22.a;
                                if (i22 == yz0Var22.b && yz0Var22.c == 1) {
                                    if (j2 <= 0) {
                                        yz0.d(yz0Var22.m);
                                        yz0Var22.m = nz0Var22.j(new hz0(yz0Var22, (byte) 0), 1000L);
                                        return;
                                    }
                                    yz0Var22.j = j2;
                                    yz0Var22.k = nz0Var22.h();
                                    long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(yz0Var22.i * 1000, 1000L) + 3000)), j2 - 1000);
                                    if (min <= 0) {
                                        yz0.d(yz0Var22.m);
                                        yz0Var22.m = nz0Var22.j(new hz0(yz0Var22, (byte) 0), 1000L);
                                        return;
                                    }
                                    yz0Var22.c = (byte) 2;
                                    long j3 = yz0Var22.f;
                                    if (j3 < 0) {
                                        StringBuilder o = tn8.o(j2, "edge ", ", starting at ");
                                        o.append(min);
                                        nz0Var22.c(o.toString());
                                        yz0Var22.g = min;
                                        yz0Var22.e = yz0.m(min);
                                    } else if (!yz0Var22.F && j2 < j3 - 30000) {
                                        StringBuilder o2 = tn8.o(j2, "edge ", " behind the buffer at ");
                                        o2.append(yz0Var22.f);
                                        o2.append(": a new timeline, starting at ");
                                        o2.append(min);
                                        nz0Var22.c(o2.toString());
                                        yz0Var22.e(true);
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            yz0Var22.f((tz0) obj);
                                        }
                                        arrayList.clear();
                                        yz0Var22.h = false;
                                        yz0Var22.g = min;
                                        yz0Var22.e = yz0.m(min);
                                    } else if (min <= j3) {
                                        yz0Var22.e = Math.max(yz0Var22.e, yz0Var22.b());
                                        StringBuilder o3 = tn8.o(j2, "edge ", ", anchor ");
                                        o3.append(min);
                                        o3.append(" inside the buffer, continuing at ");
                                        o3.append(yz0Var22.e);
                                        nz0Var22.c(o3.toString());
                                    } else {
                                        StringBuilder o4 = tn8.o(j2, "edge ", ", jumping to ");
                                        o4.append(min);
                                        nz0Var22.c(o4.toString());
                                        yz0Var22.e(true);
                                        int size2 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size2) {
                                            Object obj2 = arrayList.get(i4);
                                            i4++;
                                            yz0Var22.f((tz0) obj2);
                                        }
                                        arrayList.clear();
                                        yz0Var22.h = false;
                                        yz0Var22.g = min;
                                        yz0Var22.e = yz0.m(min);
                                    }
                                    yz0Var22.w();
                                    return;
                                }
                                return;
                            default:
                                if (i22 == yz0Var22.b) {
                                    yz0Var22.s = false;
                                    if (yz0Var22.c == 2 && j2 > 0) {
                                        yz0Var22.j = j2;
                                        yz0Var22.k = yz0Var22.a.h();
                                        yz0Var22.E();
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
