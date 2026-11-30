package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class j39 {
    public static volatile j39[] g = new j39[4];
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

    public j39(int i) {
        this.a = i;
    }

    public static j39 f(int i) {
        j39 j39Var;
        j39 j39Var2 = g[i];
        if (j39Var2 == null) {
            synchronized (h[i]) {
                j39Var = g[i];
                if (j39Var == null) {
                    j39[] j39VarArr = g;
                    j39 j39Var3 = new j39(i);
                    j39VarArr[i] = j39Var3;
                    j39Var = j39Var3;
                }
            }
            return j39Var;
        }
        return j39Var2;
    }

    public static boolean g(String str) {
        if (!"hello".equalsIgnoreCase(str) && !"away".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public final void a(String str) {
        i39 i39Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                i39Var = (i39) obj;
                if (TextUtils.equals(str, i39Var.b)) {
                    break;
                }
            } else {
                i39Var = null;
                break;
            }
        }
        if (i39Var != null) {
            arrayList.remove(i39Var);
            ep7.f(this.a).k(ep7.F1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final i39 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            i39 i39Var = (i39) obj;
            if (i39Var.a == j) {
                return i39Var;
            }
        }
        return null;
    }

    public final i39 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            i39 i39Var = (i39) obj;
            if (TextUtils.equals(str, i39Var.b)) {
                return i39Var;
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
                if (!g(((i39) arrayList2.get(i)).b)) {
                    arrayList.add((i39) arrayList2.get(i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j39.i(java.lang.Runnable, boolean):void");
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new a56(this, ((TL_update.TL_updateQuickReplyMessage) update).message, str, i, (byte) 23));
            return true;
        } else if (update instanceof TL_update.TL_updateQuickReplies) {
            b(new Runnable(this) {
                public final j39 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    i39 i39Var;
                    byte b = r3;
                    j39 j39Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = j39Var.a;
                            i39 c = j39Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                j39Var.b.remove(c);
                                j39Var.a(c.b);
                                int i4 = c.a;
                                rg7 a0 = rg7.a0(i3);
                                a0.a.c(new je7(a0, i4, (byte) 5));
                                j39Var.l();
                                ep7.f(i3).k(122, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            j39 j39Var2 = this.b;
                            int i5 = j39Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            i39 c2 = j39Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    j39Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                y57 y57Var = c2.e;
                                if (y57Var != null) {
                                    i2 = y57Var.e1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    j39Var2.l();
                                    ep7.f(i5).k(122, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = pdc.h(i5).e();
                                rg7 a02 = rg7.a0(i5);
                                a02.a.c(new h39(j39Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = j39Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((i39) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            i39Var = (i39) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        i39Var = null;
                                    }
                                }
                                if (i39Var == null) {
                                    i39Var = new i39();
                                }
                                i39Var.a = tL_quickReply.shortcut_id;
                                i39Var.b = tL_quickReply.shortcut;
                                i39Var.f = tL_quickReply.count;
                                i39Var.c = i6;
                                i39Var.d = tL_quickReply.top_message;
                                y57 y57Var2 = i39Var.e;
                                if (y57Var2 != null && y57Var2.e1() != tL_quickReply.top_message) {
                                    i39Var.e = null;
                                }
                                arrayList3.add(i39Var);
                                j39Var.a(i39Var.b);
                            }
                            j39Var.l();
                            ep7.f(j39Var.a).k(122, new Object[0]);
                            return;
                        default:
                            j39 j39Var3 = this.b;
                            ArrayList arrayList5 = j39Var3.b;
                            int i8 = j39Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            i39 c3 = j39Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                y57 y57Var3 = c3.e;
                                if (y57Var3 != null && y57Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = pdc.h(i8).e();
                                    rg7 a03 = rg7.a0(i8);
                                    a03.a.c(new h39(j39Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                i39 i39Var2 = new i39();
                                i39Var2.a = tL_quickReply2.shortcut_id;
                                i39Var2.b = tL_quickReply2.shortcut;
                                i39Var2.f = tL_quickReply2.count;
                                i39Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((i39) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(i39Var2);
                                j39Var3.a(i39Var2.b);
                            }
                            j39Var3.l();
                            ep7.f(i8).k(122, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateNewQuickReply) {
            b(new Runnable(this) {
                public final j39 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    i39 i39Var;
                    byte b = r3;
                    j39 j39Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = j39Var.a;
                            i39 c = j39Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                j39Var.b.remove(c);
                                j39Var.a(c.b);
                                int i4 = c.a;
                                rg7 a0 = rg7.a0(i3);
                                a0.a.c(new je7(a0, i4, (byte) 5));
                                j39Var.l();
                                ep7.f(i3).k(122, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            j39 j39Var2 = this.b;
                            int i5 = j39Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            i39 c2 = j39Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    j39Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                y57 y57Var = c2.e;
                                if (y57Var != null) {
                                    i2 = y57Var.e1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    j39Var2.l();
                                    ep7.f(i5).k(122, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = pdc.h(i5).e();
                                rg7 a02 = rg7.a0(i5);
                                a02.a.c(new h39(j39Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = j39Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((i39) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            i39Var = (i39) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        i39Var = null;
                                    }
                                }
                                if (i39Var == null) {
                                    i39Var = new i39();
                                }
                                i39Var.a = tL_quickReply.shortcut_id;
                                i39Var.b = tL_quickReply.shortcut;
                                i39Var.f = tL_quickReply.count;
                                i39Var.c = i6;
                                i39Var.d = tL_quickReply.top_message;
                                y57 y57Var2 = i39Var.e;
                                if (y57Var2 != null && y57Var2.e1() != tL_quickReply.top_message) {
                                    i39Var.e = null;
                                }
                                arrayList3.add(i39Var);
                                j39Var.a(i39Var.b);
                            }
                            j39Var.l();
                            ep7.f(j39Var.a).k(122, new Object[0]);
                            return;
                        default:
                            j39 j39Var3 = this.b;
                            ArrayList arrayList5 = j39Var3.b;
                            int i8 = j39Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            i39 c3 = j39Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                y57 y57Var3 = c3.e;
                                if (y57Var3 != null && y57Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = pdc.h(i8).e();
                                    rg7 a03 = rg7.a0(i8);
                                    a03.a.c(new h39(j39Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                i39 i39Var2 = new i39();
                                i39Var2.a = tL_quickReply2.shortcut_id;
                                i39Var2.b = tL_quickReply2.shortcut;
                                i39Var2.f = tL_quickReply2.count;
                                i39Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((i39) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(i39Var2);
                                j39Var3.a(i39Var2.b);
                            }
                            j39Var3.l();
                            ep7.f(i8).k(122, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) {
                public final j39 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    i39 i39Var;
                    byte b = r3;
                    j39 j39Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = j39Var.a;
                            i39 c = j39Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                j39Var.b.remove(c);
                                j39Var.a(c.b);
                                int i4 = c.a;
                                rg7 a0 = rg7.a0(i3);
                                a0.a.c(new je7(a0, i4, (byte) 5));
                                j39Var.l();
                                ep7.f(i3).k(122, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            j39 j39Var2 = this.b;
                            int i5 = j39Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            i39 c2 = j39Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    j39Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                y57 y57Var = c2.e;
                                if (y57Var != null) {
                                    i2 = y57Var.e1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    j39Var2.l();
                                    ep7.f(i5).k(122, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = pdc.h(i5).e();
                                rg7 a02 = rg7.a0(i5);
                                a02.a.c(new h39(j39Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = j39Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((i39) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            i39Var = (i39) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        i39Var = null;
                                    }
                                }
                                if (i39Var == null) {
                                    i39Var = new i39();
                                }
                                i39Var.a = tL_quickReply.shortcut_id;
                                i39Var.b = tL_quickReply.shortcut;
                                i39Var.f = tL_quickReply.count;
                                i39Var.c = i6;
                                i39Var.d = tL_quickReply.top_message;
                                y57 y57Var2 = i39Var.e;
                                if (y57Var2 != null && y57Var2.e1() != tL_quickReply.top_message) {
                                    i39Var.e = null;
                                }
                                arrayList3.add(i39Var);
                                j39Var.a(i39Var.b);
                            }
                            j39Var.l();
                            ep7.f(j39Var.a).k(122, new Object[0]);
                            return;
                        default:
                            j39 j39Var3 = this.b;
                            ArrayList arrayList5 = j39Var3.b;
                            int i8 = j39Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            i39 c3 = j39Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                y57 y57Var3 = c3.e;
                                if (y57Var3 != null && y57Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = pdc.h(i8).e();
                                    rg7 a03 = rg7.a0(i8);
                                    a03.a.c(new h39(j39Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                i39 i39Var2 = new i39();
                                i39Var2.a = tL_quickReply2.shortcut_id;
                                i39Var2.b = tL_quickReply2.shortcut;
                                i39Var2.f = tL_quickReply2.count;
                                i39Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((i39) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(i39Var2);
                                j39Var3.a(i39Var2.b);
                            }
                            j39Var3.l();
                            ep7.f(i8).k(122, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        } else {
            b(new Runnable(this) {
                public final j39 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    i39 i39Var;
                    byte b = r3;
                    j39 j39Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = j39Var.a;
                            i39 c = j39Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                j39Var.b.remove(c);
                                j39Var.a(c.b);
                                int i4 = c.a;
                                rg7 a0 = rg7.a0(i3);
                                a0.a.c(new je7(a0, i4, (byte) 5));
                                j39Var.l();
                                ep7.f(i3).k(122, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            j39 j39Var2 = this.b;
                            int i5 = j39Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            i39 c2 = j39Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    j39Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                y57 y57Var = c2.e;
                                if (y57Var != null) {
                                    i2 = y57Var.e1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    j39Var2.l();
                                    ep7.f(i5).k(122, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = pdc.h(i5).e();
                                rg7 a02 = rg7.a0(i5);
                                a02.a.c(new h39(j39Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = j39Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((i39) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            i39Var = (i39) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        i39Var = null;
                                    }
                                }
                                if (i39Var == null) {
                                    i39Var = new i39();
                                }
                                i39Var.a = tL_quickReply.shortcut_id;
                                i39Var.b = tL_quickReply.shortcut;
                                i39Var.f = tL_quickReply.count;
                                i39Var.c = i6;
                                i39Var.d = tL_quickReply.top_message;
                                y57 y57Var2 = i39Var.e;
                                if (y57Var2 != null && y57Var2.e1() != tL_quickReply.top_message) {
                                    i39Var.e = null;
                                }
                                arrayList3.add(i39Var);
                                j39Var.a(i39Var.b);
                            }
                            j39Var.l();
                            ep7.f(j39Var.a).k(122, new Object[0]);
                            return;
                        default:
                            j39 j39Var3 = this.b;
                            ArrayList arrayList5 = j39Var3.b;
                            int i8 = j39Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            i39 c3 = j39Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                y57 y57Var3 = c3.e;
                                if (y57Var3 != null && y57Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = pdc.h(i8).e();
                                    rg7 a03 = rg7.a0(i8);
                                    a03.a.c(new h39(j39Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                i39 i39Var2 = new i39();
                                i39Var2.a = tL_quickReply2.shortcut_id;
                                i39Var2.b = tL_quickReply2.shortcut;
                                i39Var2.f = tL_quickReply2.count;
                                i39Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((i39) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(i39Var2);
                                j39Var3.a(i39Var2.b);
                            }
                            j39Var3.l();
                            ep7.f(i8).k(122, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        }
    }

    public final void k(int i, String str) {
        i39 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        TLRPC.TL_messages_editQuickReplyShortcut tL_messages_editQuickReplyShortcut = new TLRPC.TL_messages_editQuickReplyShortcut();
        tL_messages_editQuickReplyShortcut.shortcut_id = i;
        tL_messages_editQuickReplyShortcut.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editQuickReplyShortcut, new gf2((byte) 7));
        l();
        ep7.f(i2).k(ep7.F1, new Object[0]);
    }

    public final void l() {
        rg7 a0 = rg7.a0(this.a);
        a0.a.c(new v19(this, a0, (byte) 7));
    }
}
