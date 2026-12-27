package defpackage;

import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nr3 implements Runnable {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;
    public final TLObject h;
    public final ArrayList n;
    public final TLObject r;

    public nr3(q57 q57Var, TLObject tLObject, ArrayList arrayList, int i, fv6 fv6Var, TLRPC.StickerSet stickerSet, TLRPC.TL_messages_allStickers tL_messages_allStickers, int i2) {
        this.a = (byte) 2;
        this.b = q57Var;
        this.h = tLObject;
        this.n = arrayList;
        this.c = i;
        this.e = fv6Var;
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
                yr3 yr3Var = (yr3) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = (String) obj;
                sad sadVar = (sad) tLObject;
                rr3 rr3Var = yr3Var.n0;
                ArrayList arrayList2 = yr3Var.M;
                ArrayList arrayList3 = yr3Var.L;
                int i5 = yr3Var.w0;
                if (i3 == yr3Var.T && (i2 <= 0 || i2 == yr3Var.h0)) {
                    yr3Var.H0--;
                    if (tL_error == null) {
                        yr3Var.f0 = str;
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        at7.b0(i5).r1(messages_messages.users, messages_messages.chats, true, true);
                        kq7.w1(i5).q4(messages_messages.users, false);
                        kq7.w1(i5).j4(messages_messages.chats, false);
                        if (sadVar.offset_id == 0) {
                            arrayList2.clear();
                        }
                        yr3Var.g0 = messages_messages.next_rate;
                        int i6 = 0;
                        while (i6 < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i6);
                            int i7 = kq7.w1(i5).Z.get(vh7.E0(message));
                            if (i7 == 0 || message.id > i7) {
                                vh7 vh7Var = (vh7) arrayList.get(i6);
                                if (!arrayList3.isEmpty()) {
                                    for (int i8 = i4; i8 < arrayList3.size(); i8++) {
                                        vh7 vh7Var2 = (vh7) arrayList3.get(i8);
                                        if (vh7Var2 == null || vh7Var == null || vh7Var.i1() != vh7Var2.i1() || vh7.E0(vh7Var.k) != vh7.E0(vh7Var2.k)) {
                                        }
                                    }
                                }
                                arrayList2.add(vh7Var);
                                long E0 = vh7.E0(message);
                                if (message.out) {
                                    concurrentHashMap = kq7.w1(i5).V;
                                } else {
                                    concurrentHashMap = kq7.w1(i5).U;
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
                        yr3Var.R = true;
                        if (messages_messages.messages.size() != 20) {
                            z = true;
                        } else {
                            z = false;
                        }
                        yr3Var.a0 = z;
                        if (i2 > 0) {
                            yr3Var.k0 = i2;
                            if (yr3Var.j0 != i2) {
                                yr3Var.s.clear();
                            }
                            if (yr3Var.i0 != i2) {
                                rr3Var.b();
                            }
                        }
                        rr3Var.f(yr3Var.s, yr3Var.z0);
                        ip3 ip3Var = yr3Var.Y;
                        if (ip3Var != null) {
                            if (yr3Var.H0 > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            ip3Var.d(z2, true);
                            yr3Var.Y.c();
                        }
                        yr3Var.K0 = true;
                        yr3Var.L0 = true;
                        i = 0;
                        yr3Var.d = false;
                        csd csdVar = yr3Var.I0;
                        if (csdVar != null) {
                            ((TextView) csdVar.b).setText(qo6.a0(null, null, 2131745312, yr3Var.d0));
                        }
                        yr3Var.f();
                        yr3Var.S = i;
                        return;
                    }
                }
                i = 0;
                yr3Var.S = i;
                return;
            case 1:
                yr3 yr3Var2 = (yr3) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                String str2 = (String) obj;
                pad padVar = (pad) tLObject;
                rr3 rr3Var2 = yr3Var2.n0;
                ArrayList arrayList4 = yr3Var2.L;
                int i9 = yr3Var2.w0;
                if (i3 == yr3Var2.X && (i2 <= 0 || i2 == yr3Var2.h0)) {
                    yr3Var2.H0--;
                    if (tL_error2 == null) {
                        yr3Var2.f0 = str2;
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        at7.b0(i9).r1(messages_messages2.users, messages_messages2.chats, true, true);
                        kq7.w1(i9).q4(messages_messages2.users, false);
                        kq7.w1(i9).j4(messages_messages2.chats, false);
                        if (padVar.add_offset == 0) {
                            arrayList4.clear();
                        }
                        yr3Var2.g0 = messages_messages2.next_rate;
                        for (int i10 = 0; i10 < messages_messages2.messages.size(); i10++) {
                            TLRPC.Message message2 = messages_messages2.messages.get(i10);
                            int i11 = kq7.w1(i9).Z.get(vh7.E0(message2));
                            if (i11 == 0 || message2.id > i11) {
                                arrayList4.add((vh7) arrayList.get(i10));
                            }
                        }
                        yr3Var2.R = true;
                        if (messages_messages2.messages.size() != 20) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        yr3Var2.b0 = z4;
                        if (i2 > 0) {
                            yr3Var2.k0 = i2;
                            if (yr3Var2.j0 != i2) {
                                yr3Var2.s.clear();
                            }
                            if (yr3Var2.i0 != i2) {
                                rr3Var2.b();
                            }
                        }
                        rr3Var2.f(yr3Var2.s, yr3Var2.z0);
                        ip3 ip3Var2 = yr3Var2.Y;
                        if (ip3Var2 != null) {
                            if (yr3Var2.H0 > 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            ip3Var2.d(z5, true);
                            yr3Var2.Y.c();
                        }
                        yr3Var2.f();
                    }
                }
                yr3Var2.U = 0;
                return;
            default:
                q57 q57Var = (q57) obj3;
                fv6 fv6Var = (fv6) obj2;
                TLRPC.TL_messages_allStickers tL_messages_allStickers = (TLRPC.TL_messages_allStickers) tLObject;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                ArrayList arrayList5 = this.n;
                arrayList5.set(i3, tL_messages_stickerSet);
                fv6Var.k(((TLRPC.StickerSet) obj).id, tL_messages_stickerSet);
                if (fv6Var.m() == tL_messages_allStickers.sets.size()) {
                    while (i4 < arrayList5.size()) {
                        if (arrayList5.get(i4) == null) {
                            arrayList5.remove(i4);
                            i4--;
                        }
                        i4++;
                    }
                    q57Var.C1(this.d, arrayList5, false, (int) (System.currentTimeMillis() / 1000), tL_messages_allStickers.hash2, null);
                    return;
                }
                return;
        }
    }

    public nr3(yr3 yr3Var, int i, int i2, TLRPC.TL_error tL_error, String str, TLObject tLObject, TLMethod tLMethod, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = yr3Var;
        this.c = i;
        this.d = i2;
        this.e = tL_error;
        this.f = str;
        this.h = tLObject;
        this.r = tLMethod;
        this.n = arrayList;
    }
}
