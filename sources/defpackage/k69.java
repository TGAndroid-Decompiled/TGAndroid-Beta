package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class k69 {
    public static volatile k69[] g = new k69[4];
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

    public k69(int i) {
        this.a = i;
    }

    public static k69 f(int i) {
        k69 k69Var;
        k69 k69Var2 = g[i];
        if (k69Var2 == null) {
            synchronized (h[i]) {
                k69Var = g[i];
                if (k69Var == null) {
                    k69[] k69VarArr = g;
                    k69 k69Var3 = new k69(i);
                    k69VarArr[i] = k69Var3;
                    k69Var = k69Var3;
                }
            }
            return k69Var;
        }
        return k69Var2;
    }

    public static boolean g(String str) {
        if (!"hello".equalsIgnoreCase(str) && !"away".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public final void a(String str) {
        j69 j69Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                j69Var = (j69) obj;
                if (TextUtils.equals(str, j69Var.b)) {
                    break;
                }
            } else {
                j69Var = null;
                break;
            }
        }
        if (j69Var != null) {
            arrayList.remove(j69Var);
            ds7.f(this.a).k(ds7.F1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final j69 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            j69 j69Var = (j69) obj;
            if (j69Var.a == j) {
                return j69Var;
            }
        }
        return null;
    }

    public final j69 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            j69 j69Var = (j69) obj;
            if (TextUtils.equals(str, j69Var.b)) {
                return j69Var;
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
                if (!g(((j69) arrayList2.get(i)).b)) {
                    arrayList.add((j69) arrayList2.get(i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k69.i(java.lang.Runnable, boolean):void");
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new u76(this, ((TL_update.TL_updateQuickReplyMessage) update).message, str, i, (byte) 24));
            return true;
        } else if (update instanceof TL_update.TL_updateQuickReplies) {
            b(new Runnable(this) {
                public final k69 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    j69 j69Var;
                    byte b = r3;
                    k69 k69Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = k69Var.a;
                            j69 c = k69Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                k69Var.b.remove(c);
                                k69Var.a(c.b);
                                int i4 = c.a;
                                oj7 a0 = oj7.a0(i3);
                                a0.a.c(new dh7(a0, i4, (byte) 5));
                                k69Var.l();
                                ds7.f(i3).k(122, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            k69 k69Var2 = this.b;
                            int i5 = k69Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            j69 c2 = k69Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    k69Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                s87 s87Var = c2.e;
                                if (s87Var != null) {
                                    i2 = s87Var.e1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    k69Var2.l();
                                    ds7.f(i5).k(122, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = xgc.h(i5).e();
                                oj7 a02 = oj7.a0(i5);
                                a02.a.c(new i69(k69Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = k69Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((j69) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            j69Var = (j69) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        j69Var = null;
                                    }
                                }
                                if (j69Var == null) {
                                    j69Var = new j69();
                                }
                                j69Var.a = tL_quickReply.shortcut_id;
                                j69Var.b = tL_quickReply.shortcut;
                                j69Var.f = tL_quickReply.count;
                                j69Var.c = i6;
                                j69Var.d = tL_quickReply.top_message;
                                s87 s87Var2 = j69Var.e;
                                if (s87Var2 != null && s87Var2.e1() != tL_quickReply.top_message) {
                                    j69Var.e = null;
                                }
                                arrayList3.add(j69Var);
                                k69Var.a(j69Var.b);
                            }
                            k69Var.l();
                            ds7.f(k69Var.a).k(122, new Object[0]);
                            return;
                        default:
                            k69 k69Var3 = this.b;
                            ArrayList arrayList5 = k69Var3.b;
                            int i8 = k69Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            j69 c3 = k69Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                s87 s87Var3 = c3.e;
                                if (s87Var3 != null && s87Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = xgc.h(i8).e();
                                    oj7 a03 = oj7.a0(i8);
                                    a03.a.c(new i69(k69Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                j69 j69Var2 = new j69();
                                j69Var2.a = tL_quickReply2.shortcut_id;
                                j69Var2.b = tL_quickReply2.shortcut;
                                j69Var2.f = tL_quickReply2.count;
                                j69Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((j69) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(j69Var2);
                                k69Var3.a(j69Var2.b);
                            }
                            k69Var3.l();
                            ds7.f(i8).k(122, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateNewQuickReply) {
            b(new Runnable(this) {
                public final k69 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    j69 j69Var;
                    byte b = r3;
                    k69 k69Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = k69Var.a;
                            j69 c = k69Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                k69Var.b.remove(c);
                                k69Var.a(c.b);
                                int i4 = c.a;
                                oj7 a0 = oj7.a0(i3);
                                a0.a.c(new dh7(a0, i4, (byte) 5));
                                k69Var.l();
                                ds7.f(i3).k(122, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            k69 k69Var2 = this.b;
                            int i5 = k69Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            j69 c2 = k69Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    k69Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                s87 s87Var = c2.e;
                                if (s87Var != null) {
                                    i2 = s87Var.e1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    k69Var2.l();
                                    ds7.f(i5).k(122, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = xgc.h(i5).e();
                                oj7 a02 = oj7.a0(i5);
                                a02.a.c(new i69(k69Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = k69Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((j69) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            j69Var = (j69) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        j69Var = null;
                                    }
                                }
                                if (j69Var == null) {
                                    j69Var = new j69();
                                }
                                j69Var.a = tL_quickReply.shortcut_id;
                                j69Var.b = tL_quickReply.shortcut;
                                j69Var.f = tL_quickReply.count;
                                j69Var.c = i6;
                                j69Var.d = tL_quickReply.top_message;
                                s87 s87Var2 = j69Var.e;
                                if (s87Var2 != null && s87Var2.e1() != tL_quickReply.top_message) {
                                    j69Var.e = null;
                                }
                                arrayList3.add(j69Var);
                                k69Var.a(j69Var.b);
                            }
                            k69Var.l();
                            ds7.f(k69Var.a).k(122, new Object[0]);
                            return;
                        default:
                            k69 k69Var3 = this.b;
                            ArrayList arrayList5 = k69Var3.b;
                            int i8 = k69Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            j69 c3 = k69Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                s87 s87Var3 = c3.e;
                                if (s87Var3 != null && s87Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = xgc.h(i8).e();
                                    oj7 a03 = oj7.a0(i8);
                                    a03.a.c(new i69(k69Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                j69 j69Var2 = new j69();
                                j69Var2.a = tL_quickReply2.shortcut_id;
                                j69Var2.b = tL_quickReply2.shortcut;
                                j69Var2.f = tL_quickReply2.count;
                                j69Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((j69) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(j69Var2);
                                k69Var3.a(j69Var2.b);
                            }
                            k69Var3.l();
                            ds7.f(i8).k(122, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) {
                public final k69 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    j69 j69Var;
                    byte b = r3;
                    k69 k69Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = k69Var.a;
                            j69 c = k69Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                k69Var.b.remove(c);
                                k69Var.a(c.b);
                                int i4 = c.a;
                                oj7 a0 = oj7.a0(i3);
                                a0.a.c(new dh7(a0, i4, (byte) 5));
                                k69Var.l();
                                ds7.f(i3).k(122, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            k69 k69Var2 = this.b;
                            int i5 = k69Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            j69 c2 = k69Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    k69Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                s87 s87Var = c2.e;
                                if (s87Var != null) {
                                    i2 = s87Var.e1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    k69Var2.l();
                                    ds7.f(i5).k(122, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = xgc.h(i5).e();
                                oj7 a02 = oj7.a0(i5);
                                a02.a.c(new i69(k69Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = k69Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((j69) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            j69Var = (j69) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        j69Var = null;
                                    }
                                }
                                if (j69Var == null) {
                                    j69Var = new j69();
                                }
                                j69Var.a = tL_quickReply.shortcut_id;
                                j69Var.b = tL_quickReply.shortcut;
                                j69Var.f = tL_quickReply.count;
                                j69Var.c = i6;
                                j69Var.d = tL_quickReply.top_message;
                                s87 s87Var2 = j69Var.e;
                                if (s87Var2 != null && s87Var2.e1() != tL_quickReply.top_message) {
                                    j69Var.e = null;
                                }
                                arrayList3.add(j69Var);
                                k69Var.a(j69Var.b);
                            }
                            k69Var.l();
                            ds7.f(k69Var.a).k(122, new Object[0]);
                            return;
                        default:
                            k69 k69Var3 = this.b;
                            ArrayList arrayList5 = k69Var3.b;
                            int i8 = k69Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            j69 c3 = k69Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                s87 s87Var3 = c3.e;
                                if (s87Var3 != null && s87Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = xgc.h(i8).e();
                                    oj7 a03 = oj7.a0(i8);
                                    a03.a.c(new i69(k69Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                j69 j69Var2 = new j69();
                                j69Var2.a = tL_quickReply2.shortcut_id;
                                j69Var2.b = tL_quickReply2.shortcut;
                                j69Var2.f = tL_quickReply2.count;
                                j69Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((j69) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(j69Var2);
                                k69Var3.a(j69Var2.b);
                            }
                            k69Var3.l();
                            ds7.f(i8).k(122, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        } else {
            b(new Runnable(this) {
                public final k69 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    j69 j69Var;
                    byte b = r3;
                    k69 k69Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = k69Var.a;
                            j69 c = k69Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                k69Var.b.remove(c);
                                k69Var.a(c.b);
                                int i4 = c.a;
                                oj7 a0 = oj7.a0(i3);
                                a0.a.c(new dh7(a0, i4, (byte) 5));
                                k69Var.l();
                                ds7.f(i3).k(122, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            k69 k69Var2 = this.b;
                            int i5 = k69Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            j69 c2 = k69Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    k69Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                s87 s87Var = c2.e;
                                if (s87Var != null) {
                                    i2 = s87Var.e1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    k69Var2.l();
                                    ds7.f(i5).k(122, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = xgc.h(i5).e();
                                oj7 a02 = oj7.a0(i5);
                                a02.a.c(new i69(k69Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = k69Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((j69) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            j69Var = (j69) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        j69Var = null;
                                    }
                                }
                                if (j69Var == null) {
                                    j69Var = new j69();
                                }
                                j69Var.a = tL_quickReply.shortcut_id;
                                j69Var.b = tL_quickReply.shortcut;
                                j69Var.f = tL_quickReply.count;
                                j69Var.c = i6;
                                j69Var.d = tL_quickReply.top_message;
                                s87 s87Var2 = j69Var.e;
                                if (s87Var2 != null && s87Var2.e1() != tL_quickReply.top_message) {
                                    j69Var.e = null;
                                }
                                arrayList3.add(j69Var);
                                k69Var.a(j69Var.b);
                            }
                            k69Var.l();
                            ds7.f(k69Var.a).k(122, new Object[0]);
                            return;
                        default:
                            k69 k69Var3 = this.b;
                            ArrayList arrayList5 = k69Var3.b;
                            int i8 = k69Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            j69 c3 = k69Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                s87 s87Var3 = c3.e;
                                if (s87Var3 != null && s87Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = xgc.h(i8).e();
                                    oj7 a03 = oj7.a0(i8);
                                    a03.a.c(new i69(k69Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                j69 j69Var2 = new j69();
                                j69Var2.a = tL_quickReply2.shortcut_id;
                                j69Var2.b = tL_quickReply2.shortcut;
                                j69Var2.f = tL_quickReply2.count;
                                j69Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((j69) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(j69Var2);
                                k69Var3.a(j69Var2.b);
                            }
                            k69Var3.l();
                            ds7.f(i8).k(122, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        }
    }

    public final void k(int i, String str) {
        j69 c = c(i);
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
        ds7.f(i2).k(ds7.F1, new Object[0]);
    }

    public final void l() {
        oj7 a0 = oj7.a0(this.a);
        a0.a.c(new r49(this, a0, (byte) 9));
    }
}
