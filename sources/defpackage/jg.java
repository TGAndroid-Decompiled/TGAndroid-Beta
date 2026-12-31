package defpackage;

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class jg implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public jg(int i, long j, wue wueVar, yjf yjfVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = wueVar;
        this.h = yjfVar;
        this.n = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ogc ogcVar = null;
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
                wue wueVar = (wue) obj2;
                yjf yjfVar = (yjf) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = l0b.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new c2b(activity, wueVar, j3, 13, nth.r(i, longValue), new sh(yjfVar, hashMap, (byte) 0), longValue).show();
                        return;
                    }
                    return;
                }
                yjfVar.a(hashMap);
                return;
            case 1:
                final aa5 aa5Var = (aa5) obj5;
                final x95 x95Var = (x95) obj3;
                final ye2 ye2Var = (ye2) obj2;
                String str = (String) obj;
                v75 v75Var = (v75) obj4;
                aa5Var.h = false;
                if (x95Var == null) {
                    ye2Var.a(null, str);
                    return;
                }
                String str2 = x95Var.e;
                if (aa5Var.A(x95Var) && !aa5Var.i(x95Var)) {
                    aa5Var.g = x95Var;
                    if ("sendTransaction".equals(str2) && x95Var.f != null && gg7.w1(aa5Var.a).d4.contains(aa5.k(j, i).concat(".transfer"))) {
                        x95Var.m = true;
                        aa5Var.B(x95Var, v75Var, new yjf() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                ye2 ye2Var2 = ye2Var;
                                x95 x95Var2 = x95Var;
                                aa5 aa5Var2 = aa5Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        aa5Var2.getClass();
                                        x95Var2.m = false;
                                        aa5Var2.u(x95Var2);
                                        ye2Var2.a(null, str3);
                                        return;
                                    default:
                                        aa5Var2.u(x95Var2);
                                        ye2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (x95Var.l < 0 && !"disconnect".equals(str2)) {
                        ye2Var.a(x95Var, null);
                        return;
                    } else {
                        v75Var.close();
                        aa5Var.e(x95Var, false, new yjf() {
                            @Override
                            public final void a(Object obj6) {
                                byte b2 = r4;
                                ye2 ye2Var2 = ye2Var;
                                x95 x95Var2 = x95Var;
                                aa5 aa5Var2 = aa5Var;
                                String str3 = (String) obj6;
                                switch (b2) {
                                    case 0:
                                        aa5Var2.getClass();
                                        x95Var2.m = false;
                                        aa5Var2.u(x95Var2);
                                        ye2Var2.a(null, str3);
                                        return;
                                    default:
                                        aa5Var2.u(x95Var2);
                                        ye2Var2.a(null, str3);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                }
                ye2Var.a(null, "Request expired or wallet changed");
                return;
            case 2:
                ws7.f(i).k(141, (String) obj5, (k1c) obj3, (f1c) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                return;
            case 3:
                gg7 gg7Var = (gg7) obj5;
                iqb iqbVar = (iqb) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                vf7 vf7Var = (vf7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (iqbVar != null) {
                        gg7Var.getMessagesController().f4(true, iqbVar);
                        runnableArr[0] = gg7Var.s0(j, i, vf7Var);
                        return;
                    } else if (vf7Var != null) {
                        vf7Var.a();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                gg7 gg7Var2 = (gg7) obj5;
                TLObject tLObject = (TLObject) obj2;
                bm6 bm6Var = (bm6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    rnd rndVar = new rnd();
                    if (tLObject instanceof tpd) {
                        tpd tpdVar = (tpd) tLObject;
                        gg7Var2.o4(tpdVar.users, false);
                        gg7Var2.h4(tpdVar.chats, false);
                        mfc mfcVar = tpdVar.media;
                        if (mfcVar instanceof ogc) {
                            ogcVar = (ogc) mfcVar;
                        }
                    }
                    if (ogcVar == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((z77) arrayList2.get(i2)).k.media.webpage = new tcd();
                            rndVar.messages.add(((z77) arrayList2.get(i2)).k);
                        }
                    } else {
                        tcd tcdVar = ogcVar.webpage;
                        if (!(tcdVar instanceof edd) && !(tcdVar instanceof fdd)) {
                            bm6Var.k(tcdVar.id, arrayList2);
                        } else {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((z77) arrayList2.get(i3)).k.media.webpage = ogcVar.webpage;
                                if (i3 == 0) {
                                    sq5.S(((z77) arrayList2.get(i3)).k);
                                }
                                rndVar.messages.add(((z77) arrayList2.get(i3)).k);
                            }
                        }
                    }
                    if (!rndVar.messages.isEmpty()) {
                        wi7 messagesStorage = gg7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.n1(-2, 0, i4, j4, 0L, rndVar, false);
                        gg7Var2.getNotificationCenter().k(52, Long.valueOf(j4), arrayList2);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public jg(int i, String str, k1c k1cVar, f1c f1cVar, byte[] bArr, byte[] bArr2, long j) {
        this.a = (byte) 2;
        this.c = i;
        this.d = str;
        this.e = k1cVar;
        this.f = f1cVar;
        this.h = bArr;
        this.n = bArr2;
        this.b = j;
    }

    public jg(gg7 gg7Var, HashMap hashMap, String str, TLObject tLObject, bm6 bm6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = gg7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = bm6Var;
        this.b = j;
        this.c = i;
    }

    public jg(Object obj, Object obj2, Object obj3, Serializable serializable, long j, int i, Object obj4, byte b) {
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
