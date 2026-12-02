package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class l69 {
    public static volatile l69[] g = new l69[4];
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

    public l69(int i) {
        this.a = i;
    }

    public static l69 f(int i) {
        l69 l69Var;
        l69 l69Var2 = g[i];
        if (l69Var2 == null) {
            synchronized (h[i]) {
                l69Var = g[i];
                if (l69Var == null) {
                    l69[] l69VarArr = g;
                    l69 l69Var3 = new l69(i);
                    l69VarArr[i] = l69Var3;
                    l69Var = l69Var3;
                }
            }
            return l69Var;
        }
        return l69Var2;
    }

    public static boolean g(String str) {
        if (!"hello".equalsIgnoreCase(str) && !"away".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public final void a(String str) {
        k69 k69Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                k69Var = (k69) obj;
                if (TextUtils.equals(str, k69Var.b)) {
                    break;
                }
            } else {
                k69Var = null;
                break;
            }
        }
        if (k69Var != null) {
            arrayList.remove(k69Var);
            es7.f(this.a).k(es7.F1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final k69 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            k69 k69Var = (k69) obj;
            if (k69Var.a == j) {
                return k69Var;
            }
        }
        return null;
    }

    public final k69 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            k69 k69Var = (k69) obj;
            if (TextUtils.equals(str, k69Var.b)) {
                return k69Var;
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
                if (!g(((k69) arrayList2.get(i)).b)) {
                    arrayList.add((k69) arrayList2.get(i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l69.i(java.lang.Runnable, boolean):void");
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new v76(this, ((TL_update.TL_updateQuickReplyMessage) update).message, str, i, (byte) 24));
            return true;
        } else if (update instanceof TL_update.TL_updateQuickReplies) {
            b(new Runnable(this) {
                public final l69 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    k69 k69Var;
                    byte b = r3;
                    l69 l69Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = l69Var.a;
                            k69 c = l69Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                l69Var.b.remove(c);
                                l69Var.a(c.b);
                                int i4 = c.a;
                                pj7 a0 = pj7.a0(i3);
                                a0.a.c(new eh7(a0, i4, (byte) 5));
                                l69Var.l();
                                es7.f(i3).k(122, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            l69 l69Var2 = this.b;
                            int i5 = l69Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            k69 c2 = l69Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    l69Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                t87 t87Var = c2.e;
                                if (t87Var != null) {
                                    i2 = t87Var.e1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    l69Var2.l();
                                    es7.f(i5).k(122, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = ygc.h(i5).e();
                                pj7 a02 = pj7.a0(i5);
                                a02.a.c(new j69(l69Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = l69Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((k69) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            k69Var = (k69) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        k69Var = null;
                                    }
                                }
                                if (k69Var == null) {
                                    k69Var = new k69();
                                }
                                k69Var.a = tL_quickReply.shortcut_id;
                                k69Var.b = tL_quickReply.shortcut;
                                k69Var.f = tL_quickReply.count;
                                k69Var.c = i6;
                                k69Var.d = tL_quickReply.top_message;
                                t87 t87Var2 = k69Var.e;
                                if (t87Var2 != null && t87Var2.e1() != tL_quickReply.top_message) {
                                    k69Var.e = null;
                                }
                                arrayList3.add(k69Var);
                                l69Var.a(k69Var.b);
                            }
                            l69Var.l();
                            es7.f(l69Var.a).k(122, new Object[0]);
                            return;
                        default:
                            l69 l69Var3 = this.b;
                            ArrayList arrayList5 = l69Var3.b;
                            int i8 = l69Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            k69 c3 = l69Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                t87 t87Var3 = c3.e;
                                if (t87Var3 != null && t87Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = ygc.h(i8).e();
                                    pj7 a03 = pj7.a0(i8);
                                    a03.a.c(new j69(l69Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                k69 k69Var2 = new k69();
                                k69Var2.a = tL_quickReply2.shortcut_id;
                                k69Var2.b = tL_quickReply2.shortcut;
                                k69Var2.f = tL_quickReply2.count;
                                k69Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((k69) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(k69Var2);
                                l69Var3.a(k69Var2.b);
                            }
                            l69Var3.l();
                            es7.f(i8).k(122, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateNewQuickReply) {
            b(new Runnable(this) {
                public final l69 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    k69 k69Var;
                    byte b = r3;
                    l69 l69Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = l69Var.a;
                            k69 c = l69Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                l69Var.b.remove(c);
                                l69Var.a(c.b);
                                int i4 = c.a;
                                pj7 a0 = pj7.a0(i3);
                                a0.a.c(new eh7(a0, i4, (byte) 5));
                                l69Var.l();
                                es7.f(i3).k(122, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            l69 l69Var2 = this.b;
                            int i5 = l69Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            k69 c2 = l69Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    l69Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                t87 t87Var = c2.e;
                                if (t87Var != null) {
                                    i2 = t87Var.e1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    l69Var2.l();
                                    es7.f(i5).k(122, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = ygc.h(i5).e();
                                pj7 a02 = pj7.a0(i5);
                                a02.a.c(new j69(l69Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = l69Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((k69) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            k69Var = (k69) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        k69Var = null;
                                    }
                                }
                                if (k69Var == null) {
                                    k69Var = new k69();
                                }
                                k69Var.a = tL_quickReply.shortcut_id;
                                k69Var.b = tL_quickReply.shortcut;
                                k69Var.f = tL_quickReply.count;
                                k69Var.c = i6;
                                k69Var.d = tL_quickReply.top_message;
                                t87 t87Var2 = k69Var.e;
                                if (t87Var2 != null && t87Var2.e1() != tL_quickReply.top_message) {
                                    k69Var.e = null;
                                }
                                arrayList3.add(k69Var);
                                l69Var.a(k69Var.b);
                            }
                            l69Var.l();
                            es7.f(l69Var.a).k(122, new Object[0]);
                            return;
                        default:
                            l69 l69Var3 = this.b;
                            ArrayList arrayList5 = l69Var3.b;
                            int i8 = l69Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            k69 c3 = l69Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                t87 t87Var3 = c3.e;
                                if (t87Var3 != null && t87Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = ygc.h(i8).e();
                                    pj7 a03 = pj7.a0(i8);
                                    a03.a.c(new j69(l69Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                k69 k69Var2 = new k69();
                                k69Var2.a = tL_quickReply2.shortcut_id;
                                k69Var2.b = tL_quickReply2.shortcut;
                                k69Var2.f = tL_quickReply2.count;
                                k69Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((k69) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(k69Var2);
                                l69Var3.a(k69Var2.b);
                            }
                            l69Var3.l();
                            es7.f(i8).k(122, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) {
                public final l69 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    k69 k69Var;
                    byte b = r3;
                    l69 l69Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = l69Var.a;
                            k69 c = l69Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                l69Var.b.remove(c);
                                l69Var.a(c.b);
                                int i4 = c.a;
                                pj7 a0 = pj7.a0(i3);
                                a0.a.c(new eh7(a0, i4, (byte) 5));
                                l69Var.l();
                                es7.f(i3).k(122, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            l69 l69Var2 = this.b;
                            int i5 = l69Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            k69 c2 = l69Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    l69Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                t87 t87Var = c2.e;
                                if (t87Var != null) {
                                    i2 = t87Var.e1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    l69Var2.l();
                                    es7.f(i5).k(122, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = ygc.h(i5).e();
                                pj7 a02 = pj7.a0(i5);
                                a02.a.c(new j69(l69Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = l69Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((k69) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            k69Var = (k69) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        k69Var = null;
                                    }
                                }
                                if (k69Var == null) {
                                    k69Var = new k69();
                                }
                                k69Var.a = tL_quickReply.shortcut_id;
                                k69Var.b = tL_quickReply.shortcut;
                                k69Var.f = tL_quickReply.count;
                                k69Var.c = i6;
                                k69Var.d = tL_quickReply.top_message;
                                t87 t87Var2 = k69Var.e;
                                if (t87Var2 != null && t87Var2.e1() != tL_quickReply.top_message) {
                                    k69Var.e = null;
                                }
                                arrayList3.add(k69Var);
                                l69Var.a(k69Var.b);
                            }
                            l69Var.l();
                            es7.f(l69Var.a).k(122, new Object[0]);
                            return;
                        default:
                            l69 l69Var3 = this.b;
                            ArrayList arrayList5 = l69Var3.b;
                            int i8 = l69Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            k69 c3 = l69Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                t87 t87Var3 = c3.e;
                                if (t87Var3 != null && t87Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = ygc.h(i8).e();
                                    pj7 a03 = pj7.a0(i8);
                                    a03.a.c(new j69(l69Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                k69 k69Var2 = new k69();
                                k69Var2.a = tL_quickReply2.shortcut_id;
                                k69Var2.b = tL_quickReply2.shortcut;
                                k69Var2.f = tL_quickReply2.count;
                                k69Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((k69) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(k69Var2);
                                l69Var3.a(k69Var2.b);
                            }
                            l69Var3.l();
                            es7.f(i8).k(122, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        } else {
            b(new Runnable(this) {
                public final l69 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    k69 k69Var;
                    byte b = r3;
                    l69 l69Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = l69Var.a;
                            k69 c = l69Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                l69Var.b.remove(c);
                                l69Var.a(c.b);
                                int i4 = c.a;
                                pj7 a0 = pj7.a0(i3);
                                a0.a.c(new eh7(a0, i4, (byte) 5));
                                l69Var.l();
                                es7.f(i3).k(122, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            l69 l69Var2 = this.b;
                            int i5 = l69Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            k69 c2 = l69Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    l69Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                t87 t87Var = c2.e;
                                if (t87Var != null) {
                                    i2 = t87Var.e1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    l69Var2.l();
                                    es7.f(i5).k(122, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = ygc.h(i5).e();
                                pj7 a02 = pj7.a0(i5);
                                a02.a.c(new j69(l69Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = l69Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((k69) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            k69Var = (k69) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        k69Var = null;
                                    }
                                }
                                if (k69Var == null) {
                                    k69Var = new k69();
                                }
                                k69Var.a = tL_quickReply.shortcut_id;
                                k69Var.b = tL_quickReply.shortcut;
                                k69Var.f = tL_quickReply.count;
                                k69Var.c = i6;
                                k69Var.d = tL_quickReply.top_message;
                                t87 t87Var2 = k69Var.e;
                                if (t87Var2 != null && t87Var2.e1() != tL_quickReply.top_message) {
                                    k69Var.e = null;
                                }
                                arrayList3.add(k69Var);
                                l69Var.a(k69Var.b);
                            }
                            l69Var.l();
                            es7.f(l69Var.a).k(122, new Object[0]);
                            return;
                        default:
                            l69 l69Var3 = this.b;
                            ArrayList arrayList5 = l69Var3.b;
                            int i8 = l69Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            k69 c3 = l69Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                t87 t87Var3 = c3.e;
                                if (t87Var3 != null && t87Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = ygc.h(i8).e();
                                    pj7 a03 = pj7.a0(i8);
                                    a03.a.c(new j69(l69Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                k69 k69Var2 = new k69();
                                k69Var2.a = tL_quickReply2.shortcut_id;
                                k69Var2.b = tL_quickReply2.shortcut;
                                k69Var2.f = tL_quickReply2.count;
                                k69Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((k69) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(k69Var2);
                                l69Var3.a(k69Var2.b);
                            }
                            l69Var3.l();
                            es7.f(i8).k(122, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        }
    }

    public final void k(int i, String str) {
        k69 c = c(i);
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
        es7.f(i2).k(es7.F1, new Object[0]);
    }

    public final void l() {
        pj7 a0 = pj7.a0(this.a);
        a0.a.c(new s49(this, a0, (byte) 9));
    }
}
