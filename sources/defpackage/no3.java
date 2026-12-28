package defpackage;

import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class no3 implements Runnable {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;
    public final TLObject h;
    public final ArrayList n;
    public final TLObject r;

    public no3(sy6 sy6Var, TLObject tLObject, ArrayList arrayList, int i, xo6 xo6Var, TLRPC.StickerSet stickerSet, z9d z9dVar, int i2) {
        this.a = (byte) 2;
        this.b = sy6Var;
        this.h = tLObject;
        this.n = arrayList;
        this.c = i;
        this.e = xo6Var;
        this.f = stickerSet;
        this.r = z9dVar;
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
                xo3 xo3Var = (xo3) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = (String) obj;
                q2e q2eVar = (q2e) tLObject;
                qo3 qo3Var = xo3Var.n0;
                ArrayList arrayList2 = xo3Var.M;
                ArrayList arrayList3 = xo3Var.L;
                int i5 = xo3Var.w0;
                if (i3 == xo3Var.T && (i2 <= 0 || i2 == xo3Var.h0)) {
                    xo3Var.H0--;
                    if (tL_error == null) {
                        xo3Var.f0 = str;
                        pcd pcdVar = (pcd) tLObject2;
                        xl7.b0(i5).r1(pcdVar.users, pcdVar.chats, true, true);
                        gj7.w1(i5).q4(pcdVar.users, false);
                        gj7.w1(i5).j4(pcdVar.chats, false);
                        if (q2eVar.offset_id == 0) {
                            arrayList2.clear();
                        }
                        xo3Var.g0 = pcdVar.next_rate;
                        int i6 = 0;
                        while (i6 < pcdVar.messages.size()) {
                            TLRPC.Message message = pcdVar.messages.get(i6);
                            int i7 = gj7.w1(i5).Z.get(xa7.E0(message));
                            if (i7 == 0 || message.id > i7) {
                                xa7 xa7Var = (xa7) arrayList.get(i6);
                                if (!arrayList3.isEmpty()) {
                                    for (int i8 = i4; i8 < arrayList3.size(); i8++) {
                                        xa7 xa7Var2 = (xa7) arrayList3.get(i8);
                                        if (xa7Var2 == null || xa7Var == null || xa7Var.j1() != xa7Var2.j1() || xa7.E0(xa7Var.k) != xa7.E0(xa7Var2.k)) {
                                        }
                                    }
                                }
                                arrayList2.add(xa7Var);
                                long E0 = xa7.E0(message);
                                if (message.out) {
                                    concurrentHashMap = gj7.w1(i5).V;
                                } else {
                                    concurrentHashMap = gj7.w1(i5).U;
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
                        xo3Var.R = true;
                        if (pcdVar.messages.size() != 20) {
                            z = true;
                        } else {
                            z = false;
                        }
                        xo3Var.a0 = z;
                        if (i2 > 0) {
                            xo3Var.k0 = i2;
                            if (xo3Var.j0 != i2) {
                                xo3Var.s.clear();
                            }
                            if (xo3Var.i0 != i2) {
                                qo3Var.b();
                            }
                        }
                        qo3Var.f(xo3Var.s, xo3Var.z0);
                        dl3 dl3Var = xo3Var.Y;
                        if (dl3Var != null) {
                            if (xo3Var.H0 > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            dl3Var.e(z2, true);
                            xo3Var.Y.c();
                        }
                        xo3Var.K0 = true;
                        xo3Var.L0 = true;
                        i = 0;
                        xo3Var.d = false;
                        oje ojeVar = xo3Var.I0;
                        if (ojeVar != null) {
                            ((TextView) ojeVar.b).setText(ki6.a0(null, null, 2131745312, xo3Var.d0));
                        }
                        xo3Var.f();
                        xo3Var.S = i;
                        return;
                    }
                }
                i = 0;
                xo3Var.S = i;
                return;
            case 1:
                xo3 xo3Var2 = (xo3) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                String str2 = (String) obj;
                n2e n2eVar = (n2e) tLObject;
                qo3 qo3Var2 = xo3Var2.n0;
                ArrayList arrayList4 = xo3Var2.L;
                int i9 = xo3Var2.w0;
                if (i3 == xo3Var2.X && (i2 <= 0 || i2 == xo3Var2.h0)) {
                    xo3Var2.H0--;
                    if (tL_error2 == null) {
                        xo3Var2.f0 = str2;
                        pcd pcdVar2 = (pcd) tLObject2;
                        xl7.b0(i9).r1(pcdVar2.users, pcdVar2.chats, true, true);
                        gj7.w1(i9).q4(pcdVar2.users, false);
                        gj7.w1(i9).j4(pcdVar2.chats, false);
                        if (n2eVar.add_offset == 0) {
                            arrayList4.clear();
                        }
                        xo3Var2.g0 = pcdVar2.next_rate;
                        for (int i10 = 0; i10 < pcdVar2.messages.size(); i10++) {
                            TLRPC.Message message2 = pcdVar2.messages.get(i10);
                            int i11 = gj7.w1(i9).Z.get(xa7.E0(message2));
                            if (i11 == 0 || message2.id > i11) {
                                arrayList4.add((xa7) arrayList.get(i10));
                            }
                        }
                        xo3Var2.R = true;
                        if (pcdVar2.messages.size() != 20) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        xo3Var2.b0 = z4;
                        if (i2 > 0) {
                            xo3Var2.k0 = i2;
                            if (xo3Var2.j0 != i2) {
                                xo3Var2.s.clear();
                            }
                            if (xo3Var2.i0 != i2) {
                                qo3Var2.b();
                            }
                        }
                        qo3Var2.f(xo3Var2.s, xo3Var2.z0);
                        dl3 dl3Var2 = xo3Var2.Y;
                        if (dl3Var2 != null) {
                            if (xo3Var2.H0 > 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            dl3Var2.e(z5, true);
                            xo3Var2.Y.c();
                        }
                        xo3Var2.f();
                    }
                }
                xo3Var2.U = 0;
                return;
            default:
                sy6 sy6Var = (sy6) obj3;
                xo6 xo6Var = (xo6) obj2;
                z9d z9dVar = (z9d) tLObject;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                ArrayList arrayList5 = this.n;
                arrayList5.set(i3, tL_messages_stickerSet);
                xo6Var.k(((TLRPC.StickerSet) obj).id, tL_messages_stickerSet);
                if (xo6Var.m() == z9dVar.sets.size()) {
                    while (i4 < arrayList5.size()) {
                        if (arrayList5.get(i4) == null) {
                            arrayList5.remove(i4);
                            i4--;
                        }
                        i4++;
                    }
                    sy6Var.C1(this.d, arrayList5, false, (int) (System.currentTimeMillis() / 1000), z9dVar.hash2, null);
                    return;
                }
                return;
        }
    }

    public no3(xo3 xo3Var, int i, int i2, TLRPC.TL_error tL_error, String str, TLObject tLObject, TLMethod tLMethod, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = xo3Var;
        this.c = i;
        this.d = i2;
        this.e = tL_error;
        this.f = str;
        this.h = tLObject;
        this.r = tLMethod;
        this.n = arrayList;
    }
}
