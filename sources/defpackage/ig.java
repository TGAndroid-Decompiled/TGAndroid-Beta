package defpackage;

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ig implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ig(int i, long j, wie wieVar, d8f d8fVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = wieVar;
        this.h = d8fVar;
        this.n = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = null;
        long j = this.b;
        int i = this.c;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.n;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                Activity activity = (Activity) obj5;
                ArrayList arrayList = (ArrayList) obj3;
                wie wieVar = (wie) obj2;
                d8f d8fVar = (d8f) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = o5b.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new h7b(activity, wieVar, j3, 13, fj3.r(i, longValue), new qh(d8fVar, hashMap, (byte) 0), longValue).show();
                        return;
                    }
                    return;
                }
                d8fVar.a(hashMap);
                return;
            case 1:
                final sc5 sc5Var = (sc5) obj5;
                final pc5 pc5Var = (pc5) obj3;
                final jg2 jg2Var = (jg2) obj2;
                String str = (String) obj;
                oa5 oa5Var = (oa5) obj4;
                sc5Var.h = false;
                if (pc5Var == null) {
                    jg2Var.a(null, str);
                    return;
                }
                String str2 = pc5Var.e;
                if (sc5Var.A(pc5Var) && !sc5Var.i(pc5Var)) {
                    sc5Var.g = pc5Var;
                    if ("sendTransaction".equals(str2) && pc5Var.f != null && gj7.w1(sc5Var.a).d4.contains(sc5.k(j, i).concat(".transfer"))) {
                        pc5Var.m = true;
                        sc5Var.B(pc5Var, oa5Var, new d8f() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                jg2 jg2Var2 = jg2Var;
                                pc5 pc5Var2 = pc5Var;
                                sc5 sc5Var2 = sc5Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        sc5Var2.getClass();
                                        pc5Var2.m = false;
                                        sc5Var2.u(pc5Var2);
                                        jg2Var2.a(null, str3);
                                        return;
                                    default:
                                        sc5Var2.u(pc5Var2);
                                        jg2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (pc5Var.l < 0 && !"disconnect".equals(str2)) {
                        jg2Var.a(pc5Var, null);
                        return;
                    } else {
                        oa5Var.close();
                        sc5Var.e(pc5Var, false, new d8f() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                jg2 jg2Var2 = jg2Var;
                                pc5 pc5Var2 = pc5Var;
                                sc5 sc5Var2 = sc5Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        sc5Var2.getClass();
                                        pc5Var2.m = false;
                                        sc5Var2.u(pc5Var2);
                                        jg2Var2.a(null, str3);
                                        return;
                                    default:
                                        sc5Var2.u(pc5Var2);
                                        jg2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                }
                jg2Var.a(null, "Request expired or wallet changed");
                return;
            case 2:
                yv7.f(i).k(141, (String) obj5, (p3c) obj3, (k3c) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                return;
            case 3:
                gj7 gj7Var = (gj7) obj5;
                tub tubVar = (tub) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                wi7 wi7Var = (wi7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (tubVar != null) {
                        gj7Var.getMessagesController().h4(tubVar, true);
                        runnableArr[0] = gj7Var.s0(j, i, wi7Var);
                        return;
                    } else if (wi7Var != null) {
                        wi7Var.a();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                gj7 gj7Var2 = (gj7) obj5;
                TLObject tLObject = (TLObject) obj2;
                xo6 xo6Var = (xo6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    rcd rcdVar = new rcd();
                    if (tLObject instanceof led) {
                        led ledVar = (led) tLObject;
                        gj7Var2.q4(ledVar.users, false);
                        gj7Var2.j4(ledVar.chats, false);
                        TLRPC.MessageMedia messageMedia = ledVar.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        }
                    }
                    if (tL_messageMediaWebPage == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((xa7) arrayList2.get(i2)).k.media.webpage = new j2d();
                            rcdVar.messages.add(((xa7) arrayList2.get(i2)).k);
                        }
                    } else {
                        j2d j2dVar = tL_messageMediaWebPage.webpage;
                        if (!(j2dVar instanceof k2d) && !(j2dVar instanceof l2d)) {
                            xo6Var.k(j2dVar.id, arrayList2);
                        } else {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((xa7) arrayList2.get(i3)).k.media.webpage = tL_messageMediaWebPage.webpage;
                                if (i3 == 0) {
                                    xt5.S(((xa7) arrayList2.get(i3)).k);
                                }
                                rcdVar.messages.add(((xa7) arrayList2.get(i3)).k);
                            }
                        }
                    }
                    if (!rcdVar.messages.isEmpty()) {
                        xl7 messagesStorage = gj7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.m1(-2, 0, i4, j4, 0L, rcdVar, false);
                        gj7Var2.getNotificationCenter().k(52, Long.valueOf(j4), arrayList2);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ig(int i, String str, p3c p3cVar, k3c k3cVar, byte[] bArr, byte[] bArr2, long j) {
        this.a = (byte) 2;
        this.c = i;
        this.d = str;
        this.e = p3cVar;
        this.f = k3cVar;
        this.h = bArr;
        this.n = bArr2;
        this.b = j;
    }

    public ig(gj7 gj7Var, HashMap hashMap, String str, TLObject tLObject, xo6 xo6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = gj7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = xo6Var;
        this.b = j;
        this.c = i;
    }

    public ig(Object obj, Object obj2, Object obj3, Serializable serializable, long j, int i, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.h = serializable;
        this.b = j;
        this.c = i;
        this.n = obj4;
    }
}
