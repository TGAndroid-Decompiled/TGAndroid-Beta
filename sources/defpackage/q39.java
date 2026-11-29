package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class q39 {
    public static volatile q39[] g = new q39[4];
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

    public q39(int i) {
        this.a = i;
    }

    public static q39 f(int i) {
        q39 q39Var;
        q39 q39Var2 = g[i];
        if (q39Var2 == null) {
            synchronized (h[i]) {
                q39Var = g[i];
                if (q39Var == null) {
                    q39[] q39VarArr = g;
                    q39 q39Var3 = new q39(i);
                    q39VarArr[i] = q39Var3;
                    q39Var = q39Var3;
                }
            }
            return q39Var;
        }
        return q39Var2;
    }

    public static boolean g(String str) {
        if (!"hello".equalsIgnoreCase(str) && !"away".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public final void a(String str) {
        p39 p39Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                p39Var = (p39) obj;
                if (TextUtils.equals(str, p39Var.b)) {
                    break;
                }
            } else {
                p39Var = null;
                break;
            }
        }
        if (p39Var != null) {
            arrayList.remove(p39Var);
            op7.f(this.a).k(op7.F1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final p39 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            p39 p39Var = (p39) obj;
            if (p39Var.a == j) {
                return p39Var;
            }
        }
        return null;
    }

    public final p39 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            p39 p39Var = (p39) obj;
            if (TextUtils.equals(str, p39Var.b)) {
                return p39Var;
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
                if (!g(((p39) arrayList2.get(i)).b)) {
                    arrayList.add((p39) arrayList2.get(i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q39.i(java.lang.Runnable, boolean):void");
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new v56(this, ((TL_update.TL_updateQuickReplyMessage) update).message, str, i, (byte) 24));
            return true;
        } else if (update instanceof TL_update.TL_updateQuickReplies) {
            b(new Runnable(this) {
                public final q39 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    p39 p39Var;
                    byte b = r3;
                    q39 q39Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = q39Var.a;
                            p39 c = q39Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                q39Var.b.remove(c);
                                q39Var.a(c.b);
                                int i4 = c.a;
                                nh7 a0 = nh7.a0(i3);
                                a0.a.c(new ff7(a0, i4, (byte) 5));
                                q39Var.l();
                                op7.f(i3).k(122, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            q39 q39Var2 = this.b;
                            int i5 = q39Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            p39 c2 = q39Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    q39Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                s67 s67Var = c2.e;
                                if (s67Var != null) {
                                    i2 = s67Var.e1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    q39Var2.l();
                                    op7.f(i5).k(122, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = aec.h(i5).e();
                                nh7 a02 = nh7.a0(i5);
                                a02.a.c(new o39(q39Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = q39Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((p39) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            p39Var = (p39) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        p39Var = null;
                                    }
                                }
                                if (p39Var == null) {
                                    p39Var = new p39();
                                }
                                p39Var.a = tL_quickReply.shortcut_id;
                                p39Var.b = tL_quickReply.shortcut;
                                p39Var.f = tL_quickReply.count;
                                p39Var.c = i6;
                                p39Var.d = tL_quickReply.top_message;
                                s67 s67Var2 = p39Var.e;
                                if (s67Var2 != null && s67Var2.e1() != tL_quickReply.top_message) {
                                    p39Var.e = null;
                                }
                                arrayList3.add(p39Var);
                                q39Var.a(p39Var.b);
                            }
                            q39Var.l();
                            op7.f(q39Var.a).k(122, new Object[0]);
                            return;
                        default:
                            q39 q39Var3 = this.b;
                            ArrayList arrayList5 = q39Var3.b;
                            int i8 = q39Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            p39 c3 = q39Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                s67 s67Var3 = c3.e;
                                if (s67Var3 != null && s67Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = aec.h(i8).e();
                                    nh7 a03 = nh7.a0(i8);
                                    a03.a.c(new o39(q39Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                p39 p39Var2 = new p39();
                                p39Var2.a = tL_quickReply2.shortcut_id;
                                p39Var2.b = tL_quickReply2.shortcut;
                                p39Var2.f = tL_quickReply2.count;
                                p39Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((p39) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(p39Var2);
                                q39Var3.a(p39Var2.b);
                            }
                            q39Var3.l();
                            op7.f(i8).k(122, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateNewQuickReply) {
            b(new Runnable(this) {
                public final q39 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    p39 p39Var;
                    byte b = r3;
                    q39 q39Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = q39Var.a;
                            p39 c = q39Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                q39Var.b.remove(c);
                                q39Var.a(c.b);
                                int i4 = c.a;
                                nh7 a0 = nh7.a0(i3);
                                a0.a.c(new ff7(a0, i4, (byte) 5));
                                q39Var.l();
                                op7.f(i3).k(122, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            q39 q39Var2 = this.b;
                            int i5 = q39Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            p39 c2 = q39Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    q39Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                s67 s67Var = c2.e;
                                if (s67Var != null) {
                                    i2 = s67Var.e1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    q39Var2.l();
                                    op7.f(i5).k(122, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = aec.h(i5).e();
                                nh7 a02 = nh7.a0(i5);
                                a02.a.c(new o39(q39Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = q39Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((p39) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            p39Var = (p39) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        p39Var = null;
                                    }
                                }
                                if (p39Var == null) {
                                    p39Var = new p39();
                                }
                                p39Var.a = tL_quickReply.shortcut_id;
                                p39Var.b = tL_quickReply.shortcut;
                                p39Var.f = tL_quickReply.count;
                                p39Var.c = i6;
                                p39Var.d = tL_quickReply.top_message;
                                s67 s67Var2 = p39Var.e;
                                if (s67Var2 != null && s67Var2.e1() != tL_quickReply.top_message) {
                                    p39Var.e = null;
                                }
                                arrayList3.add(p39Var);
                                q39Var.a(p39Var.b);
                            }
                            q39Var.l();
                            op7.f(q39Var.a).k(122, new Object[0]);
                            return;
                        default:
                            q39 q39Var3 = this.b;
                            ArrayList arrayList5 = q39Var3.b;
                            int i8 = q39Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            p39 c3 = q39Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                s67 s67Var3 = c3.e;
                                if (s67Var3 != null && s67Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = aec.h(i8).e();
                                    nh7 a03 = nh7.a0(i8);
                                    a03.a.c(new o39(q39Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                p39 p39Var2 = new p39();
                                p39Var2.a = tL_quickReply2.shortcut_id;
                                p39Var2.b = tL_quickReply2.shortcut;
                                p39Var2.f = tL_quickReply2.count;
                                p39Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((p39) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(p39Var2);
                                q39Var3.a(p39Var2.b);
                            }
                            q39Var3.l();
                            op7.f(i8).k(122, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) {
                public final q39 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    p39 p39Var;
                    byte b = r3;
                    q39 q39Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = q39Var.a;
                            p39 c = q39Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                q39Var.b.remove(c);
                                q39Var.a(c.b);
                                int i4 = c.a;
                                nh7 a0 = nh7.a0(i3);
                                a0.a.c(new ff7(a0, i4, (byte) 5));
                                q39Var.l();
                                op7.f(i3).k(122, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            q39 q39Var2 = this.b;
                            int i5 = q39Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            p39 c2 = q39Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    q39Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                s67 s67Var = c2.e;
                                if (s67Var != null) {
                                    i2 = s67Var.e1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    q39Var2.l();
                                    op7.f(i5).k(122, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = aec.h(i5).e();
                                nh7 a02 = nh7.a0(i5);
                                a02.a.c(new o39(q39Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = q39Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((p39) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            p39Var = (p39) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        p39Var = null;
                                    }
                                }
                                if (p39Var == null) {
                                    p39Var = new p39();
                                }
                                p39Var.a = tL_quickReply.shortcut_id;
                                p39Var.b = tL_quickReply.shortcut;
                                p39Var.f = tL_quickReply.count;
                                p39Var.c = i6;
                                p39Var.d = tL_quickReply.top_message;
                                s67 s67Var2 = p39Var.e;
                                if (s67Var2 != null && s67Var2.e1() != tL_quickReply.top_message) {
                                    p39Var.e = null;
                                }
                                arrayList3.add(p39Var);
                                q39Var.a(p39Var.b);
                            }
                            q39Var.l();
                            op7.f(q39Var.a).k(122, new Object[0]);
                            return;
                        default:
                            q39 q39Var3 = this.b;
                            ArrayList arrayList5 = q39Var3.b;
                            int i8 = q39Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            p39 c3 = q39Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                s67 s67Var3 = c3.e;
                                if (s67Var3 != null && s67Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = aec.h(i8).e();
                                    nh7 a03 = nh7.a0(i8);
                                    a03.a.c(new o39(q39Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                p39 p39Var2 = new p39();
                                p39Var2.a = tL_quickReply2.shortcut_id;
                                p39Var2.b = tL_quickReply2.shortcut;
                                p39Var2.f = tL_quickReply2.count;
                                p39Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((p39) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(p39Var2);
                                q39Var3.a(p39Var2.b);
                            }
                            q39Var3.l();
                            op7.f(i8).k(122, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        } else {
            b(new Runnable(this) {
                public final q39 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    p39 p39Var;
                    byte b = r3;
                    q39 q39Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = q39Var.a;
                            p39 c = q39Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                q39Var.b.remove(c);
                                q39Var.a(c.b);
                                int i4 = c.a;
                                nh7 a0 = nh7.a0(i3);
                                a0.a.c(new ff7(a0, i4, (byte) 5));
                                q39Var.l();
                                op7.f(i3).k(122, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            q39 q39Var2 = this.b;
                            int i5 = q39Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            p39 c2 = q39Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    q39Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                s67 s67Var = c2.e;
                                if (s67Var != null) {
                                    i2 = s67Var.e1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    q39Var2.l();
                                    op7.f(i5).k(122, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = aec.h(i5).e();
                                nh7 a02 = nh7.a0(i5);
                                a02.a.c(new o39(q39Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = q39Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((p39) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            p39Var = (p39) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        p39Var = null;
                                    }
                                }
                                if (p39Var == null) {
                                    p39Var = new p39();
                                }
                                p39Var.a = tL_quickReply.shortcut_id;
                                p39Var.b = tL_quickReply.shortcut;
                                p39Var.f = tL_quickReply.count;
                                p39Var.c = i6;
                                p39Var.d = tL_quickReply.top_message;
                                s67 s67Var2 = p39Var.e;
                                if (s67Var2 != null && s67Var2.e1() != tL_quickReply.top_message) {
                                    p39Var.e = null;
                                }
                                arrayList3.add(p39Var);
                                q39Var.a(p39Var.b);
                            }
                            q39Var.l();
                            op7.f(q39Var.a).k(122, new Object[0]);
                            return;
                        default:
                            q39 q39Var3 = this.b;
                            ArrayList arrayList5 = q39Var3.b;
                            int i8 = q39Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            p39 c3 = q39Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                s67 s67Var3 = c3.e;
                                if (s67Var3 != null && s67Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = aec.h(i8).e();
                                    nh7 a03 = nh7.a0(i8);
                                    a03.a.c(new o39(q39Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                p39 p39Var2 = new p39();
                                p39Var2.a = tL_quickReply2.shortcut_id;
                                p39Var2.b = tL_quickReply2.shortcut;
                                p39Var2.f = tL_quickReply2.count;
                                p39Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((p39) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(p39Var2);
                                q39Var3.a(p39Var2.b);
                            }
                            q39Var3.l();
                            op7.f(i8).k(122, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        }
    }

    public final void k(int i, String str) {
        p39 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        TLRPC.TL_messages_editQuickReplyShortcut tL_messages_editQuickReplyShortcut = new TLRPC.TL_messages_editQuickReplyShortcut();
        tL_messages_editQuickReplyShortcut.shortcut_id = i;
        tL_messages_editQuickReplyShortcut.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editQuickReplyShortcut, new dg2((byte) 7));
        l();
        op7.f(i2).k(op7.F1, new Object[0]);
    }

    public final void l() {
        nh7 a0 = nh7.a0(this.a);
        a0.a.c(new d29(this, a0, (byte) 5));
    }
}
