package defpackage;

import java.util.ArrayList;
public final class h01 {
    public final byte a;
    public final b11 b;
    public final int c;

    public h01(b11 b11Var, int i, byte b) {
        this.a = b;
        this.b = b11Var;
        this.c = i;
    }

    public final void a(final long j) {
        switch (this.a) {
            case 0:
                final b11 b11Var = this.b;
                q01 q01Var = b11Var.a;
                final int i = this.c;
                q01Var.j(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        int i2 = i;
                        b11 b11Var2 = b11Var;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = b11Var2.P;
                                q01 q01Var2 = b11Var2.a;
                                if (i2 == b11Var2.b && b11Var2.c == 1) {
                                    if (j2 <= 0) {
                                        b11.d(b11Var2.m);
                                        b11Var2.m = q01Var2.j(new k01(b11Var2, (byte) 0), 1000L);
                                        return;
                                    }
                                    b11Var2.j = j2;
                                    b11Var2.k = q01Var2.h();
                                    long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(b11Var2.i * 1000, 1000L) + 3000)), j2 - 1000);
                                    if (min <= 0) {
                                        b11.d(b11Var2.m);
                                        b11Var2.m = q01Var2.j(new k01(b11Var2, (byte) 0), 1000L);
                                        return;
                                    }
                                    b11Var2.c = (byte) 2;
                                    long j3 = b11Var2.f;
                                    if (j3 < 0) {
                                        StringBuilder o = er8.o(j2, "edge ", ", starting at ");
                                        o.append(min);
                                        q01Var2.a(o.toString());
                                        b11Var2.g = min;
                                        b11Var2.e = b11.m(min);
                                    } else if (!b11Var2.F && j2 < j3 - 30000) {
                                        StringBuilder o2 = er8.o(j2, "edge ", " behind the buffer at ");
                                        o2.append(b11Var2.f);
                                        o2.append(": a new timeline, starting at ");
                                        o2.append(min);
                                        q01Var2.a(o2.toString());
                                        b11Var2.e(true);
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            b11Var2.f((w01) obj);
                                        }
                                        arrayList.clear();
                                        b11Var2.h = false;
                                        b11Var2.g = min;
                                        b11Var2.e = b11.m(min);
                                    } else if (min <= j3) {
                                        b11Var2.e = Math.max(b11Var2.e, b11Var2.b());
                                        StringBuilder o3 = er8.o(j2, "edge ", ", anchor ");
                                        o3.append(min);
                                        o3.append(" inside the buffer, continuing at ");
                                        o3.append(b11Var2.e);
                                        q01Var2.a(o3.toString());
                                    } else {
                                        StringBuilder o4 = er8.o(j2, "edge ", ", jumping to ");
                                        o4.append(min);
                                        q01Var2.a(o4.toString());
                                        b11Var2.e(true);
                                        int size2 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size2) {
                                            Object obj2 = arrayList.get(i4);
                                            i4++;
                                            b11Var2.f((w01) obj2);
                                        }
                                        arrayList.clear();
                                        b11Var2.h = false;
                                        b11Var2.g = min;
                                        b11Var2.e = b11.m(min);
                                    }
                                    b11Var2.w();
                                    return;
                                }
                                return;
                            default:
                                if (i2 == b11Var2.b) {
                                    b11Var2.s = false;
                                    if (b11Var2.c == 2 && j2 > 0) {
                                        b11Var2.j = j2;
                                        b11Var2.k = b11Var2.a.h();
                                        b11Var2.E();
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
                final b11 b11Var2 = this.b;
                q01 q01Var2 = b11Var2.a;
                final int i2 = this.c;
                q01Var2.j(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        int i22 = i2;
                        b11 b11Var22 = b11Var2;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = b11Var22.P;
                                q01 q01Var22 = b11Var22.a;
                                if (i22 == b11Var22.b && b11Var22.c == 1) {
                                    if (j2 <= 0) {
                                        b11.d(b11Var22.m);
                                        b11Var22.m = q01Var22.j(new k01(b11Var22, (byte) 0), 1000L);
                                        return;
                                    }
                                    b11Var22.j = j2;
                                    b11Var22.k = q01Var22.h();
                                    long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(b11Var22.i * 1000, 1000L) + 3000)), j2 - 1000);
                                    if (min <= 0) {
                                        b11.d(b11Var22.m);
                                        b11Var22.m = q01Var22.j(new k01(b11Var22, (byte) 0), 1000L);
                                        return;
                                    }
                                    b11Var22.c = (byte) 2;
                                    long j3 = b11Var22.f;
                                    if (j3 < 0) {
                                        StringBuilder o = er8.o(j2, "edge ", ", starting at ");
                                        o.append(min);
                                        q01Var22.a(o.toString());
                                        b11Var22.g = min;
                                        b11Var22.e = b11.m(min);
                                    } else if (!b11Var22.F && j2 < j3 - 30000) {
                                        StringBuilder o2 = er8.o(j2, "edge ", " behind the buffer at ");
                                        o2.append(b11Var22.f);
                                        o2.append(": a new timeline, starting at ");
                                        o2.append(min);
                                        q01Var22.a(o2.toString());
                                        b11Var22.e(true);
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            b11Var22.f((w01) obj);
                                        }
                                        arrayList.clear();
                                        b11Var22.h = false;
                                        b11Var22.g = min;
                                        b11Var22.e = b11.m(min);
                                    } else if (min <= j3) {
                                        b11Var22.e = Math.max(b11Var22.e, b11Var22.b());
                                        StringBuilder o3 = er8.o(j2, "edge ", ", anchor ");
                                        o3.append(min);
                                        o3.append(" inside the buffer, continuing at ");
                                        o3.append(b11Var22.e);
                                        q01Var22.a(o3.toString());
                                    } else {
                                        StringBuilder o4 = er8.o(j2, "edge ", ", jumping to ");
                                        o4.append(min);
                                        q01Var22.a(o4.toString());
                                        b11Var22.e(true);
                                        int size2 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size2) {
                                            Object obj2 = arrayList.get(i4);
                                            i4++;
                                            b11Var22.f((w01) obj2);
                                        }
                                        arrayList.clear();
                                        b11Var22.h = false;
                                        b11Var22.g = min;
                                        b11Var22.e = b11.m(min);
                                    }
                                    b11Var22.w();
                                    return;
                                }
                                return;
                            default:
                                if (i22 == b11Var22.b) {
                                    b11Var22.s = false;
                                    if (b11Var22.c == 2 && j2 > 0) {
                                        b11Var22.j = j2;
                                        b11Var22.k = b11Var22.a.h();
                                        b11Var22.E();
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
