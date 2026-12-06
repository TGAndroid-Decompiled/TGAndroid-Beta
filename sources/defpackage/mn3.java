package defpackage;

import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mn3 implements Runnable {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;
    public final TLObject h;
    public final ArrayList n;
    public final TLObject r;

    public mn3(yw6 yw6Var, TLObject tLObject, ArrayList arrayList, int i, qm6 qm6Var, TLRPC.StickerSet stickerSet, TLRPC.TL_messages_allStickers tL_messages_allStickers, int i2) {
        this.a = (byte) 2;
        this.b = yw6Var;
        this.h = tLObject;
        this.n = arrayList;
        this.c = i;
        this.e = qm6Var;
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
                wn3 wn3Var = (wn3) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = (String) obj;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) tLObject;
                pn3 pn3Var = wn3Var.k0;
                ArrayList arrayList2 = wn3Var.I;
                int i5 = wn3Var.t0;
                if (i3 == wn3Var.U && (i2 <= 0 || i2 == wn3Var.e0)) {
                    wn3Var.E0--;
                    if (tL_error == null) {
                        wn3Var.c0 = str;
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        gk7.a0(i5).o1(messages_messages.users, messages_messages.chats, true, true);
                        qh7.s1(i5).k4(messages_messages.users, false);
                        qh7.s1(i5).d4(messages_messages.chats, false);
                        if (tL_messages_search.add_offset == 0) {
                            arrayList2.clear();
                        }
                        wn3Var.d0 = messages_messages.next_rate;
                        for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                            TLRPC.Message message = messages_messages.messages.get(i6);
                            int i7 = qh7.s1(i5).W.get(k97.B0(message));
                            if (i7 == 0 || message.id > i7) {
                                arrayList2.add((k97) arrayList.get(i6));
                            }
                        }
                        wn3Var.O = true;
                        if (messages_messages.messages.size() != 20) {
                            z = true;
                        } else {
                            z = false;
                        }
                        wn3Var.Y = z;
                        if (i2 > 0) {
                            wn3Var.h0 = i2;
                            if (wn3Var.g0 != i2) {
                                wn3Var.s.clear();
                            }
                            if (wn3Var.f0 != i2) {
                                pn3Var.b();
                            }
                        }
                        pn3Var.f(wn3Var.s, wn3Var.w0);
                        gl3 gl3Var = wn3Var.V;
                        if (gl3Var != null) {
                            if (wn3Var.E0 > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            gl3Var.d(z2, true);
                            wn3Var.V.c();
                        }
                        wn3Var.f();
                    }
                }
                wn3Var.R = 0;
                return;
            case 1:
                wn3 wn3Var2 = (wn3) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                String str2 = (String) obj;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) tLObject;
                pn3 pn3Var2 = wn3Var2.k0;
                ArrayList arrayList3 = wn3Var2.J;
                ArrayList arrayList4 = wn3Var2.I;
                int i8 = wn3Var2.t0;
                if (i3 == wn3Var2.Q && (i2 <= 0 || i2 == wn3Var2.e0)) {
                    wn3Var2.E0--;
                    if (tL_error2 == null) {
                        wn3Var2.c0 = str2;
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        gk7.a0(i8).o1(messages_messages2.users, messages_messages2.chats, true, true);
                        qh7.s1(i8).k4(messages_messages2.users, false);
                        qh7.s1(i8).d4(messages_messages2.chats, false);
                        if (tL_messages_searchGlobal.offset_id == 0) {
                            arrayList3.clear();
                        }
                        wn3Var2.d0 = messages_messages2.next_rate;
                        int i9 = 0;
                        while (i9 < messages_messages2.messages.size()) {
                            TLRPC.Message message2 = messages_messages2.messages.get(i9);
                            int i10 = qh7.s1(i8).W.get(k97.B0(message2));
                            if (i10 == 0 || message2.id > i10) {
                                k97 k97Var = (k97) arrayList.get(i9);
                                if (!arrayList4.isEmpty()) {
                                    for (int i11 = i4; i11 < arrayList4.size(); i11++) {
                                        k97 k97Var2 = (k97) arrayList4.get(i11);
                                        if (k97Var2 == null || k97Var == null || k97Var.f1() != k97Var2.f1() || k97.B0(k97Var.k) != k97.B0(k97Var2.k)) {
                                        }
                                    }
                                }
                                arrayList3.add(k97Var);
                                long B0 = k97.B0(message2);
                                if (message2.out) {
                                    concurrentHashMap = qh7.s1(i8).S;
                                } else {
                                    concurrentHashMap = qh7.s1(i8).R;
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
                        wn3Var2.O = true;
                        if (messages_messages2.messages.size() != 20) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        wn3Var2.X = z3;
                        if (i2 > 0) {
                            wn3Var2.h0 = i2;
                            if (wn3Var2.g0 != i2) {
                                wn3Var2.s.clear();
                            }
                            if (wn3Var2.f0 != i2) {
                                pn3Var2.b();
                            }
                        }
                        pn3Var2.f(wn3Var2.s, wn3Var2.w0);
                        gl3 gl3Var2 = wn3Var2.V;
                        if (gl3Var2 != null) {
                            if (wn3Var2.E0 > 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            gl3Var2.d(z4, true);
                            wn3Var2.V.c();
                        }
                        wn3Var2.H0 = true;
                        wn3Var2.I0 = true;
                        i = 0;
                        wn3Var2.d = false;
                        gwb gwbVar = wn3Var2.F0;
                        if (gwbVar != null) {
                            ((TextView) gwbVar.b).setText(fg6.a0(null, null, 2131745423, wn3Var2.a0));
                        }
                        wn3Var2.f();
                        wn3Var2.P = i;
                        return;
                    }
                }
                i = 0;
                wn3Var2.P = i;
                return;
            default:
                yw6 yw6Var = (yw6) obj3;
                qm6 qm6Var = (qm6) obj2;
                TLRPC.TL_messages_allStickers tL_messages_allStickers = (TLRPC.TL_messages_allStickers) tLObject;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                ArrayList arrayList5 = this.n;
                arrayList5.set(i3, tL_messages_stickerSet);
                qm6Var.k(((TLRPC.StickerSet) obj).id, tL_messages_stickerSet);
                if (qm6Var.m() == tL_messages_allStickers.sets.size()) {
                    while (i4 < arrayList5.size()) {
                        if (arrayList5.get(i4) == null) {
                            arrayList5.remove(i4);
                            i4--;
                        }
                        i4++;
                    }
                    yw6Var.B1(this.d, arrayList5, false, (int) (System.currentTimeMillis() / 1000), tL_messages_allStickers.hash2, null);
                    return;
                }
                return;
        }
    }

    public mn3(wn3 wn3Var, int i, int i2, TLRPC.TL_error tL_error, String str, TLObject tLObject, TLMethod tLMethod, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = wn3Var;
        this.c = i;
        this.d = i2;
        this.e = tL_error;
        this.f = str;
        this.h = tLObject;
        this.r = tLMethod;
        this.n = arrayList;
    }
}
