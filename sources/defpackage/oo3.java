package defpackage;

import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oo3 implements Runnable {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;
    public final TLObject h;
    public final ArrayList n;
    public final TLObject r;

    public oo3(zz6 zz6Var, TLObject tLObject, ArrayList arrayList, int i, sp6 sp6Var, TLRPC.StickerSet stickerSet, tcd tcdVar, int i2) {
        this.a = (byte) 2;
        this.b = zz6Var;
        this.h = tLObject;
        this.n = arrayList;
        this.c = i;
        this.e = sp6Var;
        this.f = stickerSet;
        this.r = tcdVar;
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
                yo3 yo3Var = (yo3) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = (String) obj;
                n5e n5eVar = (n5e) tLObject;
                ro3 ro3Var = yo3Var.n0;
                ArrayList arrayList2 = yo3Var.M;
                ArrayList arrayList3 = yo3Var.L;
                int i5 = yo3Var.w0;
                if (i3 == yo3Var.T && (i2 <= 0 || i2 == yo3Var.h0)) {
                    yo3Var.H0--;
                    if (tL_error == null) {
                        yo3Var.f0 = str;
                        ifd ifdVar = (ifd) tLObject2;
                        cn7.c0(i5).s1(ifdVar.users, ifdVar.chats, true, true);
                        mk7.w1(i5).o4(ifdVar.users, false);
                        mk7.w1(i5).h4(ifdVar.chats, false);
                        if (n5eVar.offset_id == 0) {
                            arrayList2.clear();
                        }
                        yo3Var.g0 = ifdVar.next_rate;
                        int i6 = 0;
                        while (i6 < ifdVar.messages.size()) {
                            TLRPC.Message message = ifdVar.messages.get(i6);
                            int i7 = mk7.w1(i5).Z.get(dc7.E0(message));
                            if (i7 == 0 || message.id > i7) {
                                dc7 dc7Var = (dc7) arrayList.get(i6);
                                if (!arrayList3.isEmpty()) {
                                    for (int i8 = i4; i8 < arrayList3.size(); i8++) {
                                        dc7 dc7Var2 = (dc7) arrayList3.get(i8);
                                        if (dc7Var2 == null || dc7Var == null || dc7Var.j1() != dc7Var2.j1() || dc7.E0(dc7Var.k) != dc7.E0(dc7Var2.k)) {
                                        }
                                    }
                                }
                                arrayList2.add(dc7Var);
                                long E0 = dc7.E0(message);
                                if (message.out) {
                                    concurrentHashMap = mk7.w1(i5).V;
                                } else {
                                    concurrentHashMap = mk7.w1(i5).U;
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
                        yo3Var.R = true;
                        if (ifdVar.messages.size() != 20) {
                            z = true;
                        } else {
                            z = false;
                        }
                        yo3Var.a0 = z;
                        if (i2 > 0) {
                            yo3Var.k0 = i2;
                            if (yo3Var.j0 != i2) {
                                yo3Var.s.clear();
                            }
                            if (yo3Var.i0 != i2) {
                                ro3Var.b();
                            }
                        }
                        ro3Var.f(yo3Var.s, yo3Var.z0);
                        el3 el3Var = yo3Var.Y;
                        if (el3Var != null) {
                            if (yo3Var.H0 > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            el3Var.e(z2, true);
                            yo3Var.Y.c();
                        }
                        yo3Var.K0 = true;
                        yo3Var.L0 = true;
                        i = 0;
                        yo3Var.d = false;
                        mme mmeVar = yo3Var.I0;
                        if (mmeVar != null) {
                            ((TextView) mmeVar.b).setText(fj6.a0(null, null, 2131745279, yo3Var.d0));
                        }
                        yo3Var.f();
                        yo3Var.S = i;
                        return;
                    }
                }
                i = 0;
                yo3Var.S = i;
                return;
            case 1:
                yo3 yo3Var2 = (yo3) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                String str2 = (String) obj;
                k5e k5eVar = (k5e) tLObject;
                ro3 ro3Var2 = yo3Var2.n0;
                ArrayList arrayList4 = yo3Var2.L;
                int i9 = yo3Var2.w0;
                if (i3 == yo3Var2.X && (i2 <= 0 || i2 == yo3Var2.h0)) {
                    yo3Var2.H0--;
                    if (tL_error2 == null) {
                        yo3Var2.f0 = str2;
                        ifd ifdVar2 = (ifd) tLObject2;
                        cn7.c0(i9).s1(ifdVar2.users, ifdVar2.chats, true, true);
                        mk7.w1(i9).o4(ifdVar2.users, false);
                        mk7.w1(i9).h4(ifdVar2.chats, false);
                        if (k5eVar.add_offset == 0) {
                            arrayList4.clear();
                        }
                        yo3Var2.g0 = ifdVar2.next_rate;
                        for (int i10 = 0; i10 < ifdVar2.messages.size(); i10++) {
                            TLRPC.Message message2 = ifdVar2.messages.get(i10);
                            int i11 = mk7.w1(i9).Z.get(dc7.E0(message2));
                            if (i11 == 0 || message2.id > i11) {
                                arrayList4.add((dc7) arrayList.get(i10));
                            }
                        }
                        yo3Var2.R = true;
                        if (ifdVar2.messages.size() != 20) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        yo3Var2.b0 = z4;
                        if (i2 > 0) {
                            yo3Var2.k0 = i2;
                            if (yo3Var2.j0 != i2) {
                                yo3Var2.s.clear();
                            }
                            if (yo3Var2.i0 != i2) {
                                ro3Var2.b();
                            }
                        }
                        ro3Var2.f(yo3Var2.s, yo3Var2.z0);
                        el3 el3Var2 = yo3Var2.Y;
                        if (el3Var2 != null) {
                            if (yo3Var2.H0 > 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            el3Var2.e(z5, true);
                            yo3Var2.Y.c();
                        }
                        yo3Var2.f();
                    }
                }
                yo3Var2.U = 0;
                return;
            default:
                zz6 zz6Var = (zz6) obj3;
                sp6 sp6Var = (sp6) obj2;
                tcd tcdVar = (tcd) tLObject;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                ArrayList arrayList5 = this.n;
                arrayList5.set(i3, tL_messages_stickerSet);
                sp6Var.k(((TLRPC.StickerSet) obj).id, tL_messages_stickerSet);
                if (sp6Var.m() == tcdVar.sets.size()) {
                    while (i4 < arrayList5.size()) {
                        if (arrayList5.get(i4) == null) {
                            arrayList5.remove(i4);
                            i4--;
                        }
                        i4++;
                    }
                    zz6Var.C1(this.d, arrayList5, false, (int) (System.currentTimeMillis() / 1000), tcdVar.hash2, null);
                    return;
                }
                return;
        }
    }

    public oo3(yo3 yo3Var, int i, int i2, TLRPC.TL_error tL_error, String str, TLObject tLObject, TLMethod tLMethod, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = yo3Var;
        this.c = i;
        this.d = i2;
        this.e = tL_error;
        this.f = str;
        this.h = tLObject;
        this.r = tLMethod;
        this.n = arrayList;
    }
}
