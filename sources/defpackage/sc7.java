package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class sc7 implements RequestDelegate {
    public final byte a;
    public final gg7 b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final long h;
    public final long i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final long o;
    public final int p;
    public final boolean q;
    public final int r;
    public final boolean s;
    public final boolean t;
    public final TLMethod u;

    public sc7(gg7 gg7Var, long j, int i, int i2, int i3, long j2, int i4, int i5, int i6, int i7, int i8, int i9, int i10, long j3, int i11, boolean z, int i12, boolean z2, boolean z3, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.h = j;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.i = j2;
        this.f = i4;
        this.g = i5;
        this.j = i6;
        this.k = i7;
        this.l = i8;
        this.m = i9;
        this.n = i10;
        this.o = j3;
        this.p = i11;
        this.q = z;
        this.r = i12;
        this.s = z2;
        this.t = z3;
        this.u = tLMethod;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        int i;
        int i2;
        byte b = this.a;
        TLMethod tLMethod = this.u;
        int i3 = this.d;
        switch (b) {
            case 0:
                wbe wbeVar = (wbe) tLMethod;
                gg7 gg7Var = this.b;
                int i4 = this.f;
                if (tLObject != null) {
                    pnd pndVar = (pnd) tLObject;
                    ArrayList<fac> arrayList = pndVar.messages;
                    long j = this.h;
                    gg7Var.u4(arrayList, j);
                    int size = pndVar.messages.size();
                    int i5 = this.c;
                    if (size > i5) {
                        pndVar.messages.remove(0);
                    }
                    int i6 = this.e;
                    if (i6 != 0 && !pndVar.messages.isEmpty()) {
                        i3 = ((fac) c50.g(1, pndVar.messages)).id;
                        int size2 = pndVar.messages.size() - 1;
                        while (true) {
                            if (size2 >= 0) {
                                fac facVar = pndVar.messages.get(size2);
                                if (facVar.date > i6) {
                                    i3 = facVar.id;
                                } else {
                                    size2--;
                                }
                            }
                        }
                    }
                    gg7Var.Z3(pndVar, pndVar.messages.size(), j, this.i, i5, i3, i6, false, i4, this.g, this.j, this.k, this.l, this.m, false, this.n, this.o, this.p, this.q, this.r, this.s, this.t, null);
                    return;
                }
                pm.h3(new l76(gg7Var, i4, wbeVar, jxbVar, (byte) 6));
                return;
            case 1:
                rbe rbeVar = (rbe) tLMethod;
                gg7 gg7Var2 = this.b;
                int i7 = this.j;
                if (tLObject != null) {
                    pnd pndVar2 = (pnd) tLObject;
                    int size3 = pndVar2.messages.size();
                    int i8 = this.c;
                    if (size3 > i8) {
                        pndVar2.messages.remove(0);
                    }
                    boolean isEmpty = pndVar2.messages.isEmpty();
                    int i9 = this.e;
                    int i10 = this.g;
                    if (!isEmpty) {
                        if (i9 != 0) {
                            int i11 = ((fac) c50.g(1, pndVar2.messages)).id;
                            int size4 = pndVar2.messages.size() - 1;
                            while (true) {
                                if (size4 >= 0) {
                                    fac facVar2 = pndVar2.messages.get(size4);
                                    if (facVar2.date > i9) {
                                        i3 = facVar2.id;
                                    } else {
                                        size4--;
                                    }
                                } else {
                                    i3 = i11;
                                }
                            }
                        } else {
                            int i12 = this.f;
                            if (i12 != 0 && i10 == 2 && i3 > 0) {
                                for (int size5 = pndVar2.messages.size() - 1; size5 >= 0; size5--) {
                                    fac facVar3 = pndVar2.messages.get(size5);
                                    int i13 = facVar3.id;
                                    if (i13 > i12 && !facVar3.out) {
                                        i2 = i3;
                                        i = i13;
                                        gg7Var2.Z3(pndVar2, pndVar2.messages.size(), this.h, this.i, i8, i2, i9, false, i7, i, this.k, this.l, this.m, i10, false, this.n, this.o, this.p, this.q, this.r, this.s, this.t, null);
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    i = 0;
                    i2 = i3;
                    gg7Var2.Z3(pndVar2, pndVar2.messages.size(), this.h, this.i, i8, i2, i9, false, i7, i, this.k, this.l, this.m, i10, false, this.n, this.o, this.p, this.q, this.r, this.s, this.t, null);
                    return;
                }
                pm.h3(new l76(gg7Var2, i7, rbeVar, jxbVar, (byte) 9));
                return;
            default:
                rae raeVar = (rae) tLMethod;
                gg7 gg7Var3 = this.b;
                int i14 = this.f;
                if (tLObject != null) {
                    pnd pndVar3 = (pnd) tLObject;
                    ArrayList<fac> arrayList2 = pndVar3.messages;
                    long j2 = this.h;
                    gg7Var3.u4(arrayList2, j2);
                    int size6 = pndVar3.messages.size();
                    int i15 = this.c;
                    if (size6 > i15) {
                        pndVar3.messages.remove(0);
                    }
                    int i16 = this.e;
                    if (i16 != 0 && !pndVar3.messages.isEmpty()) {
                        i3 = ((fac) c50.g(1, pndVar3.messages)).id;
                        int size7 = pndVar3.messages.size() - 1;
                        while (true) {
                            if (size7 >= 0) {
                                fac facVar4 = pndVar3.messages.get(size7);
                                if (facVar4.date > i16) {
                                    i3 = facVar4.id;
                                } else {
                                    size7--;
                                }
                            }
                        }
                    }
                    gg7Var3.Z3(pndVar3, pndVar3.messages.size(), j2, this.i, i15, i3, i16, false, i14, this.g, this.j, this.k, this.l, this.m, false, this.n, this.o, this.p, this.q, this.r, this.s, this.t, null);
                    return;
                }
                pm.h3(new l76(gg7Var3, i14, raeVar, jxbVar, (byte) 8));
                return;
        }
    }

    public sc7(gg7 gg7Var, int i, int i2, int i3, int i4, int i5, long j, long j2, int i6, int i7, int i8, int i9, int i10, long j3, int i11, boolean z, int i12, boolean z2, boolean z3, rbe rbeVar) {
        this.a = (byte) 1;
        this.b = gg7Var;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = j;
        this.i = j2;
        this.j = i6;
        this.k = i7;
        this.l = i8;
        this.m = i9;
        this.n = i10;
        this.o = j3;
        this.p = i11;
        this.q = z;
        this.r = i12;
        this.s = z2;
        this.t = z3;
        this.u = rbeVar;
    }
}
