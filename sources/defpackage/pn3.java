package defpackage;

import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pn3 implements Runnable {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;
    public final TLObject h;
    public final ArrayList n;
    public final TLObject r;

    public pn3(dy6 dy6Var, TLObject tLObject, ArrayList arrayList, int i, wn6 wn6Var, TLRPC.StickerSet stickerSet, TLRPC.TL_messages_allStickers tL_messages_allStickers, int i2) {
        this.a = (byte) 2;
        this.b = dy6Var;
        this.h = tLObject;
        this.n = arrayList;
        this.c = i;
        this.e = wn6Var;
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
                zn3 zn3Var = (zn3) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = (String) obj;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) tLObject;
                sn3 sn3Var = zn3Var.k0;
                ArrayList arrayList2 = zn3Var.I;
                int i5 = zn3Var.t0;
                if (i3 == zn3Var.U && (i2 <= 0 || i2 == zn3Var.e0)) {
                    zn3Var.E0--;
                    if (tL_error == null) {
                        zn3Var.c0 = str;
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        ml7.a0(i5).o1(messages_messages.users, messages_messages.chats, true, true);
                        xi7.s1(i5).k4(messages_messages.users, false);
                        xi7.s1(i5).d4(messages_messages.chats, false);
                        if (tL_messages_search.add_offset == 0) {
                            arrayList2.clear();
                        }
                        zn3Var.d0 = messages_messages.next_rate;
                        for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                            TLRPC.Message message = messages_messages.messages.get(i6);
                            int i7 = xi7.s1(i5).W.get(pa7.B0(message));
                            if (i7 == 0 || message.id > i7) {
                                arrayList2.add((pa7) arrayList.get(i6));
                            }
                        }
                        zn3Var.O = true;
                        if (messages_messages.messages.size() != 20) {
                            z = true;
                        } else {
                            z = false;
                        }
                        zn3Var.Y = z;
                        if (i2 > 0) {
                            zn3Var.h0 = i2;
                            if (zn3Var.g0 != i2) {
                                zn3Var.s.clear();
                            }
                            if (zn3Var.f0 != i2) {
                                sn3Var.b();
                            }
                        }
                        sn3Var.f(zn3Var.s, zn3Var.w0);
                        kl3 kl3Var = zn3Var.V;
                        if (kl3Var != null) {
                            if (zn3Var.E0 > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            kl3Var.d(z2, true);
                            zn3Var.V.c();
                        }
                        zn3Var.f();
                    }
                }
                zn3Var.R = 0;
                return;
            case 1:
                zn3 zn3Var2 = (zn3) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                String str2 = (String) obj;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) tLObject;
                sn3 sn3Var2 = zn3Var2.k0;
                ArrayList arrayList3 = zn3Var2.J;
                ArrayList arrayList4 = zn3Var2.I;
                int i8 = zn3Var2.t0;
                if (i3 == zn3Var2.Q && (i2 <= 0 || i2 == zn3Var2.e0)) {
                    zn3Var2.E0--;
                    if (tL_error2 == null) {
                        zn3Var2.c0 = str2;
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        ml7.a0(i8).o1(messages_messages2.users, messages_messages2.chats, true, true);
                        xi7.s1(i8).k4(messages_messages2.users, false);
                        xi7.s1(i8).d4(messages_messages2.chats, false);
                        if (tL_messages_searchGlobal.offset_id == 0) {
                            arrayList3.clear();
                        }
                        zn3Var2.d0 = messages_messages2.next_rate;
                        int i9 = 0;
                        while (i9 < messages_messages2.messages.size()) {
                            TLRPC.Message message2 = messages_messages2.messages.get(i9);
                            int i10 = xi7.s1(i8).W.get(pa7.B0(message2));
                            if (i10 == 0 || message2.id > i10) {
                                pa7 pa7Var = (pa7) arrayList.get(i9);
                                if (!arrayList4.isEmpty()) {
                                    for (int i11 = i4; i11 < arrayList4.size(); i11++) {
                                        pa7 pa7Var2 = (pa7) arrayList4.get(i11);
                                        if (pa7Var2 == null || pa7Var == null || pa7Var.f1() != pa7Var2.f1() || pa7.B0(pa7Var.k) != pa7.B0(pa7Var2.k)) {
                                        }
                                    }
                                }
                                arrayList3.add(pa7Var);
                                long B0 = pa7.B0(message2);
                                if (message2.out) {
                                    concurrentHashMap = xi7.s1(i8).S;
                                } else {
                                    concurrentHashMap = xi7.s1(i8).R;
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
                        zn3Var2.O = true;
                        if (messages_messages2.messages.size() != 20) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        zn3Var2.X = z3;
                        if (i2 > 0) {
                            zn3Var2.h0 = i2;
                            if (zn3Var2.g0 != i2) {
                                zn3Var2.s.clear();
                            }
                            if (zn3Var2.f0 != i2) {
                                sn3Var2.b();
                            }
                        }
                        sn3Var2.f(zn3Var2.s, zn3Var2.w0);
                        kl3 kl3Var2 = zn3Var2.V;
                        if (kl3Var2 != null) {
                            if (zn3Var2.E0 > 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            kl3Var2.d(z4, true);
                            zn3Var2.V.c();
                        }
                        zn3Var2.H0 = true;
                        zn3Var2.I0 = true;
                        i = 0;
                        zn3Var2.d = false;
                        bxb bxbVar = zn3Var2.F0;
                        if (bxbVar != null) {
                            ((TextView) bxbVar.b).setText(kh6.a0(null, null, 2131745414, zn3Var2.a0));
                        }
                        zn3Var2.f();
                        zn3Var2.P = i;
                        return;
                    }
                }
                i = 0;
                zn3Var2.P = i;
                return;
            default:
                dy6 dy6Var = (dy6) obj3;
                wn6 wn6Var = (wn6) obj2;
                TLRPC.TL_messages_allStickers tL_messages_allStickers = (TLRPC.TL_messages_allStickers) tLObject;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                ArrayList arrayList5 = this.n;
                arrayList5.set(i3, tL_messages_stickerSet);
                wn6Var.k(((TLRPC.StickerSet) obj).id, tL_messages_stickerSet);
                if (wn6Var.m() == tL_messages_allStickers.sets.size()) {
                    while (i4 < arrayList5.size()) {
                        if (arrayList5.get(i4) == null) {
                            arrayList5.remove(i4);
                            i4--;
                        }
                        i4++;
                    }
                    dy6Var.B1(this.d, arrayList5, false, (int) (System.currentTimeMillis() / 1000), tL_messages_allStickers.hash2, null);
                    return;
                }
                return;
        }
    }

    public pn3(zn3 zn3Var, int i, int i2, TLRPC.TL_error tL_error, String str, TLObject tLObject, TLMethod tLMethod, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = zn3Var;
        this.c = i;
        this.d = i2;
        this.e = tL_error;
        this.f = str;
        this.h = tLObject;
        this.r = tLMethod;
        this.n = arrayList;
    }
}
