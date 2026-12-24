package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_editQuickReplyShortcut;
public final class bc9 {
    public static volatile bc9[] g = new bc9[4];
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

    public bc9(int i) {
        this.a = i;
    }

    public static bc9 f(int i) {
        bc9 bc9Var;
        bc9 bc9Var2 = g[i];
        if (bc9Var2 == null) {
            synchronized (h[i]) {
                bc9Var = g[i];
                if (bc9Var == null) {
                    bc9[] bc9VarArr = g;
                    bc9 bc9Var3 = new bc9(i);
                    bc9VarArr[i] = bc9Var3;
                    bc9Var = bc9Var3;
                }
            }
            return bc9Var;
        }
        return bc9Var2;
    }

    public static boolean g(String str) {
        if (!"hello".equalsIgnoreCase(str) && !"away".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public final void a(String str) {
        ac9 ac9Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ac9Var = (ac9) obj;
                if (TextUtils.equals(str, ac9Var.b)) {
                    break;
                }
            } else {
                ac9Var = null;
                break;
            }
        }
        if (ac9Var != null) {
            arrayList.remove(ac9Var);
            xw7.f(this.a).k(xw7.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final ac9 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ac9 ac9Var = (ac9) obj;
            if (ac9Var.a == j) {
                return ac9Var;
            }
        }
        return null;
    }

    public final ac9 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ac9 ac9Var = (ac9) obj;
            if (TextUtils.equals(str, ac9Var.b)) {
                return ac9Var;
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
                if (!g(((ac9) arrayList2.get(i)).b)) {
                    arrayList.add((ac9) arrayList2.get(i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bc9.i(java.lang.Runnable, boolean):void");
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new cb6(this, ((TL_update.TL_updateQuickReplyMessage) update).message, str, i, (byte) 24));
            return true;
        } else if (update instanceof TL_update.TL_updateQuickReplies) {
            b(new Runnable(this) {
                public final bc9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    ac9 ac9Var;
                    byte b = r3;
                    bc9 bc9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = bc9Var.a;
                            ac9 c = bc9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                bc9Var.b.remove(c);
                                bc9Var.a(c.b);
                                int i4 = c.a;
                                en7 a0 = en7.a0(i3);
                                a0.a.b(new wk7(a0, i4, (byte) 5));
                                bc9Var.l();
                                xw7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            bc9 bc9Var2 = this.b;
                            int i5 = bc9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            ac9 c2 = bc9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    bc9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                fc7 fc7Var = c2.e;
                                if (fc7Var != null) {
                                    i2 = fc7Var.i1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    bc9Var2.l();
                                    xw7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = znc.h(i5).e();
                                en7 a02 = en7.a0(i5);
                                a02.a.b(new zb9(bc9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = bc9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((ac9) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            ac9Var = (ac9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        ac9Var = null;
                                    }
                                }
                                if (ac9Var == null) {
                                    ac9Var = new ac9();
                                }
                                ac9Var.a = tL_quickReply.shortcut_id;
                                ac9Var.b = tL_quickReply.shortcut;
                                ac9Var.f = tL_quickReply.count;
                                ac9Var.c = i6;
                                ac9Var.d = tL_quickReply.top_message;
                                fc7 fc7Var2 = ac9Var.e;
                                if (fc7Var2 != null && fc7Var2.i1() != tL_quickReply.top_message) {
                                    ac9Var.e = null;
                                }
                                arrayList3.add(ac9Var);
                                bc9Var.a(ac9Var.b);
                            }
                            bc9Var.l();
                            xw7.f(bc9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            bc9 bc9Var3 = this.b;
                            ArrayList arrayList5 = bc9Var3.b;
                            int i8 = bc9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            ac9 c3 = bc9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                fc7 fc7Var3 = c3.e;
                                if (fc7Var3 != null && fc7Var3.i1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = znc.h(i8).e();
                                    en7 a03 = en7.a0(i8);
                                    a03.a.b(new zb9(bc9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                ac9 ac9Var2 = new ac9();
                                ac9Var2.a = tL_quickReply2.shortcut_id;
                                ac9Var2.b = tL_quickReply2.shortcut;
                                ac9Var2.f = tL_quickReply2.count;
                                ac9Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((ac9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(ac9Var2);
                                bc9Var3.a(ac9Var2.b);
                            }
                            bc9Var3.l();
                            xw7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateNewQuickReply) {
            b(new Runnable(this) {
                public final bc9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    ac9 ac9Var;
                    byte b = r3;
                    bc9 bc9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = bc9Var.a;
                            ac9 c = bc9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                bc9Var.b.remove(c);
                                bc9Var.a(c.b);
                                int i4 = c.a;
                                en7 a0 = en7.a0(i3);
                                a0.a.b(new wk7(a0, i4, (byte) 5));
                                bc9Var.l();
                                xw7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            bc9 bc9Var2 = this.b;
                            int i5 = bc9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            ac9 c2 = bc9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    bc9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                fc7 fc7Var = c2.e;
                                if (fc7Var != null) {
                                    i2 = fc7Var.i1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    bc9Var2.l();
                                    xw7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = znc.h(i5).e();
                                en7 a02 = en7.a0(i5);
                                a02.a.b(new zb9(bc9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = bc9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((ac9) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            ac9Var = (ac9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        ac9Var = null;
                                    }
                                }
                                if (ac9Var == null) {
                                    ac9Var = new ac9();
                                }
                                ac9Var.a = tL_quickReply.shortcut_id;
                                ac9Var.b = tL_quickReply.shortcut;
                                ac9Var.f = tL_quickReply.count;
                                ac9Var.c = i6;
                                ac9Var.d = tL_quickReply.top_message;
                                fc7 fc7Var2 = ac9Var.e;
                                if (fc7Var2 != null && fc7Var2.i1() != tL_quickReply.top_message) {
                                    ac9Var.e = null;
                                }
                                arrayList3.add(ac9Var);
                                bc9Var.a(ac9Var.b);
                            }
                            bc9Var.l();
                            xw7.f(bc9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            bc9 bc9Var3 = this.b;
                            ArrayList arrayList5 = bc9Var3.b;
                            int i8 = bc9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            ac9 c3 = bc9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                fc7 fc7Var3 = c3.e;
                                if (fc7Var3 != null && fc7Var3.i1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = znc.h(i8).e();
                                    en7 a03 = en7.a0(i8);
                                    a03.a.b(new zb9(bc9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                ac9 ac9Var2 = new ac9();
                                ac9Var2.a = tL_quickReply2.shortcut_id;
                                ac9Var2.b = tL_quickReply2.shortcut;
                                ac9Var2.f = tL_quickReply2.count;
                                ac9Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((ac9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(ac9Var2);
                                bc9Var3.a(ac9Var2.b);
                            }
                            bc9Var3.l();
                            xw7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) {
                public final bc9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    ac9 ac9Var;
                    byte b = r3;
                    bc9 bc9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = bc9Var.a;
                            ac9 c = bc9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                bc9Var.b.remove(c);
                                bc9Var.a(c.b);
                                int i4 = c.a;
                                en7 a0 = en7.a0(i3);
                                a0.a.b(new wk7(a0, i4, (byte) 5));
                                bc9Var.l();
                                xw7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            bc9 bc9Var2 = this.b;
                            int i5 = bc9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            ac9 c2 = bc9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    bc9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                fc7 fc7Var = c2.e;
                                if (fc7Var != null) {
                                    i2 = fc7Var.i1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    bc9Var2.l();
                                    xw7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = znc.h(i5).e();
                                en7 a02 = en7.a0(i5);
                                a02.a.b(new zb9(bc9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = bc9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((ac9) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            ac9Var = (ac9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        ac9Var = null;
                                    }
                                }
                                if (ac9Var == null) {
                                    ac9Var = new ac9();
                                }
                                ac9Var.a = tL_quickReply.shortcut_id;
                                ac9Var.b = tL_quickReply.shortcut;
                                ac9Var.f = tL_quickReply.count;
                                ac9Var.c = i6;
                                ac9Var.d = tL_quickReply.top_message;
                                fc7 fc7Var2 = ac9Var.e;
                                if (fc7Var2 != null && fc7Var2.i1() != tL_quickReply.top_message) {
                                    ac9Var.e = null;
                                }
                                arrayList3.add(ac9Var);
                                bc9Var.a(ac9Var.b);
                            }
                            bc9Var.l();
                            xw7.f(bc9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            bc9 bc9Var3 = this.b;
                            ArrayList arrayList5 = bc9Var3.b;
                            int i8 = bc9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            ac9 c3 = bc9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                fc7 fc7Var3 = c3.e;
                                if (fc7Var3 != null && fc7Var3.i1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = znc.h(i8).e();
                                    en7 a03 = en7.a0(i8);
                                    a03.a.b(new zb9(bc9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                ac9 ac9Var2 = new ac9();
                                ac9Var2.a = tL_quickReply2.shortcut_id;
                                ac9Var2.b = tL_quickReply2.shortcut;
                                ac9Var2.f = tL_quickReply2.count;
                                ac9Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((ac9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(ac9Var2);
                                bc9Var3.a(ac9Var2.b);
                            }
                            bc9Var3.l();
                            xw7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        } else {
            b(new Runnable(this) {
                public final bc9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    ac9 ac9Var;
                    byte b = r3;
                    bc9 bc9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = bc9Var.a;
                            ac9 c = bc9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                bc9Var.b.remove(c);
                                bc9Var.a(c.b);
                                int i4 = c.a;
                                en7 a0 = en7.a0(i3);
                                a0.a.b(new wk7(a0, i4, (byte) 5));
                                bc9Var.l();
                                xw7.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            bc9 bc9Var2 = this.b;
                            int i5 = bc9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            ac9 c2 = bc9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    bc9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                fc7 fc7Var = c2.e;
                                if (fc7Var != null) {
                                    i2 = fc7Var.i1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    bc9Var2.l();
                                    xw7.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = znc.h(i5).e();
                                en7 a02 = en7.a0(i5);
                                a02.a.b(new zb9(bc9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = bc9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((ac9) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            ac9Var = (ac9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        ac9Var = null;
                                    }
                                }
                                if (ac9Var == null) {
                                    ac9Var = new ac9();
                                }
                                ac9Var.a = tL_quickReply.shortcut_id;
                                ac9Var.b = tL_quickReply.shortcut;
                                ac9Var.f = tL_quickReply.count;
                                ac9Var.c = i6;
                                ac9Var.d = tL_quickReply.top_message;
                                fc7 fc7Var2 = ac9Var.e;
                                if (fc7Var2 != null && fc7Var2.i1() != tL_quickReply.top_message) {
                                    ac9Var.e = null;
                                }
                                arrayList3.add(ac9Var);
                                bc9Var.a(ac9Var.b);
                            }
                            bc9Var.l();
                            xw7.f(bc9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            bc9 bc9Var3 = this.b;
                            ArrayList arrayList5 = bc9Var3.b;
                            int i8 = bc9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            ac9 c3 = bc9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                fc7 fc7Var3 = c3.e;
                                if (fc7Var3 != null && fc7Var3.i1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = znc.h(i8).e();
                                    en7 a03 = en7.a0(i8);
                                    a03.a.b(new zb9(bc9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                ac9 ac9Var2 = new ac9();
                                ac9Var2.a = tL_quickReply2.shortcut_id;
                                ac9Var2.b = tL_quickReply2.shortcut;
                                ac9Var2.f = tL_quickReply2.count;
                                ac9Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((ac9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(ac9Var2);
                                bc9Var3.a(ac9Var2.b);
                            }
                            bc9Var3.l();
                            xw7.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        }
    }

    public final void k(int i, String str) {
        ac9 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        TLMethod_messages_editQuickReplyShortcut tLMethod_messages_editQuickReplyShortcut = new TLMethod_messages_editQuickReplyShortcut();
        tLMethod_messages_editQuickReplyShortcut.shortcut_id = i;
        tLMethod_messages_editQuickReplyShortcut.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_editQuickReplyShortcut, new eh2((byte) 7));
        l();
        xw7.f(i2).k(xw7.H1, new Object[0]);
    }

    public final void l() {
        en7 a0 = en7.a0(this.a);
        a0.a.b(new d09(this, a0, (byte) 28));
    }
}
