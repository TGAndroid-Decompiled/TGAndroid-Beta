package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Date;
public final class ja {
    public static boolean i = true;
    public final byte a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public ja(q19 q19Var) {
        this.a = (byte) 0;
        this.c = new ne(30, (byte) 11);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.b = 0;
        boolean z = y21.a;
        this.f = new ArrayList();
        this.g = q19Var;
        this.h = new p77(this, (byte) 3);
    }

    public final boolean a(int i2) {
        ArrayList arrayList = (ArrayList) this.e;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ia iaVar = (ia) arrayList.get(i3);
            byte b = iaVar.a;
            if (b == 8) {
                if (f(iaVar.d, i3 + 1) == i2) {
                    return true;
                }
            } else {
                if (b == 1) {
                    int i4 = iaVar.b;
                    int i5 = iaVar.d + i4;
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
            ((q19) this.g).x0((ia) arrayList.get(i2));
        }
        l(arrayList);
        this.b = 0;
    }

    public final void c() {
        q19 q19Var = (q19) this.g;
        b();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ia iaVar = (ia) arrayList.get(i2);
            byte b = iaVar.a;
            if (b != 1) {
                if (b != 2) {
                    if (b != 4) {
                        if (b == 8) {
                            q19Var.x0(iaVar);
                            q19Var.G0(iaVar.b, iaVar.d);
                        }
                    } else {
                        q19Var.x0(iaVar);
                        q19Var.B0(iaVar.b, iaVar.d, iaVar.c);
                    }
                } else {
                    q19Var.x0(iaVar);
                    int i3 = iaVar.b;
                    int i4 = iaVar.d;
                    RecyclerView recyclerView = (RecyclerView) q19Var.b;
                    recyclerView.j0(i3, i4, true);
                    recyclerView.B0 = true;
                    recyclerView.y0.c += i4;
                }
            } else {
                q19Var.x0(iaVar);
                q19Var.C0(iaVar.b, iaVar.d);
            }
        }
        l(arrayList);
        this.b = 0;
    }

    public final void d(ia iaVar) {
        int i2;
        ne neVar = (ne) this.c;
        byte b = iaVar.a;
        if (b != 1 && b != 8) {
            int n = n(iaVar.b, b);
            int i3 = iaVar.b;
            byte b2 = iaVar.a;
            if (b2 != 2) {
                if (b2 == 4) {
                    i2 = 1;
                } else {
                    ji6.j(iaVar, "op should be remove or update.");
                    return;
                }
            } else {
                i2 = 0;
            }
            int i4 = 1;
            for (int i5 = 1; i5 < iaVar.d; i5++) {
                int n2 = n((i2 * i5) + iaVar.b, iaVar.a);
                byte b3 = iaVar.a;
                if (b3 == 2 ? n2 == n : !(b3 != 4 || n2 != n + 1)) {
                    i4++;
                } else {
                    ia i6 = i(iaVar.c, b3, n, i4);
                    e(i6, i3);
                    i6.c = null;
                    neVar.T(i6);
                    if (iaVar.a == 4) {
                        i3 += i4;
                    }
                    i4 = 1;
                    n = n2;
                }
            }
            Object obj = iaVar.c;
            iaVar.c = null;
            neVar.T(iaVar);
            if (i4 > 0) {
                ia i7 = i(obj, iaVar.a, n, i4);
                e(i7, i3);
                i7.c = null;
                neVar.T(i7);
                return;
            }
            return;
        }
        ji6.l("should not dispatch add or move for pre layout");
    }

    public final void e(ia iaVar, int i2) {
        q19 q19Var = (q19) this.g;
        q19Var.x0(iaVar);
        byte b = iaVar.a;
        if (b != 2) {
            if (b == 4) {
                q19Var.B0(i2, iaVar.d, iaVar.c);
                return;
            } else {
                ji6.l("only remove and update ops can be dispatched in first pass");
                return;
            }
        }
        int i3 = iaVar.d;
        RecyclerView recyclerView = (RecyclerView) q19Var.b;
        recyclerView.j0(i2, i3, true);
        recyclerView.B0 = true;
        recyclerView.y0.c += i3;
    }

    public final int f(int i2, int i3) {
        ArrayList arrayList = (ArrayList) this.e;
        int size = arrayList.size();
        while (i3 < size) {
            ia iaVar = (ia) arrayList.get(i3);
            byte b = iaVar.a;
            int i4 = iaVar.b;
            if (b == 8) {
                if (i4 == i2) {
                    i2 = iaVar.d;
                } else {
                    if (i4 < i2) {
                        i2--;
                    }
                    if (iaVar.d <= i2) {
                        i2++;
                    }
                }
            } else if (i4 > i2) {
                continue;
            } else if (b == 2) {
                int i5 = iaVar.d;
                if (i2 < i4 + i5) {
                    return -1;
                }
                i2 -= i5;
            } else if (b == 1) {
                i2 += iaVar.d;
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

    public final ia i(Object obj, int i2, int i3, int i4) {
        ia iaVar = (ia) ((ne) this.c).c();
        if (iaVar == null) {
            ?? obj2 = new Object();
            obj2.a = i2;
            obj2.b = i3;
            obj2.d = i4;
            obj2.c = obj;
            return obj2;
        }
        iaVar.a = i2;
        iaVar.b = i3;
        iaVar.d = i4;
        iaVar.c = obj;
        return iaVar;
    }

    public final void j(ia iaVar) {
        q19 q19Var = (q19) this.g;
        ((ArrayList) this.e).add(iaVar);
        byte b = iaVar.a;
        if (b != 1) {
            if (b != 2) {
                if (b != 4) {
                    if (b == 8) {
                        q19Var.G0(iaVar.b, iaVar.d);
                        return;
                    } else {
                        ji6.j(iaVar, "Unknown update op type for ");
                        return;
                    }
                }
                q19Var.B0(iaVar.b, iaVar.d, iaVar.c);
                return;
            }
            int i2 = iaVar.b;
            int i3 = iaVar.d;
            RecyclerView recyclerView = (RecyclerView) q19Var.b;
            recyclerView.j0(i2, i3, false);
            recyclerView.B0 = true;
            return;
        }
        q19Var.C0(iaVar.b, iaVar.d);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ja.k():void");
    }

    public final void l(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ia iaVar = (ia) arrayList.get(i2);
            iaVar.c = null;
            ((ne) this.c).T(iaVar);
        }
        arrayList.clear();
    }

    public final java.lang.String m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ja.m():java.lang.String");
    }

    public final int n(int i2, int i3) {
        int i4;
        int i5;
        ne neVar = (ne) this.c;
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ia iaVar = (ia) arrayList.get(size);
            byte b = iaVar.a;
            int i6 = iaVar.b;
            if (b == 8) {
                int i7 = iaVar.d;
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
                            iaVar.d = i7 + 1;
                        } else if (i3 == 2) {
                            iaVar.d = i7 - 1;
                        }
                        i2++;
                    } else {
                        if (i3 == 1) {
                            iaVar.b = i6 + 1;
                        } else if (i3 == 2) {
                            iaVar.b = i6 - 1;
                        }
                        i2--;
                    }
                } else if (i2 < i6) {
                    if (i3 == 1) {
                        iaVar.b = i6 + 1;
                        iaVar.d = i7 + 1;
                    } else if (i3 == 2) {
                        iaVar.b = i6 - 1;
                        iaVar.d = i7 - 1;
                    }
                }
            } else if (i6 <= i2) {
                if (b == 1) {
                    i2 -= iaVar.d;
                } else if (b == 2) {
                    i2 += iaVar.d;
                }
            } else if (i3 == 1) {
                iaVar.b = i6 + 1;
            } else if (i3 == 2) {
                iaVar.b = i6 - 1;
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ia iaVar2 = (ia) arrayList.get(size2);
            byte b2 = iaVar2.a;
            int i8 = iaVar2.d;
            if (b2 == 8) {
                if (i8 == iaVar2.b || i8 < 0) {
                    arrayList.remove(size2);
                    iaVar2.c = null;
                    neVar.T(iaVar2);
                }
            } else if (i8 <= 0) {
                arrayList.remove(size2);
                iaVar2.c = null;
                neVar.T(iaVar2);
            }
        }
        return i2;
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                dlb dlbVar = dlb.e;
                return m();
            default:
                return super.toString();
        }
    }

    public ja(byte b) {
        this.a = b;
    }

    public ja() {
        this.a = (byte) 3;
        this.c = new Object();
        this.d = new Object();
        this.b = Integer.MIN_VALUE;
    }
}
