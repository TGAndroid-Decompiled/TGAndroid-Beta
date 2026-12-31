package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class c69 {
    public static volatile c69[] g = new c69[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public c69(int i) {
        this.a = i;
    }

    public static c69 f(int i) {
        c69 c69Var;
        c69 c69Var2 = g[i];
        if (c69Var2 == null) {
            synchronized (h[i]) {
                c69Var = g[i];
                if (c69Var == null) {
                    c69[] c69VarArr = g;
                    c69 c69Var3 = new c69(i);
                    c69VarArr[i] = c69Var3;
                    c69Var = c69Var3;
                }
            }
            return c69Var;
        }
        return c69Var2;
    }

    public static boolean g(String str) {
        if (!"hello".equalsIgnoreCase(str) && !"away".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public final void a(String str) {
        b69 b69Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                b69Var = (b69) obj;
                if (TextUtils.equals(str, b69Var.b)) {
                    break;
                }
            } else {
                b69Var = null;
                break;
            }
        }
        if (b69Var != null) {
            arrayList.remove(b69Var);
            ws7.f(this.a).k(ws7.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final b69 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b69 b69Var = (b69) obj;
            if (b69Var.a == j) {
                return b69Var;
            }
        }
        return null;
    }

    public final b69 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b69 b69Var = (b69) obj;
            if (TextUtils.equals(str, b69Var.b)) {
                return b69Var;
            }
        }
        return null;
    }

    public final ArrayList e() {
        ArrayList arrayList = this.d;
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i < arrayList2.size()) {
                if (!g(((b69) arrayList2.get(i)).b)) {
                    arrayList.add((b69) arrayList2.get(i));
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public final void h() {
        i(null, true);
    }

    public final void i(java.lang.Runnable r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c69.i(java.lang.Runnable, boolean):void");
    }

    public final boolean j(final a2d a2dVar, String str, int i) {
        if (a2dVar instanceof e6d) {
            b(new l76(this, ((e6d) a2dVar).message, str, i, (byte) 24));
            return true;
        } else if (a2dVar instanceof d6d) {
            b(new Runnable(this) {
                public final c69 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    b69 b69Var;
                    byte b = r3;
                    c69 c69Var = this.b;
                    a2d a2dVar2 = a2dVar;
                    switch (b) {
                        case 0:
                            int i3 = c69Var.a;
                            b69 c = c69Var.c(((m3d) a2dVar2).shortcut_id);
                            if (c != null) {
                                c69Var.b.remove(c);
                                c69Var.a(c.b);
                                int i4 = c.a;
                                wi7 c0 = wi7.c0(i3);
                                c0.a.b(new mg7(c0, i4, (byte) 5));
                                c69Var.l();
                                ws7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            c69 c69Var2 = this.b;
                            int i5 = c69Var2.a;
                            n3d n3dVar = (n3d) a2dVar2;
                            b69 c2 = c69Var2.c(n3dVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - n3dVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    c69Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = n3dVar.messages;
                                z77 z77Var = c2.e;
                                if (z77Var != null) {
                                    i2 = z77Var.j1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    c69Var2.l();
                                    ws7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = zhf.h(i5).e();
                                wi7 c02 = wi7.c0(i5);
                                c02.a.b(new a69(c69Var2, c02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<pqc> arrayList2 = ((d6d) a2dVar2).quick_replies;
                            ArrayList arrayList3 = c69Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                pqc pqcVar = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((b69) arrayList4.get(i7)).a == pqcVar.shortcut_id) {
                                            b69Var = (b69) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        b69Var = null;
                                    }
                                }
                                if (b69Var == null) {
                                    b69Var = new b69();
                                }
                                b69Var.a = pqcVar.shortcut_id;
                                b69Var.b = pqcVar.shortcut;
                                b69Var.f = pqcVar.count;
                                b69Var.c = i6;
                                b69Var.d = pqcVar.top_message;
                                z77 z77Var2 = b69Var.e;
                                if (z77Var2 != null && z77Var2.j1() != pqcVar.top_message) {
                                    b69Var.e = null;
                                }
                                arrayList3.add(b69Var);
                                c69Var.a(b69Var.b);
                            }
                            c69Var.l();
                            ws7.f(c69Var.a).k(124, new Object[0]);
                            return;
                        default:
                            c69 c69Var3 = this.b;
                            ArrayList arrayList5 = c69Var3.b;
                            int i8 = c69Var3.a;
                            pqc pqcVar2 = ((i5d) a2dVar2).quick_reply;
                            b69 c3 = c69Var3.c(pqcVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = pqcVar2.shortcut;
                                c3.f = pqcVar2.count;
                                c3.d = pqcVar2.top_message;
                                z77 z77Var3 = c3.e;
                                if (z77Var3 != null && z77Var3.j1() != pqcVar2.top_message) {
                                    c3.e = null;
                                    long e2 = zhf.h(i8).e();
                                    wi7 c03 = wi7.c0(i8);
                                    c03.a.b(new a69(c69Var3, c03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                b69 b69Var2 = new b69();
                                b69Var2.a = pqcVar2.shortcut_id;
                                b69Var2.b = pqcVar2.shortcut;
                                b69Var2.f = pqcVar2.count;
                                b69Var2.d = pqcVar2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((b69) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(b69Var2);
                                c69Var3.a(b69Var2.b);
                            }
                            c69Var3.l();
                            ws7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (a2dVar instanceof i5d) {
            b(new Runnable(this) {
                public final c69 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    b69 b69Var;
                    byte b = r3;
                    c69 c69Var = this.b;
                    a2d a2dVar2 = a2dVar;
                    switch (b) {
                        case 0:
                            int i3 = c69Var.a;
                            b69 c = c69Var.c(((m3d) a2dVar2).shortcut_id);
                            if (c != null) {
                                c69Var.b.remove(c);
                                c69Var.a(c.b);
                                int i4 = c.a;
                                wi7 c0 = wi7.c0(i3);
                                c0.a.b(new mg7(c0, i4, (byte) 5));
                                c69Var.l();
                                ws7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            c69 c69Var2 = this.b;
                            int i5 = c69Var2.a;
                            n3d n3dVar = (n3d) a2dVar2;
                            b69 c2 = c69Var2.c(n3dVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - n3dVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    c69Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = n3dVar.messages;
                                z77 z77Var = c2.e;
                                if (z77Var != null) {
                                    i2 = z77Var.j1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    c69Var2.l();
                                    ws7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = zhf.h(i5).e();
                                wi7 c02 = wi7.c0(i5);
                                c02.a.b(new a69(c69Var2, c02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<pqc> arrayList2 = ((d6d) a2dVar2).quick_replies;
                            ArrayList arrayList3 = c69Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                pqc pqcVar = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((b69) arrayList4.get(i7)).a == pqcVar.shortcut_id) {
                                            b69Var = (b69) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        b69Var = null;
                                    }
                                }
                                if (b69Var == null) {
                                    b69Var = new b69();
                                }
                                b69Var.a = pqcVar.shortcut_id;
                                b69Var.b = pqcVar.shortcut;
                                b69Var.f = pqcVar.count;
                                b69Var.c = i6;
                                b69Var.d = pqcVar.top_message;
                                z77 z77Var2 = b69Var.e;
                                if (z77Var2 != null && z77Var2.j1() != pqcVar.top_message) {
                                    b69Var.e = null;
                                }
                                arrayList3.add(b69Var);
                                c69Var.a(b69Var.b);
                            }
                            c69Var.l();
                            ws7.f(c69Var.a).k(124, new Object[0]);
                            return;
                        default:
                            c69 c69Var3 = this.b;
                            ArrayList arrayList5 = c69Var3.b;
                            int i8 = c69Var3.a;
                            pqc pqcVar2 = ((i5d) a2dVar2).quick_reply;
                            b69 c3 = c69Var3.c(pqcVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = pqcVar2.shortcut;
                                c3.f = pqcVar2.count;
                                c3.d = pqcVar2.top_message;
                                z77 z77Var3 = c3.e;
                                if (z77Var3 != null && z77Var3.j1() != pqcVar2.top_message) {
                                    c3.e = null;
                                    long e2 = zhf.h(i8).e();
                                    wi7 c03 = wi7.c0(i8);
                                    c03.a.b(new a69(c69Var3, c03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                b69 b69Var2 = new b69();
                                b69Var2.a = pqcVar2.shortcut_id;
                                b69Var2.b = pqcVar2.shortcut;
                                b69Var2.f = pqcVar2.count;
                                b69Var2.d = pqcVar2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((b69) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(b69Var2);
                                c69Var3.a(b69Var2.b);
                            }
                            c69Var3.l();
                            ws7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (a2dVar instanceof m3d) {
            b(new Runnable(this) {
                public final c69 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    b69 b69Var;
                    byte b = r3;
                    c69 c69Var = this.b;
                    a2d a2dVar2 = a2dVar;
                    switch (b) {
                        case 0:
                            int i3 = c69Var.a;
                            b69 c = c69Var.c(((m3d) a2dVar2).shortcut_id);
                            if (c != null) {
                                c69Var.b.remove(c);
                                c69Var.a(c.b);
                                int i4 = c.a;
                                wi7 c0 = wi7.c0(i3);
                                c0.a.b(new mg7(c0, i4, (byte) 5));
                                c69Var.l();
                                ws7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            c69 c69Var2 = this.b;
                            int i5 = c69Var2.a;
                            n3d n3dVar = (n3d) a2dVar2;
                            b69 c2 = c69Var2.c(n3dVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - n3dVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    c69Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = n3dVar.messages;
                                z77 z77Var = c2.e;
                                if (z77Var != null) {
                                    i2 = z77Var.j1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    c69Var2.l();
                                    ws7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = zhf.h(i5).e();
                                wi7 c02 = wi7.c0(i5);
                                c02.a.b(new a69(c69Var2, c02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<pqc> arrayList2 = ((d6d) a2dVar2).quick_replies;
                            ArrayList arrayList3 = c69Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                pqc pqcVar = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((b69) arrayList4.get(i7)).a == pqcVar.shortcut_id) {
                                            b69Var = (b69) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        b69Var = null;
                                    }
                                }
                                if (b69Var == null) {
                                    b69Var = new b69();
                                }
                                b69Var.a = pqcVar.shortcut_id;
                                b69Var.b = pqcVar.shortcut;
                                b69Var.f = pqcVar.count;
                                b69Var.c = i6;
                                b69Var.d = pqcVar.top_message;
                                z77 z77Var2 = b69Var.e;
                                if (z77Var2 != null && z77Var2.j1() != pqcVar.top_message) {
                                    b69Var.e = null;
                                }
                                arrayList3.add(b69Var);
                                c69Var.a(b69Var.b);
                            }
                            c69Var.l();
                            ws7.f(c69Var.a).k(124, new Object[0]);
                            return;
                        default:
                            c69 c69Var3 = this.b;
                            ArrayList arrayList5 = c69Var3.b;
                            int i8 = c69Var3.a;
                            pqc pqcVar2 = ((i5d) a2dVar2).quick_reply;
                            b69 c3 = c69Var3.c(pqcVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = pqcVar2.shortcut;
                                c3.f = pqcVar2.count;
                                c3.d = pqcVar2.top_message;
                                z77 z77Var3 = c3.e;
                                if (z77Var3 != null && z77Var3.j1() != pqcVar2.top_message) {
                                    c3.e = null;
                                    long e2 = zhf.h(i8).e();
                                    wi7 c03 = wi7.c0(i8);
                                    c03.a.b(new a69(c69Var3, c03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                b69 b69Var2 = new b69();
                                b69Var2.a = pqcVar2.shortcut_id;
                                b69Var2.b = pqcVar2.shortcut;
                                b69Var2.f = pqcVar2.count;
                                b69Var2.d = pqcVar2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((b69) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(b69Var2);
                                c69Var3.a(b69Var2.b);
                            }
                            c69Var3.l();
                            ws7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (!(a2dVar instanceof n3d)) {
            return false;
        } else {
            b(new Runnable(this) {
                public final c69 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    b69 b69Var;
                    byte b = r3;
                    c69 c69Var = this.b;
                    a2d a2dVar2 = a2dVar;
                    switch (b) {
                        case 0:
                            int i3 = c69Var.a;
                            b69 c = c69Var.c(((m3d) a2dVar2).shortcut_id);
                            if (c != null) {
                                c69Var.b.remove(c);
                                c69Var.a(c.b);
                                int i4 = c.a;
                                wi7 c0 = wi7.c0(i3);
                                c0.a.b(new mg7(c0, i4, (byte) 5));
                                c69Var.l();
                                ws7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            c69 c69Var2 = this.b;
                            int i5 = c69Var2.a;
                            n3d n3dVar = (n3d) a2dVar2;
                            b69 c2 = c69Var2.c(n3dVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - n3dVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    c69Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = n3dVar.messages;
                                z77 z77Var = c2.e;
                                if (z77Var != null) {
                                    i2 = z77Var.j1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    c69Var2.l();
                                    ws7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = zhf.h(i5).e();
                                wi7 c02 = wi7.c0(i5);
                                c02.a.b(new a69(c69Var2, c02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<pqc> arrayList2 = ((d6d) a2dVar2).quick_replies;
                            ArrayList arrayList3 = c69Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                pqc pqcVar = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((b69) arrayList4.get(i7)).a == pqcVar.shortcut_id) {
                                            b69Var = (b69) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        b69Var = null;
                                    }
                                }
                                if (b69Var == null) {
                                    b69Var = new b69();
                                }
                                b69Var.a = pqcVar.shortcut_id;
                                b69Var.b = pqcVar.shortcut;
                                b69Var.f = pqcVar.count;
                                b69Var.c = i6;
                                b69Var.d = pqcVar.top_message;
                                z77 z77Var2 = b69Var.e;
                                if (z77Var2 != null && z77Var2.j1() != pqcVar.top_message) {
                                    b69Var.e = null;
                                }
                                arrayList3.add(b69Var);
                                c69Var.a(b69Var.b);
                            }
                            c69Var.l();
                            ws7.f(c69Var.a).k(124, new Object[0]);
                            return;
                        default:
                            c69 c69Var3 = this.b;
                            ArrayList arrayList5 = c69Var3.b;
                            int i8 = c69Var3.a;
                            pqc pqcVar2 = ((i5d) a2dVar2).quick_reply;
                            b69 c3 = c69Var3.c(pqcVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = pqcVar2.shortcut;
                                c3.f = pqcVar2.count;
                                c3.d = pqcVar2.top_message;
                                z77 z77Var3 = c3.e;
                                if (z77Var3 != null && z77Var3.j1() != pqcVar2.top_message) {
                                    c3.e = null;
                                    long e2 = zhf.h(i8).e();
                                    wi7 c03 = wi7.c0(i8);
                                    c03.a.b(new a69(c69Var3, c03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                b69 b69Var2 = new b69();
                                b69Var2.a = pqcVar2.shortcut_id;
                                b69Var2.b = pqcVar2.shortcut;
                                b69Var2.f = pqcVar2.count;
                                b69Var2.d = pqcVar2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((b69) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(b69Var2);
                                c69Var3.a(b69Var2.b);
                            }
                            c69Var3.l();
                            ws7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        }
    }

    public final void k(int i, String str) {
        b69 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        ?? tLMethod = new TLMethod();
        tLMethod.shortcut_id = i;
        tLMethod.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new mf1((byte) 9));
        l();
        ws7.f(i2).k(ws7.H1, new Object[0]);
    }

    public final void l() {
        wi7 c0 = wi7.c0(this.a);
        c0.a.b(new e49(this, c0, (byte) 12));
    }
}
