package defpackage;

import java.util.ArrayList;
public final class u01 {
    public final byte a;
    public final o11 b;
    public final int c;

    public u01(o11 o11Var, int i, byte b) {
        this.a = b;
        this.b = o11Var;
        this.c = i;
    }

    public final void a(final long j) {
        switch (this.a) {
            case 0:
                final o11 o11Var = this.b;
                d11 d11Var = o11Var.a;
                final int i = this.c;
                d11Var.j(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        int i2 = i;
                        o11 o11Var2 = o11Var;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = o11Var2.P;
                                d11 d11Var2 = o11Var2.a;
                                if (i2 == o11Var2.b && o11Var2.c == 1) {
                                    if (j2 <= 0) {
                                        o11.d(o11Var2.m);
                                        o11Var2.m = d11Var2.j(new x01(o11Var2, (byte) 0), 1000L);
                                        return;
                                    }
                                    o11Var2.j = j2;
                                    o11Var2.k = d11Var2.h();
                                    long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(o11Var2.i * 1000, 1000L) + 3000)), j2 - 1000);
                                    if (min <= 0) {
                                        o11.d(o11Var2.m);
                                        o11Var2.m = d11Var2.j(new x01(o11Var2, (byte) 0), 1000L);
                                        return;
                                    }
                                    o11Var2.c = (byte) 2;
                                    long j3 = o11Var2.f;
                                    if (j3 < 0) {
                                        StringBuilder o = vs8.o(j2, "edge ", ", starting at ");
                                        o.append(min);
                                        d11Var2.a(o.toString());
                                        o11Var2.g = min;
                                        o11Var2.e = o11.m(min);
                                    } else if (!o11Var2.F && j2 < j3 - 30000) {
                                        StringBuilder o2 = vs8.o(j2, "edge ", " behind the buffer at ");
                                        o2.append(o11Var2.f);
                                        o2.append(": a new timeline, starting at ");
                                        o2.append(min);
                                        d11Var2.a(o2.toString());
                                        o11Var2.e(true);
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            o11Var2.f((j11) obj);
                                        }
                                        arrayList.clear();
                                        o11Var2.h = false;
                                        o11Var2.g = min;
                                        o11Var2.e = o11.m(min);
                                    } else if (min <= j3) {
                                        o11Var2.e = Math.max(o11Var2.e, o11Var2.b());
                                        StringBuilder o3 = vs8.o(j2, "edge ", ", anchor ");
                                        o3.append(min);
                                        o3.append(" inside the buffer, continuing at ");
                                        o3.append(o11Var2.e);
                                        d11Var2.a(o3.toString());
                                    } else {
                                        StringBuilder o4 = vs8.o(j2, "edge ", ", jumping to ");
                                        o4.append(min);
                                        d11Var2.a(o4.toString());
                                        o11Var2.e(true);
                                        int size2 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size2) {
                                            Object obj2 = arrayList.get(i4);
                                            i4++;
                                            o11Var2.f((j11) obj2);
                                        }
                                        arrayList.clear();
                                        o11Var2.h = false;
                                        o11Var2.g = min;
                                        o11Var2.e = o11.m(min);
                                    }
                                    o11Var2.w();
                                    return;
                                }
                                return;
                            default:
                                if (i2 == o11Var2.b) {
                                    o11Var2.s = false;
                                    if (o11Var2.c == 2 && j2 > 0) {
                                        o11Var2.j = j2;
                                        o11Var2.k = o11Var2.a.h();
                                        o11Var2.E();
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
                final o11 o11Var2 = this.b;
                d11 d11Var2 = o11Var2.a;
                final int i2 = this.c;
                d11Var2.j(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        int i22 = i2;
                        o11 o11Var22 = o11Var2;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = o11Var22.P;
                                d11 d11Var22 = o11Var22.a;
                                if (i22 == o11Var22.b && o11Var22.c == 1) {
                                    if (j2 <= 0) {
                                        o11.d(o11Var22.m);
                                        o11Var22.m = d11Var22.j(new x01(o11Var22, (byte) 0), 1000L);
                                        return;
                                    }
                                    o11Var22.j = j2;
                                    o11Var22.k = d11Var22.h();
                                    long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(o11Var22.i * 1000, 1000L) + 3000)), j2 - 1000);
                                    if (min <= 0) {
                                        o11.d(o11Var22.m);
                                        o11Var22.m = d11Var22.j(new x01(o11Var22, (byte) 0), 1000L);
                                        return;
                                    }
                                    o11Var22.c = (byte) 2;
                                    long j3 = o11Var22.f;
                                    if (j3 < 0) {
                                        StringBuilder o = vs8.o(j2, "edge ", ", starting at ");
                                        o.append(min);
                                        d11Var22.a(o.toString());
                                        o11Var22.g = min;
                                        o11Var22.e = o11.m(min);
                                    } else if (!o11Var22.F && j2 < j3 - 30000) {
                                        StringBuilder o2 = vs8.o(j2, "edge ", " behind the buffer at ");
                                        o2.append(o11Var22.f);
                                        o2.append(": a new timeline, starting at ");
                                        o2.append(min);
                                        d11Var22.a(o2.toString());
                                        o11Var22.e(true);
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            o11Var22.f((j11) obj);
                                        }
                                        arrayList.clear();
                                        o11Var22.h = false;
                                        o11Var22.g = min;
                                        o11Var22.e = o11.m(min);
                                    } else if (min <= j3) {
                                        o11Var22.e = Math.max(o11Var22.e, o11Var22.b());
                                        StringBuilder o3 = vs8.o(j2, "edge ", ", anchor ");
                                        o3.append(min);
                                        o3.append(" inside the buffer, continuing at ");
                                        o3.append(o11Var22.e);
                                        d11Var22.a(o3.toString());
                                    } else {
                                        StringBuilder o4 = vs8.o(j2, "edge ", ", jumping to ");
                                        o4.append(min);
                                        d11Var22.a(o4.toString());
                                        o11Var22.e(true);
                                        int size2 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size2) {
                                            Object obj2 = arrayList.get(i4);
                                            i4++;
                                            o11Var22.f((j11) obj2);
                                        }
                                        arrayList.clear();
                                        o11Var22.h = false;
                                        o11Var22.g = min;
                                        o11Var22.e = o11.m(min);
                                    }
                                    o11Var22.w();
                                    return;
                                }
                                return;
                            default:
                                if (i22 == o11Var22.b) {
                                    o11Var22.s = false;
                                    if (o11Var22.c == 2 && j2 > 0) {
                                        o11Var22.j = j2;
                                        o11Var22.k = o11Var22.a.h();
                                        o11Var22.E();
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
