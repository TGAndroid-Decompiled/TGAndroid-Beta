package defpackage;

import java.util.ArrayList;
public final class c11 {
    public final byte a;
    public final w11 b;
    public final int c;

    public c11(w11 w11Var, int i, byte b) {
        this.a = b;
        this.b = w11Var;
        this.c = i;
    }

    public final void a(final long j) {
        switch (this.a) {
            case 0:
                final w11 w11Var = this.b;
                l11 l11Var = w11Var.a;
                final int i = this.c;
                l11Var.j(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        int i2 = i;
                        w11 w11Var2 = w11Var;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = w11Var2.P;
                                l11 l11Var2 = w11Var2.a;
                                if (i2 == w11Var2.b && w11Var2.c == 1) {
                                    if (j2 <= 0) {
                                        w11.d(w11Var2.m);
                                        w11Var2.m = l11Var2.j(new f11(w11Var2, (byte) 0), 1000L);
                                        return;
                                    }
                                    w11Var2.j = j2;
                                    w11Var2.k = l11Var2.h();
                                    long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(w11Var2.i * 1000, 1000L) + 3000)), j2 - 1000);
                                    if (min <= 0) {
                                        w11.d(w11Var2.m);
                                        w11Var2.m = l11Var2.j(new f11(w11Var2, (byte) 0), 1000L);
                                        return;
                                    }
                                    w11Var2.c = (byte) 2;
                                    long j3 = w11Var2.f;
                                    if (j3 < 0) {
                                        StringBuilder o = wz8.o(j2, "edge ", ", starting at ");
                                        o.append(min);
                                        l11Var2.a(o.toString());
                                        w11Var2.g = min;
                                        w11Var2.e = w11.m(min);
                                    } else if (!w11Var2.F && j2 < j3 - 30000) {
                                        StringBuilder o2 = wz8.o(j2, "edge ", " behind the buffer at ");
                                        o2.append(w11Var2.f);
                                        o2.append(": a new timeline, starting at ");
                                        o2.append(min);
                                        l11Var2.a(o2.toString());
                                        w11Var2.e(true);
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            w11Var2.f((r11) obj);
                                        }
                                        arrayList.clear();
                                        w11Var2.h = false;
                                        w11Var2.g = min;
                                        w11Var2.e = w11.m(min);
                                    } else if (min <= j3) {
                                        w11Var2.e = Math.max(w11Var2.e, w11Var2.b());
                                        StringBuilder o3 = wz8.o(j2, "edge ", ", anchor ");
                                        o3.append(min);
                                        o3.append(" inside the buffer, continuing at ");
                                        o3.append(w11Var2.e);
                                        l11Var2.a(o3.toString());
                                    } else {
                                        StringBuilder o4 = wz8.o(j2, "edge ", ", jumping to ");
                                        o4.append(min);
                                        l11Var2.a(o4.toString());
                                        w11Var2.e(true);
                                        int size2 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size2) {
                                            Object obj2 = arrayList.get(i4);
                                            i4++;
                                            w11Var2.f((r11) obj2);
                                        }
                                        arrayList.clear();
                                        w11Var2.h = false;
                                        w11Var2.g = min;
                                        w11Var2.e = w11.m(min);
                                    }
                                    w11Var2.w();
                                    return;
                                }
                                return;
                            default:
                                if (i2 == w11Var2.b) {
                                    w11Var2.s = false;
                                    if (w11Var2.c == 2 && j2 > 0) {
                                        w11Var2.j = j2;
                                        w11Var2.k = w11Var2.a.h();
                                        w11Var2.E();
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
                final w11 w11Var2 = this.b;
                l11 l11Var2 = w11Var2.a;
                final int i2 = this.c;
                l11Var2.j(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        int i22 = i2;
                        w11 w11Var22 = w11Var2;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = w11Var22.P;
                                l11 l11Var22 = w11Var22.a;
                                if (i22 == w11Var22.b && w11Var22.c == 1) {
                                    if (j2 <= 0) {
                                        w11.d(w11Var22.m);
                                        w11Var22.m = l11Var22.j(new f11(w11Var22, (byte) 0), 1000L);
                                        return;
                                    }
                                    w11Var22.j = j2;
                                    w11Var22.k = l11Var22.h();
                                    long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(w11Var22.i * 1000, 1000L) + 3000)), j2 - 1000);
                                    if (min <= 0) {
                                        w11.d(w11Var22.m);
                                        w11Var22.m = l11Var22.j(new f11(w11Var22, (byte) 0), 1000L);
                                        return;
                                    }
                                    w11Var22.c = (byte) 2;
                                    long j3 = w11Var22.f;
                                    if (j3 < 0) {
                                        StringBuilder o = wz8.o(j2, "edge ", ", starting at ");
                                        o.append(min);
                                        l11Var22.a(o.toString());
                                        w11Var22.g = min;
                                        w11Var22.e = w11.m(min);
                                    } else if (!w11Var22.F && j2 < j3 - 30000) {
                                        StringBuilder o2 = wz8.o(j2, "edge ", " behind the buffer at ");
                                        o2.append(w11Var22.f);
                                        o2.append(": a new timeline, starting at ");
                                        o2.append(min);
                                        l11Var22.a(o2.toString());
                                        w11Var22.e(true);
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            w11Var22.f((r11) obj);
                                        }
                                        arrayList.clear();
                                        w11Var22.h = false;
                                        w11Var22.g = min;
                                        w11Var22.e = w11.m(min);
                                    } else if (min <= j3) {
                                        w11Var22.e = Math.max(w11Var22.e, w11Var22.b());
                                        StringBuilder o3 = wz8.o(j2, "edge ", ", anchor ");
                                        o3.append(min);
                                        o3.append(" inside the buffer, continuing at ");
                                        o3.append(w11Var22.e);
                                        l11Var22.a(o3.toString());
                                    } else {
                                        StringBuilder o4 = wz8.o(j2, "edge ", ", jumping to ");
                                        o4.append(min);
                                        l11Var22.a(o4.toString());
                                        w11Var22.e(true);
                                        int size2 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size2) {
                                            Object obj2 = arrayList.get(i4);
                                            i4++;
                                            w11Var22.f((r11) obj2);
                                        }
                                        arrayList.clear();
                                        w11Var22.h = false;
                                        w11Var22.g = min;
                                        w11Var22.e = w11.m(min);
                                    }
                                    w11Var22.w();
                                    return;
                                }
                                return;
                            default:
                                if (i22 == w11Var22.b) {
                                    w11Var22.s = false;
                                    if (w11Var22.c == 2 && j2 > 0) {
                                        w11Var22.j = j2;
                                        w11Var22.k = w11Var22.a.h();
                                        w11Var22.E();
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
