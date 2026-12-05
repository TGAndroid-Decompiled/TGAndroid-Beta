package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class u79 {
    public static volatile u79[] g = new u79[4];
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

    public u79(int i) {
        this.a = i;
    }

    public static u79 f(int i) {
        u79 u79Var;
        u79 u79Var2 = g[i];
        if (u79Var2 == null) {
            synchronized (h[i]) {
                u79Var = g[i];
                if (u79Var == null) {
                    u79[] u79VarArr = g;
                    u79 u79Var3 = new u79(i);
                    u79VarArr[i] = u79Var3;
                    u79Var = u79Var3;
                }
            }
            return u79Var;
        }
        return u79Var2;
    }

    public static boolean g(String str) {
        if (!"hello".equalsIgnoreCase(str) && !"away".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public final void a(String str) {
        t79 t79Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                t79Var = (t79) obj;
                if (TextUtils.equals(str, t79Var.b)) {
                    break;
                }
            } else {
                t79Var = null;
                break;
            }
        }
        if (t79Var != null) {
            arrayList.remove(t79Var);
            rt7.f(this.a).k(rt7.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final t79 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            t79 t79Var = (t79) obj;
            if (t79Var.a == j) {
                return t79Var;
            }
        }
        return null;
    }

    public final t79 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            t79 t79Var = (t79) obj;
            if (TextUtils.equals(str, t79Var.b)) {
                return t79Var;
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
                if (!g(((t79) arrayList2.get(i)).b)) {
                    arrayList.add((t79) arrayList2.get(i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u79.i(java.lang.Runnable, boolean):void");
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new g86(this, ((TL_update.TL_updateQuickReplyMessage) update).message, str, i, (byte) 24));
            return true;
        } else if (update instanceof TL_update.TL_updateQuickReplies) {
            b(new Runnable(this) {
                public final u79 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    t79 t79Var;
                    byte b = r3;
                    u79 u79Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = u79Var.a;
                            t79 c = u79Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                u79Var.b.remove(c);
                                u79Var.a(c.b);
                                int i4 = c.a;
                                ak7 a0 = ak7.a0(i3);
                                a0.a.b(new ph7(a0, i4, (byte) 5));
                                u79Var.l();
                                rt7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            u79 u79Var2 = this.b;
                            int i5 = u79Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            t79 c2 = u79Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    u79Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                e97 e97Var = c2.e;
                                if (e97Var != null) {
                                    i2 = e97Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    u79Var2.l();
                                    rt7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = nic.h(i5).e();
                                ak7 a02 = ak7.a0(i5);
                                a02.a.b(new s79(u79Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = u79Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((t79) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            t79Var = (t79) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        t79Var = null;
                                    }
                                }
                                if (t79Var == null) {
                                    t79Var = new t79();
                                }
                                t79Var.a = tL_quickReply.shortcut_id;
                                t79Var.b = tL_quickReply.shortcut;
                                t79Var.f = tL_quickReply.count;
                                t79Var.c = i6;
                                t79Var.d = tL_quickReply.top_message;
                                e97 e97Var2 = t79Var.e;
                                if (e97Var2 != null && e97Var2.f1() != tL_quickReply.top_message) {
                                    t79Var.e = null;
                                }
                                arrayList3.add(t79Var);
                                u79Var.a(t79Var.b);
                            }
                            u79Var.l();
                            rt7.f(u79Var.a).k(124, new Object[0]);
                            return;
                        default:
                            u79 u79Var3 = this.b;
                            ArrayList arrayList5 = u79Var3.b;
                            int i8 = u79Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            t79 c3 = u79Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                e97 e97Var3 = c3.e;
                                if (e97Var3 != null && e97Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = nic.h(i8).e();
                                    ak7 a03 = ak7.a0(i8);
                                    a03.a.b(new s79(u79Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                t79 t79Var2 = new t79();
                                t79Var2.a = tL_quickReply2.shortcut_id;
                                t79Var2.b = tL_quickReply2.shortcut;
                                t79Var2.f = tL_quickReply2.count;
                                t79Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((t79) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(t79Var2);
                                u79Var3.a(t79Var2.b);
                            }
                            u79Var3.l();
                            rt7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateNewQuickReply) {
            b(new Runnable(this) {
                public final u79 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    t79 t79Var;
                    byte b = r3;
                    u79 u79Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = u79Var.a;
                            t79 c = u79Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                u79Var.b.remove(c);
                                u79Var.a(c.b);
                                int i4 = c.a;
                                ak7 a0 = ak7.a0(i3);
                                a0.a.b(new ph7(a0, i4, (byte) 5));
                                u79Var.l();
                                rt7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            u79 u79Var2 = this.b;
                            int i5 = u79Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            t79 c2 = u79Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    u79Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                e97 e97Var = c2.e;
                                if (e97Var != null) {
                                    i2 = e97Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    u79Var2.l();
                                    rt7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = nic.h(i5).e();
                                ak7 a02 = ak7.a0(i5);
                                a02.a.b(new s79(u79Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = u79Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((t79) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            t79Var = (t79) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        t79Var = null;
                                    }
                                }
                                if (t79Var == null) {
                                    t79Var = new t79();
                                }
                                t79Var.a = tL_quickReply.shortcut_id;
                                t79Var.b = tL_quickReply.shortcut;
                                t79Var.f = tL_quickReply.count;
                                t79Var.c = i6;
                                t79Var.d = tL_quickReply.top_message;
                                e97 e97Var2 = t79Var.e;
                                if (e97Var2 != null && e97Var2.f1() != tL_quickReply.top_message) {
                                    t79Var.e = null;
                                }
                                arrayList3.add(t79Var);
                                u79Var.a(t79Var.b);
                            }
                            u79Var.l();
                            rt7.f(u79Var.a).k(124, new Object[0]);
                            return;
                        default:
                            u79 u79Var3 = this.b;
                            ArrayList arrayList5 = u79Var3.b;
                            int i8 = u79Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            t79 c3 = u79Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                e97 e97Var3 = c3.e;
                                if (e97Var3 != null && e97Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = nic.h(i8).e();
                                    ak7 a03 = ak7.a0(i8);
                                    a03.a.b(new s79(u79Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                t79 t79Var2 = new t79();
                                t79Var2.a = tL_quickReply2.shortcut_id;
                                t79Var2.b = tL_quickReply2.shortcut;
                                t79Var2.f = tL_quickReply2.count;
                                t79Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((t79) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(t79Var2);
                                u79Var3.a(t79Var2.b);
                            }
                            u79Var3.l();
                            rt7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) {
                public final u79 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    t79 t79Var;
                    byte b = r3;
                    u79 u79Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = u79Var.a;
                            t79 c = u79Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                u79Var.b.remove(c);
                                u79Var.a(c.b);
                                int i4 = c.a;
                                ak7 a0 = ak7.a0(i3);
                                a0.a.b(new ph7(a0, i4, (byte) 5));
                                u79Var.l();
                                rt7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            u79 u79Var2 = this.b;
                            int i5 = u79Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            t79 c2 = u79Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    u79Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                e97 e97Var = c2.e;
                                if (e97Var != null) {
                                    i2 = e97Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    u79Var2.l();
                                    rt7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = nic.h(i5).e();
                                ak7 a02 = ak7.a0(i5);
                                a02.a.b(new s79(u79Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = u79Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((t79) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            t79Var = (t79) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        t79Var = null;
                                    }
                                }
                                if (t79Var == null) {
                                    t79Var = new t79();
                                }
                                t79Var.a = tL_quickReply.shortcut_id;
                                t79Var.b = tL_quickReply.shortcut;
                                t79Var.f = tL_quickReply.count;
                                t79Var.c = i6;
                                t79Var.d = tL_quickReply.top_message;
                                e97 e97Var2 = t79Var.e;
                                if (e97Var2 != null && e97Var2.f1() != tL_quickReply.top_message) {
                                    t79Var.e = null;
                                }
                                arrayList3.add(t79Var);
                                u79Var.a(t79Var.b);
                            }
                            u79Var.l();
                            rt7.f(u79Var.a).k(124, new Object[0]);
                            return;
                        default:
                            u79 u79Var3 = this.b;
                            ArrayList arrayList5 = u79Var3.b;
                            int i8 = u79Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            t79 c3 = u79Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                e97 e97Var3 = c3.e;
                                if (e97Var3 != null && e97Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = nic.h(i8).e();
                                    ak7 a03 = ak7.a0(i8);
                                    a03.a.b(new s79(u79Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                t79 t79Var2 = new t79();
                                t79Var2.a = tL_quickReply2.shortcut_id;
                                t79Var2.b = tL_quickReply2.shortcut;
                                t79Var2.f = tL_quickReply2.count;
                                t79Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((t79) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(t79Var2);
                                u79Var3.a(t79Var2.b);
                            }
                            u79Var3.l();
                            rt7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        } else {
            b(new Runnable(this) {
                public final u79 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    t79 t79Var;
                    byte b = r3;
                    u79 u79Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = u79Var.a;
                            t79 c = u79Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                u79Var.b.remove(c);
                                u79Var.a(c.b);
                                int i4 = c.a;
                                ak7 a0 = ak7.a0(i3);
                                a0.a.b(new ph7(a0, i4, (byte) 5));
                                u79Var.l();
                                rt7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            u79 u79Var2 = this.b;
                            int i5 = u79Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            t79 c2 = u79Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    u79Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                e97 e97Var = c2.e;
                                if (e97Var != null) {
                                    i2 = e97Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    u79Var2.l();
                                    rt7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = nic.h(i5).e();
                                ak7 a02 = ak7.a0(i5);
                                a02.a.b(new s79(u79Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = u79Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((t79) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            t79Var = (t79) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        t79Var = null;
                                    }
                                }
                                if (t79Var == null) {
                                    t79Var = new t79();
                                }
                                t79Var.a = tL_quickReply.shortcut_id;
                                t79Var.b = tL_quickReply.shortcut;
                                t79Var.f = tL_quickReply.count;
                                t79Var.c = i6;
                                t79Var.d = tL_quickReply.top_message;
                                e97 e97Var2 = t79Var.e;
                                if (e97Var2 != null && e97Var2.f1() != tL_quickReply.top_message) {
                                    t79Var.e = null;
                                }
                                arrayList3.add(t79Var);
                                u79Var.a(t79Var.b);
                            }
                            u79Var.l();
                            rt7.f(u79Var.a).k(124, new Object[0]);
                            return;
                        default:
                            u79 u79Var3 = this.b;
                            ArrayList arrayList5 = u79Var3.b;
                            int i8 = u79Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            t79 c3 = u79Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                e97 e97Var3 = c3.e;
                                if (e97Var3 != null && e97Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = nic.h(i8).e();
                                    ak7 a03 = ak7.a0(i8);
                                    a03.a.b(new s79(u79Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                t79 t79Var2 = new t79();
                                t79Var2.a = tL_quickReply2.shortcut_id;
                                t79Var2.b = tL_quickReply2.shortcut;
                                t79Var2.f = tL_quickReply2.count;
                                t79Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((t79) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(t79Var2);
                                u79Var3.a(t79Var2.b);
                            }
                            u79Var3.l();
                            rt7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        }
    }

    public final void k(int i, String str) {
        t79 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        TLRPC.TL_messages_editQuickReplyShortcut tL_messages_editQuickReplyShortcut = new TLRPC.TL_messages_editQuickReplyShortcut();
        tL_messages_editQuickReplyShortcut.shortcut_id = i;
        tL_messages_editQuickReplyShortcut.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editQuickReplyShortcut, new ng2((byte) 7));
        l();
        rt7.f(i2).k(rt7.H1, new Object[0]);
    }

    public final void l() {
        ak7 a0 = ak7.a0(this.a);
        a0.a.b(new qy8(this, a0, (byte) 19));
    }
}
