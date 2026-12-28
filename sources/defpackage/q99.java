package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class q99 {
    public static volatile q99[] g = new q99[4];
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

    public q99(int i) {
        this.a = i;
    }

    public static q99 f(int i) {
        q99 q99Var;
        q99 q99Var2 = g[i];
        if (q99Var2 == null) {
            synchronized (h[i]) {
                q99Var = g[i];
                if (q99Var == null) {
                    q99[] q99VarArr = g;
                    q99 q99Var3 = new q99(i);
                    q99VarArr[i] = q99Var3;
                    q99Var = q99Var3;
                }
            }
            return q99Var;
        }
        return q99Var2;
    }

    public static boolean g(String str) {
        if (!"hello".equalsIgnoreCase(str) && !"away".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public final void a(String str) {
        p99 p99Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                p99Var = (p99) obj;
                if (TextUtils.equals(str, p99Var.b)) {
                    break;
                }
            } else {
                p99Var = null;
                break;
            }
        }
        if (p99Var != null) {
            arrayList.remove(p99Var);
            yv7.f(this.a).k(yv7.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final p99 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            p99 p99Var = (p99) obj;
            if (p99Var.a == j) {
                return p99Var;
            }
        }
        return null;
    }

    public final p99 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            p99 p99Var = (p99) obj;
            if (TextUtils.equals(str, p99Var.b)) {
                return p99Var;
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
                if (!g(((p99) arrayList2.get(i)).b)) {
                    arrayList.add((p99) arrayList2.get(i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q99.i(java.lang.Runnable, boolean):void");
    }

    public final boolean j(final zsc zscVar, String str, int i) {
        if (zscVar instanceof dxc) {
            b(new ua6(this, ((dxc) zscVar).message, str, i, (byte) 24));
            return true;
        } else if (zscVar instanceof cxc) {
            b(new Runnable(this) {
                public final q99 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    p99 p99Var;
                    byte b = r3;
                    q99 q99Var = this.b;
                    zsc zscVar2 = zscVar;
                    switch (b) {
                        case 0:
                            int i3 = q99Var.a;
                            p99 c = q99Var.c(((luc) zscVar2).shortcut_id);
                            if (c != null) {
                                q99Var.b.remove(c);
                                q99Var.a(c.b);
                                int i4 = c.a;
                                xl7 b0 = xl7.b0(i3);
                                b0.a.b(new nj7(b0, i4, (byte) 5));
                                q99Var.l();
                                yv7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            q99 q99Var2 = this.b;
                            int i5 = q99Var2.a;
                            muc mucVar = (muc) zscVar2;
                            p99 c2 = q99Var2.c(mucVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - mucVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    q99Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = mucVar.messages;
                                xa7 xa7Var = c2.e;
                                if (xa7Var != null) {
                                    i2 = xa7Var.j1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    q99Var2.l();
                                    yv7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = b6f.h(i5).e();
                                xl7 b02 = xl7.b0(i5);
                                b02.a.b(new o99(q99Var2, b02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<blc> arrayList2 = ((cxc) zscVar2).quick_replies;
                            ArrayList arrayList3 = q99Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                blc blcVar = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((p99) arrayList4.get(i7)).a == blcVar.shortcut_id) {
                                            p99Var = (p99) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        p99Var = null;
                                    }
                                }
                                if (p99Var == null) {
                                    p99Var = new p99();
                                }
                                p99Var.a = blcVar.shortcut_id;
                                p99Var.b = blcVar.shortcut;
                                p99Var.f = blcVar.count;
                                p99Var.c = i6;
                                p99Var.d = blcVar.top_message;
                                xa7 xa7Var2 = p99Var.e;
                                if (xa7Var2 != null && xa7Var2.j1() != blcVar.top_message) {
                                    p99Var.e = null;
                                }
                                arrayList3.add(p99Var);
                                q99Var.a(p99Var.b);
                            }
                            q99Var.l();
                            yv7.f(q99Var.a).k(124, new Object[0]);
                            return;
                        default:
                            q99 q99Var3 = this.b;
                            ArrayList arrayList5 = q99Var3.b;
                            int i8 = q99Var3.a;
                            blc blcVar2 = ((hwc) zscVar2).quick_reply;
                            p99 c3 = q99Var3.c(blcVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = blcVar2.shortcut;
                                c3.f = blcVar2.count;
                                c3.d = blcVar2.top_message;
                                xa7 xa7Var3 = c3.e;
                                if (xa7Var3 != null && xa7Var3.j1() != blcVar2.top_message) {
                                    c3.e = null;
                                    long e2 = b6f.h(i8).e();
                                    xl7 b03 = xl7.b0(i8);
                                    b03.a.b(new o99(q99Var3, b03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                p99 p99Var2 = new p99();
                                p99Var2.a = blcVar2.shortcut_id;
                                p99Var2.b = blcVar2.shortcut;
                                p99Var2.f = blcVar2.count;
                                p99Var2.d = blcVar2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((p99) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(p99Var2);
                                q99Var3.a(p99Var2.b);
                            }
                            q99Var3.l();
                            yv7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (zscVar instanceof hwc) {
            b(new Runnable(this) {
                public final q99 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    p99 p99Var;
                    byte b = r3;
                    q99 q99Var = this.b;
                    zsc zscVar2 = zscVar;
                    switch (b) {
                        case 0:
                            int i3 = q99Var.a;
                            p99 c = q99Var.c(((luc) zscVar2).shortcut_id);
                            if (c != null) {
                                q99Var.b.remove(c);
                                q99Var.a(c.b);
                                int i4 = c.a;
                                xl7 b0 = xl7.b0(i3);
                                b0.a.b(new nj7(b0, i4, (byte) 5));
                                q99Var.l();
                                yv7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            q99 q99Var2 = this.b;
                            int i5 = q99Var2.a;
                            muc mucVar = (muc) zscVar2;
                            p99 c2 = q99Var2.c(mucVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - mucVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    q99Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = mucVar.messages;
                                xa7 xa7Var = c2.e;
                                if (xa7Var != null) {
                                    i2 = xa7Var.j1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    q99Var2.l();
                                    yv7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = b6f.h(i5).e();
                                xl7 b02 = xl7.b0(i5);
                                b02.a.b(new o99(q99Var2, b02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<blc> arrayList2 = ((cxc) zscVar2).quick_replies;
                            ArrayList arrayList3 = q99Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                blc blcVar = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((p99) arrayList4.get(i7)).a == blcVar.shortcut_id) {
                                            p99Var = (p99) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        p99Var = null;
                                    }
                                }
                                if (p99Var == null) {
                                    p99Var = new p99();
                                }
                                p99Var.a = blcVar.shortcut_id;
                                p99Var.b = blcVar.shortcut;
                                p99Var.f = blcVar.count;
                                p99Var.c = i6;
                                p99Var.d = blcVar.top_message;
                                xa7 xa7Var2 = p99Var.e;
                                if (xa7Var2 != null && xa7Var2.j1() != blcVar.top_message) {
                                    p99Var.e = null;
                                }
                                arrayList3.add(p99Var);
                                q99Var.a(p99Var.b);
                            }
                            q99Var.l();
                            yv7.f(q99Var.a).k(124, new Object[0]);
                            return;
                        default:
                            q99 q99Var3 = this.b;
                            ArrayList arrayList5 = q99Var3.b;
                            int i8 = q99Var3.a;
                            blc blcVar2 = ((hwc) zscVar2).quick_reply;
                            p99 c3 = q99Var3.c(blcVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = blcVar2.shortcut;
                                c3.f = blcVar2.count;
                                c3.d = blcVar2.top_message;
                                xa7 xa7Var3 = c3.e;
                                if (xa7Var3 != null && xa7Var3.j1() != blcVar2.top_message) {
                                    c3.e = null;
                                    long e2 = b6f.h(i8).e();
                                    xl7 b03 = xl7.b0(i8);
                                    b03.a.b(new o99(q99Var3, b03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                p99 p99Var2 = new p99();
                                p99Var2.a = blcVar2.shortcut_id;
                                p99Var2.b = blcVar2.shortcut;
                                p99Var2.f = blcVar2.count;
                                p99Var2.d = blcVar2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((p99) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(p99Var2);
                                q99Var3.a(p99Var2.b);
                            }
                            q99Var3.l();
                            yv7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (zscVar instanceof luc) {
            b(new Runnable(this) {
                public final q99 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    p99 p99Var;
                    byte b = r3;
                    q99 q99Var = this.b;
                    zsc zscVar2 = zscVar;
                    switch (b) {
                        case 0:
                            int i3 = q99Var.a;
                            p99 c = q99Var.c(((luc) zscVar2).shortcut_id);
                            if (c != null) {
                                q99Var.b.remove(c);
                                q99Var.a(c.b);
                                int i4 = c.a;
                                xl7 b0 = xl7.b0(i3);
                                b0.a.b(new nj7(b0, i4, (byte) 5));
                                q99Var.l();
                                yv7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            q99 q99Var2 = this.b;
                            int i5 = q99Var2.a;
                            muc mucVar = (muc) zscVar2;
                            p99 c2 = q99Var2.c(mucVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - mucVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    q99Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = mucVar.messages;
                                xa7 xa7Var = c2.e;
                                if (xa7Var != null) {
                                    i2 = xa7Var.j1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    q99Var2.l();
                                    yv7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = b6f.h(i5).e();
                                xl7 b02 = xl7.b0(i5);
                                b02.a.b(new o99(q99Var2, b02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<blc> arrayList2 = ((cxc) zscVar2).quick_replies;
                            ArrayList arrayList3 = q99Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                blc blcVar = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((p99) arrayList4.get(i7)).a == blcVar.shortcut_id) {
                                            p99Var = (p99) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        p99Var = null;
                                    }
                                }
                                if (p99Var == null) {
                                    p99Var = new p99();
                                }
                                p99Var.a = blcVar.shortcut_id;
                                p99Var.b = blcVar.shortcut;
                                p99Var.f = blcVar.count;
                                p99Var.c = i6;
                                p99Var.d = blcVar.top_message;
                                xa7 xa7Var2 = p99Var.e;
                                if (xa7Var2 != null && xa7Var2.j1() != blcVar.top_message) {
                                    p99Var.e = null;
                                }
                                arrayList3.add(p99Var);
                                q99Var.a(p99Var.b);
                            }
                            q99Var.l();
                            yv7.f(q99Var.a).k(124, new Object[0]);
                            return;
                        default:
                            q99 q99Var3 = this.b;
                            ArrayList arrayList5 = q99Var3.b;
                            int i8 = q99Var3.a;
                            blc blcVar2 = ((hwc) zscVar2).quick_reply;
                            p99 c3 = q99Var3.c(blcVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = blcVar2.shortcut;
                                c3.f = blcVar2.count;
                                c3.d = blcVar2.top_message;
                                xa7 xa7Var3 = c3.e;
                                if (xa7Var3 != null && xa7Var3.j1() != blcVar2.top_message) {
                                    c3.e = null;
                                    long e2 = b6f.h(i8).e();
                                    xl7 b03 = xl7.b0(i8);
                                    b03.a.b(new o99(q99Var3, b03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                p99 p99Var2 = new p99();
                                p99Var2.a = blcVar2.shortcut_id;
                                p99Var2.b = blcVar2.shortcut;
                                p99Var2.f = blcVar2.count;
                                p99Var2.d = blcVar2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((p99) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(p99Var2);
                                q99Var3.a(p99Var2.b);
                            }
                            q99Var3.l();
                            yv7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (!(zscVar instanceof muc)) {
            return false;
        } else {
            b(new Runnable(this) {
                public final q99 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    p99 p99Var;
                    byte b = r3;
                    q99 q99Var = this.b;
                    zsc zscVar2 = zscVar;
                    switch (b) {
                        case 0:
                            int i3 = q99Var.a;
                            p99 c = q99Var.c(((luc) zscVar2).shortcut_id);
                            if (c != null) {
                                q99Var.b.remove(c);
                                q99Var.a(c.b);
                                int i4 = c.a;
                                xl7 b0 = xl7.b0(i3);
                                b0.a.b(new nj7(b0, i4, (byte) 5));
                                q99Var.l();
                                yv7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            q99 q99Var2 = this.b;
                            int i5 = q99Var2.a;
                            muc mucVar = (muc) zscVar2;
                            p99 c2 = q99Var2.c(mucVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - mucVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    q99Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = mucVar.messages;
                                xa7 xa7Var = c2.e;
                                if (xa7Var != null) {
                                    i2 = xa7Var.j1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    q99Var2.l();
                                    yv7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = b6f.h(i5).e();
                                xl7 b02 = xl7.b0(i5);
                                b02.a.b(new o99(q99Var2, b02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<blc> arrayList2 = ((cxc) zscVar2).quick_replies;
                            ArrayList arrayList3 = q99Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                blc blcVar = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((p99) arrayList4.get(i7)).a == blcVar.shortcut_id) {
                                            p99Var = (p99) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        p99Var = null;
                                    }
                                }
                                if (p99Var == null) {
                                    p99Var = new p99();
                                }
                                p99Var.a = blcVar.shortcut_id;
                                p99Var.b = blcVar.shortcut;
                                p99Var.f = blcVar.count;
                                p99Var.c = i6;
                                p99Var.d = blcVar.top_message;
                                xa7 xa7Var2 = p99Var.e;
                                if (xa7Var2 != null && xa7Var2.j1() != blcVar.top_message) {
                                    p99Var.e = null;
                                }
                                arrayList3.add(p99Var);
                                q99Var.a(p99Var.b);
                            }
                            q99Var.l();
                            yv7.f(q99Var.a).k(124, new Object[0]);
                            return;
                        default:
                            q99 q99Var3 = this.b;
                            ArrayList arrayList5 = q99Var3.b;
                            int i8 = q99Var3.a;
                            blc blcVar2 = ((hwc) zscVar2).quick_reply;
                            p99 c3 = q99Var3.c(blcVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = blcVar2.shortcut;
                                c3.f = blcVar2.count;
                                c3.d = blcVar2.top_message;
                                xa7 xa7Var3 = c3.e;
                                if (xa7Var3 != null && xa7Var3.j1() != blcVar2.top_message) {
                                    c3.e = null;
                                    long e2 = b6f.h(i8).e();
                                    xl7 b03 = xl7.b0(i8);
                                    b03.a.b(new o99(q99Var3, b03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                p99 p99Var2 = new p99();
                                p99Var2.a = blcVar2.shortcut_id;
                                p99Var2.b = blcVar2.shortcut;
                                p99Var2.f = blcVar2.count;
                                p99Var2.d = blcVar2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((p99) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(p99Var2);
                                q99Var3.a(p99Var2.b);
                            }
                            q99Var3.l();
                            yv7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        }
    }

    public final void k(int i, String str) {
        p99 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        ?? tLMethod = new TLMethod();
        tLMethod.shortcut_id = i;
        tLMethod.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new ag1((byte) 9));
        l();
        yv7.f(i2).k(yv7.H1, new Object[0]);
    }

    public final void l() {
        xl7 b0 = xl7.b0(this.a);
        b0.a.b(new e89(this, b0, (byte) 7));
    }
}
