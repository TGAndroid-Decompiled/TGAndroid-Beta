package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class ea9 {
    public static volatile ea9[] g = new ea9[4];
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

    public ea9(int i) {
        this.a = i;
    }

    public static ea9 f(int i) {
        ea9 ea9Var;
        ea9 ea9Var2 = g[i];
        if (ea9Var2 == null) {
            synchronized (h[i]) {
                ea9Var = g[i];
                if (ea9Var == null) {
                    ea9[] ea9VarArr = g;
                    ea9 ea9Var3 = new ea9(i);
                    ea9VarArr[i] = ea9Var3;
                    ea9Var = ea9Var3;
                }
            }
            return ea9Var;
        }
        return ea9Var2;
    }

    public static boolean g(String str) {
        if (!"hello".equalsIgnoreCase(str) && !"away".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public final void a(String str) {
        da9 da9Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                da9Var = (da9) obj;
                if (TextUtils.equals(str, da9Var.b)) {
                    break;
                }
            } else {
                da9Var = null;
                break;
            }
        }
        if (da9Var != null) {
            arrayList.remove(da9Var);
            sv7.f(this.a).k(sv7.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final da9 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            da9 da9Var = (da9) obj;
            if (da9Var.a == j) {
                return da9Var;
            }
        }
        return null;
    }

    public final da9 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            da9 da9Var = (da9) obj;
            if (TextUtils.equals(str, da9Var.b)) {
                return da9Var;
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
                if (!g(((da9) arrayList2.get(i)).b)) {
                    arrayList.add((da9) arrayList2.get(i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ea9.i(java.lang.Runnable, boolean):void");
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new oa6(this, ((TL_update.TL_updateQuickReplyMessage) update).message, str, i, (byte) 26));
            return true;
        } else if (update instanceof TL_update.TL_updateQuickReplies) {
            b(new Runnable(this) {
                public final ea9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    da9 da9Var;
                    byte b = r3;
                    ea9 ea9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = ea9Var.a;
                            da9 c = ea9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                ea9Var.b.remove(c);
                                ea9Var.a(c.b);
                                int i4 = c.a;
                                am7 a0 = am7.a0(i3);
                                a0.a.b(new tj7(a0, i4, (byte) 5));
                                ea9Var.l();
                                sv7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            ea9 ea9Var2 = this.b;
                            int i5 = ea9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            da9 c2 = ea9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    ea9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                bb7 bb7Var = c2.e;
                                if (bb7Var != null) {
                                    i2 = bb7Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    ea9Var2.l();
                                    sv7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = glc.h(i5).e();
                                am7 a02 = am7.a0(i5);
                                a02.a.b(new ca9(ea9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = ea9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((da9) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            da9Var = (da9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        da9Var = null;
                                    }
                                }
                                if (da9Var == null) {
                                    da9Var = new da9();
                                }
                                da9Var.a = tL_quickReply.shortcut_id;
                                da9Var.b = tL_quickReply.shortcut;
                                da9Var.f = tL_quickReply.count;
                                da9Var.c = i6;
                                da9Var.d = tL_quickReply.top_message;
                                bb7 bb7Var2 = da9Var.e;
                                if (bb7Var2 != null && bb7Var2.f1() != tL_quickReply.top_message) {
                                    da9Var.e = null;
                                }
                                arrayList3.add(da9Var);
                                ea9Var.a(da9Var.b);
                            }
                            ea9Var.l();
                            sv7.f(ea9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            ea9 ea9Var3 = this.b;
                            ArrayList arrayList5 = ea9Var3.b;
                            int i8 = ea9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            da9 c3 = ea9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                bb7 bb7Var3 = c3.e;
                                if (bb7Var3 != null && bb7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = glc.h(i8).e();
                                    am7 a03 = am7.a0(i8);
                                    a03.a.b(new ca9(ea9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                da9 da9Var2 = new da9();
                                da9Var2.a = tL_quickReply2.shortcut_id;
                                da9Var2.b = tL_quickReply2.shortcut;
                                da9Var2.f = tL_quickReply2.count;
                                da9Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((da9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(da9Var2);
                                ea9Var3.a(da9Var2.b);
                            }
                            ea9Var3.l();
                            sv7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateNewQuickReply) {
            b(new Runnable(this) {
                public final ea9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    da9 da9Var;
                    byte b = r3;
                    ea9 ea9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = ea9Var.a;
                            da9 c = ea9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                ea9Var.b.remove(c);
                                ea9Var.a(c.b);
                                int i4 = c.a;
                                am7 a0 = am7.a0(i3);
                                a0.a.b(new tj7(a0, i4, (byte) 5));
                                ea9Var.l();
                                sv7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            ea9 ea9Var2 = this.b;
                            int i5 = ea9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            da9 c2 = ea9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    ea9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                bb7 bb7Var = c2.e;
                                if (bb7Var != null) {
                                    i2 = bb7Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    ea9Var2.l();
                                    sv7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = glc.h(i5).e();
                                am7 a02 = am7.a0(i5);
                                a02.a.b(new ca9(ea9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = ea9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((da9) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            da9Var = (da9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        da9Var = null;
                                    }
                                }
                                if (da9Var == null) {
                                    da9Var = new da9();
                                }
                                da9Var.a = tL_quickReply.shortcut_id;
                                da9Var.b = tL_quickReply.shortcut;
                                da9Var.f = tL_quickReply.count;
                                da9Var.c = i6;
                                da9Var.d = tL_quickReply.top_message;
                                bb7 bb7Var2 = da9Var.e;
                                if (bb7Var2 != null && bb7Var2.f1() != tL_quickReply.top_message) {
                                    da9Var.e = null;
                                }
                                arrayList3.add(da9Var);
                                ea9Var.a(da9Var.b);
                            }
                            ea9Var.l();
                            sv7.f(ea9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            ea9 ea9Var3 = this.b;
                            ArrayList arrayList5 = ea9Var3.b;
                            int i8 = ea9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            da9 c3 = ea9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                bb7 bb7Var3 = c3.e;
                                if (bb7Var3 != null && bb7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = glc.h(i8).e();
                                    am7 a03 = am7.a0(i8);
                                    a03.a.b(new ca9(ea9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                da9 da9Var2 = new da9();
                                da9Var2.a = tL_quickReply2.shortcut_id;
                                da9Var2.b = tL_quickReply2.shortcut;
                                da9Var2.f = tL_quickReply2.count;
                                da9Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((da9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(da9Var2);
                                ea9Var3.a(da9Var2.b);
                            }
                            ea9Var3.l();
                            sv7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) {
                public final ea9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    da9 da9Var;
                    byte b = r3;
                    ea9 ea9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = ea9Var.a;
                            da9 c = ea9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                ea9Var.b.remove(c);
                                ea9Var.a(c.b);
                                int i4 = c.a;
                                am7 a0 = am7.a0(i3);
                                a0.a.b(new tj7(a0, i4, (byte) 5));
                                ea9Var.l();
                                sv7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            ea9 ea9Var2 = this.b;
                            int i5 = ea9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            da9 c2 = ea9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    ea9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                bb7 bb7Var = c2.e;
                                if (bb7Var != null) {
                                    i2 = bb7Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    ea9Var2.l();
                                    sv7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = glc.h(i5).e();
                                am7 a02 = am7.a0(i5);
                                a02.a.b(new ca9(ea9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = ea9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((da9) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            da9Var = (da9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        da9Var = null;
                                    }
                                }
                                if (da9Var == null) {
                                    da9Var = new da9();
                                }
                                da9Var.a = tL_quickReply.shortcut_id;
                                da9Var.b = tL_quickReply.shortcut;
                                da9Var.f = tL_quickReply.count;
                                da9Var.c = i6;
                                da9Var.d = tL_quickReply.top_message;
                                bb7 bb7Var2 = da9Var.e;
                                if (bb7Var2 != null && bb7Var2.f1() != tL_quickReply.top_message) {
                                    da9Var.e = null;
                                }
                                arrayList3.add(da9Var);
                                ea9Var.a(da9Var.b);
                            }
                            ea9Var.l();
                            sv7.f(ea9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            ea9 ea9Var3 = this.b;
                            ArrayList arrayList5 = ea9Var3.b;
                            int i8 = ea9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            da9 c3 = ea9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                bb7 bb7Var3 = c3.e;
                                if (bb7Var3 != null && bb7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = glc.h(i8).e();
                                    am7 a03 = am7.a0(i8);
                                    a03.a.b(new ca9(ea9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                da9 da9Var2 = new da9();
                                da9Var2.a = tL_quickReply2.shortcut_id;
                                da9Var2.b = tL_quickReply2.shortcut;
                                da9Var2.f = tL_quickReply2.count;
                                da9Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((da9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(da9Var2);
                                ea9Var3.a(da9Var2.b);
                            }
                            ea9Var3.l();
                            sv7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        } else {
            b(new Runnable(this) {
                public final ea9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    da9 da9Var;
                    byte b = r3;
                    ea9 ea9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = ea9Var.a;
                            da9 c = ea9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                ea9Var.b.remove(c);
                                ea9Var.a(c.b);
                                int i4 = c.a;
                                am7 a0 = am7.a0(i3);
                                a0.a.b(new tj7(a0, i4, (byte) 5));
                                ea9Var.l();
                                sv7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            ea9 ea9Var2 = this.b;
                            int i5 = ea9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            da9 c2 = ea9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    ea9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                bb7 bb7Var = c2.e;
                                if (bb7Var != null) {
                                    i2 = bb7Var.f1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    ea9Var2.l();
                                    sv7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = glc.h(i5).e();
                                am7 a02 = am7.a0(i5);
                                a02.a.b(new ca9(ea9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = ea9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((da9) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            da9Var = (da9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        da9Var = null;
                                    }
                                }
                                if (da9Var == null) {
                                    da9Var = new da9();
                                }
                                da9Var.a = tL_quickReply.shortcut_id;
                                da9Var.b = tL_quickReply.shortcut;
                                da9Var.f = tL_quickReply.count;
                                da9Var.c = i6;
                                da9Var.d = tL_quickReply.top_message;
                                bb7 bb7Var2 = da9Var.e;
                                if (bb7Var2 != null && bb7Var2.f1() != tL_quickReply.top_message) {
                                    da9Var.e = null;
                                }
                                arrayList3.add(da9Var);
                                ea9Var.a(da9Var.b);
                            }
                            ea9Var.l();
                            sv7.f(ea9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            ea9 ea9Var3 = this.b;
                            ArrayList arrayList5 = ea9Var3.b;
                            int i8 = ea9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            da9 c3 = ea9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                bb7 bb7Var3 = c3.e;
                                if (bb7Var3 != null && bb7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = glc.h(i8).e();
                                    am7 a03 = am7.a0(i8);
                                    a03.a.b(new ca9(ea9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                da9 da9Var2 = new da9();
                                da9Var2.a = tL_quickReply2.shortcut_id;
                                da9Var2.b = tL_quickReply2.shortcut;
                                da9Var2.f = tL_quickReply2.count;
                                da9Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((da9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(da9Var2);
                                ea9Var3.a(da9Var2.b);
                            }
                            ea9Var3.l();
                            sv7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        }
    }

    public final void k(int i, String str) {
        da9 c = c(i);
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
        sv7.f(i2).k(sv7.H1, new Object[0]);
    }

    public final void l() {
        am7 a0 = am7.a0(this.a);
        a0.a.b(new xz8(this, a0, (byte) 23));
    }
}
