package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class i99 {
    public static volatile i99[] g = new i99[4];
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

    public i99(int i) {
        this.a = i;
    }

    public static i99 f(int i) {
        i99 i99Var;
        i99 i99Var2 = g[i];
        if (i99Var2 == null) {
            synchronized (h[i]) {
                i99Var = g[i];
                if (i99Var == null) {
                    i99[] i99VarArr = g;
                    i99 i99Var3 = new i99(i);
                    i99VarArr[i] = i99Var3;
                    i99Var = i99Var3;
                }
            }
            return i99Var;
        }
        return i99Var2;
    }

    public static boolean g(String str) {
        if (!"hello".equalsIgnoreCase(str) && !"away".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public final void a(String str) {
        h99 h99Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                h99Var = (h99) obj;
                if (TextUtils.equals(str, h99Var.b)) {
                    break;
                }
            } else {
                h99Var = null;
                break;
            }
        }
        if (h99Var != null) {
            arrayList.remove(h99Var);
            dv7.f(this.a).k(dv7.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final h99 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            h99 h99Var = (h99) obj;
            if (h99Var.a == j) {
                return h99Var;
            }
        }
        return null;
    }

    public final h99 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            h99 h99Var = (h99) obj;
            if (TextUtils.equals(str, h99Var.b)) {
                return h99Var;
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
                if (!g(((h99) arrayList2.get(i)).b)) {
                    arrayList.add((h99) arrayList2.get(i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i99.i(java.lang.Runnable, boolean):void");
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new r96(this, ((TL_update.TL_updateQuickReplyMessage) update).message, str, i, (byte) 26));
            return true;
        } else if (update instanceof TL_update.TL_updateQuickReplies) {
            b(new Runnable(this) {
                public final i99 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    h99 h99Var;
                    byte b = r3;
                    i99 i99Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = i99Var.a;
                            h99 c = i99Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                i99Var.b.remove(c);
                                i99Var.a(c.b);
                                int i4 = c.a;
                                ml7 a0 = ml7.a0(i3);
                                a0.a.b(new cj7(a0, i4, (byte) 5));
                                i99Var.l();
                                dv7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            i99 i99Var2 = this.b;
                            int i5 = i99Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            h99 c2 = i99Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    i99Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                pa7 pa7Var = c2.e;
                                if (pa7Var != null) {
                                    i2 = pa7Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    i99Var2.l();
                                    dv7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = njc.h(i5).e();
                                ml7 a02 = ml7.a0(i5);
                                a02.a.b(new g99(i99Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = i99Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((h99) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            h99Var = (h99) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        h99Var = null;
                                    }
                                }
                                if (h99Var == null) {
                                    h99Var = new h99();
                                }
                                h99Var.a = tL_quickReply.shortcut_id;
                                h99Var.b = tL_quickReply.shortcut;
                                h99Var.f = tL_quickReply.count;
                                h99Var.c = i6;
                                h99Var.d = tL_quickReply.top_message;
                                pa7 pa7Var2 = h99Var.e;
                                if (pa7Var2 != null && pa7Var2.f1() != tL_quickReply.top_message) {
                                    h99Var.e = null;
                                }
                                arrayList3.add(h99Var);
                                i99Var.a(h99Var.b);
                            }
                            i99Var.l();
                            dv7.f(i99Var.a).k(124, new Object[0]);
                            return;
                        default:
                            i99 i99Var3 = this.b;
                            ArrayList arrayList5 = i99Var3.b;
                            int i8 = i99Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            h99 c3 = i99Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                pa7 pa7Var3 = c3.e;
                                if (pa7Var3 != null && pa7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = njc.h(i8).e();
                                    ml7 a03 = ml7.a0(i8);
                                    a03.a.b(new g99(i99Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                h99 h99Var2 = new h99();
                                h99Var2.a = tL_quickReply2.shortcut_id;
                                h99Var2.b = tL_quickReply2.shortcut;
                                h99Var2.f = tL_quickReply2.count;
                                h99Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((h99) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(h99Var2);
                                i99Var3.a(h99Var2.b);
                            }
                            i99Var3.l();
                            dv7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateNewQuickReply) {
            b(new Runnable(this) {
                public final i99 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    h99 h99Var;
                    byte b = r3;
                    i99 i99Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = i99Var.a;
                            h99 c = i99Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                i99Var.b.remove(c);
                                i99Var.a(c.b);
                                int i4 = c.a;
                                ml7 a0 = ml7.a0(i3);
                                a0.a.b(new cj7(a0, i4, (byte) 5));
                                i99Var.l();
                                dv7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            i99 i99Var2 = this.b;
                            int i5 = i99Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            h99 c2 = i99Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    i99Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                pa7 pa7Var = c2.e;
                                if (pa7Var != null) {
                                    i2 = pa7Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    i99Var2.l();
                                    dv7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = njc.h(i5).e();
                                ml7 a02 = ml7.a0(i5);
                                a02.a.b(new g99(i99Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = i99Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((h99) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            h99Var = (h99) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        h99Var = null;
                                    }
                                }
                                if (h99Var == null) {
                                    h99Var = new h99();
                                }
                                h99Var.a = tL_quickReply.shortcut_id;
                                h99Var.b = tL_quickReply.shortcut;
                                h99Var.f = tL_quickReply.count;
                                h99Var.c = i6;
                                h99Var.d = tL_quickReply.top_message;
                                pa7 pa7Var2 = h99Var.e;
                                if (pa7Var2 != null && pa7Var2.f1() != tL_quickReply.top_message) {
                                    h99Var.e = null;
                                }
                                arrayList3.add(h99Var);
                                i99Var.a(h99Var.b);
                            }
                            i99Var.l();
                            dv7.f(i99Var.a).k(124, new Object[0]);
                            return;
                        default:
                            i99 i99Var3 = this.b;
                            ArrayList arrayList5 = i99Var3.b;
                            int i8 = i99Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            h99 c3 = i99Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                pa7 pa7Var3 = c3.e;
                                if (pa7Var3 != null && pa7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = njc.h(i8).e();
                                    ml7 a03 = ml7.a0(i8);
                                    a03.a.b(new g99(i99Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                h99 h99Var2 = new h99();
                                h99Var2.a = tL_quickReply2.shortcut_id;
                                h99Var2.b = tL_quickReply2.shortcut;
                                h99Var2.f = tL_quickReply2.count;
                                h99Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((h99) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(h99Var2);
                                i99Var3.a(h99Var2.b);
                            }
                            i99Var3.l();
                            dv7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) {
                public final i99 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    h99 h99Var;
                    byte b = r3;
                    i99 i99Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = i99Var.a;
                            h99 c = i99Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                i99Var.b.remove(c);
                                i99Var.a(c.b);
                                int i4 = c.a;
                                ml7 a0 = ml7.a0(i3);
                                a0.a.b(new cj7(a0, i4, (byte) 5));
                                i99Var.l();
                                dv7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            i99 i99Var2 = this.b;
                            int i5 = i99Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            h99 c2 = i99Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    i99Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                pa7 pa7Var = c2.e;
                                if (pa7Var != null) {
                                    i2 = pa7Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    i99Var2.l();
                                    dv7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = njc.h(i5).e();
                                ml7 a02 = ml7.a0(i5);
                                a02.a.b(new g99(i99Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = i99Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((h99) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            h99Var = (h99) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        h99Var = null;
                                    }
                                }
                                if (h99Var == null) {
                                    h99Var = new h99();
                                }
                                h99Var.a = tL_quickReply.shortcut_id;
                                h99Var.b = tL_quickReply.shortcut;
                                h99Var.f = tL_quickReply.count;
                                h99Var.c = i6;
                                h99Var.d = tL_quickReply.top_message;
                                pa7 pa7Var2 = h99Var.e;
                                if (pa7Var2 != null && pa7Var2.f1() != tL_quickReply.top_message) {
                                    h99Var.e = null;
                                }
                                arrayList3.add(h99Var);
                                i99Var.a(h99Var.b);
                            }
                            i99Var.l();
                            dv7.f(i99Var.a).k(124, new Object[0]);
                            return;
                        default:
                            i99 i99Var3 = this.b;
                            ArrayList arrayList5 = i99Var3.b;
                            int i8 = i99Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            h99 c3 = i99Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                pa7 pa7Var3 = c3.e;
                                if (pa7Var3 != null && pa7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = njc.h(i8).e();
                                    ml7 a03 = ml7.a0(i8);
                                    a03.a.b(new g99(i99Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                h99 h99Var2 = new h99();
                                h99Var2.a = tL_quickReply2.shortcut_id;
                                h99Var2.b = tL_quickReply2.shortcut;
                                h99Var2.f = tL_quickReply2.count;
                                h99Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((h99) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(h99Var2);
                                i99Var3.a(h99Var2.b);
                            }
                            i99Var3.l();
                            dv7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        } else {
            b(new Runnable(this) {
                public final i99 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    h99 h99Var;
                    byte b = r3;
                    i99 i99Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = i99Var.a;
                            h99 c = i99Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                i99Var.b.remove(c);
                                i99Var.a(c.b);
                                int i4 = c.a;
                                ml7 a0 = ml7.a0(i3);
                                a0.a.b(new cj7(a0, i4, (byte) 5));
                                i99Var.l();
                                dv7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            i99 i99Var2 = this.b;
                            int i5 = i99Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            h99 c2 = i99Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    i99Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                pa7 pa7Var = c2.e;
                                if (pa7Var != null) {
                                    i2 = pa7Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    i99Var2.l();
                                    dv7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = njc.h(i5).e();
                                ml7 a02 = ml7.a0(i5);
                                a02.a.b(new g99(i99Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = i99Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((h99) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            h99Var = (h99) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        h99Var = null;
                                    }
                                }
                                if (h99Var == null) {
                                    h99Var = new h99();
                                }
                                h99Var.a = tL_quickReply.shortcut_id;
                                h99Var.b = tL_quickReply.shortcut;
                                h99Var.f = tL_quickReply.count;
                                h99Var.c = i6;
                                h99Var.d = tL_quickReply.top_message;
                                pa7 pa7Var2 = h99Var.e;
                                if (pa7Var2 != null && pa7Var2.f1() != tL_quickReply.top_message) {
                                    h99Var.e = null;
                                }
                                arrayList3.add(h99Var);
                                i99Var.a(h99Var.b);
                            }
                            i99Var.l();
                            dv7.f(i99Var.a).k(124, new Object[0]);
                            return;
                        default:
                            i99 i99Var3 = this.b;
                            ArrayList arrayList5 = i99Var3.b;
                            int i8 = i99Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            h99 c3 = i99Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                pa7 pa7Var3 = c3.e;
                                if (pa7Var3 != null && pa7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = njc.h(i8).e();
                                    ml7 a03 = ml7.a0(i8);
                                    a03.a.b(new g99(i99Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                h99 h99Var2 = new h99();
                                h99Var2.a = tL_quickReply2.shortcut_id;
                                h99Var2.b = tL_quickReply2.shortcut;
                                h99Var2.f = tL_quickReply2.count;
                                h99Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((h99) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(h99Var2);
                                i99Var3.a(h99Var2.b);
                            }
                            i99Var3.l();
                            dv7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        }
    }

    public final void k(int i, String str) {
        h99 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        TLRPC.TL_messages_editQuickReplyShortcut tL_messages_editQuickReplyShortcut = new TLRPC.TL_messages_editQuickReplyShortcut();
        tL_messages_editQuickReplyShortcut.shortcut_id = i;
        tL_messages_editQuickReplyShortcut.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editQuickReplyShortcut, new wg2((byte) 7));
        l();
        dv7.f(i2).k(dv7.H1, new Object[0]);
    }

    public final void l() {
        ml7 a0 = ml7.a0(this.a);
        a0.a.b(new rz8(this, a0, (byte) 22));
    }
}
