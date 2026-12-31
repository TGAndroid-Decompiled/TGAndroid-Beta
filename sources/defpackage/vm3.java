package defpackage;

import android.os.SystemClock;
import android.util.Pair;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class vm3 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final int e;
    public final Object f;

    public vm3(String str, Runnable[] runnableArr, int i, String str2, int i2) {
        this.a = (byte) 3;
        this.c = str;
        this.b = runnableArr;
        this.d = i;
        this.f = str2;
        this.e = i2;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        ConcurrentHashMap concurrentHashMap;
        int i;
        byte[] bArr;
        byte[] bArr2;
        boolean z;
        switch (this.a) {
            case 0:
                in3 in3Var = (in3) this.b;
                String str = (String) this.c;
                int i2 = this.d;
                int i3 = this.e;
                lee leeVar = (lee) this.f;
                ArrayList arrayList = new ArrayList();
                if (jxbVar == null) {
                    pnd pndVar = (pnd) tLObject;
                    bm6 bm6Var = new bm6();
                    bm6 bm6Var2 = new bm6();
                    for (int i4 = 0; i4 < pndVar.chats.size(); i4++) {
                        iqb iqbVar = pndVar.chats.get(i4);
                        bm6Var.k(iqbVar.id, iqbVar);
                    }
                    for (int i5 = 0; i5 < pndVar.users.size(); i5++) {
                        s8d s8dVar = pndVar.users.get(i5);
                        bm6Var2.k(s8dVar.id, s8dVar);
                    }
                    for (int i6 = 0; i6 < pndVar.messages.size(); i6++) {
                        z77 z77Var = new z77(in3Var.w0, pndVar.messages.get(i6), bm6Var2, bm6Var, false, true);
                        arrayList.add(z77Var);
                        z77Var.a6(str, true);
                    }
                }
                pm.h3(new wm3(in3Var, i2, i3, jxbVar, str, tLObject, leeVar, arrayList, (byte) 1));
                return;
            case 1:
                boolean z2 = true;
                in3 in3Var2 = (in3) this.b;
                String str2 = (String) this.c;
                int i7 = this.d;
                int i8 = this.e;
                oee oeeVar = (oee) this.f;
                int i9 = in3Var2.w0;
                ArrayList arrayList2 = new ArrayList();
                if (jxbVar == null) {
                    pnd pndVar2 = (pnd) tLObject;
                    bm6 bm6Var3 = new bm6();
                    bm6 bm6Var4 = new bm6();
                    int i10 = 0;
                    while (i10 < pndVar2.chats.size()) {
                        iqb iqbVar2 = pndVar2.chats.get(i10);
                        bm6Var3.k(iqbVar2.id, iqbVar2);
                        i10++;
                        arrayList2 = arrayList2;
                    }
                    ArrayList arrayList3 = arrayList2;
                    for (int i11 = 0; i11 < pndVar2.users.size(); i11++) {
                        s8d s8dVar2 = pndVar2.users.get(i11);
                        bm6Var4.k(s8dVar2.id, s8dVar2);
                    }
                    int i12 = 0;
                    while (i12 < pndVar2.messages.size()) {
                        bm6 bm6Var5 = bm6Var3;
                        bm6 bm6Var6 = bm6Var4;
                        z77 z77Var2 = new z77(in3Var2.w0, pndVar2.messages.get(i12), bm6Var6, bm6Var5, false, true);
                        arrayList3.add(z77Var2);
                        z77Var2.a6(str2, z2);
                        i12++;
                        bm6Var4 = bm6Var6;
                        bm6Var3 = bm6Var5;
                        z2 = true;
                    }
                    arrayList2 = arrayList3;
                }
                HashSet hashSet = new HashSet();
                if (jxbVar == null) {
                    pnd pndVar3 = (pnd) tLObject;
                    int i13 = 0;
                    while (i13 < pndVar3.messages.size()) {
                        fac facVar = pndVar3.messages.get(i13);
                        long E0 = z77.E0(facVar);
                        if (facVar.out) {
                            concurrentHashMap = gg7.w1(i9).V;
                        } else {
                            concurrentHashMap = gg7.w1(i9).U;
                        }
                        oee oeeVar2 = oeeVar;
                        if (((Integer) concurrentHashMap.get(Long.valueOf(E0))) == null) {
                            hashSet.add(new Pair(Boolean.valueOf(facVar.out), Long.valueOf(E0)));
                        }
                        i13++;
                        oeeVar = oeeVar2;
                    }
                }
                wm3 wm3Var = new wm3(in3Var2, i7, i8, jxbVar, str2, tLObject, oeeVar, arrayList2, (byte) 0);
                if (hashSet.isEmpty()) {
                    pm.h3(wm3Var);
                    return;
                } else {
                    wi7.c0(i9).a.b(new ov2(in3Var2, hashSet, wm3Var, (byte) 7));
                    return;
                }
            case 2:
                wd4 wd4Var = (wd4) this.b;
                vd4 vd4Var = (vd4) this.c;
                int i14 = this.d;
                int i15 = this.e;
                TLMethod tLMethod = (TLMethod) this.f;
                if (vd4Var.l) {
                    qe4.d("received chunk but definitely cancelled offset=" + vd4Var.e + " size=" + vd4Var.c + " token=" + vd4Var.a);
                    return;
                }
                if (vd4Var.k) {
                    qe4.d("received cancelled chunk after cancelRequests! offset=" + vd4Var.e + " size=" + vd4Var.c + " token=" + vd4Var.a);
                }
                if (!wd4Var.D0.contains(vd4Var)) {
                    if (wd4Var.E0.contains(vd4Var)) {
                        int i16 = 0;
                        boolean z3 = false;
                        while (i16 < wd4Var.D0.size()) {
                            vd4 vd4Var2 = (vd4) wd4Var.D0.get(i16);
                            if (vd4Var2 != null && vd4Var2 != vd4Var) {
                                z = z3;
                                if (vd4Var2.e == vd4Var.e && vd4Var2.c == vd4Var.c) {
                                    qe4.d("received cancelled chunk faster than new one! received=" + vd4Var.a + " new=" + vd4Var2.a);
                                    ArrayList arrayList4 = wd4Var.D0;
                                    if (!z) {
                                        arrayList4.set(i16, vd4Var);
                                        z3 = true;
                                        i16++;
                                    } else {
                                        arrayList4.remove(i16);
                                        i16--;
                                    }
                                }
                            } else {
                                z = z3;
                            }
                            z3 = z;
                            i16++;
                        }
                    } else {
                        return;
                    }
                }
                int i17 = 0;
                while (i17 < wd4Var.E0.size()) {
                    vd4 vd4Var3 = (vd4) wd4Var.E0.get(i17);
                    if (vd4Var3 != null && vd4Var3 != vd4Var && vd4Var3.e == vd4Var.e && vd4Var3.c == vd4Var.c) {
                        qe4.d("received new chunk faster than cancelled one! received=" + vd4Var.a + " cancelled=" + vd4Var3.a);
                        wd4Var.E0.remove(i17);
                        i17 += -1;
                    }
                    i17++;
                }
                if (n21.a) {
                    StringBuilder sb = new StringBuilder("debug_loading: ");
                    sb.append(wd4Var.I0.getName());
                    sb.append(" time=");
                    sb.append(System.currentTimeMillis() - vd4Var.b);
                    sb.append(" dcId=");
                    sb.append(i14);
                    sb.append(" cdn=");
                    sb.append(wd4Var.t0);
                    sb.append(" conType=");
                    sb.append(i15);
                    sb.append(" reqId");
                    c50.q(vd4Var.a, sb);
                }
                if (vd4Var == wd4Var.e0) {
                    qp8.r(wd4Var.e0.e, new StringBuilder("frame get request completed "));
                    wd4Var.e0 = null;
                }
                if (jxbVar != null) {
                    Runnable runnable = vd4Var.m;
                    if (runnable != null) {
                        runnable.run();
                    }
                    if (jxbVar.code == -2000) {
                        wd4Var.D0.remove(vd4Var);
                        long j = wd4Var.P;
                        long j2 = vd4Var.c;
                        wd4Var.P = j - j2;
                        ArrayList arrayList5 = wd4Var.O;
                        long j3 = vd4Var.e;
                        wd4.o(j3, j2 + j3, arrayList5);
                        return;
                    } else if (!vd4Var.j && nf4.r(jxbVar.text)) {
                        wd4Var.p(vd4Var);
                        return;
                    } else if ((tLMethod instanceof ene) && jxbVar.text.equals("FILE_TOKEN_INVALID")) {
                        wd4Var.t0 = false;
                        wd4Var.e(vd4Var, false, false);
                        wd4Var.s(i15);
                        return;
                    }
                }
                if (tLObject instanceof fud) {
                    fud fudVar = (fud) tLObject;
                    if (!fudVar.file_hashes.isEmpty()) {
                        if (wd4Var.p0 == null) {
                            wd4Var.p0 = new HashMap();
                        }
                        for (int i18 = 0; i18 < fudVar.file_hashes.size(); i18++) {
                            cyb cybVar = fudVar.file_hashes.get(i18);
                            wd4Var.p0.put(Long.valueOf(cybVar.offset), cybVar);
                        }
                    }
                    if (!wd4Var.y && (bArr = fudVar.encryption_iv) != null && (bArr2 = fudVar.encryption_key) != null && bArr.length == 16 && bArr2.length == 32) {
                        wd4Var.t0 = true;
                        wd4Var.x0 = fudVar.dc_id;
                        wd4Var.u0 = bArr;
                        wd4Var.v0 = bArr2;
                        wd4Var.w0 = fudVar.file_token;
                        wd4Var.e(vd4Var, false, false);
                        try {
                            wd4Var.b();
                            wd4Var.s(i15);
                            return;
                        } catch (IOException e) {
                            qe4.g(e, true);
                            wd4Var.j(0, false);
                            return;
                        }
                    }
                    Runnable runnable2 = vd4Var.m;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    ?? tLObject2 = new TLObject();
                    tLObject2.text = "bad redirect response";
                    tLObject2.code = 400;
                    wd4Var.n(vd4Var, tLObject2);
                    return;
                } else if (tLObject instanceof cud) {
                    if (!wd4Var.y0) {
                        wd4Var.e(vd4Var, false, false);
                        wd4Var.y0 = true;
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.file_token = wd4Var.w0;
                        tLMethod2.request_token = ((cud) tLObject).request_token;
                        ConnectionsManager.getInstance(wd4Var.Q).sendRequest(tLMethod2, new ue7(wd4Var, i15, vd4Var, (byte) 6), null, null, 0, wd4Var.S, 1, true);
                        return;
                    }
                    return;
                } else {
                    if (tLObject instanceof eud) {
                        vd4Var.f = (eud) tLObject;
                    } else if (tLObject instanceof gud) {
                        gud gudVar = (gud) tLObject;
                        vd4Var.g = gudVar;
                        if (wd4Var.a0 == 0 && (i = gudVar.size) != 0) {
                            wd4Var.a0 = i;
                        }
                    } else {
                        vd4Var.h = (bud) tLObject;
                    }
                    if (tLObject != null) {
                        int i19 = wd4Var.Y0;
                        if (i19 == 50331648) {
                            v4b.c(wd4Var.Q).f(tLObject.networkType, 3, tLObject.getObjectSize() + 4);
                        } else if (i19 == 33554432) {
                            v4b.c(wd4Var.Q).f(tLObject.networkType, 2, tLObject.getObjectSize() + 4);
                        } else if (i19 == 16777216) {
                            v4b.c(wd4Var.Q).f(tLObject.networkType, 4, tLObject.getObjectSize() + 4);
                        } else if (i19 == 67108864) {
                            String str3 = wd4Var.M0;
                            if (str3 != null && (str3.toLowerCase().endsWith("mp3") || wd4Var.M0.toLowerCase().endsWith("m4a"))) {
                                v4b.c(wd4Var.Q).f(tLObject.networkType, 7, tLObject.getObjectSize() + 4);
                            } else {
                                v4b.c(wd4Var.Q).f(tLObject.networkType, 5, tLObject.getObjectSize() + 4);
                            }
                        }
                    }
                    if (jxbVar == null && tLObject != null) {
                        int objectSize = tLObject.getObjectSize();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = wd4Var.d1;
                        if (j4 != 0 && elapsedRealtime - wd4Var.e1 <= 2000) {
                            long j5 = wd4Var.f1 + objectSize;
                            wd4Var.f1 = j5;
                            int i20 = wd4Var.g1 + 1;
                            wd4Var.g1 = i20;
                            if (i20 >= 2 && j5 >= 131072) {
                                long j6 = elapsedRealtime - j4;
                                if (j6 >= 500) {
                                    long j7 = j5 << 3;
                                    synchronized (ps3.class) {
                                        if (j7 > 0 && j6 > 0) {
                                            double d = (j7 * 1000.0d) / j6;
                                            long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                            long j8 = ps3.b;
                                            if (j8 != 0 && elapsedRealtime2 - j8 <= 60000) {
                                                d = (d * 0.3d) + (ps3.a * 0.7d);
                                            }
                                            ps3.a = d;
                                            ps3.b = elapsedRealtime2;
                                        }
                                    }
                                    wd4Var.d1 = elapsedRealtime;
                                    wd4Var.f1 = 0L;
                                    wd4Var.g1 = 0;
                                }
                            }
                        } else {
                            wd4Var.d1 = elapsedRealtime;
                            wd4Var.f1 = 0L;
                            wd4Var.g1 = 0;
                        }
                        wd4Var.e1 = elapsedRealtime;
                    }
                    wd4Var.n(vd4Var, jxbVar);
                    Runnable runnable3 = vd4Var.m;
                    if (runnable3 != null) {
                        runnable3.run();
                        return;
                    }
                    return;
                }
            default:
                pm.h3(new p01((String) this.c, (Runnable[]) this.b, this.d, (String) this.f, tLObject, this.e, (byte) 4));
                return;
        }
    }

    public vm3(Object obj, Object obj2, int i, int i2, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = i;
        this.e = i2;
        this.f = tLMethod;
    }
}
