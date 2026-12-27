package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Date;
public final class la {
    public static boolean i = true;
    public final byte a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public la(zl8 zl8Var) {
        this.a = (byte) 0;
        this.c = new re(30, (byte) 10);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.b = 0;
        boolean z = a41.a;
        this.f = new ArrayList();
        this.g = zl8Var;
        this.h = new bl3(this, (byte) 24);
    }

    public final boolean a(int i2) {
        ArrayList arrayList = (ArrayList) this.e;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ka kaVar = (ka) arrayList.get(i3);
            byte b = kaVar.a;
            if (b == 8) {
                if (f(kaVar.d, i3 + 1) == i2) {
                    return true;
                }
            } else {
                if (b == 1) {
                    int i4 = kaVar.b;
                    int i5 = kaVar.d + i4;
                    while (i4 < i5) {
                        if (f(i4, i3 + 1) == i2) {
                            return true;
                        }
                        i4++;
                    }
                    continue;
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((zl8) this.g).C((ka) arrayList.get(i2));
        }
        l(arrayList);
        this.b = 0;
    }

    public final void c() {
        zl8 zl8Var = (zl8) this.g;
        b();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ka kaVar = (ka) arrayList.get(i2);
            byte b = kaVar.a;
            if (b != 1) {
                if (b != 2) {
                    if (b != 4) {
                        if (b == 8) {
                            zl8Var.C(kaVar);
                            zl8Var.H(kaVar.b, kaVar.d);
                        }
                    } else {
                        zl8Var.C(kaVar);
                        zl8Var.E(kaVar.b, kaVar.d, kaVar.c);
                    }
                } else {
                    zl8Var.C(kaVar);
                    int i3 = kaVar.b;
                    int i4 = kaVar.d;
                    RecyclerView recyclerView = (RecyclerView) zl8Var.b;
                    recyclerView.j0(i3, i4, true);
                    recyclerView.B0 = true;
                    recyclerView.y0.c += i4;
                }
            } else {
                zl8Var.C(kaVar);
                zl8Var.F(kaVar.b, kaVar.d);
            }
        }
        l(arrayList);
        this.b = 0;
    }

    public final void d(ka kaVar) {
        int i2;
        re reVar = (re) this.c;
        byte b = kaVar.a;
        if (b != 1 && b != 8) {
            int n = n(kaVar.b, b);
            int i3 = kaVar.b;
            byte b2 = kaVar.a;
            if (b2 != 2) {
                if (b2 == 4) {
                    i2 = 1;
                } else {
                    po6.i(kaVar, "op should be remove or update.");
                    return;
                }
            } else {
                i2 = 0;
            }
            int i4 = 1;
            for (int i5 = 1; i5 < kaVar.d; i5++) {
                int n2 = n((i2 * i5) + kaVar.b, kaVar.a);
                byte b3 = kaVar.a;
                if (b3 == 2 ? n2 == n : !(b3 != 4 || n2 != n + 1)) {
                    i4++;
                } else {
                    ka i6 = i(kaVar.c, b3, n, i4);
                    e(i6, i3);
                    i6.c = null;
                    reVar.x0(i6);
                    if (kaVar.a == 4) {
                        i3 += i4;
                    }
                    i4 = 1;
                    n = n2;
                }
            }
            Object obj = kaVar.c;
            kaVar.c = null;
            reVar.x0(kaVar);
            if (i4 > 0) {
                ka i7 = i(obj, kaVar.a, n, i4);
                e(i7, i3);
                i7.c = null;
                reVar.x0(i7);
                return;
            }
            return;
        }
        po6.j("should not dispatch add or move for pre layout");
    }

    public final void e(ka kaVar, int i2) {
        zl8 zl8Var = (zl8) this.g;
        zl8Var.C(kaVar);
        byte b = kaVar.a;
        if (b != 2) {
            if (b == 4) {
                zl8Var.E(i2, kaVar.d, kaVar.c);
                return;
            } else {
                po6.j("only remove and update ops can be dispatched in first pass");
                return;
            }
        }
        int i3 = kaVar.d;
        RecyclerView recyclerView = (RecyclerView) zl8Var.b;
        recyclerView.j0(i2, i3, true);
        recyclerView.B0 = true;
        recyclerView.y0.c += i3;
    }

    public final int f(int i2, int i3) {
        ArrayList arrayList = (ArrayList) this.e;
        int size = arrayList.size();
        while (i3 < size) {
            ka kaVar = (ka) arrayList.get(i3);
            byte b = kaVar.a;
            int i4 = kaVar.b;
            if (b == 8) {
                if (i4 == i2) {
                    i2 = kaVar.d;
                } else {
                    if (i4 < i2) {
                        i2--;
                    }
                    if (kaVar.d <= i2) {
                        i2++;
                    }
                }
            } else if (i4 > i2) {
                continue;
            } else if (b == 2) {
                int i5 = kaVar.d;
                if (i2 < i4 + i5) {
                    return -1;
                }
                i2 -= i5;
            } else if (b == 1) {
                i2 += kaVar.d;
            }
            i3++;
        }
        return i2;
    }

    public final boolean g() {
        if (((ArrayList) this.d).size() > 0) {
            return true;
        }
        return false;
    }

    public final void h(String str) {
        int i2;
        ArrayList arrayList = (ArrayList) this.f;
        while (true) {
            if (arrayList.size() <= 5) {
                break;
            }
            arrayList.remove(0);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(new Date().toString());
        sb.append("  ");
        sb.append(str);
        sb.append("\n");
        StackTraceElement[] stackTrace = new Exception().getStackTrace();
        int i3 = 0;
        for (i2 = 0; i2 < stackTrace.length && i3 < 5; i2++) {
            String stackTraceElement = stackTrace[i2].toString();
            if (!stackTraceElement.startsWith("androidx.recyclerview.widget.") || i3 != 0) {
                sb.append("\n");
                sb.append(stackTraceElement);
                sb.append("\n");
                i3++;
            }
        }
        arrayList.add(sb.toString());
    }

    public final ka i(Object obj, int i2, int i3, int i4) {
        ka kaVar = (ka) ((re) this.c).a0();
        if (kaVar == null) {
            ?? obj2 = new Object();
            obj2.a = i2;
            obj2.b = i3;
            obj2.d = i4;
            obj2.c = obj;
            return obj2;
        }
        kaVar.a = i2;
        kaVar.b = i3;
        kaVar.d = i4;
        kaVar.c = obj;
        return kaVar;
    }

    public final void j(ka kaVar) {
        zl8 zl8Var = (zl8) this.g;
        ((ArrayList) this.e).add(kaVar);
        byte b = kaVar.a;
        if (b != 1) {
            if (b != 2) {
                if (b != 4) {
                    if (b == 8) {
                        zl8Var.H(kaVar.b, kaVar.d);
                        return;
                    } else {
                        po6.i(kaVar, "Unknown update op type for ");
                        return;
                    }
                }
                zl8Var.E(kaVar.b, kaVar.d, kaVar.c);
                return;
            }
            int i2 = kaVar.b;
            int i3 = kaVar.d;
            RecyclerView recyclerView = (RecyclerView) zl8Var.b;
            recyclerView.j0(i2, i3, false);
            recyclerView.B0 = true;
            return;
        }
        zl8Var.F(kaVar.b, kaVar.d);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la.k():void");
    }

    public final void l(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ka kaVar = (ka) arrayList.get(i2);
            kaVar.c = null;
            ((re) this.c).x0(kaVar);
        }
        arrayList.clear();
    }

    public final java.lang.String m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la.m():java.lang.String");
    }

    public final int n(int i2, int i3) {
        int i4;
        int i5;
        re reVar = (re) this.c;
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ka kaVar = (ka) arrayList.get(size);
            byte b = kaVar.a;
            int i6 = kaVar.b;
            if (b == 8) {
                int i7 = kaVar.d;
                if (i6 < i7) {
                    i5 = i7;
                    i4 = i6;
                } else {
                    i4 = i7;
                    i5 = i6;
                }
                if (i2 >= i4 && i2 <= i5) {
                    if (i4 == i6) {
                        if (i3 == 1) {
                            kaVar.d = i7 + 1;
                        } else if (i3 == 2) {
                            kaVar.d = i7 - 1;
                        }
                        i2++;
                    } else {
                        if (i3 == 1) {
                            kaVar.b = i6 + 1;
                        } else if (i3 == 2) {
                            kaVar.b = i6 - 1;
                        }
                        i2--;
                    }
                } else if (i2 < i6) {
                    if (i3 == 1) {
                        kaVar.b = i6 + 1;
                        kaVar.d = i7 + 1;
                    } else if (i3 == 2) {
                        kaVar.b = i6 - 1;
                        kaVar.d = i7 - 1;
                    }
                }
            } else if (i6 <= i2) {
                if (b == 1) {
                    i2 -= kaVar.d;
                } else if (b == 2) {
                    i2 += kaVar.d;
                }
            } else if (i3 == 1) {
                kaVar.b = i6 + 1;
            } else if (i3 == 2) {
                kaVar.b = i6 - 1;
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ka kaVar2 = (ka) arrayList.get(size2);
            byte b2 = kaVar2.a;
            int i8 = kaVar2.d;
            if (b2 == 8) {
                if (i8 == kaVar2.b || i8 < 0) {
                    arrayList.remove(size2);
                    kaVar2.c = null;
                    reVar.x0(kaVar2);
                }
            } else if (i8 <= 0) {
                arrayList.remove(size2);
                kaVar2.c = null;
                reVar.x0(kaVar2);
            }
        }
        return i2;
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                rwb rwbVar = rwb.e;
                return m();
            default:
                return super.toString();
        }
    }

    public la(byte b) {
        this.a = b;
    }

    public la() {
        this.a = (byte) 3;
        this.c = new Object();
        this.d = new Object();
        this.b = Integer.MIN_VALUE;
    }
}
