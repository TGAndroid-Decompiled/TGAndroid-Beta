package defpackage;

import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pq3 implements Runnable {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;
    public final TLObject h;
    public final ArrayList n;
    public final TLObject r;

    public pq3(l47 l47Var, TLObject tLObject, ArrayList arrayList, int i, cu6 cu6Var, TLRPC.StickerSet stickerSet, TLRPC.TL_messages_allStickers tL_messages_allStickers, int i2) {
        this.a = (byte) 2;
        this.b = l47Var;
        this.h = tLObject;
        this.n = arrayList;
        this.c = i;
        this.e = cu6Var;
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
                ar3 ar3Var = (ar3) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = (String) obj;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) tLObject;
                tq3 tq3Var = ar3Var.n0;
                ArrayList arrayList2 = ar3Var.L;
                int i5 = ar3Var.w0;
                if (i3 == ar3Var.X && (i2 <= 0 || i2 == ar3Var.h0)) {
                    ar3Var.H0--;
                    if (tL_error == null) {
                        ar3Var.f0 = str;
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        sr7.a0(i5).q1(messages_messages.users, messages_messages.chats, true, true);
                        ep7.s1(i5).k4(messages_messages.users, false);
                        ep7.s1(i5).d4(messages_messages.chats, false);
                        if (tL_messages_search.add_offset == 0) {
                            arrayList2.clear();
                        }
                        ar3Var.g0 = messages_messages.next_rate;
                        for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                            TLRPC.Message message = messages_messages.messages.get(i6);
                            int i7 = ep7.s1(i5).Z.get(ug7.B0(message));
                            if (i7 == 0 || message.id > i7) {
                                arrayList2.add((ug7) arrayList.get(i6));
                            }
                        }
                        ar3Var.R = true;
                        if (messages_messages.messages.size() != 20) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ar3Var.b0 = z;
                        if (i2 > 0) {
                            ar3Var.k0 = i2;
                            if (ar3Var.j0 != i2) {
                                ar3Var.s.clear();
                            }
                            if (ar3Var.i0 != i2) {
                                tq3Var.b();
                            }
                        }
                        tq3Var.f(ar3Var.s, ar3Var.z0);
                        ko3 ko3Var = ar3Var.Y;
                        if (ko3Var != null) {
                            if (ar3Var.H0 > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            ko3Var.d(z2, true);
                            ar3Var.Y.c();
                        }
                        ar3Var.f();
                    }
                }
                ar3Var.U = 0;
                return;
            case 1:
                ar3 ar3Var2 = (ar3) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                String str2 = (String) obj;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) tLObject;
                tq3 tq3Var2 = ar3Var2.n0;
                ArrayList arrayList3 = ar3Var2.M;
                ArrayList arrayList4 = ar3Var2.L;
                int i8 = ar3Var2.w0;
                if (i3 == ar3Var2.T && (i2 <= 0 || i2 == ar3Var2.h0)) {
                    ar3Var2.H0--;
                    if (tL_error2 == null) {
                        ar3Var2.f0 = str2;
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        sr7.a0(i8).q1(messages_messages2.users, messages_messages2.chats, true, true);
                        ep7.s1(i8).k4(messages_messages2.users, false);
                        ep7.s1(i8).d4(messages_messages2.chats, false);
                        if (tL_messages_searchGlobal.offset_id == 0) {
                            arrayList3.clear();
                        }
                        ar3Var2.g0 = messages_messages2.next_rate;
                        int i9 = 0;
                        while (i9 < messages_messages2.messages.size()) {
                            TLRPC.Message message2 = messages_messages2.messages.get(i9);
                            int i10 = ep7.s1(i8).Z.get(ug7.B0(message2));
                            if (i10 == 0 || message2.id > i10) {
                                ug7 ug7Var = (ug7) arrayList.get(i9);
                                if (!arrayList4.isEmpty()) {
                                    for (int i11 = i4; i11 < arrayList4.size(); i11++) {
                                        ug7 ug7Var2 = (ug7) arrayList4.get(i11);
                                        if (ug7Var2 == null || ug7Var == null || ug7Var.f1() != ug7Var2.f1() || ug7.B0(ug7Var.k) != ug7.B0(ug7Var2.k)) {
                                        }
                                    }
                                }
                                arrayList3.add(ug7Var);
                                long B0 = ug7.B0(message2);
                                if (message2.out) {
                                    concurrentHashMap = ep7.s1(i8).V;
                                } else {
                                    concurrentHashMap = ep7.s1(i8).U;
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
                        ar3Var2.R = true;
                        if (messages_messages2.messages.size() != 20) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        ar3Var2.a0 = z3;
                        if (i2 > 0) {
                            ar3Var2.k0 = i2;
                            if (ar3Var2.j0 != i2) {
                                ar3Var2.s.clear();
                            }
                            if (ar3Var2.i0 != i2) {
                                tq3Var2.b();
                            }
                        }
                        tq3Var2.f(ar3Var2.s, ar3Var2.z0);
                        ko3 ko3Var2 = ar3Var2.Y;
                        if (ko3Var2 != null) {
                            if (ar3Var2.H0 > 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            ko3Var2.d(z4, true);
                            ar3Var2.Y.c();
                        }
                        ar3Var2.K0 = true;
                        ar3Var2.L0 = true;
                        i = 0;
                        ar3Var2.d = false;
                        y6c y6cVar = ar3Var2.I0;
                        if (y6cVar != null) {
                            ((TextView) y6cVar.b).setText(on6.a0(null, null, 2131745354, ar3Var2.d0));
                        }
                        ar3Var2.f();
                        ar3Var2.S = i;
                        return;
                    }
                }
                i = 0;
                ar3Var2.S = i;
                return;
            default:
                l47 l47Var = (l47) obj3;
                cu6 cu6Var = (cu6) obj2;
                TLRPC.TL_messages_allStickers tL_messages_allStickers = (TLRPC.TL_messages_allStickers) tLObject;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                ArrayList arrayList5 = this.n;
                arrayList5.set(i3, tL_messages_stickerSet);
                cu6Var.k(((TLRPC.StickerSet) obj).id, tL_messages_stickerSet);
                if (cu6Var.m() == tL_messages_allStickers.sets.size()) {
                    while (i4 < arrayList5.size()) {
                        if (arrayList5.get(i4) == null) {
                            arrayList5.remove(i4);
                            i4--;
                        }
                        i4++;
                    }
                    l47Var.B1(this.d, arrayList5, false, (int) (System.currentTimeMillis() / 1000), tL_messages_allStickers.hash2, null);
                    return;
                }
                return;
        }
    }

    public pq3(ar3 ar3Var, int i, int i2, TLRPC.TL_error tL_error, String str, TLObject tLObject, TLMethod tLMethod, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ar3Var;
        this.c = i;
        this.d = i2;
        this.e = tL_error;
        this.f = str;
        this.h = tLObject;
        this.r = tLMethod;
        this.n = arrayList;
    }
}
