package defpackage;

import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tl3 implements Runnable {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;
    public final TLObject h;
    public final ArrayList n;
    public final TLObject r;

    public tl3(ot6 ot6Var, TLObject tLObject, ArrayList arrayList, int i, ej6 ej6Var, TLRPC.StickerSet stickerSet, TLRPC.TL_messages_allStickers tL_messages_allStickers, int i2) {
        this.a = (byte) 2;
        this.b = ot6Var;
        this.h = tLObject;
        this.n = arrayList;
        this.c = i;
        this.e = ej6Var;
        this.f = stickerSet;
        this.r = tL_messages_allStickers;
        this.d = i2;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        ConcurrentHashMap concurrentHashMap;
        boolean z5;
        byte b = this.a;
        ArrayList arrayList = this.n;
        int i2 = this.d;
        TLObject tLObject = this.r;
        Object obj = this.f;
        Object obj2 = this.e;
        int i3 = this.c;
        TLObject tLObject2 = this.h;
        Object obj3 = this.b;
        int i4 = 0;
        switch (b) {
            case 0:
                dm3 dm3Var = (dm3) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = (String) obj;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) tLObject;
                wl3 wl3Var = dm3Var.k0;
                ArrayList arrayList2 = dm3Var.I;
                int i5 = dm3Var.t0;
                if (i3 == dm3Var.U && (i2 <= 0 || i2 == dm3Var.e0)) {
                    dm3Var.E0--;
                    if (tL_error == null) {
                        dm3Var.c0 = str;
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        rg7.a0(i5).n1(messages_messages.users, messages_messages.chats, true, true);
                        ce7.s1(i5).j4(messages_messages.users, false);
                        ce7.s1(i5).c4(messages_messages.chats, false);
                        if (tL_messages_search.add_offset == 0) {
                            arrayList2.clear();
                        }
                        dm3Var.d0 = messages_messages.next_rate;
                        for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                            TLRPC.Message message = messages_messages.messages.get(i6);
                            int i7 = ce7.s1(i5).U.get(y57.B0(message));
                            if (i7 == 0 || message.id > i7) {
                                arrayList2.add((y57) arrayList.get(i6));
                            }
                        }
                        dm3Var.O = true;
                        if (messages_messages.messages.size() != 20) {
                            z = true;
                        } else {
                            z = false;
                        }
                        dm3Var.Y = z;
                        if (i2 > 0) {
                            dm3Var.h0 = i2;
                            if (dm3Var.g0 != i2) {
                                dm3Var.s.clear();
                            }
                            if (dm3Var.f0 != i2) {
                                wl3Var.b();
                            }
                        }
                        wl3Var.f(dm3Var.s, dm3Var.w0);
                        mj3 mj3Var = dm3Var.V;
                        if (mj3Var != null) {
                            if (dm3Var.E0 > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            mj3Var.d(z2, true);
                            dm3Var.V.c();
                        }
                        dm3Var.f();
                    }
                }
                dm3Var.R = 0;
                return;
            case 1:
                dm3 dm3Var2 = (dm3) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                String str2 = (String) obj;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) tLObject;
                wl3 wl3Var2 = dm3Var2.k0;
                ArrayList arrayList3 = dm3Var2.J;
                ArrayList arrayList4 = dm3Var2.I;
                int i8 = dm3Var2.t0;
                if (i3 == dm3Var2.Q && (i2 <= 0 || i2 == dm3Var2.e0)) {
                    dm3Var2.E0--;
                    if (tL_error2 == null) {
                        dm3Var2.c0 = str2;
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        rg7.a0(i8).n1(messages_messages2.users, messages_messages2.chats, true, true);
                        ce7.s1(i8).j4(messages_messages2.users, false);
                        ce7.s1(i8).c4(messages_messages2.chats, false);
                        if (tL_messages_searchGlobal.offset_id == 0) {
                            arrayList3.clear();
                        }
                        dm3Var2.d0 = messages_messages2.next_rate;
                        int i9 = 0;
                        while (i9 < messages_messages2.messages.size()) {
                            TLRPC.Message message2 = messages_messages2.messages.get(i9);
                            int i10 = ce7.s1(i8).U.get(y57.B0(message2));
                            if (i10 == 0 || message2.id > i10) {
                                y57 y57Var = (y57) arrayList.get(i9);
                                if (!arrayList4.isEmpty()) {
                                    for (int i11 = i4; i11 < arrayList4.size(); i11++) {
                                        y57 y57Var2 = (y57) arrayList4.get(i11);
                                        if (y57Var2 == null || y57Var == null || y57Var.e1() != y57Var2.e1() || y57.B0(y57Var.k) != y57.B0(y57Var2.k)) {
                                        }
                                    }
                                }
                                arrayList3.add(y57Var);
                                long B0 = y57.B0(message2);
                                if (message2.out) {
                                    concurrentHashMap = ce7.s1(i8).Q;
                                } else {
                                    concurrentHashMap = ce7.s1(i8).P;
                                }
                                Integer num = (Integer) concurrentHashMap.get(Long.valueOf(B0));
                                if (num != null) {
                                    if (num.intValue() < message2.id) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    message2.unread = z5;
                                }
                            }
                            i9++;
                            i4 = 0;
                        }
                        dm3Var2.O = true;
                        if (messages_messages2.messages.size() != 20) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        dm3Var2.X = z3;
                        if (i2 > 0) {
                            dm3Var2.h0 = i2;
                            if (dm3Var2.g0 != i2) {
                                dm3Var2.s.clear();
                            }
                            if (dm3Var2.f0 != i2) {
                                wl3Var2.b();
                            }
                        }
                        wl3Var2.f(dm3Var2.s, dm3Var2.w0);
                        mj3 mj3Var2 = dm3Var2.V;
                        if (mj3Var2 != null) {
                            if (dm3Var2.E0 > 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            mj3Var2.d(z4, true);
                            dm3Var2.V.c();
                        }
                        dm3Var2.H0 = true;
                        dm3Var2.I0 = true;
                        i = 0;
                        dm3Var2.d = false;
                        drb drbVar = dm3Var2.F0;
                        if (drbVar != null) {
                            ((TextView) drbVar.b).setText(sc6.a0(null, null, 2131745470, dm3Var2.a0));
                        }
                        dm3Var2.f();
                        dm3Var2.P = i;
                        return;
                    }
                }
                i = 0;
                dm3Var2.P = i;
                return;
            default:
                ot6 ot6Var = (ot6) obj3;
                ej6 ej6Var = (ej6) obj2;
                TLRPC.TL_messages_allStickers tL_messages_allStickers = (TLRPC.TL_messages_allStickers) tLObject;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                ArrayList arrayList5 = this.n;
                arrayList5.set(i3, tL_messages_stickerSet);
                ej6Var.k(((TLRPC.StickerSet) obj).id, tL_messages_stickerSet);
                if (ej6Var.m() == tL_messages_allStickers.sets.size()) {
                    while (i4 < arrayList5.size()) {
                        if (arrayList5.get(i4) == null) {
                            arrayList5.remove(i4);
                            i4--;
                        }
                        i4++;
                    }
                    ot6Var.B1(this.d, arrayList5, false, (int) (System.currentTimeMillis() / 1000), tL_messages_allStickers.hash2, null);
                    return;
                }
                return;
        }
    }

    public tl3(dm3 dm3Var, int i, int i2, TLRPC.TL_error tL_error, String str, TLObject tLObject, TLMethod tLMethod, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = dm3Var;
        this.c = i;
        this.d = i2;
        this.e = tL_error;
        this.f = str;
        this.h = tLObject;
        this.r = tLMethod;
        this.n = arrayList;
    }
}
