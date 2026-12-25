package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_editQuickReplyShortcut;
public final class vh9 {
    public static volatile vh9[] g = new vh9[4];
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

    public vh9(int i) {
        this.a = i;
    }

    public static vh9 f(int i) {
        vh9 vh9Var;
        vh9 vh9Var2 = g[i];
        if (vh9Var2 == null) {
            synchronized (h[i]) {
                vh9Var = g[i];
                if (vh9Var == null) {
                    vh9[] vh9VarArr = g;
                    vh9 vh9Var3 = new vh9(i);
                    vh9VarArr[i] = vh9Var3;
                    vh9Var = vh9Var3;
                }
            }
            return vh9Var;
        }
        return vh9Var2;
    }

    public static boolean g(String str) {
        if (!"hello".equalsIgnoreCase(str) && !"away".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public final void a(String str) {
        uh9 uh9Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                uh9Var = (uh9) obj;
                if (TextUtils.equals(str, uh9Var.b)) {
                    break;
                }
            } else {
                uh9Var = null;
                break;
            }
        }
        if (uh9Var != null) {
            arrayList.remove(uh9Var);
            v28.f(this.a).k(v28.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final uh9 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            uh9 uh9Var = (uh9) obj;
            if (uh9Var.a == j) {
                return uh9Var;
            }
        }
        return null;
    }

    public final uh9 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            uh9 uh9Var = (uh9) obj;
            if (TextUtils.equals(str, uh9Var.b)) {
                return uh9Var;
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
                if (!g(((uh9) arrayList2.get(i)).b)) {
                    arrayList.add((uh9) arrayList2.get(i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh9.i(java.lang.Runnable, boolean):void");
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new bh6(this, ((TL_update.TL_updateQuickReplyMessage) update).message, str, i, (byte) 24));
            return true;
        } else if (update instanceof TL_update.TL_updateQuickReplies) {
            b(new Runnable(this) {
                public final vh9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    uh9 uh9Var;
                    byte b = r3;
                    vh9 vh9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = vh9Var.a;
                            uh9 c = vh9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                vh9Var.b.remove(c);
                                vh9Var.a(c.b);
                                int i4 = c.a;
                                qs7 a0 = qs7.a0(i3);
                                a0.a.b(new jq7(a0, i4, (byte) 5));
                                vh9Var.l();
                                v28.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            vh9 vh9Var2 = this.b;
                            int i5 = vh9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            uh9 c2 = vh9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    vh9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                qh7 qh7Var = c2.e;
                                if (qh7Var != null) {
                                    i2 = qh7Var.i1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    vh9Var2.l();
                                    v28.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = yuc.h(i5).e();
                                qs7 a02 = qs7.a0(i5);
                                a02.a.b(new th9(vh9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = vh9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((uh9) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            uh9Var = (uh9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        uh9Var = null;
                                    }
                                }
                                if (uh9Var == null) {
                                    uh9Var = new uh9();
                                }
                                uh9Var.a = tL_quickReply.shortcut_id;
                                uh9Var.b = tL_quickReply.shortcut;
                                uh9Var.f = tL_quickReply.count;
                                uh9Var.c = i6;
                                uh9Var.d = tL_quickReply.top_message;
                                qh7 qh7Var2 = uh9Var.e;
                                if (qh7Var2 != null && qh7Var2.i1() != tL_quickReply.top_message) {
                                    uh9Var.e = null;
                                }
                                arrayList3.add(uh9Var);
                                vh9Var.a(uh9Var.b);
                            }
                            vh9Var.l();
                            v28.f(vh9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            vh9 vh9Var3 = this.b;
                            ArrayList arrayList5 = vh9Var3.b;
                            int i8 = vh9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            uh9 c3 = vh9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                qh7 qh7Var3 = c3.e;
                                if (qh7Var3 != null && qh7Var3.i1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = yuc.h(i8).e();
                                    qs7 a03 = qs7.a0(i8);
                                    a03.a.b(new th9(vh9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                uh9 uh9Var2 = new uh9();
                                uh9Var2.a = tL_quickReply2.shortcut_id;
                                uh9Var2.b = tL_quickReply2.shortcut;
                                uh9Var2.f = tL_quickReply2.count;
                                uh9Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((uh9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(uh9Var2);
                                vh9Var3.a(uh9Var2.b);
                            }
                            vh9Var3.l();
                            v28.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateNewQuickReply) {
            b(new Runnable(this) {
                public final vh9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    uh9 uh9Var;
                    byte b = r3;
                    vh9 vh9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = vh9Var.a;
                            uh9 c = vh9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                vh9Var.b.remove(c);
                                vh9Var.a(c.b);
                                int i4 = c.a;
                                qs7 a0 = qs7.a0(i3);
                                a0.a.b(new jq7(a0, i4, (byte) 5));
                                vh9Var.l();
                                v28.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            vh9 vh9Var2 = this.b;
                            int i5 = vh9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            uh9 c2 = vh9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    vh9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                qh7 qh7Var = c2.e;
                                if (qh7Var != null) {
                                    i2 = qh7Var.i1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    vh9Var2.l();
                                    v28.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = yuc.h(i5).e();
                                qs7 a02 = qs7.a0(i5);
                                a02.a.b(new th9(vh9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = vh9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((uh9) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            uh9Var = (uh9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        uh9Var = null;
                                    }
                                }
                                if (uh9Var == null) {
                                    uh9Var = new uh9();
                                }
                                uh9Var.a = tL_quickReply.shortcut_id;
                                uh9Var.b = tL_quickReply.shortcut;
                                uh9Var.f = tL_quickReply.count;
                                uh9Var.c = i6;
                                uh9Var.d = tL_quickReply.top_message;
                                qh7 qh7Var2 = uh9Var.e;
                                if (qh7Var2 != null && qh7Var2.i1() != tL_quickReply.top_message) {
                                    uh9Var.e = null;
                                }
                                arrayList3.add(uh9Var);
                                vh9Var.a(uh9Var.b);
                            }
                            vh9Var.l();
                            v28.f(vh9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            vh9 vh9Var3 = this.b;
                            ArrayList arrayList5 = vh9Var3.b;
                            int i8 = vh9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            uh9 c3 = vh9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                qh7 qh7Var3 = c3.e;
                                if (qh7Var3 != null && qh7Var3.i1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = yuc.h(i8).e();
                                    qs7 a03 = qs7.a0(i8);
                                    a03.a.b(new th9(vh9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                uh9 uh9Var2 = new uh9();
                                uh9Var2.a = tL_quickReply2.shortcut_id;
                                uh9Var2.b = tL_quickReply2.shortcut;
                                uh9Var2.f = tL_quickReply2.count;
                                uh9Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((uh9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(uh9Var2);
                                vh9Var3.a(uh9Var2.b);
                            }
                            vh9Var3.l();
                            v28.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) {
                public final vh9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    uh9 uh9Var;
                    byte b = r3;
                    vh9 vh9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = vh9Var.a;
                            uh9 c = vh9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                vh9Var.b.remove(c);
                                vh9Var.a(c.b);
                                int i4 = c.a;
                                qs7 a0 = qs7.a0(i3);
                                a0.a.b(new jq7(a0, i4, (byte) 5));
                                vh9Var.l();
                                v28.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            vh9 vh9Var2 = this.b;
                            int i5 = vh9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            uh9 c2 = vh9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    vh9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                qh7 qh7Var = c2.e;
                                if (qh7Var != null) {
                                    i2 = qh7Var.i1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    vh9Var2.l();
                                    v28.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = yuc.h(i5).e();
                                qs7 a02 = qs7.a0(i5);
                                a02.a.b(new th9(vh9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = vh9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((uh9) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            uh9Var = (uh9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        uh9Var = null;
                                    }
                                }
                                if (uh9Var == null) {
                                    uh9Var = new uh9();
                                }
                                uh9Var.a = tL_quickReply.shortcut_id;
                                uh9Var.b = tL_quickReply.shortcut;
                                uh9Var.f = tL_quickReply.count;
                                uh9Var.c = i6;
                                uh9Var.d = tL_quickReply.top_message;
                                qh7 qh7Var2 = uh9Var.e;
                                if (qh7Var2 != null && qh7Var2.i1() != tL_quickReply.top_message) {
                                    uh9Var.e = null;
                                }
                                arrayList3.add(uh9Var);
                                vh9Var.a(uh9Var.b);
                            }
                            vh9Var.l();
                            v28.f(vh9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            vh9 vh9Var3 = this.b;
                            ArrayList arrayList5 = vh9Var3.b;
                            int i8 = vh9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            uh9 c3 = vh9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                qh7 qh7Var3 = c3.e;
                                if (qh7Var3 != null && qh7Var3.i1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = yuc.h(i8).e();
                                    qs7 a03 = qs7.a0(i8);
                                    a03.a.b(new th9(vh9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                uh9 uh9Var2 = new uh9();
                                uh9Var2.a = tL_quickReply2.shortcut_id;
                                uh9Var2.b = tL_quickReply2.shortcut;
                                uh9Var2.f = tL_quickReply2.count;
                                uh9Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((uh9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(uh9Var2);
                                vh9Var3.a(uh9Var2.b);
                            }
                            vh9Var3.l();
                            v28.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        } else {
            b(new Runnable(this) {
                public final vh9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    uh9 uh9Var;
                    byte b = r3;
                    vh9 vh9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = vh9Var.a;
                            uh9 c = vh9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                vh9Var.b.remove(c);
                                vh9Var.a(c.b);
                                int i4 = c.a;
                                qs7 a0 = qs7.a0(i3);
                                a0.a.b(new jq7(a0, i4, (byte) 5));
                                vh9Var.l();
                                v28.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            vh9 vh9Var2 = this.b;
                            int i5 = vh9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            uh9 c2 = vh9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    vh9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                qh7 qh7Var = c2.e;
                                if (qh7Var != null) {
                                    i2 = qh7Var.i1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    vh9Var2.l();
                                    v28.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = yuc.h(i5).e();
                                qs7 a02 = qs7.a0(i5);
                                a02.a.b(new th9(vh9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = vh9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((uh9) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            uh9Var = (uh9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        uh9Var = null;
                                    }
                                }
                                if (uh9Var == null) {
                                    uh9Var = new uh9();
                                }
                                uh9Var.a = tL_quickReply.shortcut_id;
                                uh9Var.b = tL_quickReply.shortcut;
                                uh9Var.f = tL_quickReply.count;
                                uh9Var.c = i6;
                                uh9Var.d = tL_quickReply.top_message;
                                qh7 qh7Var2 = uh9Var.e;
                                if (qh7Var2 != null && qh7Var2.i1() != tL_quickReply.top_message) {
                                    uh9Var.e = null;
                                }
                                arrayList3.add(uh9Var);
                                vh9Var.a(uh9Var.b);
                            }
                            vh9Var.l();
                            v28.f(vh9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            vh9 vh9Var3 = this.b;
                            ArrayList arrayList5 = vh9Var3.b;
                            int i8 = vh9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            uh9 c3 = vh9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                qh7 qh7Var3 = c3.e;
                                if (qh7Var3 != null && qh7Var3.i1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = yuc.h(i8).e();
                                    qs7 a03 = qs7.a0(i8);
                                    a03.a.b(new th9(vh9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                uh9 uh9Var2 = new uh9();
                                uh9Var2.a = tL_quickReply2.shortcut_id;
                                uh9Var2.b = tL_quickReply2.shortcut;
                                uh9Var2.f = tL_quickReply2.count;
                                uh9Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((uh9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(uh9Var2);
                                vh9Var3.a(uh9Var2.b);
                            }
                            vh9Var3.l();
                            v28.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        }
    }

    public final void k(int i, String str) {
        uh9 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        TLMethod_messages_editQuickReplyShortcut tLMethod_messages_editQuickReplyShortcut = new TLMethod_messages_editQuickReplyShortcut();
        tLMethod_messages_editQuickReplyShortcut.shortcut_id = i;
        tLMethod_messages_editQuickReplyShortcut.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_editQuickReplyShortcut, new jj2((byte) 7));
        l();
        v28.f(i2).k(v28.H1, new Object[0]);
    }

    public final void l() {
        qs7 a0 = qs7.a0(this.a);
        a0.a.b(new jg9(this, a0, (byte) 7));
    }
}
