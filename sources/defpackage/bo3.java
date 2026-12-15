package defpackage;

import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bo3 implements Runnable {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;
    public final TLObject h;
    public final ArrayList n;
    public final TLObject r;

    public bo3(py6 py6Var, TLObject tLObject, ArrayList arrayList, int i, to6 to6Var, TLRPC.StickerSet stickerSet, TLRPC.TL_messages_allStickers tL_messages_allStickers, int i2) {
        this.a = (byte) 2;
        this.b = py6Var;
        this.h = tLObject;
        this.n = arrayList;
        this.c = i;
        this.e = to6Var;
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
                lo3 lo3Var = (lo3) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = (String) obj;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) tLObject;
                eo3 eo3Var = lo3Var.k0;
                ArrayList arrayList2 = lo3Var.I;
                int i5 = lo3Var.t0;
                if (i3 == lo3Var.U && (i2 <= 0 || i2 == lo3Var.e0)) {
                    lo3Var.E0--;
                    if (tL_error == null) {
                        lo3Var.c0 = str;
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        zl7.a0(i5).q1(messages_messages.users, messages_messages.chats, true, true);
                        lj7.s1(i5).k4(messages_messages.users, false);
                        lj7.s1(i5).d4(messages_messages.chats, false);
                        if (tL_messages_search.add_offset == 0) {
                            arrayList2.clear();
                        }
                        lo3Var.d0 = messages_messages.next_rate;
                        for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                            TLRPC.Message message = messages_messages.messages.get(i6);
                            int i7 = lj7.s1(i5).W.get(ab7.B0(message));
                            if (i7 == 0 || message.id > i7) {
                                arrayList2.add((ab7) arrayList.get(i6));
                            }
                        }
                        lo3Var.O = true;
                        if (messages_messages.messages.size() != 20) {
                            z = true;
                        } else {
                            z = false;
                        }
                        lo3Var.Y = z;
                        if (i2 > 0) {
                            lo3Var.h0 = i2;
                            if (lo3Var.g0 != i2) {
                                lo3Var.s.clear();
                            }
                            if (lo3Var.f0 != i2) {
                                eo3Var.b();
                            }
                        }
                        eo3Var.f(lo3Var.s, lo3Var.w0);
                        xl3 xl3Var = lo3Var.V;
                        if (xl3Var != null) {
                            if (lo3Var.E0 > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            xl3Var.d(z2, true);
                            lo3Var.V.c();
                        }
                        lo3Var.f();
                    }
                }
                lo3Var.R = 0;
                return;
            case 1:
                lo3 lo3Var2 = (lo3) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                String str2 = (String) obj;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) tLObject;
                eo3 eo3Var2 = lo3Var2.k0;
                ArrayList arrayList3 = lo3Var2.J;
                ArrayList arrayList4 = lo3Var2.I;
                int i8 = lo3Var2.t0;
                if (i3 == lo3Var2.Q && (i2 <= 0 || i2 == lo3Var2.e0)) {
                    lo3Var2.E0--;
                    if (tL_error2 == null) {
                        lo3Var2.c0 = str2;
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        zl7.a0(i8).q1(messages_messages2.users, messages_messages2.chats, true, true);
                        lj7.s1(i8).k4(messages_messages2.users, false);
                        lj7.s1(i8).d4(messages_messages2.chats, false);
                        if (tL_messages_searchGlobal.offset_id == 0) {
                            arrayList3.clear();
                        }
                        lo3Var2.d0 = messages_messages2.next_rate;
                        int i9 = 0;
                        while (i9 < messages_messages2.messages.size()) {
                            TLRPC.Message message2 = messages_messages2.messages.get(i9);
                            int i10 = lj7.s1(i8).W.get(ab7.B0(message2));
                            if (i10 == 0 || message2.id > i10) {
                                ab7 ab7Var = (ab7) arrayList.get(i9);
                                if (!arrayList4.isEmpty()) {
                                    for (int i11 = i4; i11 < arrayList4.size(); i11++) {
                                        ab7 ab7Var2 = (ab7) arrayList4.get(i11);
                                        if (ab7Var2 == null || ab7Var == null || ab7Var.f1() != ab7Var2.f1() || ab7.B0(ab7Var.k) != ab7.B0(ab7Var2.k)) {
                                        }
                                    }
                                }
                                arrayList3.add(ab7Var);
                                long B0 = ab7.B0(message2);
                                if (message2.out) {
                                    concurrentHashMap = lj7.s1(i8).S;
                                } else {
                                    concurrentHashMap = lj7.s1(i8).R;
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
                        lo3Var2.O = true;
                        if (messages_messages2.messages.size() != 20) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        lo3Var2.X = z3;
                        if (i2 > 0) {
                            lo3Var2.h0 = i2;
                            if (lo3Var2.g0 != i2) {
                                lo3Var2.s.clear();
                            }
                            if (lo3Var2.f0 != i2) {
                                eo3Var2.b();
                            }
                        }
                        eo3Var2.f(lo3Var2.s, lo3Var2.w0);
                        xl3 xl3Var2 = lo3Var2.V;
                        if (xl3Var2 != null) {
                            if (lo3Var2.E0 > 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            xl3Var2.d(z4, true);
                            lo3Var2.V.c();
                        }
                        lo3Var2.H0 = true;
                        lo3Var2.I0 = true;
                        i = 0;
                        lo3Var2.d = false;
                        qyb qybVar = lo3Var2.F0;
                        if (qybVar != null) {
                            ((TextView) qybVar.b).setText(hi6.a0(null, null, 2131745390, lo3Var2.a0));
                        }
                        lo3Var2.f();
                        lo3Var2.P = i;
                        return;
                    }
                }
                i = 0;
                lo3Var2.P = i;
                return;
            default:
                py6 py6Var = (py6) obj3;
                to6 to6Var = (to6) obj2;
                TLRPC.TL_messages_allStickers tL_messages_allStickers = (TLRPC.TL_messages_allStickers) tLObject;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                ArrayList arrayList5 = this.n;
                arrayList5.set(i3, tL_messages_stickerSet);
                to6Var.k(((TLRPC.StickerSet) obj).id, tL_messages_stickerSet);
                if (to6Var.m() == tL_messages_allStickers.sets.size()) {
                    while (i4 < arrayList5.size()) {
                        if (arrayList5.get(i4) == null) {
                            arrayList5.remove(i4);
                            i4--;
                        }
                        i4++;
                    }
                    py6Var.B1(this.d, arrayList5, false, (int) (System.currentTimeMillis() / 1000), tL_messages_allStickers.hash2, null);
                    return;
                }
                return;
        }
    }

    public bo3(lo3 lo3Var, int i, int i2, TLRPC.TL_error tL_error, String str, TLObject tLObject, TLMethod tLMethod, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = lo3Var;
        this.c = i;
        this.d = i2;
        this.e = tL_error;
        this.f = str;
        this.h = tLObject;
        this.r = tLMethod;
        this.n = arrayList;
    }
}
