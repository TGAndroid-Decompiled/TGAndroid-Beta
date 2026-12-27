package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class pi9 {
    public static volatile pi9[] g = new pi9[4];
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

    public pi9(int i) {
        this.a = i;
    }

    public static pi9 f(int i) {
        pi9 pi9Var;
        pi9 pi9Var2 = g[i];
        if (pi9Var2 == null) {
            synchronized (h[i]) {
                pi9Var = g[i];
                if (pi9Var == null) {
                    pi9[] pi9VarArr = g;
                    pi9 pi9Var3 = new pi9(i);
                    pi9VarArr[i] = pi9Var3;
                    pi9Var = pi9Var3;
                }
            }
            return pi9Var;
        }
        return pi9Var2;
    }

    public static boolean g(String str) {
        if (!"hello".equalsIgnoreCase(str) && !"away".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public final void a(String str) {
        oi9 oi9Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                oi9Var = (oi9) obj;
                if (TextUtils.equals(str, oi9Var.b)) {
                    break;
                }
            } else {
                oi9Var = null;
                break;
            }
        }
        if (oi9Var != null) {
            arrayList.remove(oi9Var);
            e38.f(this.a).k(e38.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final oi9 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oi9 oi9Var = (oi9) obj;
            if (oi9Var.a == j) {
                return oi9Var;
            }
        }
        return null;
    }

    public final oi9 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oi9 oi9Var = (oi9) obj;
            if (TextUtils.equals(str, oi9Var.b)) {
                return oi9Var;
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
                if (!g(((oi9) arrayList2.get(i)).b)) {
                    arrayList.add((oi9) arrayList2.get(i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pi9.i(java.lang.Runnable, boolean):void");
    }

    public final boolean j(final x9c x9cVar, String str, int i) {
        if (x9cVar instanceof bec) {
            b(new wg6(this, ((bec) x9cVar).message, str, i, (byte) 24));
            return true;
        } else if (x9cVar instanceof aec) {
            b(new Runnable(this) {
                public final pi9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    oi9 oi9Var;
                    byte b = r3;
                    pi9 pi9Var = this.b;
                    x9c x9cVar2 = x9cVar;
                    switch (b) {
                        case 0:
                            int i3 = pi9Var.a;
                            oi9 c = pi9Var.c(((jbc) x9cVar2).shortcut_id);
                            if (c != null) {
                                pi9Var.b.remove(c);
                                pi9Var.a(c.b);
                                int i4 = c.a;
                                at7 b0 = at7.b0(i3);
                                b0.a.b(new rq7(b0, i4, (byte) 5));
                                pi9Var.l();
                                e38.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            pi9 pi9Var2 = this.b;
                            int i5 = pi9Var2.a;
                            kbc kbcVar = (kbc) x9cVar2;
                            oi9 c2 = pi9Var2.c(kbcVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - kbcVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    pi9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = kbcVar.messages;
                                vh7 vh7Var = c2.e;
                                if (vh7Var != null) {
                                    i2 = vh7Var.i1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    pi9Var2.l();
                                    e38.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = mfe.h(i5).e();
                                at7 b02 = at7.b0(i5);
                                b02.a.b(new ni9(pi9Var2, b02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<i7c> arrayList2 = ((aec) x9cVar2).quick_replies;
                            ArrayList arrayList3 = pi9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                i7c i7cVar = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((oi9) arrayList4.get(i7)).a == i7cVar.shortcut_id) {
                                            oi9Var = (oi9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        oi9Var = null;
                                    }
                                }
                                if (oi9Var == null) {
                                    oi9Var = new oi9();
                                }
                                oi9Var.a = i7cVar.shortcut_id;
                                oi9Var.b = i7cVar.shortcut;
                                oi9Var.f = i7cVar.count;
                                oi9Var.c = i6;
                                oi9Var.d = i7cVar.top_message;
                                vh7 vh7Var2 = oi9Var.e;
                                if (vh7Var2 != null && vh7Var2.i1() != i7cVar.top_message) {
                                    oi9Var.e = null;
                                }
                                arrayList3.add(oi9Var);
                                pi9Var.a(oi9Var.b);
                            }
                            pi9Var.l();
                            e38.f(pi9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            pi9 pi9Var3 = this.b;
                            ArrayList arrayList5 = pi9Var3.b;
                            int i8 = pi9Var3.a;
                            i7c i7cVar2 = ((fdc) x9cVar2).quick_reply;
                            oi9 c3 = pi9Var3.c(i7cVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = i7cVar2.shortcut;
                                c3.f = i7cVar2.count;
                                c3.d = i7cVar2.top_message;
                                vh7 vh7Var3 = c3.e;
                                if (vh7Var3 != null && vh7Var3.i1() != i7cVar2.top_message) {
                                    c3.e = null;
                                    long e2 = mfe.h(i8).e();
                                    at7 b03 = at7.b0(i8);
                                    b03.a.b(new ni9(pi9Var3, b03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                oi9 oi9Var2 = new oi9();
                                oi9Var2.a = i7cVar2.shortcut_id;
                                oi9Var2.b = i7cVar2.shortcut;
                                oi9Var2.f = i7cVar2.count;
                                oi9Var2.d = i7cVar2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((oi9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(oi9Var2);
                                pi9Var3.a(oi9Var2.b);
                            }
                            pi9Var3.l();
                            e38.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (x9cVar instanceof fdc) {
            b(new Runnable(this) {
                public final pi9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    oi9 oi9Var;
                    byte b = r3;
                    pi9 pi9Var = this.b;
                    x9c x9cVar2 = x9cVar;
                    switch (b) {
                        case 0:
                            int i3 = pi9Var.a;
                            oi9 c = pi9Var.c(((jbc) x9cVar2).shortcut_id);
                            if (c != null) {
                                pi9Var.b.remove(c);
                                pi9Var.a(c.b);
                                int i4 = c.a;
                                at7 b0 = at7.b0(i3);
                                b0.a.b(new rq7(b0, i4, (byte) 5));
                                pi9Var.l();
                                e38.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            pi9 pi9Var2 = this.b;
                            int i5 = pi9Var2.a;
                            kbc kbcVar = (kbc) x9cVar2;
                            oi9 c2 = pi9Var2.c(kbcVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - kbcVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    pi9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = kbcVar.messages;
                                vh7 vh7Var = c2.e;
                                if (vh7Var != null) {
                                    i2 = vh7Var.i1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    pi9Var2.l();
                                    e38.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = mfe.h(i5).e();
                                at7 b02 = at7.b0(i5);
                                b02.a.b(new ni9(pi9Var2, b02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<i7c> arrayList2 = ((aec) x9cVar2).quick_replies;
                            ArrayList arrayList3 = pi9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                i7c i7cVar = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((oi9) arrayList4.get(i7)).a == i7cVar.shortcut_id) {
                                            oi9Var = (oi9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        oi9Var = null;
                                    }
                                }
                                if (oi9Var == null) {
                                    oi9Var = new oi9();
                                }
                                oi9Var.a = i7cVar.shortcut_id;
                                oi9Var.b = i7cVar.shortcut;
                                oi9Var.f = i7cVar.count;
                                oi9Var.c = i6;
                                oi9Var.d = i7cVar.top_message;
                                vh7 vh7Var2 = oi9Var.e;
                                if (vh7Var2 != null && vh7Var2.i1() != i7cVar.top_message) {
                                    oi9Var.e = null;
                                }
                                arrayList3.add(oi9Var);
                                pi9Var.a(oi9Var.b);
                            }
                            pi9Var.l();
                            e38.f(pi9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            pi9 pi9Var3 = this.b;
                            ArrayList arrayList5 = pi9Var3.b;
                            int i8 = pi9Var3.a;
                            i7c i7cVar2 = ((fdc) x9cVar2).quick_reply;
                            oi9 c3 = pi9Var3.c(i7cVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = i7cVar2.shortcut;
                                c3.f = i7cVar2.count;
                                c3.d = i7cVar2.top_message;
                                vh7 vh7Var3 = c3.e;
                                if (vh7Var3 != null && vh7Var3.i1() != i7cVar2.top_message) {
                                    c3.e = null;
                                    long e2 = mfe.h(i8).e();
                                    at7 b03 = at7.b0(i8);
                                    b03.a.b(new ni9(pi9Var3, b03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                oi9 oi9Var2 = new oi9();
                                oi9Var2.a = i7cVar2.shortcut_id;
                                oi9Var2.b = i7cVar2.shortcut;
                                oi9Var2.f = i7cVar2.count;
                                oi9Var2.d = i7cVar2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((oi9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(oi9Var2);
                                pi9Var3.a(oi9Var2.b);
                            }
                            pi9Var3.l();
                            e38.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (x9cVar instanceof jbc) {
            b(new Runnable(this) {
                public final pi9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    oi9 oi9Var;
                    byte b = r3;
                    pi9 pi9Var = this.b;
                    x9c x9cVar2 = x9cVar;
                    switch (b) {
                        case 0:
                            int i3 = pi9Var.a;
                            oi9 c = pi9Var.c(((jbc) x9cVar2).shortcut_id);
                            if (c != null) {
                                pi9Var.b.remove(c);
                                pi9Var.a(c.b);
                                int i4 = c.a;
                                at7 b0 = at7.b0(i3);
                                b0.a.b(new rq7(b0, i4, (byte) 5));
                                pi9Var.l();
                                e38.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            pi9 pi9Var2 = this.b;
                            int i5 = pi9Var2.a;
                            kbc kbcVar = (kbc) x9cVar2;
                            oi9 c2 = pi9Var2.c(kbcVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - kbcVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    pi9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = kbcVar.messages;
                                vh7 vh7Var = c2.e;
                                if (vh7Var != null) {
                                    i2 = vh7Var.i1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    pi9Var2.l();
                                    e38.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = mfe.h(i5).e();
                                at7 b02 = at7.b0(i5);
                                b02.a.b(new ni9(pi9Var2, b02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<i7c> arrayList2 = ((aec) x9cVar2).quick_replies;
                            ArrayList arrayList3 = pi9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                i7c i7cVar = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((oi9) arrayList4.get(i7)).a == i7cVar.shortcut_id) {
                                            oi9Var = (oi9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        oi9Var = null;
                                    }
                                }
                                if (oi9Var == null) {
                                    oi9Var = new oi9();
                                }
                                oi9Var.a = i7cVar.shortcut_id;
                                oi9Var.b = i7cVar.shortcut;
                                oi9Var.f = i7cVar.count;
                                oi9Var.c = i6;
                                oi9Var.d = i7cVar.top_message;
                                vh7 vh7Var2 = oi9Var.e;
                                if (vh7Var2 != null && vh7Var2.i1() != i7cVar.top_message) {
                                    oi9Var.e = null;
                                }
                                arrayList3.add(oi9Var);
                                pi9Var.a(oi9Var.b);
                            }
                            pi9Var.l();
                            e38.f(pi9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            pi9 pi9Var3 = this.b;
                            ArrayList arrayList5 = pi9Var3.b;
                            int i8 = pi9Var3.a;
                            i7c i7cVar2 = ((fdc) x9cVar2).quick_reply;
                            oi9 c3 = pi9Var3.c(i7cVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = i7cVar2.shortcut;
                                c3.f = i7cVar2.count;
                                c3.d = i7cVar2.top_message;
                                vh7 vh7Var3 = c3.e;
                                if (vh7Var3 != null && vh7Var3.i1() != i7cVar2.top_message) {
                                    c3.e = null;
                                    long e2 = mfe.h(i8).e();
                                    at7 b03 = at7.b0(i8);
                                    b03.a.b(new ni9(pi9Var3, b03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                oi9 oi9Var2 = new oi9();
                                oi9Var2.a = i7cVar2.shortcut_id;
                                oi9Var2.b = i7cVar2.shortcut;
                                oi9Var2.f = i7cVar2.count;
                                oi9Var2.d = i7cVar2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((oi9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(oi9Var2);
                                pi9Var3.a(oi9Var2.b);
                            }
                            pi9Var3.l();
                            e38.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (!(x9cVar instanceof kbc)) {
            return false;
        } else {
            b(new Runnable(this) {
                public final pi9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    oi9 oi9Var;
                    byte b = r3;
                    pi9 pi9Var = this.b;
                    x9c x9cVar2 = x9cVar;
                    switch (b) {
                        case 0:
                            int i3 = pi9Var.a;
                            oi9 c = pi9Var.c(((jbc) x9cVar2).shortcut_id);
                            if (c != null) {
                                pi9Var.b.remove(c);
                                pi9Var.a(c.b);
                                int i4 = c.a;
                                at7 b0 = at7.b0(i3);
                                b0.a.b(new rq7(b0, i4, (byte) 5));
                                pi9Var.l();
                                e38.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            pi9 pi9Var2 = this.b;
                            int i5 = pi9Var2.a;
                            kbc kbcVar = (kbc) x9cVar2;
                            oi9 c2 = pi9Var2.c(kbcVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - kbcVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    pi9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = kbcVar.messages;
                                vh7 vh7Var = c2.e;
                                if (vh7Var != null) {
                                    i2 = vh7Var.i1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    pi9Var2.l();
                                    e38.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = mfe.h(i5).e();
                                at7 b02 = at7.b0(i5);
                                b02.a.b(new ni9(pi9Var2, b02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<i7c> arrayList2 = ((aec) x9cVar2).quick_replies;
                            ArrayList arrayList3 = pi9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                i7c i7cVar = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((oi9) arrayList4.get(i7)).a == i7cVar.shortcut_id) {
                                            oi9Var = (oi9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        oi9Var = null;
                                    }
                                }
                                if (oi9Var == null) {
                                    oi9Var = new oi9();
                                }
                                oi9Var.a = i7cVar.shortcut_id;
                                oi9Var.b = i7cVar.shortcut;
                                oi9Var.f = i7cVar.count;
                                oi9Var.c = i6;
                                oi9Var.d = i7cVar.top_message;
                                vh7 vh7Var2 = oi9Var.e;
                                if (vh7Var2 != null && vh7Var2.i1() != i7cVar.top_message) {
                                    oi9Var.e = null;
                                }
                                arrayList3.add(oi9Var);
                                pi9Var.a(oi9Var.b);
                            }
                            pi9Var.l();
                            e38.f(pi9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            pi9 pi9Var3 = this.b;
                            ArrayList arrayList5 = pi9Var3.b;
                            int i8 = pi9Var3.a;
                            i7c i7cVar2 = ((fdc) x9cVar2).quick_reply;
                            oi9 c3 = pi9Var3.c(i7cVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = i7cVar2.shortcut;
                                c3.f = i7cVar2.count;
                                c3.d = i7cVar2.top_message;
                                vh7 vh7Var3 = c3.e;
                                if (vh7Var3 != null && vh7Var3.i1() != i7cVar2.top_message) {
                                    c3.e = null;
                                    long e2 = mfe.h(i8).e();
                                    at7 b03 = at7.b0(i8);
                                    b03.a.b(new ni9(pi9Var3, b03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                oi9 oi9Var2 = new oi9();
                                oi9Var2.a = i7cVar2.shortcut_id;
                                oi9Var2.b = i7cVar2.shortcut;
                                oi9Var2.f = i7cVar2.count;
                                oi9Var2.d = i7cVar2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((oi9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(oi9Var2);
                                pi9Var3.a(oi9Var2.b);
                            }
                            pi9Var3.l();
                            e38.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        }
    }

    public final void k(int i, String str) {
        oi9 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        ?? tLMethod = new TLMethod();
        tLMethod.shortcut_id = i;
        tLMethod.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new cj2((byte) 7));
        l();
        e38.f(i2).k(e38.H1, new Object[0]);
    }

    public final void l() {
        at7 b0 = at7.b0(this.a);
        b0.a.b(new wg9(this, b0, (byte) 10));
    }
}
