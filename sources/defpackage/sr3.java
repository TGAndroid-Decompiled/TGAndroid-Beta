package defpackage;

import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;
public final class sr3 implements Runnable {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;
    public final TLObject h;
    public final ArrayList n;
    public final TLObject r;

    public sr3(i57 i57Var, TLObject tLObject, ArrayList arrayList, int i, jv6 jv6Var, TLRPC.StickerSet stickerSet, TLRPC.TL_messages_allStickers tL_messages_allStickers, int i2) {
        this.a = (byte) 2;
        this.b = i57Var;
        this.h = tLObject;
        this.n = arrayList;
        this.c = i;
        this.e = jv6Var;
        this.f = stickerSet;
        this.r = tL_messages_allStickers;
        this.d = i2;
    }

    @Override
    public final void run() {
        int i;
        boolean z;
        boolean z2;
        ConcurrentHashMap concurrentHashMap;
        boolean z3;
        boolean z4;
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
                cs3 cs3Var = (cs3) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = (String) obj;
                TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal = (TLMethod_messages_searchGlobal) tLObject;
                vr3 vr3Var = cs3Var.n0;
                ArrayList arrayList2 = cs3Var.M;
                ArrayList arrayList3 = cs3Var.L;
                int i5 = cs3Var.w0;
                if (i3 == cs3Var.T && (i2 <= 0 || i2 == cs3Var.h0)) {
                    cs3Var.H0--;
                    if (tL_error == null) {
                        cs3Var.f0 = str;
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        qs7.a0(i5).q1(messages_messages.users, messages_messages.chats, true, true);
                        cq7.w1(i5).p4(messages_messages.users, false);
                        cq7.w1(i5).i4(messages_messages.chats, false);
                        if (tLMethod_messages_searchGlobal.offset_id == 0) {
                            arrayList2.clear();
                        }
                        cs3Var.g0 = messages_messages.next_rate;
                        int i6 = 0;
                        while (i6 < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i6);
                            int i7 = cq7.w1(i5).Z.get(qh7.E0(message));
                            if (i7 == 0 || message.id > i7) {
                                qh7 qh7Var = (qh7) arrayList.get(i6);
                                if (!arrayList3.isEmpty()) {
                                    for (int i8 = i4; i8 < arrayList3.size(); i8++) {
                                        qh7 qh7Var2 = (qh7) arrayList3.get(i8);
                                        if (qh7Var2 == null || qh7Var == null || qh7Var.i1() != qh7Var2.i1() || qh7.E0(qh7Var.k) != qh7.E0(qh7Var2.k)) {
                                        }
                                    }
                                }
                                arrayList2.add(qh7Var);
                                long E0 = qh7.E0(message);
                                if (message.out) {
                                    concurrentHashMap = cq7.w1(i5).V;
                                } else {
                                    concurrentHashMap = cq7.w1(i5).U;
                                }
                                Integer num = (Integer) concurrentHashMap.get(Long.valueOf(E0));
                                if (num != null) {
                                    if (num.intValue() < message.id) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    message.unread = z3;
                                }
                            }
                            i6++;
                            i4 = 0;
                        }
                        cs3Var.R = true;
                        if (messages_messages.messages.size() != 20) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cs3Var.a0 = z;
                        if (i2 > 0) {
                            cs3Var.k0 = i2;
                            if (cs3Var.j0 != i2) {
                                cs3Var.s.clear();
                            }
                            if (cs3Var.i0 != i2) {
                                vr3Var.b();
                            }
                        }
                        vr3Var.f(cs3Var.s, cs3Var.z0);
                        np3 np3Var = cs3Var.Y;
                        if (np3Var != null) {
                            if (cs3Var.H0 > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            np3Var.d(z2, true);
                            cs3Var.Y.c();
                        }
                        cs3Var.K0 = true;
                        cs3Var.L0 = true;
                        i = 0;
                        cs3Var.d = false;
                        r7c r7cVar = cs3Var.I0;
                        if (r7cVar != null) {
                            ((TextView) r7cVar.b).setText(uo6.a0(null, null, 2131745312, cs3Var.d0));
                        }
                        cs3Var.f();
                        cs3Var.S = i;
                        return;
                    }
                }
                i = 0;
                cs3Var.S = i;
                return;
            case 1:
                cs3 cs3Var2 = (cs3) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                String str2 = (String) obj;
                TLMethod_messages_search tLMethod_messages_search = (TLMethod_messages_search) tLObject;
                vr3 vr3Var2 = cs3Var2.n0;
                ArrayList arrayList4 = cs3Var2.L;
                int i9 = cs3Var2.w0;
                if (i3 == cs3Var2.X && (i2 <= 0 || i2 == cs3Var2.h0)) {
                    cs3Var2.H0--;
                    if (tL_error2 == null) {
                        cs3Var2.f0 = str2;
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        qs7.a0(i9).q1(messages_messages2.users, messages_messages2.chats, true, true);
                        cq7.w1(i9).p4(messages_messages2.users, false);
                        cq7.w1(i9).i4(messages_messages2.chats, false);
                        if (tLMethod_messages_search.add_offset == 0) {
                            arrayList4.clear();
                        }
                        cs3Var2.g0 = messages_messages2.next_rate;
                        for (int i10 = 0; i10 < messages_messages2.messages.size(); i10++) {
                            TLRPC.Message message2 = messages_messages2.messages.get(i10);
                            int i11 = cq7.w1(i9).Z.get(qh7.E0(message2));
                            if (i11 == 0 || message2.id > i11) {
                                arrayList4.add((qh7) arrayList.get(i10));
                            }
                        }
                        cs3Var2.R = true;
                        if (messages_messages2.messages.size() != 20) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        cs3Var2.b0 = z4;
                        if (i2 > 0) {
                            cs3Var2.k0 = i2;
                            if (cs3Var2.j0 != i2) {
                                cs3Var2.s.clear();
                            }
                            if (cs3Var2.i0 != i2) {
                                vr3Var2.b();
                            }
                        }
                        vr3Var2.f(cs3Var2.s, cs3Var2.z0);
                        np3 np3Var2 = cs3Var2.Y;
                        if (np3Var2 != null) {
                            if (cs3Var2.H0 > 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            np3Var2.d(z5, true);
                            cs3Var2.Y.c();
                        }
                        cs3Var2.f();
                    }
                }
                cs3Var2.U = 0;
                return;
            default:
                i57 i57Var = (i57) obj3;
                jv6 jv6Var = (jv6) obj2;
                TLRPC.TL_messages_allStickers tL_messages_allStickers = (TLRPC.TL_messages_allStickers) tLObject;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                ArrayList arrayList5 = this.n;
                arrayList5.set(i3, tL_messages_stickerSet);
                jv6Var.k(((TLRPC.StickerSet) obj).id, tL_messages_stickerSet);
                if (jv6Var.m() == tL_messages_allStickers.sets.size()) {
                    while (i4 < arrayList5.size()) {
                        if (arrayList5.get(i4) == null) {
                            arrayList5.remove(i4);
                            i4--;
                        }
                        i4++;
                    }
                    i57Var.C1(this.d, arrayList5, false, (int) (System.currentTimeMillis() / 1000), tL_messages_allStickers.hash2, null);
                    return;
                }
                return;
        }
    }

    public sr3(cs3 cs3Var, int i, int i2, TLRPC.TL_error tL_error, String str, TLObject tLObject, TLMethod tLMethod, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = cs3Var;
        this.c = i;
        this.d = i2;
        this.e = tL_error;
        this.f = str;
        this.h = tLObject;
        this.r = tLMethod;
        this.n = arrayList;
    }
}
