package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class jb9 {
    public static volatile jb9[] g = new jb9[4];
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

    public jb9(int i) {
        this.a = i;
    }

    public static jb9 f(int i) {
        jb9 jb9Var;
        jb9 jb9Var2 = g[i];
        if (jb9Var2 == null) {
            synchronized (h[i]) {
                jb9Var = g[i];
                if (jb9Var == null) {
                    jb9[] jb9VarArr = g;
                    jb9 jb9Var3 = new jb9(i);
                    jb9VarArr[i] = jb9Var3;
                    jb9Var = jb9Var3;
                }
            }
            return jb9Var;
        }
        return jb9Var2;
    }

    public static boolean g(String str) {
        if (!"hello".equalsIgnoreCase(str) && !"away".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public final void a(String str) {
        ib9 ib9Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ib9Var = (ib9) obj;
                if (TextUtils.equals(str, ib9Var.b)) {
                    break;
                }
            } else {
                ib9Var = null;
                break;
            }
        }
        if (ib9Var != null) {
            arrayList.remove(ib9Var);
            ex7.f(this.a).k(ex7.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final ib9 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ib9 ib9Var = (ib9) obj;
            if (ib9Var.a == j) {
                return ib9Var;
            }
        }
        return null;
    }

    public final ib9 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ib9 ib9Var = (ib9) obj;
            if (TextUtils.equals(str, ib9Var.b)) {
                return ib9Var;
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
                if (!g(((ib9) arrayList2.get(i)).b)) {
                    arrayList.add((ib9) arrayList2.get(i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jb9.i(java.lang.Runnable, boolean):void");
    }

    public final boolean j(final rvc rvcVar, String str, int i) {
        if (rvcVar instanceof wzc) {
            b(new ya6(this, ((wzc) rvcVar).message, str, i, (byte) 24));
            return true;
        } else if (rvcVar instanceof vzc) {
            b(new Runnable(this) {
                public final jb9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    ib9 ib9Var;
                    byte b = r3;
                    jb9 jb9Var = this.b;
                    rvc rvcVar2 = rvcVar;
                    switch (b) {
                        case 0:
                            int i3 = jb9Var.a;
                            ib9 c = jb9Var.c(((dxc) rvcVar2).shortcut_id);
                            if (c != null) {
                                jb9Var.b.remove(c);
                                jb9Var.a(c.b);
                                int i4 = c.a;
                                cn7 c0 = cn7.c0(i3);
                                c0.a.b(new tk7(c0, i4, (byte) 5));
                                jb9Var.l();
                                ex7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            jb9 jb9Var2 = this.b;
                            int i5 = jb9Var2.a;
                            exc excVar = (exc) rvcVar2;
                            ib9 c2 = jb9Var2.c(excVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - excVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    jb9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = excVar.messages;
                                dc7 dc7Var = c2.e;
                                if (dc7Var != null) {
                                    i2 = dc7Var.j1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    jb9Var2.l();
                                    ex7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = t9f.h(i5).e();
                                cn7 c02 = cn7.c0(i5);
                                c02.a.b(new hb9(jb9Var2, c02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<tnc> arrayList2 = ((vzc) rvcVar2).quick_replies;
                            ArrayList arrayList3 = jb9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                tnc tncVar = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((ib9) arrayList4.get(i7)).a == tncVar.shortcut_id) {
                                            ib9Var = (ib9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        ib9Var = null;
                                    }
                                }
                                if (ib9Var == null) {
                                    ib9Var = new ib9();
                                }
                                ib9Var.a = tncVar.shortcut_id;
                                ib9Var.b = tncVar.shortcut;
                                ib9Var.f = tncVar.count;
                                ib9Var.c = i6;
                                ib9Var.d = tncVar.top_message;
                                dc7 dc7Var2 = ib9Var.e;
                                if (dc7Var2 != null && dc7Var2.j1() != tncVar.top_message) {
                                    ib9Var.e = null;
                                }
                                arrayList3.add(ib9Var);
                                jb9Var.a(ib9Var.b);
                            }
                            jb9Var.l();
                            ex7.f(jb9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            jb9 jb9Var3 = this.b;
                            ArrayList arrayList5 = jb9Var3.b;
                            int i8 = jb9Var3.a;
                            tnc tncVar2 = ((azc) rvcVar2).quick_reply;
                            ib9 c3 = jb9Var3.c(tncVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tncVar2.shortcut;
                                c3.f = tncVar2.count;
                                c3.d = tncVar2.top_message;
                                dc7 dc7Var3 = c3.e;
                                if (dc7Var3 != null && dc7Var3.j1() != tncVar2.top_message) {
                                    c3.e = null;
                                    long e2 = t9f.h(i8).e();
                                    cn7 c03 = cn7.c0(i8);
                                    c03.a.b(new hb9(jb9Var3, c03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                ib9 ib9Var2 = new ib9();
                                ib9Var2.a = tncVar2.shortcut_id;
                                ib9Var2.b = tncVar2.shortcut;
                                ib9Var2.f = tncVar2.count;
                                ib9Var2.d = tncVar2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((ib9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(ib9Var2);
                                jb9Var3.a(ib9Var2.b);
                            }
                            jb9Var3.l();
                            ex7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (rvcVar instanceof azc) {
            b(new Runnable(this) {
                public final jb9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    ib9 ib9Var;
                    byte b = r3;
                    jb9 jb9Var = this.b;
                    rvc rvcVar2 = rvcVar;
                    switch (b) {
                        case 0:
                            int i3 = jb9Var.a;
                            ib9 c = jb9Var.c(((dxc) rvcVar2).shortcut_id);
                            if (c != null) {
                                jb9Var.b.remove(c);
                                jb9Var.a(c.b);
                                int i4 = c.a;
                                cn7 c0 = cn7.c0(i3);
                                c0.a.b(new tk7(c0, i4, (byte) 5));
                                jb9Var.l();
                                ex7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            jb9 jb9Var2 = this.b;
                            int i5 = jb9Var2.a;
                            exc excVar = (exc) rvcVar2;
                            ib9 c2 = jb9Var2.c(excVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - excVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    jb9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = excVar.messages;
                                dc7 dc7Var = c2.e;
                                if (dc7Var != null) {
                                    i2 = dc7Var.j1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    jb9Var2.l();
                                    ex7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = t9f.h(i5).e();
                                cn7 c02 = cn7.c0(i5);
                                c02.a.b(new hb9(jb9Var2, c02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<tnc> arrayList2 = ((vzc) rvcVar2).quick_replies;
                            ArrayList arrayList3 = jb9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                tnc tncVar = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((ib9) arrayList4.get(i7)).a == tncVar.shortcut_id) {
                                            ib9Var = (ib9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        ib9Var = null;
                                    }
                                }
                                if (ib9Var == null) {
                                    ib9Var = new ib9();
                                }
                                ib9Var.a = tncVar.shortcut_id;
                                ib9Var.b = tncVar.shortcut;
                                ib9Var.f = tncVar.count;
                                ib9Var.c = i6;
                                ib9Var.d = tncVar.top_message;
                                dc7 dc7Var2 = ib9Var.e;
                                if (dc7Var2 != null && dc7Var2.j1() != tncVar.top_message) {
                                    ib9Var.e = null;
                                }
                                arrayList3.add(ib9Var);
                                jb9Var.a(ib9Var.b);
                            }
                            jb9Var.l();
                            ex7.f(jb9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            jb9 jb9Var3 = this.b;
                            ArrayList arrayList5 = jb9Var3.b;
                            int i8 = jb9Var3.a;
                            tnc tncVar2 = ((azc) rvcVar2).quick_reply;
                            ib9 c3 = jb9Var3.c(tncVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tncVar2.shortcut;
                                c3.f = tncVar2.count;
                                c3.d = tncVar2.top_message;
                                dc7 dc7Var3 = c3.e;
                                if (dc7Var3 != null && dc7Var3.j1() != tncVar2.top_message) {
                                    c3.e = null;
                                    long e2 = t9f.h(i8).e();
                                    cn7 c03 = cn7.c0(i8);
                                    c03.a.b(new hb9(jb9Var3, c03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                ib9 ib9Var2 = new ib9();
                                ib9Var2.a = tncVar2.shortcut_id;
                                ib9Var2.b = tncVar2.shortcut;
                                ib9Var2.f = tncVar2.count;
                                ib9Var2.d = tncVar2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((ib9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(ib9Var2);
                                jb9Var3.a(ib9Var2.b);
                            }
                            jb9Var3.l();
                            ex7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (rvcVar instanceof dxc) {
            b(new Runnable(this) {
                public final jb9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    ib9 ib9Var;
                    byte b = r3;
                    jb9 jb9Var = this.b;
                    rvc rvcVar2 = rvcVar;
                    switch (b) {
                        case 0:
                            int i3 = jb9Var.a;
                            ib9 c = jb9Var.c(((dxc) rvcVar2).shortcut_id);
                            if (c != null) {
                                jb9Var.b.remove(c);
                                jb9Var.a(c.b);
                                int i4 = c.a;
                                cn7 c0 = cn7.c0(i3);
                                c0.a.b(new tk7(c0, i4, (byte) 5));
                                jb9Var.l();
                                ex7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            jb9 jb9Var2 = this.b;
                            int i5 = jb9Var2.a;
                            exc excVar = (exc) rvcVar2;
                            ib9 c2 = jb9Var2.c(excVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - excVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    jb9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = excVar.messages;
                                dc7 dc7Var = c2.e;
                                if (dc7Var != null) {
                                    i2 = dc7Var.j1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    jb9Var2.l();
                                    ex7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = t9f.h(i5).e();
                                cn7 c02 = cn7.c0(i5);
                                c02.a.b(new hb9(jb9Var2, c02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<tnc> arrayList2 = ((vzc) rvcVar2).quick_replies;
                            ArrayList arrayList3 = jb9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                tnc tncVar = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((ib9) arrayList4.get(i7)).a == tncVar.shortcut_id) {
                                            ib9Var = (ib9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        ib9Var = null;
                                    }
                                }
                                if (ib9Var == null) {
                                    ib9Var = new ib9();
                                }
                                ib9Var.a = tncVar.shortcut_id;
                                ib9Var.b = tncVar.shortcut;
                                ib9Var.f = tncVar.count;
                                ib9Var.c = i6;
                                ib9Var.d = tncVar.top_message;
                                dc7 dc7Var2 = ib9Var.e;
                                if (dc7Var2 != null && dc7Var2.j1() != tncVar.top_message) {
                                    ib9Var.e = null;
                                }
                                arrayList3.add(ib9Var);
                                jb9Var.a(ib9Var.b);
                            }
                            jb9Var.l();
                            ex7.f(jb9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            jb9 jb9Var3 = this.b;
                            ArrayList arrayList5 = jb9Var3.b;
                            int i8 = jb9Var3.a;
                            tnc tncVar2 = ((azc) rvcVar2).quick_reply;
                            ib9 c3 = jb9Var3.c(tncVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tncVar2.shortcut;
                                c3.f = tncVar2.count;
                                c3.d = tncVar2.top_message;
                                dc7 dc7Var3 = c3.e;
                                if (dc7Var3 != null && dc7Var3.j1() != tncVar2.top_message) {
                                    c3.e = null;
                                    long e2 = t9f.h(i8).e();
                                    cn7 c03 = cn7.c0(i8);
                                    c03.a.b(new hb9(jb9Var3, c03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                ib9 ib9Var2 = new ib9();
                                ib9Var2.a = tncVar2.shortcut_id;
                                ib9Var2.b = tncVar2.shortcut;
                                ib9Var2.f = tncVar2.count;
                                ib9Var2.d = tncVar2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((ib9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(ib9Var2);
                                jb9Var3.a(ib9Var2.b);
                            }
                            jb9Var3.l();
                            ex7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (!(rvcVar instanceof exc)) {
            return false;
        } else {
            b(new Runnable(this) {
                public final jb9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    ib9 ib9Var;
                    byte b = r3;
                    jb9 jb9Var = this.b;
                    rvc rvcVar2 = rvcVar;
                    switch (b) {
                        case 0:
                            int i3 = jb9Var.a;
                            ib9 c = jb9Var.c(((dxc) rvcVar2).shortcut_id);
                            if (c != null) {
                                jb9Var.b.remove(c);
                                jb9Var.a(c.b);
                                int i4 = c.a;
                                cn7 c0 = cn7.c0(i3);
                                c0.a.b(new tk7(c0, i4, (byte) 5));
                                jb9Var.l();
                                ex7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            jb9 jb9Var2 = this.b;
                            int i5 = jb9Var2.a;
                            exc excVar = (exc) rvcVar2;
                            ib9 c2 = jb9Var2.c(excVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - excVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    jb9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = excVar.messages;
                                dc7 dc7Var = c2.e;
                                if (dc7Var != null) {
                                    i2 = dc7Var.j1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    jb9Var2.l();
                                    ex7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = t9f.h(i5).e();
                                cn7 c02 = cn7.c0(i5);
                                c02.a.b(new hb9(jb9Var2, c02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<tnc> arrayList2 = ((vzc) rvcVar2).quick_replies;
                            ArrayList arrayList3 = jb9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                tnc tncVar = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((ib9) arrayList4.get(i7)).a == tncVar.shortcut_id) {
                                            ib9Var = (ib9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        ib9Var = null;
                                    }
                                }
                                if (ib9Var == null) {
                                    ib9Var = new ib9();
                                }
                                ib9Var.a = tncVar.shortcut_id;
                                ib9Var.b = tncVar.shortcut;
                                ib9Var.f = tncVar.count;
                                ib9Var.c = i6;
                                ib9Var.d = tncVar.top_message;
                                dc7 dc7Var2 = ib9Var.e;
                                if (dc7Var2 != null && dc7Var2.j1() != tncVar.top_message) {
                                    ib9Var.e = null;
                                }
                                arrayList3.add(ib9Var);
                                jb9Var.a(ib9Var.b);
                            }
                            jb9Var.l();
                            ex7.f(jb9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            jb9 jb9Var3 = this.b;
                            ArrayList arrayList5 = jb9Var3.b;
                            int i8 = jb9Var3.a;
                            tnc tncVar2 = ((azc) rvcVar2).quick_reply;
                            ib9 c3 = jb9Var3.c(tncVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tncVar2.shortcut;
                                c3.f = tncVar2.count;
                                c3.d = tncVar2.top_message;
                                dc7 dc7Var3 = c3.e;
                                if (dc7Var3 != null && dc7Var3.j1() != tncVar2.top_message) {
                                    c3.e = null;
                                    long e2 = t9f.h(i8).e();
                                    cn7 c03 = cn7.c0(i8);
                                    c03.a.b(new hb9(jb9Var3, c03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                ib9 ib9Var2 = new ib9();
                                ib9Var2.a = tncVar2.shortcut_id;
                                ib9Var2.b = tncVar2.shortcut;
                                ib9Var2.f = tncVar2.count;
                                ib9Var2.d = tncVar2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((ib9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(ib9Var2);
                                jb9Var3.a(ib9Var2.b);
                            }
                            jb9Var3.l();
                            ex7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        }
    }

    public final void k(int i, String str) {
        ib9 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        ?? tLMethod = new TLMethod();
        tLMethod.shortcut_id = i;
        tLMethod.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new bg1((byte) 9));
        l();
        ex7.f(i2).k(ex7.H1, new Object[0]);
    }

    public final void l() {
        cn7 c0 = cn7.c0(this.a);
        c0.a.b(new n99(this, c0, (byte) 12));
    }
}
