package defpackage;

import java.util.ArrayList;
public final class v01 {
    public final byte a;
    public final p11 b;
    public final int c;

    public v01(p11 p11Var, int i, byte b) {
        this.a = b;
        this.b = p11Var;
        this.c = i;
    }

    public final void a(final long j) {
        switch (this.a) {
            case 0:
                final p11 p11Var = this.b;
                e11 e11Var = p11Var.a;
                final int i = this.c;
                e11Var.j(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        int i2 = i;
                        p11 p11Var2 = p11Var;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = p11Var2.P;
                                e11 e11Var2 = p11Var2.a;
                                if (i2 == p11Var2.b && p11Var2.c == 1) {
                                    if (j2 <= 0) {
                                        p11.d(p11Var2.m);
                                        p11Var2.m = e11Var2.j(new y01(p11Var2, (byte) 0), 1000L);
                                        return;
                                    }
                                    p11Var2.j = j2;
                                    p11Var2.k = e11Var2.h();
                                    long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(p11Var2.i * 1000, 1000L) + 3000)), j2 - 1000);
                                    if (min <= 0) {
                                        p11.d(p11Var2.m);
                                        p11Var2.m = e11Var2.j(new y01(p11Var2, (byte) 0), 1000L);
                                        return;
                                    }
                                    p11Var2.c = (byte) 2;
                                    long j3 = p11Var2.f;
                                    if (j3 < 0) {
                                        StringBuilder o = nu8.o(j2, "edge ", ", starting at ");
                                        o.append(min);
                                        e11Var2.a(o.toString());
                                        p11Var2.g = min;
                                        p11Var2.e = p11.m(min);
                                    } else if (!p11Var2.F && j2 < j3 - 30000) {
                                        StringBuilder o2 = nu8.o(j2, "edge ", " behind the buffer at ");
                                        o2.append(p11Var2.f);
                                        o2.append(": a new timeline, starting at ");
                                        o2.append(min);
                                        e11Var2.a(o2.toString());
                                        p11Var2.e(true);
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            p11Var2.f((k11) obj);
                                        }
                                        arrayList.clear();
                                        p11Var2.h = false;
                                        p11Var2.g = min;
                                        p11Var2.e = p11.m(min);
                                    } else if (min <= j3) {
                                        p11Var2.e = Math.max(p11Var2.e, p11Var2.b());
                                        StringBuilder o3 = nu8.o(j2, "edge ", ", anchor ");
                                        o3.append(min);
                                        o3.append(" inside the buffer, continuing at ");
                                        o3.append(p11Var2.e);
                                        e11Var2.a(o3.toString());
                                    } else {
                                        StringBuilder o4 = nu8.o(j2, "edge ", ", jumping to ");
                                        o4.append(min);
                                        e11Var2.a(o4.toString());
                                        p11Var2.e(true);
                                        int size2 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size2) {
                                            Object obj2 = arrayList.get(i4);
                                            i4++;
                                            p11Var2.f((k11) obj2);
                                        }
                                        arrayList.clear();
                                        p11Var2.h = false;
                                        p11Var2.g = min;
                                        p11Var2.e = p11.m(min);
                                    }
                                    p11Var2.w();
                                    return;
                                }
                                return;
                            default:
                                if (i2 == p11Var2.b) {
                                    p11Var2.s = false;
                                    if (p11Var2.c == 2 && j2 > 0) {
                                        p11Var2.j = j2;
                                        p11Var2.k = p11Var2.a.h();
                                        p11Var2.E();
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
                final p11 p11Var2 = this.b;
                e11 e11Var2 = p11Var2.a;
                final int i2 = this.c;
                e11Var2.j(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        int i22 = i2;
                        p11 p11Var22 = p11Var2;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = p11Var22.P;
                                e11 e11Var22 = p11Var22.a;
                                if (i22 == p11Var22.b && p11Var22.c == 1) {
                                    if (j2 <= 0) {
                                        p11.d(p11Var22.m);
                                        p11Var22.m = e11Var22.j(new y01(p11Var22, (byte) 0), 1000L);
                                        return;
                                    }
                                    p11Var22.j = j2;
                                    p11Var22.k = e11Var22.h();
                                    long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(p11Var22.i * 1000, 1000L) + 3000)), j2 - 1000);
                                    if (min <= 0) {
                                        p11.d(p11Var22.m);
                                        p11Var22.m = e11Var22.j(new y01(p11Var22, (byte) 0), 1000L);
                                        return;
                                    }
                                    p11Var22.c = (byte) 2;
                                    long j3 = p11Var22.f;
                                    if (j3 < 0) {
                                        StringBuilder o = nu8.o(j2, "edge ", ", starting at ");
                                        o.append(min);
                                        e11Var22.a(o.toString());
                                        p11Var22.g = min;
                                        p11Var22.e = p11.m(min);
                                    } else if (!p11Var22.F && j2 < j3 - 30000) {
                                        StringBuilder o2 = nu8.o(j2, "edge ", " behind the buffer at ");
                                        o2.append(p11Var22.f);
                                        o2.append(": a new timeline, starting at ");
                                        o2.append(min);
                                        e11Var22.a(o2.toString());
                                        p11Var22.e(true);
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            p11Var22.f((k11) obj);
                                        }
                                        arrayList.clear();
                                        p11Var22.h = false;
                                        p11Var22.g = min;
                                        p11Var22.e = p11.m(min);
                                    } else if (min <= j3) {
                                        p11Var22.e = Math.max(p11Var22.e, p11Var22.b());
                                        StringBuilder o3 = nu8.o(j2, "edge ", ", anchor ");
                                        o3.append(min);
                                        o3.append(" inside the buffer, continuing at ");
                                        o3.append(p11Var22.e);
                                        e11Var22.a(o3.toString());
                                    } else {
                                        StringBuilder o4 = nu8.o(j2, "edge ", ", jumping to ");
                                        o4.append(min);
                                        e11Var22.a(o4.toString());
                                        p11Var22.e(true);
                                        int size2 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size2) {
                                            Object obj2 = arrayList.get(i4);
                                            i4++;
                                            p11Var22.f((k11) obj2);
                                        }
                                        arrayList.clear();
                                        p11Var22.h = false;
                                        p11Var22.g = min;
                                        p11Var22.e = p11.m(min);
                                    }
                                    p11Var22.w();
                                    return;
                                }
                                return;
                            default:
                                if (i22 == p11Var22.b) {
                                    p11Var22.s = false;
                                    if (p11Var22.c == 2 && j2 > 0) {
                                        p11Var22.j = j2;
                                        p11Var22.k = p11Var22.a.h();
                                        p11Var22.E();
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
