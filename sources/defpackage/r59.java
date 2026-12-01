package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class r59 {
    public static volatile r59[] g = new r59[4];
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

    public r59(int i) {
        this.a = i;
    }

    public static r59 f(int i) {
        r59 r59Var;
        r59 r59Var2 = g[i];
        if (r59Var2 == null) {
            synchronized (h[i]) {
                r59Var = g[i];
                if (r59Var == null) {
                    r59[] r59VarArr = g;
                    r59 r59Var3 = new r59(i);
                    r59VarArr[i] = r59Var3;
                    r59Var = r59Var3;
                }
            }
            return r59Var;
        }
        return r59Var2;
    }

    public static boolean g(String str) {
        if (!"hello".equalsIgnoreCase(str) && !"away".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public final void a(String str) {
        q59 q59Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                q59Var = (q59) obj;
                if (TextUtils.equals(str, q59Var.b)) {
                    break;
                }
            } else {
                q59Var = null;
                break;
            }
        }
        if (q59Var != null) {
            arrayList.remove(q59Var);
            nr7.f(this.a).k(nr7.F1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final q59 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            q59 q59Var = (q59) obj;
            if (q59Var.a == j) {
                return q59Var;
            }
        }
        return null;
    }

    public final q59 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            q59 q59Var = (q59) obj;
            if (TextUtils.equals(str, q59Var.b)) {
                return q59Var;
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
                if (!g(((q59) arrayList2.get(i)).b)) {
                    arrayList.add((q59) arrayList2.get(i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r59.i(java.lang.Runnable, boolean):void");
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new b76(this, ((TL_update.TL_updateQuickReplyMessage) update).message, str, i, (byte) 23));
            return true;
        } else if (update instanceof TL_update.TL_updateQuickReplies) {
            b(new Runnable(this) {
                public final r59 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    q59 q59Var;
                    byte b = r3;
                    r59 r59Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = r59Var.a;
                            q59 c = r59Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                r59Var.b.remove(c);
                                r59Var.a(c.b);
                                int i4 = c.a;
                                vi7 a0 = vi7.a0(i3);
                                a0.a.c(new ng7(a0, i4, (byte) 5));
                                r59Var.l();
                                nr7.f(i3).k(122, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            r59 r59Var2 = this.b;
                            int i5 = r59Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            q59 c2 = r59Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    r59Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                a87 a87Var = c2.e;
                                if (a87Var != null) {
                                    i2 = a87Var.e1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    r59Var2.l();
                                    nr7.f(i5).k(122, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = bgc.h(i5).e();
                                vi7 a02 = vi7.a0(i5);
                                a02.a.c(new p59(r59Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = r59Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((q59) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            q59Var = (q59) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        q59Var = null;
                                    }
                                }
                                if (q59Var == null) {
                                    q59Var = new q59();
                                }
                                q59Var.a = tL_quickReply.shortcut_id;
                                q59Var.b = tL_quickReply.shortcut;
                                q59Var.f = tL_quickReply.count;
                                q59Var.c = i6;
                                q59Var.d = tL_quickReply.top_message;
                                a87 a87Var2 = q59Var.e;
                                if (a87Var2 != null && a87Var2.e1() != tL_quickReply.top_message) {
                                    q59Var.e = null;
                                }
                                arrayList3.add(q59Var);
                                r59Var.a(q59Var.b);
                            }
                            r59Var.l();
                            nr7.f(r59Var.a).k(122, new Object[0]);
                            return;
                        default:
                            r59 r59Var3 = this.b;
                            ArrayList arrayList5 = r59Var3.b;
                            int i8 = r59Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            q59 c3 = r59Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                a87 a87Var3 = c3.e;
                                if (a87Var3 != null && a87Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = bgc.h(i8).e();
                                    vi7 a03 = vi7.a0(i8);
                                    a03.a.c(new p59(r59Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                q59 q59Var2 = new q59();
                                q59Var2.a = tL_quickReply2.shortcut_id;
                                q59Var2.b = tL_quickReply2.shortcut;
                                q59Var2.f = tL_quickReply2.count;
                                q59Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((q59) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(q59Var2);
                                r59Var3.a(q59Var2.b);
                            }
                            r59Var3.l();
                            nr7.f(i8).k(122, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateNewQuickReply) {
            b(new Runnable(this) {
                public final r59 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    q59 q59Var;
                    byte b = r3;
                    r59 r59Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = r59Var.a;
                            q59 c = r59Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                r59Var.b.remove(c);
                                r59Var.a(c.b);
                                int i4 = c.a;
                                vi7 a0 = vi7.a0(i3);
                                a0.a.c(new ng7(a0, i4, (byte) 5));
                                r59Var.l();
                                nr7.f(i3).k(122, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            r59 r59Var2 = this.b;
                            int i5 = r59Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            q59 c2 = r59Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    r59Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                a87 a87Var = c2.e;
                                if (a87Var != null) {
                                    i2 = a87Var.e1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    r59Var2.l();
                                    nr7.f(i5).k(122, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = bgc.h(i5).e();
                                vi7 a02 = vi7.a0(i5);
                                a02.a.c(new p59(r59Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = r59Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((q59) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            q59Var = (q59) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        q59Var = null;
                                    }
                                }
                                if (q59Var == null) {
                                    q59Var = new q59();
                                }
                                q59Var.a = tL_quickReply.shortcut_id;
                                q59Var.b = tL_quickReply.shortcut;
                                q59Var.f = tL_quickReply.count;
                                q59Var.c = i6;
                                q59Var.d = tL_quickReply.top_message;
                                a87 a87Var2 = q59Var.e;
                                if (a87Var2 != null && a87Var2.e1() != tL_quickReply.top_message) {
                                    q59Var.e = null;
                                }
                                arrayList3.add(q59Var);
                                r59Var.a(q59Var.b);
                            }
                            r59Var.l();
                            nr7.f(r59Var.a).k(122, new Object[0]);
                            return;
                        default:
                            r59 r59Var3 = this.b;
                            ArrayList arrayList5 = r59Var3.b;
                            int i8 = r59Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            q59 c3 = r59Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                a87 a87Var3 = c3.e;
                                if (a87Var3 != null && a87Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = bgc.h(i8).e();
                                    vi7 a03 = vi7.a0(i8);
                                    a03.a.c(new p59(r59Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                q59 q59Var2 = new q59();
                                q59Var2.a = tL_quickReply2.shortcut_id;
                                q59Var2.b = tL_quickReply2.shortcut;
                                q59Var2.f = tL_quickReply2.count;
                                q59Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((q59) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(q59Var2);
                                r59Var3.a(q59Var2.b);
                            }
                            r59Var3.l();
                            nr7.f(i8).k(122, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) {
                public final r59 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    q59 q59Var;
                    byte b = r3;
                    r59 r59Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = r59Var.a;
                            q59 c = r59Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                r59Var.b.remove(c);
                                r59Var.a(c.b);
                                int i4 = c.a;
                                vi7 a0 = vi7.a0(i3);
                                a0.a.c(new ng7(a0, i4, (byte) 5));
                                r59Var.l();
                                nr7.f(i3).k(122, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            r59 r59Var2 = this.b;
                            int i5 = r59Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            q59 c2 = r59Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    r59Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                a87 a87Var = c2.e;
                                if (a87Var != null) {
                                    i2 = a87Var.e1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    r59Var2.l();
                                    nr7.f(i5).k(122, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = bgc.h(i5).e();
                                vi7 a02 = vi7.a0(i5);
                                a02.a.c(new p59(r59Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = r59Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((q59) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            q59Var = (q59) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        q59Var = null;
                                    }
                                }
                                if (q59Var == null) {
                                    q59Var = new q59();
                                }
                                q59Var.a = tL_quickReply.shortcut_id;
                                q59Var.b = tL_quickReply.shortcut;
                                q59Var.f = tL_quickReply.count;
                                q59Var.c = i6;
                                q59Var.d = tL_quickReply.top_message;
                                a87 a87Var2 = q59Var.e;
                                if (a87Var2 != null && a87Var2.e1() != tL_quickReply.top_message) {
                                    q59Var.e = null;
                                }
                                arrayList3.add(q59Var);
                                r59Var.a(q59Var.b);
                            }
                            r59Var.l();
                            nr7.f(r59Var.a).k(122, new Object[0]);
                            return;
                        default:
                            r59 r59Var3 = this.b;
                            ArrayList arrayList5 = r59Var3.b;
                            int i8 = r59Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            q59 c3 = r59Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                a87 a87Var3 = c3.e;
                                if (a87Var3 != null && a87Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = bgc.h(i8).e();
                                    vi7 a03 = vi7.a0(i8);
                                    a03.a.c(new p59(r59Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                q59 q59Var2 = new q59();
                                q59Var2.a = tL_quickReply2.shortcut_id;
                                q59Var2.b = tL_quickReply2.shortcut;
                                q59Var2.f = tL_quickReply2.count;
                                q59Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((q59) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(q59Var2);
                                r59Var3.a(q59Var2.b);
                            }
                            r59Var3.l();
                            nr7.f(i8).k(122, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        } else {
            b(new Runnable(this) {
                public final r59 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    q59 q59Var;
                    byte b = r3;
                    r59 r59Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = r59Var.a;
                            q59 c = r59Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                r59Var.b.remove(c);
                                r59Var.a(c.b);
                                int i4 = c.a;
                                vi7 a0 = vi7.a0(i3);
                                a0.a.c(new ng7(a0, i4, (byte) 5));
                                r59Var.l();
                                nr7.f(i3).k(122, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            r59 r59Var2 = this.b;
                            int i5 = r59Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            q59 c2 = r59Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    r59Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                a87 a87Var = c2.e;
                                if (a87Var != null) {
                                    i2 = a87Var.e1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    r59Var2.l();
                                    nr7.f(i5).k(122, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = bgc.h(i5).e();
                                vi7 a02 = vi7.a0(i5);
                                a02.a.c(new p59(r59Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = r59Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((q59) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            q59Var = (q59) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        q59Var = null;
                                    }
                                }
                                if (q59Var == null) {
                                    q59Var = new q59();
                                }
                                q59Var.a = tL_quickReply.shortcut_id;
                                q59Var.b = tL_quickReply.shortcut;
                                q59Var.f = tL_quickReply.count;
                                q59Var.c = i6;
                                q59Var.d = tL_quickReply.top_message;
                                a87 a87Var2 = q59Var.e;
                                if (a87Var2 != null && a87Var2.e1() != tL_quickReply.top_message) {
                                    q59Var.e = null;
                                }
                                arrayList3.add(q59Var);
                                r59Var.a(q59Var.b);
                            }
                            r59Var.l();
                            nr7.f(r59Var.a).k(122, new Object[0]);
                            return;
                        default:
                            r59 r59Var3 = this.b;
                            ArrayList arrayList5 = r59Var3.b;
                            int i8 = r59Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            q59 c3 = r59Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                a87 a87Var3 = c3.e;
                                if (a87Var3 != null && a87Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = bgc.h(i8).e();
                                    vi7 a03 = vi7.a0(i8);
                                    a03.a.c(new p59(r59Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                q59 q59Var2 = new q59();
                                q59Var2.a = tL_quickReply2.shortcut_id;
                                q59Var2.b = tL_quickReply2.shortcut;
                                q59Var2.f = tL_quickReply2.count;
                                q59Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((q59) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(q59Var2);
                                r59Var3.a(q59Var2.b);
                            }
                            r59Var3.l();
                            nr7.f(i8).k(122, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        }
    }

    public final void k(int i, String str) {
        q59 c = c(i);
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
        nr7.f(i2).k(nr7.F1, new Object[0]);
    }

    public final void l() {
        vi7 a0 = vi7.a0(this.a);
        a0.a.c(new f49(this, a0, (byte) 8));
    }
}
