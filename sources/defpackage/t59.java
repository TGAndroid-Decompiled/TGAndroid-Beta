package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class t59 {
    public static volatile t59[] g = new t59[4];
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

    public t59(int i) {
        this.a = i;
    }

    public static t59 f(int i) {
        t59 t59Var;
        t59 t59Var2 = g[i];
        if (t59Var2 == null) {
            synchronized (h[i]) {
                t59Var = g[i];
                if (t59Var == null) {
                    t59[] t59VarArr = g;
                    t59 t59Var3 = new t59(i);
                    t59VarArr[i] = t59Var3;
                    t59Var = t59Var3;
                }
            }
            return t59Var;
        }
        return t59Var2;
    }

    public static boolean g(String str) {
        if (!"hello".equalsIgnoreCase(str) && !"away".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public final void a(String str) {
        s59 s59Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                s59Var = (s59) obj;
                if (TextUtils.equals(str, s59Var.b)) {
                    break;
                }
            } else {
                s59Var = null;
                break;
            }
        }
        if (s59Var != null) {
            arrayList.remove(s59Var);
            or7.f(this.a).k(or7.F1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final s59 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            s59 s59Var = (s59) obj;
            if (s59Var.a == j) {
                return s59Var;
            }
        }
        return null;
    }

    public final s59 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            s59 s59Var = (s59) obj;
            if (TextUtils.equals(str, s59Var.b)) {
                return s59Var;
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
                if (!g(((s59) arrayList2.get(i)).b)) {
                    arrayList.add((s59) arrayList2.get(i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t59.i(java.lang.Runnable, boolean):void");
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new a76(this, ((TL_update.TL_updateQuickReplyMessage) update).message, str, i, (byte) 24));
            return true;
        } else if (update instanceof TL_update.TL_updateQuickReplies) {
            b(new Runnable(this) {
                public final t59 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    s59 s59Var;
                    byte b = r3;
                    t59 t59Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = t59Var.a;
                            s59 c = t59Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                t59Var.b.remove(c);
                                t59Var.a(c.b);
                                int i4 = c.a;
                                vi7 a0 = vi7.a0(i3);
                                a0.a.c(new kg7(a0, i4, (byte) 5));
                                t59Var.l();
                                or7.f(i3).k(122, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            t59 t59Var2 = this.b;
                            int i5 = t59Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            s59 c2 = t59Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    t59Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                z77 z77Var = c2.e;
                                if (z77Var != null) {
                                    i2 = z77Var.e1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    t59Var2.l();
                                    or7.f(i5).k(122, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = dgc.h(i5).e();
                                vi7 a02 = vi7.a0(i5);
                                a02.a.c(new r59(t59Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = t59Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((s59) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            s59Var = (s59) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        s59Var = null;
                                    }
                                }
                                if (s59Var == null) {
                                    s59Var = new s59();
                                }
                                s59Var.a = tL_quickReply.shortcut_id;
                                s59Var.b = tL_quickReply.shortcut;
                                s59Var.f = tL_quickReply.count;
                                s59Var.c = i6;
                                s59Var.d = tL_quickReply.top_message;
                                z77 z77Var2 = s59Var.e;
                                if (z77Var2 != null && z77Var2.e1() != tL_quickReply.top_message) {
                                    s59Var.e = null;
                                }
                                arrayList3.add(s59Var);
                                t59Var.a(s59Var.b);
                            }
                            t59Var.l();
                            or7.f(t59Var.a).k(122, new Object[0]);
                            return;
                        default:
                            t59 t59Var3 = this.b;
                            ArrayList arrayList5 = t59Var3.b;
                            int i8 = t59Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            s59 c3 = t59Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                z77 z77Var3 = c3.e;
                                if (z77Var3 != null && z77Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = dgc.h(i8).e();
                                    vi7 a03 = vi7.a0(i8);
                                    a03.a.c(new r59(t59Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                s59 s59Var2 = new s59();
                                s59Var2.a = tL_quickReply2.shortcut_id;
                                s59Var2.b = tL_quickReply2.shortcut;
                                s59Var2.f = tL_quickReply2.count;
                                s59Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((s59) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(s59Var2);
                                t59Var3.a(s59Var2.b);
                            }
                            t59Var3.l();
                            or7.f(i8).k(122, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateNewQuickReply) {
            b(new Runnable(this) {
                public final t59 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    s59 s59Var;
                    byte b = r3;
                    t59 t59Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = t59Var.a;
                            s59 c = t59Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                t59Var.b.remove(c);
                                t59Var.a(c.b);
                                int i4 = c.a;
                                vi7 a0 = vi7.a0(i3);
                                a0.a.c(new kg7(a0, i4, (byte) 5));
                                t59Var.l();
                                or7.f(i3).k(122, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            t59 t59Var2 = this.b;
                            int i5 = t59Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            s59 c2 = t59Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    t59Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                z77 z77Var = c2.e;
                                if (z77Var != null) {
                                    i2 = z77Var.e1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    t59Var2.l();
                                    or7.f(i5).k(122, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = dgc.h(i5).e();
                                vi7 a02 = vi7.a0(i5);
                                a02.a.c(new r59(t59Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = t59Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((s59) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            s59Var = (s59) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        s59Var = null;
                                    }
                                }
                                if (s59Var == null) {
                                    s59Var = new s59();
                                }
                                s59Var.a = tL_quickReply.shortcut_id;
                                s59Var.b = tL_quickReply.shortcut;
                                s59Var.f = tL_quickReply.count;
                                s59Var.c = i6;
                                s59Var.d = tL_quickReply.top_message;
                                z77 z77Var2 = s59Var.e;
                                if (z77Var2 != null && z77Var2.e1() != tL_quickReply.top_message) {
                                    s59Var.e = null;
                                }
                                arrayList3.add(s59Var);
                                t59Var.a(s59Var.b);
                            }
                            t59Var.l();
                            or7.f(t59Var.a).k(122, new Object[0]);
                            return;
                        default:
                            t59 t59Var3 = this.b;
                            ArrayList arrayList5 = t59Var3.b;
                            int i8 = t59Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            s59 c3 = t59Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                z77 z77Var3 = c3.e;
                                if (z77Var3 != null && z77Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = dgc.h(i8).e();
                                    vi7 a03 = vi7.a0(i8);
                                    a03.a.c(new r59(t59Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                s59 s59Var2 = new s59();
                                s59Var2.a = tL_quickReply2.shortcut_id;
                                s59Var2.b = tL_quickReply2.shortcut;
                                s59Var2.f = tL_quickReply2.count;
                                s59Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((s59) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(s59Var2);
                                t59Var3.a(s59Var2.b);
                            }
                            t59Var3.l();
                            or7.f(i8).k(122, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) {
                public final t59 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    s59 s59Var;
                    byte b = r3;
                    t59 t59Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = t59Var.a;
                            s59 c = t59Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                t59Var.b.remove(c);
                                t59Var.a(c.b);
                                int i4 = c.a;
                                vi7 a0 = vi7.a0(i3);
                                a0.a.c(new kg7(a0, i4, (byte) 5));
                                t59Var.l();
                                or7.f(i3).k(122, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            t59 t59Var2 = this.b;
                            int i5 = t59Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            s59 c2 = t59Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    t59Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                z77 z77Var = c2.e;
                                if (z77Var != null) {
                                    i2 = z77Var.e1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    t59Var2.l();
                                    or7.f(i5).k(122, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = dgc.h(i5).e();
                                vi7 a02 = vi7.a0(i5);
                                a02.a.c(new r59(t59Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = t59Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((s59) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            s59Var = (s59) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        s59Var = null;
                                    }
                                }
                                if (s59Var == null) {
                                    s59Var = new s59();
                                }
                                s59Var.a = tL_quickReply.shortcut_id;
                                s59Var.b = tL_quickReply.shortcut;
                                s59Var.f = tL_quickReply.count;
                                s59Var.c = i6;
                                s59Var.d = tL_quickReply.top_message;
                                z77 z77Var2 = s59Var.e;
                                if (z77Var2 != null && z77Var2.e1() != tL_quickReply.top_message) {
                                    s59Var.e = null;
                                }
                                arrayList3.add(s59Var);
                                t59Var.a(s59Var.b);
                            }
                            t59Var.l();
                            or7.f(t59Var.a).k(122, new Object[0]);
                            return;
                        default:
                            t59 t59Var3 = this.b;
                            ArrayList arrayList5 = t59Var3.b;
                            int i8 = t59Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            s59 c3 = t59Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                z77 z77Var3 = c3.e;
                                if (z77Var3 != null && z77Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = dgc.h(i8).e();
                                    vi7 a03 = vi7.a0(i8);
                                    a03.a.c(new r59(t59Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                s59 s59Var2 = new s59();
                                s59Var2.a = tL_quickReply2.shortcut_id;
                                s59Var2.b = tL_quickReply2.shortcut;
                                s59Var2.f = tL_quickReply2.count;
                                s59Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((s59) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(s59Var2);
                                t59Var3.a(s59Var2.b);
                            }
                            t59Var3.l();
                            or7.f(i8).k(122, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        } else {
            b(new Runnable(this) {
                public final t59 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    s59 s59Var;
                    byte b = r3;
                    t59 t59Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = t59Var.a;
                            s59 c = t59Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                t59Var.b.remove(c);
                                t59Var.a(c.b);
                                int i4 = c.a;
                                vi7 a0 = vi7.a0(i3);
                                a0.a.c(new kg7(a0, i4, (byte) 5));
                                t59Var.l();
                                or7.f(i3).k(122, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            t59 t59Var2 = this.b;
                            int i5 = t59Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            s59 c2 = t59Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    t59Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                z77 z77Var = c2.e;
                                if (z77Var != null) {
                                    i2 = z77Var.e1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    t59Var2.l();
                                    or7.f(i5).k(122, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = dgc.h(i5).e();
                                vi7 a02 = vi7.a0(i5);
                                a02.a.c(new r59(t59Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = t59Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((s59) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            s59Var = (s59) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        s59Var = null;
                                    }
                                }
                                if (s59Var == null) {
                                    s59Var = new s59();
                                }
                                s59Var.a = tL_quickReply.shortcut_id;
                                s59Var.b = tL_quickReply.shortcut;
                                s59Var.f = tL_quickReply.count;
                                s59Var.c = i6;
                                s59Var.d = tL_quickReply.top_message;
                                z77 z77Var2 = s59Var.e;
                                if (z77Var2 != null && z77Var2.e1() != tL_quickReply.top_message) {
                                    s59Var.e = null;
                                }
                                arrayList3.add(s59Var);
                                t59Var.a(s59Var.b);
                            }
                            t59Var.l();
                            or7.f(t59Var.a).k(122, new Object[0]);
                            return;
                        default:
                            t59 t59Var3 = this.b;
                            ArrayList arrayList5 = t59Var3.b;
                            int i8 = t59Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            s59 c3 = t59Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                z77 z77Var3 = c3.e;
                                if (z77Var3 != null && z77Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = dgc.h(i8).e();
                                    vi7 a03 = vi7.a0(i8);
                                    a03.a.c(new r59(t59Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                s59 s59Var2 = new s59();
                                s59Var2.a = tL_quickReply2.shortcut_id;
                                s59Var2.b = tL_quickReply2.shortcut;
                                s59Var2.f = tL_quickReply2.count;
                                s59Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((s59) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(s59Var2);
                                t59Var3.a(s59Var2.b);
                            }
                            t59Var3.l();
                            or7.f(i8).k(122, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        }
    }

    public final void k(int i, String str) {
        s59 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        TLRPC.TL_messages_editQuickReplyShortcut tL_messages_editQuickReplyShortcut = new TLRPC.TL_messages_editQuickReplyShortcut();
        tL_messages_editQuickReplyShortcut.shortcut_id = i;
        tL_messages_editQuickReplyShortcut.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editQuickReplyShortcut, new ag2((byte) 7));
        l();
        or7.f(i2).k(or7.F1, new Object[0]);
    }

    public final void l() {
        vi7 a0 = vi7.a0(this.a);
        a0.a.c(new b49(this, a0, (byte) 9));
    }
}
