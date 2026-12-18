package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class bh9 {
    public static volatile bh9[] g = new bh9[4];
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

    public bh9(int i) {
        this.a = i;
    }

    public static bh9 f(int i) {
        bh9 bh9Var;
        bh9 bh9Var2 = g[i];
        if (bh9Var2 == null) {
            synchronized (h[i]) {
                bh9Var = g[i];
                if (bh9Var == null) {
                    bh9[] bh9VarArr = g;
                    bh9 bh9Var3 = new bh9(i);
                    bh9VarArr[i] = bh9Var3;
                    bh9Var = bh9Var3;
                }
            }
            return bh9Var;
        }
        return bh9Var2;
    }

    public static boolean g(String str) {
        if (!"hello".equalsIgnoreCase(str) && !"away".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public final void a(String str) {
        ah9 ah9Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ah9Var = (ah9) obj;
                if (TextUtils.equals(str, ah9Var.b)) {
                    break;
                }
            } else {
                ah9Var = null;
                break;
            }
        }
        if (ah9Var != null) {
            arrayList.remove(ah9Var);
            v18.f(this.a).k(v18.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final ah9 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ah9 ah9Var = (ah9) obj;
            if (ah9Var.a == j) {
                return ah9Var;
            }
        }
        return null;
    }

    public final ah9 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ah9 ah9Var = (ah9) obj;
            if (TextUtils.equals(str, ah9Var.b)) {
                return ah9Var;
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
                if (!g(((ah9) arrayList2.get(i)).b)) {
                    arrayList.add((ah9) arrayList2.get(i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh9.i(java.lang.Runnable, boolean):void");
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new uf6(this, ((TL_update.TL_updateQuickReplyMessage) update).message, str, i, (byte) 26));
            return true;
        } else if (update instanceof TL_update.TL_updateQuickReplies) {
            b(new Runnable(this) {
                public final bh9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    ah9 ah9Var;
                    byte b = r3;
                    bh9 bh9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = bh9Var.a;
                            ah9 c = bh9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                bh9Var.b.remove(c);
                                bh9Var.a(c.b);
                                int i4 = c.a;
                                sr7 a0 = sr7.a0(i3);
                                a0.a.b(new lp7(a0, i4, (byte) 5));
                                bh9Var.l();
                                v18.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            bh9 bh9Var2 = this.b;
                            int i5 = bh9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            ah9 c2 = bh9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    bh9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                ug7 ug7Var = c2.e;
                                if (ug7Var != null) {
                                    i2 = ug7Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    bh9Var2.l();
                                    v18.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = ztc.h(i5).e();
                                sr7 a02 = sr7.a0(i5);
                                a02.a.b(new zg9(bh9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = bh9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((ah9) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            ah9Var = (ah9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        ah9Var = null;
                                    }
                                }
                                if (ah9Var == null) {
                                    ah9Var = new ah9();
                                }
                                ah9Var.a = tL_quickReply.shortcut_id;
                                ah9Var.b = tL_quickReply.shortcut;
                                ah9Var.f = tL_quickReply.count;
                                ah9Var.c = i6;
                                ah9Var.d = tL_quickReply.top_message;
                                ug7 ug7Var2 = ah9Var.e;
                                if (ug7Var2 != null && ug7Var2.f1() != tL_quickReply.top_message) {
                                    ah9Var.e = null;
                                }
                                arrayList3.add(ah9Var);
                                bh9Var.a(ah9Var.b);
                            }
                            bh9Var.l();
                            v18.f(bh9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            bh9 bh9Var3 = this.b;
                            ArrayList arrayList5 = bh9Var3.b;
                            int i8 = bh9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            ah9 c3 = bh9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                ug7 ug7Var3 = c3.e;
                                if (ug7Var3 != null && ug7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = ztc.h(i8).e();
                                    sr7 a03 = sr7.a0(i8);
                                    a03.a.b(new zg9(bh9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                ah9 ah9Var2 = new ah9();
                                ah9Var2.a = tL_quickReply2.shortcut_id;
                                ah9Var2.b = tL_quickReply2.shortcut;
                                ah9Var2.f = tL_quickReply2.count;
                                ah9Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((ah9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(ah9Var2);
                                bh9Var3.a(ah9Var2.b);
                            }
                            bh9Var3.l();
                            v18.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateNewQuickReply) {
            b(new Runnable(this) {
                public final bh9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    ah9 ah9Var;
                    byte b = r3;
                    bh9 bh9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = bh9Var.a;
                            ah9 c = bh9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                bh9Var.b.remove(c);
                                bh9Var.a(c.b);
                                int i4 = c.a;
                                sr7 a0 = sr7.a0(i3);
                                a0.a.b(new lp7(a0, i4, (byte) 5));
                                bh9Var.l();
                                v18.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            bh9 bh9Var2 = this.b;
                            int i5 = bh9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            ah9 c2 = bh9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    bh9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                ug7 ug7Var = c2.e;
                                if (ug7Var != null) {
                                    i2 = ug7Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    bh9Var2.l();
                                    v18.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = ztc.h(i5).e();
                                sr7 a02 = sr7.a0(i5);
                                a02.a.b(new zg9(bh9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = bh9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((ah9) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            ah9Var = (ah9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        ah9Var = null;
                                    }
                                }
                                if (ah9Var == null) {
                                    ah9Var = new ah9();
                                }
                                ah9Var.a = tL_quickReply.shortcut_id;
                                ah9Var.b = tL_quickReply.shortcut;
                                ah9Var.f = tL_quickReply.count;
                                ah9Var.c = i6;
                                ah9Var.d = tL_quickReply.top_message;
                                ug7 ug7Var2 = ah9Var.e;
                                if (ug7Var2 != null && ug7Var2.f1() != tL_quickReply.top_message) {
                                    ah9Var.e = null;
                                }
                                arrayList3.add(ah9Var);
                                bh9Var.a(ah9Var.b);
                            }
                            bh9Var.l();
                            v18.f(bh9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            bh9 bh9Var3 = this.b;
                            ArrayList arrayList5 = bh9Var3.b;
                            int i8 = bh9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            ah9 c3 = bh9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                ug7 ug7Var3 = c3.e;
                                if (ug7Var3 != null && ug7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = ztc.h(i8).e();
                                    sr7 a03 = sr7.a0(i8);
                                    a03.a.b(new zg9(bh9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                ah9 ah9Var2 = new ah9();
                                ah9Var2.a = tL_quickReply2.shortcut_id;
                                ah9Var2.b = tL_quickReply2.shortcut;
                                ah9Var2.f = tL_quickReply2.count;
                                ah9Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((ah9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(ah9Var2);
                                bh9Var3.a(ah9Var2.b);
                            }
                            bh9Var3.l();
                            v18.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) {
                public final bh9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    ah9 ah9Var;
                    byte b = r3;
                    bh9 bh9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = bh9Var.a;
                            ah9 c = bh9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                bh9Var.b.remove(c);
                                bh9Var.a(c.b);
                                int i4 = c.a;
                                sr7 a0 = sr7.a0(i3);
                                a0.a.b(new lp7(a0, i4, (byte) 5));
                                bh9Var.l();
                                v18.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            bh9 bh9Var2 = this.b;
                            int i5 = bh9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            ah9 c2 = bh9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    bh9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                ug7 ug7Var = c2.e;
                                if (ug7Var != null) {
                                    i2 = ug7Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    bh9Var2.l();
                                    v18.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = ztc.h(i5).e();
                                sr7 a02 = sr7.a0(i5);
                                a02.a.b(new zg9(bh9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = bh9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((ah9) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            ah9Var = (ah9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        ah9Var = null;
                                    }
                                }
                                if (ah9Var == null) {
                                    ah9Var = new ah9();
                                }
                                ah9Var.a = tL_quickReply.shortcut_id;
                                ah9Var.b = tL_quickReply.shortcut;
                                ah9Var.f = tL_quickReply.count;
                                ah9Var.c = i6;
                                ah9Var.d = tL_quickReply.top_message;
                                ug7 ug7Var2 = ah9Var.e;
                                if (ug7Var2 != null && ug7Var2.f1() != tL_quickReply.top_message) {
                                    ah9Var.e = null;
                                }
                                arrayList3.add(ah9Var);
                                bh9Var.a(ah9Var.b);
                            }
                            bh9Var.l();
                            v18.f(bh9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            bh9 bh9Var3 = this.b;
                            ArrayList arrayList5 = bh9Var3.b;
                            int i8 = bh9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            ah9 c3 = bh9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                ug7 ug7Var3 = c3.e;
                                if (ug7Var3 != null && ug7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = ztc.h(i8).e();
                                    sr7 a03 = sr7.a0(i8);
                                    a03.a.b(new zg9(bh9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                ah9 ah9Var2 = new ah9();
                                ah9Var2.a = tL_quickReply2.shortcut_id;
                                ah9Var2.b = tL_quickReply2.shortcut;
                                ah9Var2.f = tL_quickReply2.count;
                                ah9Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((ah9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(ah9Var2);
                                bh9Var3.a(ah9Var2.b);
                            }
                            bh9Var3.l();
                            v18.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        } else {
            b(new Runnable(this) {
                public final bh9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    ah9 ah9Var;
                    byte b = r3;
                    bh9 bh9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = bh9Var.a;
                            ah9 c = bh9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                bh9Var.b.remove(c);
                                bh9Var.a(c.b);
                                int i4 = c.a;
                                sr7 a0 = sr7.a0(i3);
                                a0.a.b(new lp7(a0, i4, (byte) 5));
                                bh9Var.l();
                                v18.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            bh9 bh9Var2 = this.b;
                            int i5 = bh9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            ah9 c2 = bh9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    bh9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                ug7 ug7Var = c2.e;
                                if (ug7Var != null) {
                                    i2 = ug7Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    bh9Var2.l();
                                    v18.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = ztc.h(i5).e();
                                sr7 a02 = sr7.a0(i5);
                                a02.a.b(new zg9(bh9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = bh9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((ah9) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            ah9Var = (ah9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        ah9Var = null;
                                    }
                                }
                                if (ah9Var == null) {
                                    ah9Var = new ah9();
                                }
                                ah9Var.a = tL_quickReply.shortcut_id;
                                ah9Var.b = tL_quickReply.shortcut;
                                ah9Var.f = tL_quickReply.count;
                                ah9Var.c = i6;
                                ah9Var.d = tL_quickReply.top_message;
                                ug7 ug7Var2 = ah9Var.e;
                                if (ug7Var2 != null && ug7Var2.f1() != tL_quickReply.top_message) {
                                    ah9Var.e = null;
                                }
                                arrayList3.add(ah9Var);
                                bh9Var.a(ah9Var.b);
                            }
                            bh9Var.l();
                            v18.f(bh9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            bh9 bh9Var3 = this.b;
                            ArrayList arrayList5 = bh9Var3.b;
                            int i8 = bh9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            ah9 c3 = bh9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                ug7 ug7Var3 = c3.e;
                                if (ug7Var3 != null && ug7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = ztc.h(i8).e();
                                    sr7 a03 = sr7.a0(i8);
                                    a03.a.b(new zg9(bh9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                ah9 ah9Var2 = new ah9();
                                ah9Var2.a = tL_quickReply2.shortcut_id;
                                ah9Var2.b = tL_quickReply2.shortcut;
                                ah9Var2.f = tL_quickReply2.count;
                                ah9Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((ah9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(ah9Var2);
                                bh9Var3.a(ah9Var2.b);
                            }
                            bh9Var3.l();
                            v18.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        }
    }

    public final void k(int i, String str) {
        ah9 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        TLRPC.TL_messages_editQuickReplyShortcut tL_messages_editQuickReplyShortcut = new TLRPC.TL_messages_editQuickReplyShortcut();
        tL_messages_editQuickReplyShortcut.shortcut_id = i;
        tL_messages_editQuickReplyShortcut.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editQuickReplyShortcut, new hi2((byte) 7));
        l();
        v18.f(i2).k(v18.H1, new Object[0]);
    }

    public final void l() {
        sr7 a0 = sr7.a0(this.a);
        a0.a.b(new of9(this, a0, (byte) 6));
    }
}
