package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class d89 {
    public static volatile d89[] g = new d89[4];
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

    public d89(int i) {
        this.a = i;
    }

    public static d89 f(int i) {
        d89 d89Var;
        d89 d89Var2 = g[i];
        if (d89Var2 == null) {
            synchronized (h[i]) {
                d89Var = g[i];
                if (d89Var == null) {
                    d89[] d89VarArr = g;
                    d89 d89Var3 = new d89(i);
                    d89VarArr[i] = d89Var3;
                    d89Var = d89Var3;
                }
            }
            return d89Var;
        }
        return d89Var2;
    }

    public static boolean g(String str) {
        if (!"hello".equalsIgnoreCase(str) && !"away".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public final void a(String str) {
        c89 c89Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                c89Var = (c89) obj;
                if (TextUtils.equals(str, c89Var.b)) {
                    break;
                }
            } else {
                c89Var = null;
                break;
            }
        }
        if (c89Var != null) {
            arrayList.remove(c89Var);
            yt7.f(this.a).k(yt7.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final c89 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            c89 c89Var = (c89) obj;
            if (c89Var.a == j) {
                return c89Var;
            }
        }
        return null;
    }

    public final c89 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            c89 c89Var = (c89) obj;
            if (TextUtils.equals(str, c89Var.b)) {
                return c89Var;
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
                if (!g(((c89) arrayList2.get(i)).b)) {
                    arrayList.add((c89) arrayList2.get(i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d89.i(java.lang.Runnable, boolean):void");
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new l86(this, ((TL_update.TL_updateQuickReplyMessage) update).message, str, i, (byte) 25));
            return true;
        } else if (update instanceof TL_update.TL_updateQuickReplies) {
            b(new Runnable(this) {
                public final d89 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    c89 c89Var;
                    byte b = r3;
                    d89 d89Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = d89Var.a;
                            c89 c = d89Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                d89Var.b.remove(c);
                                d89Var.a(c.b);
                                int i4 = c.a;
                                gk7 a0 = gk7.a0(i3);
                                a0.a.b(new vh7(a0, i4, (byte) 5));
                                d89Var.l();
                                yt7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            d89 d89Var2 = this.b;
                            int i5 = d89Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            c89 c2 = d89Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    d89Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                k97 k97Var = c2.e;
                                if (k97Var != null) {
                                    i2 = k97Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    d89Var2.l();
                                    yt7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = uic.h(i5).e();
                                gk7 a02 = gk7.a0(i5);
                                a02.a.b(new b89(d89Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = d89Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((c89) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            c89Var = (c89) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        c89Var = null;
                                    }
                                }
                                if (c89Var == null) {
                                    c89Var = new c89();
                                }
                                c89Var.a = tL_quickReply.shortcut_id;
                                c89Var.b = tL_quickReply.shortcut;
                                c89Var.f = tL_quickReply.count;
                                c89Var.c = i6;
                                c89Var.d = tL_quickReply.top_message;
                                k97 k97Var2 = c89Var.e;
                                if (k97Var2 != null && k97Var2.f1() != tL_quickReply.top_message) {
                                    c89Var.e = null;
                                }
                                arrayList3.add(c89Var);
                                d89Var.a(c89Var.b);
                            }
                            d89Var.l();
                            yt7.f(d89Var.a).k(124, new Object[0]);
                            return;
                        default:
                            d89 d89Var3 = this.b;
                            ArrayList arrayList5 = d89Var3.b;
                            int i8 = d89Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            c89 c3 = d89Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                k97 k97Var3 = c3.e;
                                if (k97Var3 != null && k97Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = uic.h(i8).e();
                                    gk7 a03 = gk7.a0(i8);
                                    a03.a.b(new b89(d89Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                c89 c89Var2 = new c89();
                                c89Var2.a = tL_quickReply2.shortcut_id;
                                c89Var2.b = tL_quickReply2.shortcut;
                                c89Var2.f = tL_quickReply2.count;
                                c89Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((c89) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(c89Var2);
                                d89Var3.a(c89Var2.b);
                            }
                            d89Var3.l();
                            yt7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateNewQuickReply) {
            b(new Runnable(this) {
                public final d89 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    c89 c89Var;
                    byte b = r3;
                    d89 d89Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = d89Var.a;
                            c89 c = d89Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                d89Var.b.remove(c);
                                d89Var.a(c.b);
                                int i4 = c.a;
                                gk7 a0 = gk7.a0(i3);
                                a0.a.b(new vh7(a0, i4, (byte) 5));
                                d89Var.l();
                                yt7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            d89 d89Var2 = this.b;
                            int i5 = d89Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            c89 c2 = d89Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    d89Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                k97 k97Var = c2.e;
                                if (k97Var != null) {
                                    i2 = k97Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    d89Var2.l();
                                    yt7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = uic.h(i5).e();
                                gk7 a02 = gk7.a0(i5);
                                a02.a.b(new b89(d89Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = d89Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((c89) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            c89Var = (c89) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        c89Var = null;
                                    }
                                }
                                if (c89Var == null) {
                                    c89Var = new c89();
                                }
                                c89Var.a = tL_quickReply.shortcut_id;
                                c89Var.b = tL_quickReply.shortcut;
                                c89Var.f = tL_quickReply.count;
                                c89Var.c = i6;
                                c89Var.d = tL_quickReply.top_message;
                                k97 k97Var2 = c89Var.e;
                                if (k97Var2 != null && k97Var2.f1() != tL_quickReply.top_message) {
                                    c89Var.e = null;
                                }
                                arrayList3.add(c89Var);
                                d89Var.a(c89Var.b);
                            }
                            d89Var.l();
                            yt7.f(d89Var.a).k(124, new Object[0]);
                            return;
                        default:
                            d89 d89Var3 = this.b;
                            ArrayList arrayList5 = d89Var3.b;
                            int i8 = d89Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            c89 c3 = d89Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                k97 k97Var3 = c3.e;
                                if (k97Var3 != null && k97Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = uic.h(i8).e();
                                    gk7 a03 = gk7.a0(i8);
                                    a03.a.b(new b89(d89Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                c89 c89Var2 = new c89();
                                c89Var2.a = tL_quickReply2.shortcut_id;
                                c89Var2.b = tL_quickReply2.shortcut;
                                c89Var2.f = tL_quickReply2.count;
                                c89Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((c89) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(c89Var2);
                                d89Var3.a(c89Var2.b);
                            }
                            d89Var3.l();
                            yt7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) {
                public final d89 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    c89 c89Var;
                    byte b = r3;
                    d89 d89Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = d89Var.a;
                            c89 c = d89Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                d89Var.b.remove(c);
                                d89Var.a(c.b);
                                int i4 = c.a;
                                gk7 a0 = gk7.a0(i3);
                                a0.a.b(new vh7(a0, i4, (byte) 5));
                                d89Var.l();
                                yt7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            d89 d89Var2 = this.b;
                            int i5 = d89Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            c89 c2 = d89Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    d89Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                k97 k97Var = c2.e;
                                if (k97Var != null) {
                                    i2 = k97Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    d89Var2.l();
                                    yt7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = uic.h(i5).e();
                                gk7 a02 = gk7.a0(i5);
                                a02.a.b(new b89(d89Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = d89Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((c89) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            c89Var = (c89) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        c89Var = null;
                                    }
                                }
                                if (c89Var == null) {
                                    c89Var = new c89();
                                }
                                c89Var.a = tL_quickReply.shortcut_id;
                                c89Var.b = tL_quickReply.shortcut;
                                c89Var.f = tL_quickReply.count;
                                c89Var.c = i6;
                                c89Var.d = tL_quickReply.top_message;
                                k97 k97Var2 = c89Var.e;
                                if (k97Var2 != null && k97Var2.f1() != tL_quickReply.top_message) {
                                    c89Var.e = null;
                                }
                                arrayList3.add(c89Var);
                                d89Var.a(c89Var.b);
                            }
                            d89Var.l();
                            yt7.f(d89Var.a).k(124, new Object[0]);
                            return;
                        default:
                            d89 d89Var3 = this.b;
                            ArrayList arrayList5 = d89Var3.b;
                            int i8 = d89Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            c89 c3 = d89Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                k97 k97Var3 = c3.e;
                                if (k97Var3 != null && k97Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = uic.h(i8).e();
                                    gk7 a03 = gk7.a0(i8);
                                    a03.a.b(new b89(d89Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                c89 c89Var2 = new c89();
                                c89Var2.a = tL_quickReply2.shortcut_id;
                                c89Var2.b = tL_quickReply2.shortcut;
                                c89Var2.f = tL_quickReply2.count;
                                c89Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((c89) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(c89Var2);
                                d89Var3.a(c89Var2.b);
                            }
                            d89Var3.l();
                            yt7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        } else {
            b(new Runnable(this) {
                public final d89 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    c89 c89Var;
                    byte b = r3;
                    d89 d89Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = d89Var.a;
                            c89 c = d89Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                d89Var.b.remove(c);
                                d89Var.a(c.b);
                                int i4 = c.a;
                                gk7 a0 = gk7.a0(i3);
                                a0.a.b(new vh7(a0, i4, (byte) 5));
                                d89Var.l();
                                yt7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            d89 d89Var2 = this.b;
                            int i5 = d89Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            c89 c2 = d89Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    d89Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                k97 k97Var = c2.e;
                                if (k97Var != null) {
                                    i2 = k97Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    d89Var2.l();
                                    yt7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = uic.h(i5).e();
                                gk7 a02 = gk7.a0(i5);
                                a02.a.b(new b89(d89Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = d89Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((c89) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            c89Var = (c89) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        c89Var = null;
                                    }
                                }
                                if (c89Var == null) {
                                    c89Var = new c89();
                                }
                                c89Var.a = tL_quickReply.shortcut_id;
                                c89Var.b = tL_quickReply.shortcut;
                                c89Var.f = tL_quickReply.count;
                                c89Var.c = i6;
                                c89Var.d = tL_quickReply.top_message;
                                k97 k97Var2 = c89Var.e;
                                if (k97Var2 != null && k97Var2.f1() != tL_quickReply.top_message) {
                                    c89Var.e = null;
                                }
                                arrayList3.add(c89Var);
                                d89Var.a(c89Var.b);
                            }
                            d89Var.l();
                            yt7.f(d89Var.a).k(124, new Object[0]);
                            return;
                        default:
                            d89 d89Var3 = this.b;
                            ArrayList arrayList5 = d89Var3.b;
                            int i8 = d89Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            c89 c3 = d89Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                k97 k97Var3 = c3.e;
                                if (k97Var3 != null && k97Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = uic.h(i8).e();
                                    gk7 a03 = gk7.a0(i8);
                                    a03.a.b(new b89(d89Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                c89 c89Var2 = new c89();
                                c89Var2.a = tL_quickReply2.shortcut_id;
                                c89Var2.b = tL_quickReply2.shortcut;
                                c89Var2.f = tL_quickReply2.count;
                                c89Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((c89) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(c89Var2);
                                d89Var3.a(c89Var2.b);
                            }
                            d89Var3.l();
                            yt7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        }
    }

    public final void k(int i, String str) {
        c89 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        TLRPC.TL_messages_editQuickReplyShortcut tL_messages_editQuickReplyShortcut = new TLRPC.TL_messages_editQuickReplyShortcut();
        tL_messages_editQuickReplyShortcut.shortcut_id = i;
        tL_messages_editQuickReplyShortcut.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editQuickReplyShortcut, new sg2((byte) 7));
        l();
        yt7.f(i2).k(yt7.H1, new Object[0]);
    }

    public final void l() {
        gk7 a0 = gk7.a0(this.a);
        a0.a.b(new zy8(this, a0, (byte) 19));
    }
}
