package defpackage;

import java.util.ArrayList;
public final class a21 {
    public final byte a;
    public final u21 b;
    public final int c;

    public a21(u21 u21Var, int i, byte b) {
        this.a = b;
        this.b = u21Var;
        this.c = i;
    }

    public final void a(final long j) {
        switch (this.a) {
            case 0:
                final u21 u21Var = this.b;
                j21 j21Var = u21Var.a;
                final int i = this.c;
                j21Var.j(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        int i2 = i;
                        u21 u21Var2 = u21Var;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = u21Var2.P;
                                j21 j21Var2 = u21Var2.a;
                                if (i2 == u21Var2.b && u21Var2.c == 1) {
                                    if (j2 <= 0) {
                                        u21.d(u21Var2.m);
                                        u21Var2.m = j21Var2.j(new d21(u21Var2, (byte) 0), 1000L);
                                        return;
                                    }
                                    u21Var2.j = j2;
                                    u21Var2.k = j21Var2.h();
                                    long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(u21Var2.i * 1000, 1000L) + 3000)), j2 - 1000);
                                    if (min <= 0) {
                                        u21.d(u21Var2.m);
                                        u21Var2.m = j21Var2.j(new d21(u21Var2, (byte) 0), 1000L);
                                        return;
                                    }
                                    u21Var2.c = (byte) 2;
                                    long j3 = u21Var2.f;
                                    if (j3 < 0) {
                                        StringBuilder o = k09.o(j2, "edge ", ", starting at ");
                                        o.append(min);
                                        j21Var2.a(o.toString());
                                        u21Var2.g = min;
                                        u21Var2.e = u21.m(min);
                                    } else if (!u21Var2.F && j2 < j3 - 30000) {
                                        StringBuilder o2 = k09.o(j2, "edge ", " behind the buffer at ");
                                        o2.append(u21Var2.f);
                                        o2.append(": a new timeline, starting at ");
                                        o2.append(min);
                                        j21Var2.a(o2.toString());
                                        u21Var2.e(true);
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            u21Var2.f((p21) obj);
                                        }
                                        arrayList.clear();
                                        u21Var2.h = false;
                                        u21Var2.g = min;
                                        u21Var2.e = u21.m(min);
                                    } else if (min <= j3) {
                                        u21Var2.e = Math.max(u21Var2.e, u21Var2.b());
                                        StringBuilder o3 = k09.o(j2, "edge ", ", anchor ");
                                        o3.append(min);
                                        o3.append(" inside the buffer, continuing at ");
                                        o3.append(u21Var2.e);
                                        j21Var2.a(o3.toString());
                                    } else {
                                        StringBuilder o4 = k09.o(j2, "edge ", ", jumping to ");
                                        o4.append(min);
                                        j21Var2.a(o4.toString());
                                        u21Var2.e(true);
                                        int size2 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size2) {
                                            Object obj2 = arrayList.get(i4);
                                            i4++;
                                            u21Var2.f((p21) obj2);
                                        }
                                        arrayList.clear();
                                        u21Var2.h = false;
                                        u21Var2.g = min;
                                        u21Var2.e = u21.m(min);
                                    }
                                    u21Var2.w();
                                    return;
                                }
                                return;
                            default:
                                if (i2 == u21Var2.b) {
                                    u21Var2.s = false;
                                    if (u21Var2.c == 2 && j2 > 0) {
                                        u21Var2.j = j2;
                                        u21Var2.k = u21Var2.a.h();
                                        u21Var2.E();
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
                final u21 u21Var2 = this.b;
                j21 j21Var2 = u21Var2.a;
                final int i2 = this.c;
                j21Var2.j(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        int i22 = i2;
                        u21 u21Var22 = u21Var2;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = u21Var22.P;
                                j21 j21Var22 = u21Var22.a;
                                if (i22 == u21Var22.b && u21Var22.c == 1) {
                                    if (j2 <= 0) {
                                        u21.d(u21Var22.m);
                                        u21Var22.m = j21Var22.j(new d21(u21Var22, (byte) 0), 1000L);
                                        return;
                                    }
                                    u21Var22.j = j2;
                                    u21Var22.k = j21Var22.h();
                                    long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(u21Var22.i * 1000, 1000L) + 3000)), j2 - 1000);
                                    if (min <= 0) {
                                        u21.d(u21Var22.m);
                                        u21Var22.m = j21Var22.j(new d21(u21Var22, (byte) 0), 1000L);
                                        return;
                                    }
                                    u21Var22.c = (byte) 2;
                                    long j3 = u21Var22.f;
                                    if (j3 < 0) {
                                        StringBuilder o = k09.o(j2, "edge ", ", starting at ");
                                        o.append(min);
                                        j21Var22.a(o.toString());
                                        u21Var22.g = min;
                                        u21Var22.e = u21.m(min);
                                    } else if (!u21Var22.F && j2 < j3 - 30000) {
                                        StringBuilder o2 = k09.o(j2, "edge ", " behind the buffer at ");
                                        o2.append(u21Var22.f);
                                        o2.append(": a new timeline, starting at ");
                                        o2.append(min);
                                        j21Var22.a(o2.toString());
                                        u21Var22.e(true);
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (i3 < size) {
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            u21Var22.f((p21) obj);
                                        }
                                        arrayList.clear();
                                        u21Var22.h = false;
                                        u21Var22.g = min;
                                        u21Var22.e = u21.m(min);
                                    } else if (min <= j3) {
                                        u21Var22.e = Math.max(u21Var22.e, u21Var22.b());
                                        StringBuilder o3 = k09.o(j2, "edge ", ", anchor ");
                                        o3.append(min);
                                        o3.append(" inside the buffer, continuing at ");
                                        o3.append(u21Var22.e);
                                        j21Var22.a(o3.toString());
                                    } else {
                                        StringBuilder o4 = k09.o(j2, "edge ", ", jumping to ");
                                        o4.append(min);
                                        j21Var22.a(o4.toString());
                                        u21Var22.e(true);
                                        int size2 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size2) {
                                            Object obj2 = arrayList.get(i4);
                                            i4++;
                                            u21Var22.f((p21) obj2);
                                        }
                                        arrayList.clear();
                                        u21Var22.h = false;
                                        u21Var22.g = min;
                                        u21Var22.e = u21.m(min);
                                    }
                                    u21Var22.w();
                                    return;
                                }
                                return;
                            default:
                                if (i22 == u21Var22.b) {
                                    u21Var22.s = false;
                                    if (u21Var22.c == 2 && j2 > 0) {
                                        u21Var22.j = j2;
                                        u21Var22.k = u21Var22.a.h();
                                        u21Var22.E();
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
