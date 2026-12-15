package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class aa9 {
    public static volatile aa9[] g = new aa9[4];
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

    public aa9(int i) {
        this.a = i;
    }

    public static aa9 f(int i) {
        aa9 aa9Var;
        aa9 aa9Var2 = g[i];
        if (aa9Var2 == null) {
            synchronized (h[i]) {
                aa9Var = g[i];
                if (aa9Var == null) {
                    aa9[] aa9VarArr = g;
                    aa9 aa9Var3 = new aa9(i);
                    aa9VarArr[i] = aa9Var3;
                    aa9Var = aa9Var3;
                }
            }
            return aa9Var;
        }
        return aa9Var2;
    }

    public static boolean g(String str) {
        if (!"hello".equalsIgnoreCase(str) && !"away".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public final void a(String str) {
        z99 z99Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                z99Var = (z99) obj;
                if (TextUtils.equals(str, z99Var.b)) {
                    break;
                }
            } else {
                z99Var = null;
                break;
            }
        }
        if (z99Var != null) {
            arrayList.remove(z99Var);
            ov7.f(this.a).k(ov7.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final z99 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            z99 z99Var = (z99) obj;
            if (z99Var.a == j) {
                return z99Var;
            }
        }
        return null;
    }

    public final z99 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            z99 z99Var = (z99) obj;
            if (TextUtils.equals(str, z99Var.b)) {
                return z99Var;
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
                if (!g(((z99) arrayList2.get(i)).b)) {
                    arrayList.add((z99) arrayList2.get(i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aa9.i(java.lang.Runnable, boolean):void");
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new la6(this, ((TL_update.TL_updateQuickReplyMessage) update).message, str, i, (byte) 26));
            return true;
        } else if (update instanceof TL_update.TL_updateQuickReplies) {
            b(new Runnable(this) {
                public final aa9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    z99 z99Var;
                    byte b = r3;
                    aa9 aa9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = aa9Var.a;
                            z99 c = aa9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                aa9Var.b.remove(c);
                                aa9Var.a(c.b);
                                int i4 = c.a;
                                wl7 a0 = wl7.a0(i3);
                                a0.a.b(new nj7(a0, i4, (byte) 5));
                                aa9Var.l();
                                ov7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            aa9 aa9Var2 = this.b;
                            int i5 = aa9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            z99 c2 = aa9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    aa9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                xa7 xa7Var = c2.e;
                                if (xa7Var != null) {
                                    i2 = xa7Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    aa9Var2.l();
                                    ov7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = wkc.h(i5).e();
                                wl7 a02 = wl7.a0(i5);
                                a02.a.b(new y99(aa9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = aa9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((z99) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            z99Var = (z99) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        z99Var = null;
                                    }
                                }
                                if (z99Var == null) {
                                    z99Var = new z99();
                                }
                                z99Var.a = tL_quickReply.shortcut_id;
                                z99Var.b = tL_quickReply.shortcut;
                                z99Var.f = tL_quickReply.count;
                                z99Var.c = i6;
                                z99Var.d = tL_quickReply.top_message;
                                xa7 xa7Var2 = z99Var.e;
                                if (xa7Var2 != null && xa7Var2.f1() != tL_quickReply.top_message) {
                                    z99Var.e = null;
                                }
                                arrayList3.add(z99Var);
                                aa9Var.a(z99Var.b);
                            }
                            aa9Var.l();
                            ov7.f(aa9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            aa9 aa9Var3 = this.b;
                            ArrayList arrayList5 = aa9Var3.b;
                            int i8 = aa9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            z99 c3 = aa9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                xa7 xa7Var3 = c3.e;
                                if (xa7Var3 != null && xa7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = wkc.h(i8).e();
                                    wl7 a03 = wl7.a0(i8);
                                    a03.a.b(new y99(aa9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                z99 z99Var2 = new z99();
                                z99Var2.a = tL_quickReply2.shortcut_id;
                                z99Var2.b = tL_quickReply2.shortcut;
                                z99Var2.f = tL_quickReply2.count;
                                z99Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((z99) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(z99Var2);
                                aa9Var3.a(z99Var2.b);
                            }
                            aa9Var3.l();
                            ov7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateNewQuickReply) {
            b(new Runnable(this) {
                public final aa9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    z99 z99Var;
                    byte b = r3;
                    aa9 aa9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = aa9Var.a;
                            z99 c = aa9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                aa9Var.b.remove(c);
                                aa9Var.a(c.b);
                                int i4 = c.a;
                                wl7 a0 = wl7.a0(i3);
                                a0.a.b(new nj7(a0, i4, (byte) 5));
                                aa9Var.l();
                                ov7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            aa9 aa9Var2 = this.b;
                            int i5 = aa9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            z99 c2 = aa9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    aa9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                xa7 xa7Var = c2.e;
                                if (xa7Var != null) {
                                    i2 = xa7Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    aa9Var2.l();
                                    ov7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = wkc.h(i5).e();
                                wl7 a02 = wl7.a0(i5);
                                a02.a.b(new y99(aa9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = aa9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((z99) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            z99Var = (z99) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        z99Var = null;
                                    }
                                }
                                if (z99Var == null) {
                                    z99Var = new z99();
                                }
                                z99Var.a = tL_quickReply.shortcut_id;
                                z99Var.b = tL_quickReply.shortcut;
                                z99Var.f = tL_quickReply.count;
                                z99Var.c = i6;
                                z99Var.d = tL_quickReply.top_message;
                                xa7 xa7Var2 = z99Var.e;
                                if (xa7Var2 != null && xa7Var2.f1() != tL_quickReply.top_message) {
                                    z99Var.e = null;
                                }
                                arrayList3.add(z99Var);
                                aa9Var.a(z99Var.b);
                            }
                            aa9Var.l();
                            ov7.f(aa9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            aa9 aa9Var3 = this.b;
                            ArrayList arrayList5 = aa9Var3.b;
                            int i8 = aa9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            z99 c3 = aa9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                xa7 xa7Var3 = c3.e;
                                if (xa7Var3 != null && xa7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = wkc.h(i8).e();
                                    wl7 a03 = wl7.a0(i8);
                                    a03.a.b(new y99(aa9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                z99 z99Var2 = new z99();
                                z99Var2.a = tL_quickReply2.shortcut_id;
                                z99Var2.b = tL_quickReply2.shortcut;
                                z99Var2.f = tL_quickReply2.count;
                                z99Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((z99) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(z99Var2);
                                aa9Var3.a(z99Var2.b);
                            }
                            aa9Var3.l();
                            ov7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) {
                public final aa9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    z99 z99Var;
                    byte b = r3;
                    aa9 aa9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = aa9Var.a;
                            z99 c = aa9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                aa9Var.b.remove(c);
                                aa9Var.a(c.b);
                                int i4 = c.a;
                                wl7 a0 = wl7.a0(i3);
                                a0.a.b(new nj7(a0, i4, (byte) 5));
                                aa9Var.l();
                                ov7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            aa9 aa9Var2 = this.b;
                            int i5 = aa9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            z99 c2 = aa9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    aa9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                xa7 xa7Var = c2.e;
                                if (xa7Var != null) {
                                    i2 = xa7Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    aa9Var2.l();
                                    ov7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = wkc.h(i5).e();
                                wl7 a02 = wl7.a0(i5);
                                a02.a.b(new y99(aa9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = aa9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((z99) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            z99Var = (z99) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        z99Var = null;
                                    }
                                }
                                if (z99Var == null) {
                                    z99Var = new z99();
                                }
                                z99Var.a = tL_quickReply.shortcut_id;
                                z99Var.b = tL_quickReply.shortcut;
                                z99Var.f = tL_quickReply.count;
                                z99Var.c = i6;
                                z99Var.d = tL_quickReply.top_message;
                                xa7 xa7Var2 = z99Var.e;
                                if (xa7Var2 != null && xa7Var2.f1() != tL_quickReply.top_message) {
                                    z99Var.e = null;
                                }
                                arrayList3.add(z99Var);
                                aa9Var.a(z99Var.b);
                            }
                            aa9Var.l();
                            ov7.f(aa9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            aa9 aa9Var3 = this.b;
                            ArrayList arrayList5 = aa9Var3.b;
                            int i8 = aa9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            z99 c3 = aa9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                xa7 xa7Var3 = c3.e;
                                if (xa7Var3 != null && xa7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = wkc.h(i8).e();
                                    wl7 a03 = wl7.a0(i8);
                                    a03.a.b(new y99(aa9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                z99 z99Var2 = new z99();
                                z99Var2.a = tL_quickReply2.shortcut_id;
                                z99Var2.b = tL_quickReply2.shortcut;
                                z99Var2.f = tL_quickReply2.count;
                                z99Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((z99) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(z99Var2);
                                aa9Var3.a(z99Var2.b);
                            }
                            aa9Var3.l();
                            ov7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        } else {
            b(new Runnable(this) {
                public final aa9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    z99 z99Var;
                    byte b = r3;
                    aa9 aa9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = aa9Var.a;
                            z99 c = aa9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                aa9Var.b.remove(c);
                                aa9Var.a(c.b);
                                int i4 = c.a;
                                wl7 a0 = wl7.a0(i3);
                                a0.a.b(new nj7(a0, i4, (byte) 5));
                                aa9Var.l();
                                ov7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            aa9 aa9Var2 = this.b;
                            int i5 = aa9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            z99 c2 = aa9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    aa9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                xa7 xa7Var = c2.e;
                                if (xa7Var != null) {
                                    i2 = xa7Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    aa9Var2.l();
                                    ov7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = wkc.h(i5).e();
                                wl7 a02 = wl7.a0(i5);
                                a02.a.b(new y99(aa9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = aa9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((z99) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            z99Var = (z99) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        z99Var = null;
                                    }
                                }
                                if (z99Var == null) {
                                    z99Var = new z99();
                                }
                                z99Var.a = tL_quickReply.shortcut_id;
                                z99Var.b = tL_quickReply.shortcut;
                                z99Var.f = tL_quickReply.count;
                                z99Var.c = i6;
                                z99Var.d = tL_quickReply.top_message;
                                xa7 xa7Var2 = z99Var.e;
                                if (xa7Var2 != null && xa7Var2.f1() != tL_quickReply.top_message) {
                                    z99Var.e = null;
                                }
                                arrayList3.add(z99Var);
                                aa9Var.a(z99Var.b);
                            }
                            aa9Var.l();
                            ov7.f(aa9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            aa9 aa9Var3 = this.b;
                            ArrayList arrayList5 = aa9Var3.b;
                            int i8 = aa9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            z99 c3 = aa9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                xa7 xa7Var3 = c3.e;
                                if (xa7Var3 != null && xa7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = wkc.h(i8).e();
                                    wl7 a03 = wl7.a0(i8);
                                    a03.a.b(new y99(aa9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                z99 z99Var2 = new z99();
                                z99Var2.a = tL_quickReply2.shortcut_id;
                                z99Var2.b = tL_quickReply2.shortcut;
                                z99Var2.f = tL_quickReply2.count;
                                z99Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((z99) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(z99Var2);
                                aa9Var3.a(z99Var2.b);
                            }
                            aa9Var3.l();
                            ov7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        }
    }

    public final void k(int i, String str) {
        z99 c = c(i);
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
        ov7.f(i2).k(ov7.H1, new Object[0]);
    }

    public final void l() {
        wl7 a0 = wl7.a0(this.a);
        a0.a.b(new j09(this, a0, (byte) 22));
    }
}
