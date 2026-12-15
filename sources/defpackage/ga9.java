package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class ga9 {
    public static volatile ga9[] g = new ga9[4];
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

    public ga9(int i) {
        this.a = i;
    }

    public static ga9 f(int i) {
        ga9 ga9Var;
        ga9 ga9Var2 = g[i];
        if (ga9Var2 == null) {
            synchronized (h[i]) {
                ga9Var = g[i];
                if (ga9Var == null) {
                    ga9[] ga9VarArr = g;
                    ga9 ga9Var3 = new ga9(i);
                    ga9VarArr[i] = ga9Var3;
                    ga9Var = ga9Var3;
                }
            }
            return ga9Var;
        }
        return ga9Var2;
    }

    public static boolean g(String str) {
        if (!"hello".equalsIgnoreCase(str) && !"away".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public final void a(String str) {
        fa9 fa9Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                fa9Var = (fa9) obj;
                if (TextUtils.equals(str, fa9Var.b)) {
                    break;
                }
            } else {
                fa9Var = null;
                break;
            }
        }
        if (fa9Var != null) {
            arrayList.remove(fa9Var);
            uv7.f(this.a).k(uv7.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final fa9 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fa9 fa9Var = (fa9) obj;
            if (fa9Var.a == j) {
                return fa9Var;
            }
        }
        return null;
    }

    public final fa9 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fa9 fa9Var = (fa9) obj;
            if (TextUtils.equals(str, fa9Var.b)) {
                return fa9Var;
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
                if (!g(((fa9) arrayList2.get(i)).b)) {
                    arrayList.add((fa9) arrayList2.get(i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga9.i(java.lang.Runnable, boolean):void");
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new qa6(this, ((TL_update.TL_updateQuickReplyMessage) update).message, str, i, (byte) 26));
            return true;
        } else if (update instanceof TL_update.TL_updateQuickReplies) {
            b(new Runnable(this) {
                public final ga9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    fa9 fa9Var;
                    byte b = r3;
                    ga9 ga9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = ga9Var.a;
                            fa9 c = ga9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                ga9Var.b.remove(c);
                                ga9Var.a(c.b);
                                int i4 = c.a;
                                cm7 a0 = cm7.a0(i3);
                                a0.a.b(new vj7(a0, i4, (byte) 5));
                                ga9Var.l();
                                uv7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            ga9 ga9Var2 = this.b;
                            int i5 = ga9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            fa9 c2 = ga9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    ga9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                db7 db7Var = c2.e;
                                if (db7Var != null) {
                                    i2 = db7Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    ga9Var2.l();
                                    uv7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = ilc.h(i5).e();
                                cm7 a02 = cm7.a0(i5);
                                a02.a.b(new ea9(ga9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = ga9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((fa9) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            fa9Var = (fa9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        fa9Var = null;
                                    }
                                }
                                if (fa9Var == null) {
                                    fa9Var = new fa9();
                                }
                                fa9Var.a = tL_quickReply.shortcut_id;
                                fa9Var.b = tL_quickReply.shortcut;
                                fa9Var.f = tL_quickReply.count;
                                fa9Var.c = i6;
                                fa9Var.d = tL_quickReply.top_message;
                                db7 db7Var2 = fa9Var.e;
                                if (db7Var2 != null && db7Var2.f1() != tL_quickReply.top_message) {
                                    fa9Var.e = null;
                                }
                                arrayList3.add(fa9Var);
                                ga9Var.a(fa9Var.b);
                            }
                            ga9Var.l();
                            uv7.f(ga9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            ga9 ga9Var3 = this.b;
                            ArrayList arrayList5 = ga9Var3.b;
                            int i8 = ga9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            fa9 c3 = ga9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                db7 db7Var3 = c3.e;
                                if (db7Var3 != null && db7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = ilc.h(i8).e();
                                    cm7 a03 = cm7.a0(i8);
                                    a03.a.b(new ea9(ga9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                fa9 fa9Var2 = new fa9();
                                fa9Var2.a = tL_quickReply2.shortcut_id;
                                fa9Var2.b = tL_quickReply2.shortcut;
                                fa9Var2.f = tL_quickReply2.count;
                                fa9Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((fa9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(fa9Var2);
                                ga9Var3.a(fa9Var2.b);
                            }
                            ga9Var3.l();
                            uv7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateNewQuickReply) {
            b(new Runnable(this) {
                public final ga9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    fa9 fa9Var;
                    byte b = r3;
                    ga9 ga9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = ga9Var.a;
                            fa9 c = ga9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                ga9Var.b.remove(c);
                                ga9Var.a(c.b);
                                int i4 = c.a;
                                cm7 a0 = cm7.a0(i3);
                                a0.a.b(new vj7(a0, i4, (byte) 5));
                                ga9Var.l();
                                uv7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            ga9 ga9Var2 = this.b;
                            int i5 = ga9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            fa9 c2 = ga9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    ga9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                db7 db7Var = c2.e;
                                if (db7Var != null) {
                                    i2 = db7Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    ga9Var2.l();
                                    uv7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = ilc.h(i5).e();
                                cm7 a02 = cm7.a0(i5);
                                a02.a.b(new ea9(ga9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = ga9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((fa9) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            fa9Var = (fa9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        fa9Var = null;
                                    }
                                }
                                if (fa9Var == null) {
                                    fa9Var = new fa9();
                                }
                                fa9Var.a = tL_quickReply.shortcut_id;
                                fa9Var.b = tL_quickReply.shortcut;
                                fa9Var.f = tL_quickReply.count;
                                fa9Var.c = i6;
                                fa9Var.d = tL_quickReply.top_message;
                                db7 db7Var2 = fa9Var.e;
                                if (db7Var2 != null && db7Var2.f1() != tL_quickReply.top_message) {
                                    fa9Var.e = null;
                                }
                                arrayList3.add(fa9Var);
                                ga9Var.a(fa9Var.b);
                            }
                            ga9Var.l();
                            uv7.f(ga9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            ga9 ga9Var3 = this.b;
                            ArrayList arrayList5 = ga9Var3.b;
                            int i8 = ga9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            fa9 c3 = ga9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                db7 db7Var3 = c3.e;
                                if (db7Var3 != null && db7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = ilc.h(i8).e();
                                    cm7 a03 = cm7.a0(i8);
                                    a03.a.b(new ea9(ga9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                fa9 fa9Var2 = new fa9();
                                fa9Var2.a = tL_quickReply2.shortcut_id;
                                fa9Var2.b = tL_quickReply2.shortcut;
                                fa9Var2.f = tL_quickReply2.count;
                                fa9Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((fa9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(fa9Var2);
                                ga9Var3.a(fa9Var2.b);
                            }
                            ga9Var3.l();
                            uv7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) {
                public final ga9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    fa9 fa9Var;
                    byte b = r3;
                    ga9 ga9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = ga9Var.a;
                            fa9 c = ga9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                ga9Var.b.remove(c);
                                ga9Var.a(c.b);
                                int i4 = c.a;
                                cm7 a0 = cm7.a0(i3);
                                a0.a.b(new vj7(a0, i4, (byte) 5));
                                ga9Var.l();
                                uv7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            ga9 ga9Var2 = this.b;
                            int i5 = ga9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            fa9 c2 = ga9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    ga9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                db7 db7Var = c2.e;
                                if (db7Var != null) {
                                    i2 = db7Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    ga9Var2.l();
                                    uv7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = ilc.h(i5).e();
                                cm7 a02 = cm7.a0(i5);
                                a02.a.b(new ea9(ga9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = ga9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((fa9) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            fa9Var = (fa9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        fa9Var = null;
                                    }
                                }
                                if (fa9Var == null) {
                                    fa9Var = new fa9();
                                }
                                fa9Var.a = tL_quickReply.shortcut_id;
                                fa9Var.b = tL_quickReply.shortcut;
                                fa9Var.f = tL_quickReply.count;
                                fa9Var.c = i6;
                                fa9Var.d = tL_quickReply.top_message;
                                db7 db7Var2 = fa9Var.e;
                                if (db7Var2 != null && db7Var2.f1() != tL_quickReply.top_message) {
                                    fa9Var.e = null;
                                }
                                arrayList3.add(fa9Var);
                                ga9Var.a(fa9Var.b);
                            }
                            ga9Var.l();
                            uv7.f(ga9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            ga9 ga9Var3 = this.b;
                            ArrayList arrayList5 = ga9Var3.b;
                            int i8 = ga9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            fa9 c3 = ga9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                db7 db7Var3 = c3.e;
                                if (db7Var3 != null && db7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = ilc.h(i8).e();
                                    cm7 a03 = cm7.a0(i8);
                                    a03.a.b(new ea9(ga9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                fa9 fa9Var2 = new fa9();
                                fa9Var2.a = tL_quickReply2.shortcut_id;
                                fa9Var2.b = tL_quickReply2.shortcut;
                                fa9Var2.f = tL_quickReply2.count;
                                fa9Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((fa9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(fa9Var2);
                                ga9Var3.a(fa9Var2.b);
                            }
                            ga9Var3.l();
                            uv7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        } else {
            b(new Runnable(this) {
                public final ga9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    fa9 fa9Var;
                    byte b = r3;
                    ga9 ga9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = ga9Var.a;
                            fa9 c = ga9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                ga9Var.b.remove(c);
                                ga9Var.a(c.b);
                                int i4 = c.a;
                                cm7 a0 = cm7.a0(i3);
                                a0.a.b(new vj7(a0, i4, (byte) 5));
                                ga9Var.l();
                                uv7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            ga9 ga9Var2 = this.b;
                            int i5 = ga9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            fa9 c2 = ga9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    ga9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                db7 db7Var = c2.e;
                                if (db7Var != null) {
                                    i2 = db7Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    ga9Var2.l();
                                    uv7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = ilc.h(i5).e();
                                cm7 a02 = cm7.a0(i5);
                                a02.a.b(new ea9(ga9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = ga9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((fa9) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            fa9Var = (fa9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        fa9Var = null;
                                    }
                                }
                                if (fa9Var == null) {
                                    fa9Var = new fa9();
                                }
                                fa9Var.a = tL_quickReply.shortcut_id;
                                fa9Var.b = tL_quickReply.shortcut;
                                fa9Var.f = tL_quickReply.count;
                                fa9Var.c = i6;
                                fa9Var.d = tL_quickReply.top_message;
                                db7 db7Var2 = fa9Var.e;
                                if (db7Var2 != null && db7Var2.f1() != tL_quickReply.top_message) {
                                    fa9Var.e = null;
                                }
                                arrayList3.add(fa9Var);
                                ga9Var.a(fa9Var.b);
                            }
                            ga9Var.l();
                            uv7.f(ga9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            ga9 ga9Var3 = this.b;
                            ArrayList arrayList5 = ga9Var3.b;
                            int i8 = ga9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            fa9 c3 = ga9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                db7 db7Var3 = c3.e;
                                if (db7Var3 != null && db7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = ilc.h(i8).e();
                                    cm7 a03 = cm7.a0(i8);
                                    a03.a.b(new ea9(ga9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                fa9 fa9Var2 = new fa9();
                                fa9Var2.a = tL_quickReply2.shortcut_id;
                                fa9Var2.b = tL_quickReply2.shortcut;
                                fa9Var2.f = tL_quickReply2.count;
                                fa9Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((fa9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(fa9Var2);
                                ga9Var3.a(fa9Var2.b);
                            }
                            ga9Var3.l();
                            uv7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        }
    }

    public final void k(int i, String str) {
        fa9 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        TLRPC.TL_messages_editQuickReplyShortcut tL_messages_editQuickReplyShortcut = new TLRPC.TL_messages_editQuickReplyShortcut();
        tL_messages_editQuickReplyShortcut.shortcut_id = i;
        tL_messages_editQuickReplyShortcut.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editQuickReplyShortcut, new eh2((byte) 7));
        l();
        uv7.f(i2).k(uv7.H1, new Object[0]);
    }

    public final void l() {
        cm7 a0 = cm7.a0(this.a);
        a0.a.b(new zz8(this, a0, (byte) 23));
    }
}
