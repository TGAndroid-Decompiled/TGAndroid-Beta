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
import org.telegram.tgnet.TLRPC;
public final class no3 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final int e;
    public final Object f;

    public no3(String str, Runnable[] runnableArr, int i, String str2, int i2) {
        this.a = (byte) 3;
        this.c = str;
        this.b = runnableArr;
        this.d = i;
        this.f = str2;
        this.e = i2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ConcurrentHashMap concurrentHashMap;
        int i;
        byte[] bArr;
        byte[] bArr2;
        boolean z;
        switch (this.a) {
            case 0:
                yo3 yo3Var = (yo3) this.b;
                String str = (String) this.c;
                int i2 = this.d;
                int i3 = this.e;
                k5e k5eVar = (k5e) this.f;
                ArrayList arrayList = new ArrayList();
                if (tL_error == null) {
                    ifd ifdVar = (ifd) tLObject;
                    sp6 sp6Var = new sp6();
                    sp6 sp6Var2 = new sp6();
                    for (int i4 = 0; i4 < ifdVar.chats.size(); i4++) {
                        bxb bxbVar = ifdVar.chats.get(i4);
                        sp6Var.k(bxbVar.id, bxbVar);
                    }
                    for (int i5 = 0; i5 < ifdVar.users.size(); i5++) {
                        k2d k2dVar = ifdVar.users.get(i5);
                        sp6Var2.k(k2dVar.id, k2dVar);
                    }
                    for (int i6 = 0; i6 < ifdVar.messages.size(); i6++) {
                        dc7 dc7Var = new dc7(yo3Var.w0, ifdVar.messages.get(i6), sp6Var2, sp6Var, false, true);
                        arrayList.add(dc7Var);
                        dc7Var.a6(str, true);
                    }
                }
                nm.h3(new oo3(yo3Var, i2, i3, tL_error, str, tLObject, k5eVar, arrayList, (byte) 1));
                return;
            case 1:
                boolean z2 = true;
                yo3 yo3Var2 = (yo3) this.b;
                String str2 = (String) this.c;
                int i7 = this.d;
                int i8 = this.e;
                n5e n5eVar = (n5e) this.f;
                int i9 = yo3Var2.w0;
                ArrayList arrayList2 = new ArrayList();
                if (tL_error == null) {
                    ifd ifdVar2 = (ifd) tLObject;
                    sp6 sp6Var3 = new sp6();
                    sp6 sp6Var4 = new sp6();
                    int i10 = 0;
                    while (i10 < ifdVar2.chats.size()) {
                        bxb bxbVar2 = ifdVar2.chats.get(i10);
                        sp6Var3.k(bxbVar2.id, bxbVar2);
                        i10++;
                        arrayList2 = arrayList2;
                    }
                    ArrayList arrayList3 = arrayList2;
                    for (int i11 = 0; i11 < ifdVar2.users.size(); i11++) {
                        k2d k2dVar2 = ifdVar2.users.get(i11);
                        sp6Var4.k(k2dVar2.id, k2dVar2);
                    }
                    int i12 = 0;
                    while (i12 < ifdVar2.messages.size()) {
                        sp6 sp6Var5 = sp6Var3;
                        sp6 sp6Var6 = sp6Var4;
                        dc7 dc7Var2 = new dc7(yo3Var2.w0, ifdVar2.messages.get(i12), sp6Var6, sp6Var5, false, true);
                        arrayList3.add(dc7Var2);
                        dc7Var2.a6(str2, z2);
                        i12++;
                        sp6Var4 = sp6Var6;
                        sp6Var3 = sp6Var5;
                        z2 = true;
                    }
                    arrayList2 = arrayList3;
                }
                HashSet hashSet = new HashSet();
                if (tL_error == null) {
                    ifd ifdVar3 = (ifd) tLObject;
                    int i13 = 0;
                    while (i13 < ifdVar3.messages.size()) {
                        TLRPC.Message message = ifdVar3.messages.get(i13);
                        long E0 = dc7.E0(message);
                        if (message.out) {
                            concurrentHashMap = mk7.w1(i9).V;
                        } else {
                            concurrentHashMap = mk7.w1(i9).U;
                        }
                        n5e n5eVar2 = n5eVar;
                        if (((Integer) concurrentHashMap.get(Long.valueOf(E0))) == null) {
                            hashSet.add(new Pair(Boolean.valueOf(message.out), Long.valueOf(E0)));
                        }
                        i13++;
                        n5eVar = n5eVar2;
                    }
                }
                oo3 oo3Var = new oo3(yo3Var2, i7, i8, tL_error, str2, tLObject, n5eVar, arrayList2, (byte) 0);
                if (hashSet.isEmpty()) {
                    nm.h3(oo3Var);
                    return;
                } else {
                    cn7.c0(i9).a.b(new ex2(yo3Var2, hashSet, oo3Var, (byte) 7));
                    return;
                }
            case 2:
                ag4 ag4Var = (ag4) this.b;
                zf4 zf4Var = (zf4) this.c;
                int i14 = this.d;
                int i15 = this.e;
                TLMethod tLMethod = (TLMethod) this.f;
                if (zf4Var.l) {
                    ug4.d("received chunk but definitely cancelled offset=" + zf4Var.e + " size=" + zf4Var.c + " token=" + zf4Var.a);
                    return;
                }
                if (zf4Var.k) {
                    ug4.d("received cancelled chunk after cancelRequests! offset=" + zf4Var.e + " size=" + zf4Var.c + " token=" + zf4Var.a);
                }
                if (!ag4Var.D0.contains(zf4Var)) {
                    if (ag4Var.E0.contains(zf4Var)) {
                        int i16 = 0;
                        boolean z3 = false;
                        while (i16 < ag4Var.D0.size()) {
                            zf4 zf4Var2 = (zf4) ag4Var.D0.get(i16);
                            if (zf4Var2 != null && zf4Var2 != zf4Var) {
                                z = z3;
                                if (zf4Var2.e == zf4Var.e && zf4Var2.c == zf4Var.c) {
                                    ug4.d("received cancelled chunk faster than new one! received=" + zf4Var.a + " new=" + zf4Var2.a);
                                    ArrayList arrayList4 = ag4Var.D0;
                                    if (!z) {
                                        arrayList4.set(i16, zf4Var);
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
                while (i17 < ag4Var.E0.size()) {
                    zf4 zf4Var3 = (zf4) ag4Var.E0.get(i17);
                    if (zf4Var3 != null && zf4Var3 != zf4Var && zf4Var3.e == zf4Var.e && zf4Var3.c == zf4Var.c) {
                        ug4.d("received new chunk faster than cancelled one! received=" + zf4Var.a + " cancelled=" + zf4Var3.a);
                        ag4Var.E0.remove(i17);
                        i17 += -1;
                    }
                    i17++;
                }
                if (z21.a) {
                    StringBuilder sb = new StringBuilder("debug_loading: ");
                    sb.append(ag4Var.I0.getName());
                    sb.append(" time=");
                    sb.append(System.currentTimeMillis() - zf4Var.b);
                    sb.append(" dcId=");
                    sb.append(i14);
                    sb.append(" cdn=");
                    sb.append(ag4Var.t0);
                    sb.append(" conType=");
                    sb.append(i15);
                    sb.append(" reqId");
                    h50.q(zf4Var.a, sb);
                }
                if (zf4Var == ag4Var.e0) {
                    nu8.r(ag4Var.e0.e, new StringBuilder("frame get request completed "));
                    ag4Var.e0 = null;
                }
                if (tL_error != null) {
                    Runnable runnable = zf4Var.m;
                    if (runnable != null) {
                        runnable.run();
                    }
                    if (tL_error.code == -2000) {
                        ag4Var.D0.remove(zf4Var);
                        long j = ag4Var.P;
                        long j2 = zf4Var.c;
                        ag4Var.P = j - j2;
                        ArrayList arrayList5 = ag4Var.O;
                        long j3 = zf4Var.e;
                        ag4.o(j3, j2 + j3, arrayList5);
                        return;
                    } else if (!zf4Var.j && rh4.r(tL_error.text)) {
                        ag4Var.p(zf4Var);
                        return;
                    } else if ((tLMethod instanceof dee) && tL_error.text.equals("FILE_TOKEN_INVALID")) {
                        ag4Var.t0 = false;
                        ag4Var.e(zf4Var, false, false);
                        ag4Var.s(i15);
                        return;
                    }
                }
                if (tLObject instanceof kld) {
                    kld kldVar = (kld) tLObject;
                    if (!kldVar.file_hashes.isEmpty()) {
                        if (ag4Var.p0 == null) {
                            ag4Var.p0 = new HashMap();
                        }
                        for (int i18 = 0; i18 < kldVar.file_hashes.size(); i18++) {
                            f3c f3cVar = kldVar.file_hashes.get(i18);
                            ag4Var.p0.put(Long.valueOf(f3cVar.offset), f3cVar);
                        }
                    }
                    if (!ag4Var.y && (bArr = kldVar.encryption_iv) != null && (bArr2 = kldVar.encryption_key) != null && bArr.length == 16 && bArr2.length == 32) {
                        ag4Var.t0 = true;
                        ag4Var.x0 = kldVar.dc_id;
                        ag4Var.u0 = bArr;
                        ag4Var.v0 = bArr2;
                        ag4Var.w0 = kldVar.file_token;
                        ag4Var.e(zf4Var, false, false);
                        try {
                            ag4Var.b();
                            ag4Var.s(i15);
                            return;
                        } catch (IOException e) {
                            ug4.g(e, true);
                            ag4Var.j(0, false);
                            return;
                        }
                    }
                    Runnable runnable2 = zf4Var.m;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                    tL_error2.text = "bad redirect response";
                    tL_error2.code = 400;
                    ag4Var.n(zf4Var, tL_error2);
                    return;
                } else if (tLObject instanceof hld) {
                    if (!ag4Var.y0) {
                        ag4Var.e(zf4Var, false, false);
                        ag4Var.y0 = true;
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.file_token = ag4Var.w0;
                        tLMethod2.request_token = ((hld) tLObject).request_token;
                        ConnectionsManager.getInstance(ag4Var.Q).sendRequest(tLMethod2, new zi7(ag4Var, i15, zf4Var, (byte) 6), null, null, 0, ag4Var.S, 1, true);
                        return;
                    }
                    return;
                } else {
                    if (tLObject instanceof jld) {
                        zf4Var.f = (jld) tLObject;
                    } else if (tLObject instanceof lld) {
                        lld lldVar = (lld) tLObject;
                        zf4Var.g = lldVar;
                        if (ag4Var.a0 == 0 && (i = lldVar.size) != 0) {
                            ag4Var.a0 = i;
                        }
                    } else {
                        zf4Var.h = (gld) tLObject;
                    }
                    if (tLObject != null) {
                        int i19 = ag4Var.Y0;
                        if (i19 == 50331648) {
                            ubb.c(ag4Var.Q).f(tLObject.networkType, 3, tLObject.getObjectSize() + 4);
                        } else if (i19 == 33554432) {
                            ubb.c(ag4Var.Q).f(tLObject.networkType, 2, tLObject.getObjectSize() + 4);
                        } else if (i19 == 16777216) {
                            ubb.c(ag4Var.Q).f(tLObject.networkType, 4, tLObject.getObjectSize() + 4);
                        } else if (i19 == 67108864) {
                            String str3 = ag4Var.M0;
                            if (str3 != null && (str3.toLowerCase().endsWith("mp3") || ag4Var.M0.toLowerCase().endsWith("m4a"))) {
                                ubb.c(ag4Var.Q).f(tLObject.networkType, 7, tLObject.getObjectSize() + 4);
                            } else {
                                ubb.c(ag4Var.Q).f(tLObject.networkType, 5, tLObject.getObjectSize() + 4);
                            }
                        }
                    }
                    if (tL_error == null && tLObject != null) {
                        int objectSize = tLObject.getObjectSize();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ag4Var.d1;
                        if (j4 != 0 && elapsedRealtime - ag4Var.e1 <= 2000) {
                            long j5 = ag4Var.f1 + objectSize;
                            ag4Var.f1 = j5;
                            int i20 = ag4Var.g1 + 1;
                            ag4Var.g1 = i20;
                            if (i20 >= 2 && j5 >= 131072) {
                                long j6 = elapsedRealtime - j4;
                                if (j6 >= 500) {
                                    long j7 = j5 << 3;
                                    synchronized (fu3.class) {
                                        if (j7 > 0 && j6 > 0) {
                                            double d = (j7 * 1000.0d) / j6;
                                            long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                            long j8 = fu3.b;
                                            if (j8 != 0 && elapsedRealtime2 - j8 <= 60000) {
                                                d = (d * 0.3d) + (fu3.a * 0.7d);
                                            }
                                            fu3.a = d;
                                            fu3.b = elapsedRealtime2;
                                        }
                                    }
                                    ag4Var.d1 = elapsedRealtime;
                                    ag4Var.f1 = 0L;
                                    ag4Var.g1 = 0;
                                }
                            }
                        } else {
                            ag4Var.d1 = elapsedRealtime;
                            ag4Var.f1 = 0L;
                            ag4Var.g1 = 0;
                        }
                        ag4Var.e1 = elapsedRealtime;
                    }
                    ag4Var.n(zf4Var, tL_error);
                    Runnable runnable3 = zf4Var.m;
                    if (runnable3 != null) {
                        runnable3.run();
                        return;
                    }
                    return;
                }
            default:
                nm.h3(new a11((String) this.c, (Runnable[]) this.b, this.d, (String) this.f, tLObject, this.e, (byte) 4));
                return;
        }
    }

    public no3(Object obj, Object obj2, int i, int i2, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = i;
        this.e = i2;
        this.f = tLMethod;
    }
}
