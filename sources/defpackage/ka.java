package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Date;
public final class ka {
    public static boolean i = true;
    public final byte a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public ka(fu8 fu8Var) {
        this.a = (byte) 0;
        this.c = new pd(30, (byte) 11);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.b = 0;
        boolean z = o21.a;
        this.f = new ArrayList();
        this.g = fu8Var;
        this.h = new fj4(this, (byte) 22);
    }

    public final boolean a(int i2) {
        ArrayList arrayList = (ArrayList) this.e;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ja jaVar = (ja) arrayList.get(i3);
            byte b = jaVar.a;
            if (b == 8) {
                if (f(jaVar.d, i3 + 1) == i2) {
                    return true;
                }
            } else {
                if (b == 1) {
                    int i4 = jaVar.b;
                    int i5 = jaVar.d + i4;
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
            ((fu8) this.g).o2((ja) arrayList.get(i2));
        }
        l(arrayList);
        this.b = 0;
    }

    public final void c() {
        fu8 fu8Var = (fu8) this.g;
        b();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ja jaVar = (ja) arrayList.get(i2);
            byte b = jaVar.a;
            if (b != 1) {
                if (b != 2) {
                    if (b != 4) {
                        if (b == 8) {
                            fu8Var.o2(jaVar);
                            fu8Var.r2(jaVar.b, jaVar.d);
                        }
                    } else {
                        fu8Var.o2(jaVar);
                        fu8Var.p2(jaVar.b, jaVar.d, jaVar.c);
                    }
                } else {
                    fu8Var.o2(jaVar);
                    int i3 = jaVar.b;
                    int i4 = jaVar.d;
                    RecyclerView recyclerView = (RecyclerView) fu8Var.b;
                    recyclerView.h0(i3, i4, true);
                    recyclerView.y0 = true;
                    recyclerView.v0.c += i4;
                }
            } else {
                fu8Var.o2(jaVar);
                fu8Var.q2(jaVar.b, jaVar.d);
            }
        }
        l(arrayList);
        this.b = 0;
    }

    public final void d(ja jaVar) {
        int i2;
        pd pdVar = (pd) this.c;
        byte b = jaVar.a;
        if (b != 1 && b != 8) {
            int n = n(jaVar.b, b);
            int i3 = jaVar.b;
            byte b2 = jaVar.a;
            if (b2 != 2) {
                if (b2 == 4) {
                    i2 = 1;
                } else {
                    ih6.h(jaVar, "op should be remove or update.");
                    return;
                }
            } else {
                i2 = 0;
            }
            int i4 = 1;
            for (int i5 = 1; i5 < jaVar.d; i5++) {
                int n2 = n((i2 * i5) + jaVar.b, jaVar.a);
                byte b3 = jaVar.a;
                if (b3 == 2 ? n2 == n : !(b3 != 4 || n2 != n + 1)) {
                    i4++;
                } else {
                    ja i6 = i(jaVar.c, b3, n, i4);
                    e(i6, i3);
                    i6.c = null;
                    pdVar.r0(i6);
                    if (jaVar.a == 4) {
                        i3 += i4;
                    }
                    i4 = 1;
                    n = n2;
                }
            }
            Object obj = jaVar.c;
            jaVar.c = null;
            pdVar.r0(jaVar);
            if (i4 > 0) {
                ja i7 = i(obj, jaVar.a, n, i4);
                e(i7, i3);
                i7.c = null;
                pdVar.r0(i7);
                return;
            }
            return;
        }
        ih6.i("should not dispatch add or move for pre layout");
    }

    public final void e(ja jaVar, int i2) {
        fu8 fu8Var = (fu8) this.g;
        fu8Var.o2(jaVar);
        byte b = jaVar.a;
        if (b != 2) {
            if (b == 4) {
                fu8Var.p2(i2, jaVar.d, jaVar.c);
                return;
            } else {
                ih6.i("only remove and update ops can be dispatched in first pass");
                return;
            }
        }
        int i3 = jaVar.d;
        RecyclerView recyclerView = (RecyclerView) fu8Var.b;
        recyclerView.h0(i2, i3, true);
        recyclerView.y0 = true;
        recyclerView.v0.c += i3;
    }

    public final int f(int i2, int i3) {
        ArrayList arrayList = (ArrayList) this.e;
        int size = arrayList.size();
        while (i3 < size) {
            ja jaVar = (ja) arrayList.get(i3);
            byte b = jaVar.a;
            int i4 = jaVar.b;
            if (b == 8) {
                if (i4 == i2) {
                    i2 = jaVar.d;
                } else {
                    if (i4 < i2) {
                        i2--;
                    }
                    if (jaVar.d <= i2) {
                        i2++;
                    }
                }
            } else if (i4 > i2) {
                continue;
            } else if (b == 2) {
                int i5 = jaVar.d;
                if (i2 < i4 + i5) {
                    return -1;
                }
                i2 -= i5;
            } else if (b == 1) {
                i2 += jaVar.d;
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

    public final ja i(Object obj, int i2, int i3, int i4) {
        ja jaVar = (ja) ((pd) this.c).V();
        if (jaVar == null) {
            ?? obj2 = new Object();
            obj2.a = i2;
            obj2.b = i3;
            obj2.d = i4;
            obj2.c = obj;
            return obj2;
        }
        jaVar.a = i2;
        jaVar.b = i3;
        jaVar.d = i4;
        jaVar.c = obj;
        return jaVar;
    }

    public final void j(ja jaVar) {
        fu8 fu8Var = (fu8) this.g;
        ((ArrayList) this.e).add(jaVar);
        byte b = jaVar.a;
        if (b != 1) {
            if (b != 2) {
                if (b != 4) {
                    if (b == 8) {
                        fu8Var.r2(jaVar.b, jaVar.d);
                        return;
                    } else {
                        ih6.h(jaVar, "Unknown update op type for ");
                        return;
                    }
                }
                fu8Var.p2(jaVar.b, jaVar.d, jaVar.c);
                return;
            }
            int i2 = jaVar.b;
            int i3 = jaVar.d;
            RecyclerView recyclerView = (RecyclerView) fu8Var.b;
            recyclerView.h0(i2, i3, false);
            recyclerView.y0 = true;
            return;
        }
        fu8Var.q2(jaVar.b, jaVar.d);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ka.k():void");
    }

    public final void l(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ja jaVar = (ja) arrayList.get(i2);
            jaVar.c = null;
            ((pd) this.c).r0(jaVar);
        }
        arrayList.clear();
    }

    public final java.lang.String m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ka.m():java.lang.String");
    }

    public final int n(int i2, int i3) {
        int i4;
        int i5;
        pd pdVar = (pd) this.c;
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ja jaVar = (ja) arrayList.get(size);
            byte b = jaVar.a;
            int i6 = jaVar.b;
            if (b == 8) {
                int i7 = jaVar.d;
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
                            jaVar.d = i7 + 1;
                        } else if (i3 == 2) {
                            jaVar.d = i7 - 1;
                        }
                        i2++;
                    } else {
                        if (i3 == 1) {
                            jaVar.b = i6 + 1;
                        } else if (i3 == 2) {
                            jaVar.b = i6 - 1;
                        }
                        i2--;
                    }
                } else if (i2 < i6) {
                    if (i3 == 1) {
                        jaVar.b = i6 + 1;
                        jaVar.d = i7 + 1;
                    } else if (i3 == 2) {
                        jaVar.b = i6 - 1;
                        jaVar.d = i7 - 1;
                    }
                }
            } else if (i6 <= i2) {
                if (b == 1) {
                    i2 -= jaVar.d;
                } else if (b == 2) {
                    i2 += jaVar.d;
                }
            } else if (i3 == 1) {
                jaVar.b = i6 + 1;
            } else if (i3 == 2) {
                jaVar.b = i6 - 1;
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ja jaVar2 = (ja) arrayList.get(size2);
            byte b2 = jaVar2.a;
            int i8 = jaVar2.d;
            if (b2 == 8) {
                if (i8 == jaVar2.b || i8 < 0) {
                    arrayList.remove(size2);
                    jaVar2.c = null;
                    pdVar.r0(jaVar2);
                }
            } else if (i8 <= 0) {
                arrayList.remove(size2);
                jaVar2.c = null;
                pdVar.r0(jaVar2);
            }
        }
        return i2;
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                hlb hlbVar = hlb.e;
                return m();
            default:
                return super.toString();
        }
    }

    public ka(byte b) {
        this.a = b;
    }

    public ka() {
        this.a = (byte) 3;
        this.c = new Object();
        this.d = new Object();
        this.b = Integer.MIN_VALUE;
    }
}
