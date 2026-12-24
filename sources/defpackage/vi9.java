package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_editQuickReplyShortcut;
public final class vi9 {
    public static volatile vi9[] g = new vi9[4];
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

    public vi9(int i) {
        this.a = i;
    }

    public static vi9 f(int i) {
        vi9 vi9Var;
        vi9 vi9Var2 = g[i];
        if (vi9Var2 == null) {
            synchronized (h[i]) {
                vi9Var = g[i];
                if (vi9Var == null) {
                    vi9[] vi9VarArr = g;
                    vi9 vi9Var3 = new vi9(i);
                    vi9VarArr[i] = vi9Var3;
                    vi9Var = vi9Var3;
                }
            }
            return vi9Var;
        }
        return vi9Var2;
    }

    public static boolean g(String str) {
        if (!"hello".equalsIgnoreCase(str) && !"away".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public final void a(String str) {
        ui9 ui9Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ui9Var = (ui9) obj;
                if (TextUtils.equals(str, ui9Var.b)) {
                    break;
                }
            } else {
                ui9Var = null;
                break;
            }
        }
        if (ui9Var != null) {
            arrayList.remove(ui9Var);
            j38.f(this.a).k(j38.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final ui9 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ui9 ui9Var = (ui9) obj;
            if (ui9Var.a == j) {
                return ui9Var;
            }
        }
        return null;
    }

    public final ui9 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ui9 ui9Var = (ui9) obj;
            if (TextUtils.equals(str, ui9Var.b)) {
                return ui9Var;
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
                if (!g(((ui9) arrayList2.get(i)).b)) {
                    arrayList.add((ui9) arrayList2.get(i));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vi9.i(java.lang.Runnable, boolean):void");
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new dh6(this, ((TL_update.TL_updateQuickReplyMessage) update).message, str, i, (byte) 24));
            return true;
        } else if (update instanceof TL_update.TL_updateQuickReplies) {
            b(new Runnable(this) {
                public final vi9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    ui9 ui9Var;
                    byte b = r3;
                    vi9 vi9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = vi9Var.a;
                            ui9 c = vi9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                vi9Var.b.remove(c);
                                vi9Var.a(c.b);
                                int i4 = c.a;
                                et7 a0 = et7.a0(i3);
                                a0.a.b(new wq7(a0, i4, (byte) 5));
                                vi9Var.l();
                                j38.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            vi9 vi9Var2 = this.b;
                            int i5 = vi9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            ui9 c2 = vi9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    vi9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                fi7 fi7Var = c2.e;
                                if (fi7Var != null) {
                                    i2 = fi7Var.i1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    vi9Var2.l();
                                    j38.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = hwc.h(i5).e();
                                et7 a02 = et7.a0(i5);
                                a02.a.b(new ti9(vi9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = vi9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((ui9) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            ui9Var = (ui9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        ui9Var = null;
                                    }
                                }
                                if (ui9Var == null) {
                                    ui9Var = new ui9();
                                }
                                ui9Var.a = tL_quickReply.shortcut_id;
                                ui9Var.b = tL_quickReply.shortcut;
                                ui9Var.f = tL_quickReply.count;
                                ui9Var.c = i6;
                                ui9Var.d = tL_quickReply.top_message;
                                fi7 fi7Var2 = ui9Var.e;
                                if (fi7Var2 != null && fi7Var2.i1() != tL_quickReply.top_message) {
                                    ui9Var.e = null;
                                }
                                arrayList3.add(ui9Var);
                                vi9Var.a(ui9Var.b);
                            }
                            vi9Var.l();
                            j38.f(vi9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            vi9 vi9Var3 = this.b;
                            ArrayList arrayList5 = vi9Var3.b;
                            int i8 = vi9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            ui9 c3 = vi9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                fi7 fi7Var3 = c3.e;
                                if (fi7Var3 != null && fi7Var3.i1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = hwc.h(i8).e();
                                    et7 a03 = et7.a0(i8);
                                    a03.a.b(new ti9(vi9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                ui9 ui9Var2 = new ui9();
                                ui9Var2.a = tL_quickReply2.shortcut_id;
                                ui9Var2.b = tL_quickReply2.shortcut;
                                ui9Var2.f = tL_quickReply2.count;
                                ui9Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((ui9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(ui9Var2);
                                vi9Var3.a(ui9Var2.b);
                            }
                            vi9Var3.l();
                            j38.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateNewQuickReply) {
            b(new Runnable(this) {
                public final vi9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    ui9 ui9Var;
                    byte b = r3;
                    vi9 vi9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = vi9Var.a;
                            ui9 c = vi9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                vi9Var.b.remove(c);
                                vi9Var.a(c.b);
                                int i4 = c.a;
                                et7 a0 = et7.a0(i3);
                                a0.a.b(new wq7(a0, i4, (byte) 5));
                                vi9Var.l();
                                j38.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            vi9 vi9Var2 = this.b;
                            int i5 = vi9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            ui9 c2 = vi9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    vi9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                fi7 fi7Var = c2.e;
                                if (fi7Var != null) {
                                    i2 = fi7Var.i1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    vi9Var2.l();
                                    j38.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = hwc.h(i5).e();
                                et7 a02 = et7.a0(i5);
                                a02.a.b(new ti9(vi9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = vi9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((ui9) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            ui9Var = (ui9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        ui9Var = null;
                                    }
                                }
                                if (ui9Var == null) {
                                    ui9Var = new ui9();
                                }
                                ui9Var.a = tL_quickReply.shortcut_id;
                                ui9Var.b = tL_quickReply.shortcut;
                                ui9Var.f = tL_quickReply.count;
                                ui9Var.c = i6;
                                ui9Var.d = tL_quickReply.top_message;
                                fi7 fi7Var2 = ui9Var.e;
                                if (fi7Var2 != null && fi7Var2.i1() != tL_quickReply.top_message) {
                                    ui9Var.e = null;
                                }
                                arrayList3.add(ui9Var);
                                vi9Var.a(ui9Var.b);
                            }
                            vi9Var.l();
                            j38.f(vi9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            vi9 vi9Var3 = this.b;
                            ArrayList arrayList5 = vi9Var3.b;
                            int i8 = vi9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            ui9 c3 = vi9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                fi7 fi7Var3 = c3.e;
                                if (fi7Var3 != null && fi7Var3.i1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = hwc.h(i8).e();
                                    et7 a03 = et7.a0(i8);
                                    a03.a.b(new ti9(vi9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                ui9 ui9Var2 = new ui9();
                                ui9Var2.a = tL_quickReply2.shortcut_id;
                                ui9Var2.b = tL_quickReply2.shortcut;
                                ui9Var2.f = tL_quickReply2.count;
                                ui9Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((ui9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(ui9Var2);
                                vi9Var3.a(ui9Var2.b);
                            }
                            vi9Var3.l();
                            j38.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) {
                public final vi9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    ui9 ui9Var;
                    byte b = r3;
                    vi9 vi9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = vi9Var.a;
                            ui9 c = vi9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                vi9Var.b.remove(c);
                                vi9Var.a(c.b);
                                int i4 = c.a;
                                et7 a0 = et7.a0(i3);
                                a0.a.b(new wq7(a0, i4, (byte) 5));
                                vi9Var.l();
                                j38.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            vi9 vi9Var2 = this.b;
                            int i5 = vi9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            ui9 c2 = vi9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    vi9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                fi7 fi7Var = c2.e;
                                if (fi7Var != null) {
                                    i2 = fi7Var.i1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    vi9Var2.l();
                                    j38.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = hwc.h(i5).e();
                                et7 a02 = et7.a0(i5);
                                a02.a.b(new ti9(vi9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = vi9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((ui9) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            ui9Var = (ui9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        ui9Var = null;
                                    }
                                }
                                if (ui9Var == null) {
                                    ui9Var = new ui9();
                                }
                                ui9Var.a = tL_quickReply.shortcut_id;
                                ui9Var.b = tL_quickReply.shortcut;
                                ui9Var.f = tL_quickReply.count;
                                ui9Var.c = i6;
                                ui9Var.d = tL_quickReply.top_message;
                                fi7 fi7Var2 = ui9Var.e;
                                if (fi7Var2 != null && fi7Var2.i1() != tL_quickReply.top_message) {
                                    ui9Var.e = null;
                                }
                                arrayList3.add(ui9Var);
                                vi9Var.a(ui9Var.b);
                            }
                            vi9Var.l();
                            j38.f(vi9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            vi9 vi9Var3 = this.b;
                            ArrayList arrayList5 = vi9Var3.b;
                            int i8 = vi9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            ui9 c3 = vi9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                fi7 fi7Var3 = c3.e;
                                if (fi7Var3 != null && fi7Var3.i1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = hwc.h(i8).e();
                                    et7 a03 = et7.a0(i8);
                                    a03.a.b(new ti9(vi9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                ui9 ui9Var2 = new ui9();
                                ui9Var2.a = tL_quickReply2.shortcut_id;
                                ui9Var2.b = tL_quickReply2.shortcut;
                                ui9Var2.f = tL_quickReply2.count;
                                ui9Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((ui9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(ui9Var2);
                                vi9Var3.a(ui9Var2.b);
                            }
                            vi9Var3.l();
                            j38.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        } else if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        } else {
            b(new Runnable(this) {
                public final vi9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    int i2;
                    ui9 ui9Var;
                    byte b = r3;
                    vi9 vi9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b) {
                        case 0:
                            int i3 = vi9Var.a;
                            ui9 c = vi9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                vi9Var.b.remove(c);
                                vi9Var.a(c.b);
                                int i4 = c.a;
                                et7 a0 = et7.a0(i3);
                                a0.a.b(new wq7(a0, i4, (byte) 5));
                                vi9Var.l();
                                j38.f(i3).k(124, new Object[0]);
                                return;
                            }
                            return;
                        case 1:
                            vi9 vi9Var2 = this.b;
                            int i5 = vi9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            ui9 c2 = vi9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    vi9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                fi7 fi7Var = c2.e;
                                if (fi7Var != null) {
                                    i2 = fi7Var.i1();
                                } else {
                                    i2 = c2.d;
                                }
                                if (!arrayList.contains(Integer.valueOf(i2)) && c2.e != null) {
                                    vi9Var2.l();
                                    j38.f(i5).k(124, new Object[0]);
                                    return;
                                }
                                c2.e = null;
                                long e = hwc.h(i5).e();
                                et7 a02 = et7.a0(i5);
                                a02.a.b(new ti9(vi9Var2, a02, c2, e, (byte) 0));
                                return;
                            }
                            return;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = vi9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i6);
                                int i7 = 0;
                                while (true) {
                                    if (i7 < arrayList4.size()) {
                                        if (((ui9) arrayList4.get(i7)).a == tL_quickReply.shortcut_id) {
                                            ui9Var = (ui9) arrayList4.get(i7);
                                        } else {
                                            i7++;
                                        }
                                    } else {
                                        ui9Var = null;
                                    }
                                }
                                if (ui9Var == null) {
                                    ui9Var = new ui9();
                                }
                                ui9Var.a = tL_quickReply.shortcut_id;
                                ui9Var.b = tL_quickReply.shortcut;
                                ui9Var.f = tL_quickReply.count;
                                ui9Var.c = i6;
                                ui9Var.d = tL_quickReply.top_message;
                                fi7 fi7Var2 = ui9Var.e;
                                if (fi7Var2 != null && fi7Var2.i1() != tL_quickReply.top_message) {
                                    ui9Var.e = null;
                                }
                                arrayList3.add(ui9Var);
                                vi9Var.a(ui9Var.b);
                            }
                            vi9Var.l();
                            j38.f(vi9Var.a).k(124, new Object[0]);
                            return;
                        default:
                            vi9 vi9Var3 = this.b;
                            ArrayList arrayList5 = vi9Var3.b;
                            int i8 = vi9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            ui9 c3 = vi9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                fi7 fi7Var3 = c3.e;
                                if (fi7Var3 != null && fi7Var3.i1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = hwc.h(i8).e();
                                    et7 a03 = et7.a0(i8);
                                    a03.a.b(new ti9(vi9Var3, a03, c3, e2, (byte) 0));
                                    return;
                                }
                            } else {
                                ui9 ui9Var2 = new ui9();
                                ui9Var2.a = tL_quickReply2.shortcut_id;
                                ui9Var2.b = tL_quickReply2.shortcut;
                                ui9Var2.f = tL_quickReply2.count;
                                ui9Var2.d = tL_quickReply2.top_message;
                                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                    ((ui9) arrayList5.get(i9)).c = i9;
                                }
                                arrayList5.add(ui9Var2);
                                vi9Var3.a(ui9Var2.b);
                            }
                            vi9Var3.l();
                            j38.f(i8).k(124, new Object[0]);
                            return;
                    }
                }
            });
            return true;
        }
    }

    public final void k(int i, String str) {
        ui9 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        TLMethod_messages_editQuickReplyShortcut tLMethod_messages_editQuickReplyShortcut = new TLMethod_messages_editQuickReplyShortcut();
        tLMethod_messages_editQuickReplyShortcut.shortcut_id = i;
        tLMethod_messages_editQuickReplyShortcut.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_editQuickReplyShortcut, new lj2((byte) 7));
        l();
        j38.f(i2).k(j38.H1, new Object[0]);
    }

    public final void l() {
        et7 a0 = et7.a0(this.a);
        a0.a.b(new bh9(this, a0, (byte) 10));
    }
}
