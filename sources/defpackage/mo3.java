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
public final class mo3 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final int e;
    public final Object f;

    public mo3(String str, Runnable[] runnableArr, int i, String str2, int i2) {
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
                xo3 xo3Var = (xo3) this.b;
                String str = (String) this.c;
                int i2 = this.d;
                int i3 = this.e;
                n2e n2eVar = (n2e) this.f;
                ArrayList arrayList = new ArrayList();
                if (tL_error == null) {
                    pcd pcdVar = (pcd) tLObject;
                    xo6 xo6Var = new xo6();
                    xo6 xo6Var2 = new xo6();
                    for (int i4 = 0; i4 < pcdVar.chats.size(); i4++) {
                        tub tubVar = pcdVar.chats.get(i4);
                        xo6Var.k(tubVar.id, tubVar);
                    }
                    for (int i5 = 0; i5 < pcdVar.users.size(); i5++) {
                        qzc qzcVar = pcdVar.users.get(i5);
                        xo6Var2.k(qzcVar.id, qzcVar);
                    }
                    for (int i6 = 0; i6 < pcdVar.messages.size(); i6++) {
                        xa7 xa7Var = new xa7(xo3Var.w0, pcdVar.messages.get(i6), xo6Var2, xo6Var, false, true);
                        arrayList.add(xa7Var);
                        xa7Var.Z5(str, true);
                    }
                }
                nm.h3(new no3(xo3Var, i2, i3, tL_error, str, tLObject, n2eVar, arrayList, (byte) 1));
                return;
            case 1:
                boolean z2 = true;
                xo3 xo3Var2 = (xo3) this.b;
                String str2 = (String) this.c;
                int i7 = this.d;
                int i8 = this.e;
                q2e q2eVar = (q2e) this.f;
                int i9 = xo3Var2.w0;
                ArrayList arrayList2 = new ArrayList();
                if (tL_error == null) {
                    pcd pcdVar2 = (pcd) tLObject;
                    xo6 xo6Var3 = new xo6();
                    xo6 xo6Var4 = new xo6();
                    int i10 = 0;
                    while (i10 < pcdVar2.chats.size()) {
                        tub tubVar2 = pcdVar2.chats.get(i10);
                        xo6Var3.k(tubVar2.id, tubVar2);
                        i10++;
                        arrayList2 = arrayList2;
                    }
                    ArrayList arrayList3 = arrayList2;
                    for (int i11 = 0; i11 < pcdVar2.users.size(); i11++) {
                        qzc qzcVar2 = pcdVar2.users.get(i11);
                        xo6Var4.k(qzcVar2.id, qzcVar2);
                    }
                    int i12 = 0;
                    while (i12 < pcdVar2.messages.size()) {
                        xo6 xo6Var5 = xo6Var3;
                        xo6 xo6Var6 = xo6Var4;
                        xa7 xa7Var2 = new xa7(xo3Var2.w0, pcdVar2.messages.get(i12), xo6Var6, xo6Var5, false, true);
                        arrayList3.add(xa7Var2);
                        xa7Var2.Z5(str2, z2);
                        i12++;
                        xo6Var4 = xo6Var6;
                        xo6Var3 = xo6Var5;
                        z2 = true;
                    }
                    arrayList2 = arrayList3;
                }
                HashSet hashSet = new HashSet();
                if (tL_error == null) {
                    pcd pcdVar3 = (pcd) tLObject;
                    int i13 = 0;
                    while (i13 < pcdVar3.messages.size()) {
                        TLRPC.Message message = pcdVar3.messages.get(i13);
                        long E0 = xa7.E0(message);
                        if (message.out) {
                            concurrentHashMap = gj7.w1(i9).V;
                        } else {
                            concurrentHashMap = gj7.w1(i9).U;
                        }
                        q2e q2eVar2 = q2eVar;
                        if (((Integer) concurrentHashMap.get(Long.valueOf(E0))) == null) {
                            hashSet.add(new Pair(Boolean.valueOf(message.out), Long.valueOf(E0)));
                        }
                        i13++;
                        q2eVar = q2eVar2;
                    }
                }
                no3 no3Var = new no3(xo3Var2, i7, i8, tL_error, str2, tLObject, q2eVar, arrayList2, (byte) 0);
                if (hashSet.isEmpty()) {
                    nm.h3(no3Var);
                    return;
                } else {
                    xl7.b0(i9).a.b(new u03(xo3Var2, hashSet, no3Var, (byte) 6));
                    return;
                }
            case 2:
                zf4 zf4Var = (zf4) this.b;
                yf4 yf4Var = (yf4) this.c;
                int i14 = this.d;
                int i15 = this.e;
                TLMethod tLMethod = (TLMethod) this.f;
                if (yf4Var.l) {
                    tg4.d("received chunk but definitely cancelled offset=" + yf4Var.e + " size=" + yf4Var.c + " token=" + yf4Var.a);
                    return;
                }
                if (yf4Var.k) {
                    tg4.d("received cancelled chunk after cancelRequests! offset=" + yf4Var.e + " size=" + yf4Var.c + " token=" + yf4Var.a);
                }
                if (!zf4Var.D0.contains(yf4Var)) {
                    if (zf4Var.E0.contains(yf4Var)) {
                        int i16 = 0;
                        boolean z3 = false;
                        while (i16 < zf4Var.D0.size()) {
                            yf4 yf4Var2 = (yf4) zf4Var.D0.get(i16);
                            if (yf4Var2 != null && yf4Var2 != yf4Var) {
                                z = z3;
                                if (yf4Var2.e == yf4Var.e && yf4Var2.c == yf4Var.c) {
                                    tg4.d("received cancelled chunk faster than new one! received=" + yf4Var.a + " new=" + yf4Var2.a);
                                    ArrayList arrayList4 = zf4Var.D0;
                                    if (!z) {
                                        arrayList4.set(i16, yf4Var);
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
                while (i17 < zf4Var.E0.size()) {
                    yf4 yf4Var3 = (yf4) zf4Var.E0.get(i17);
                    if (yf4Var3 != null && yf4Var3 != yf4Var && yf4Var3.e == yf4Var.e && yf4Var3.c == yf4Var.c) {
                        tg4.d("received new chunk faster than cancelled one! received=" + yf4Var.a + " cancelled=" + yf4Var3.a);
                        zf4Var.E0.remove(i17);
                        i17 += -1;
                    }
                    i17++;
                }
                if (y21.a) {
                    StringBuilder sb = new StringBuilder("debug_loading: ");
                    sb.append(zf4Var.I0.getName());
                    sb.append(" time=");
                    sb.append(System.currentTimeMillis() - yf4Var.b);
                    sb.append(" dcId=");
                    sb.append(i14);
                    sb.append(" cdn=");
                    sb.append(zf4Var.t0);
                    sb.append(" conType=");
                    sb.append(i15);
                    sb.append(" reqId");
                    h50.q(yf4Var.a, sb);
                }
                if (yf4Var == zf4Var.e0) {
                    vs8.r(zf4Var.e0.e, new StringBuilder("frame get request completed "));
                    zf4Var.e0 = null;
                }
                if (tL_error != null) {
                    Runnable runnable = yf4Var.m;
                    if (runnable != null) {
                        runnable.run();
                    }
                    if (tL_error.code == -2000) {
                        zf4Var.D0.remove(yf4Var);
                        long j = zf4Var.P;
                        long j2 = yf4Var.c;
                        zf4Var.P = j - j2;
                        ArrayList arrayList5 = zf4Var.O;
                        long j3 = yf4Var.e;
                        zf4.o(j3, j2 + j3, arrayList5);
                        return;
                    } else if (!yf4Var.j && qh4.r(tL_error.text)) {
                        zf4Var.p(yf4Var);
                        return;
                    } else if ((tLMethod instanceof gbe) && tL_error.text.equals("FILE_TOKEN_INVALID")) {
                        zf4Var.t0 = false;
                        zf4Var.e(yf4Var, false, false);
                        zf4Var.s(i15);
                        return;
                    }
                }
                if (tLObject instanceof qid) {
                    qid qidVar = (qid) tLObject;
                    if (!qidVar.file_hashes.isEmpty()) {
                        if (zf4Var.p0 == null) {
                            zf4Var.p0 = new HashMap();
                        }
                        for (int i18 = 0; i18 < qidVar.file_hashes.size(); i18++) {
                            o0c o0cVar = qidVar.file_hashes.get(i18);
                            zf4Var.p0.put(Long.valueOf(o0cVar.offset), o0cVar);
                        }
                    }
                    if (!zf4Var.y && (bArr = qidVar.encryption_iv) != null && (bArr2 = qidVar.encryption_key) != null && bArr.length == 16 && bArr2.length == 32) {
                        zf4Var.t0 = true;
                        zf4Var.x0 = qidVar.dc_id;
                        zf4Var.u0 = bArr;
                        zf4Var.v0 = bArr2;
                        zf4Var.w0 = qidVar.file_token;
                        zf4Var.e(yf4Var, false, false);
                        try {
                            zf4Var.b();
                            zf4Var.s(i15);
                            return;
                        } catch (IOException e) {
                            tg4.g(e, true);
                            zf4Var.j(0, false);
                            return;
                        }
                    }
                    Runnable runnable2 = yf4Var.m;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                    tL_error2.text = "bad redirect response";
                    tL_error2.code = 400;
                    zf4Var.n(yf4Var, tL_error2);
                    return;
                } else if (tLObject instanceof nid) {
                    if (!zf4Var.y0) {
                        zf4Var.e(yf4Var, false, false);
                        zf4Var.y0 = true;
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.file_token = zf4Var.w0;
                        tLMethod2.request_token = ((nid) tLObject).request_token;
                        ConnectionsManager.getInstance(zf4Var.Q).sendRequest(tLMethod2, new uh7(zf4Var, i15, yf4Var, (byte) 6), null, null, 0, zf4Var.S, 1, true);
                        return;
                    }
                    return;
                } else {
                    if (tLObject instanceof pid) {
                        yf4Var.f = (pid) tLObject;
                    } else if (tLObject instanceof rid) {
                        rid ridVar = (rid) tLObject;
                        yf4Var.g = ridVar;
                        if (zf4Var.a0 == 0 && (i = ridVar.size) != 0) {
                            zf4Var.a0 = i;
                        }
                    } else {
                        yf4Var.h = (mid) tLObject;
                    }
                    if (tLObject != null) {
                        int i19 = zf4Var.Y0;
                        if (i19 == 50331648) {
                            bab.c(zf4Var.Q).f(tLObject.networkType, 3, tLObject.getObjectSize() + 4);
                        } else if (i19 == 33554432) {
                            bab.c(zf4Var.Q).f(tLObject.networkType, 2, tLObject.getObjectSize() + 4);
                        } else if (i19 == 16777216) {
                            bab.c(zf4Var.Q).f(tLObject.networkType, 4, tLObject.getObjectSize() + 4);
                        } else if (i19 == 67108864) {
                            String str3 = zf4Var.M0;
                            if (str3 != null && (str3.toLowerCase().endsWith("mp3") || zf4Var.M0.toLowerCase().endsWith("m4a"))) {
                                bab.c(zf4Var.Q).f(tLObject.networkType, 7, tLObject.getObjectSize() + 4);
                            } else {
                                bab.c(zf4Var.Q).f(tLObject.networkType, 5, tLObject.getObjectSize() + 4);
                            }
                        }
                    }
                    if (tL_error == null && tLObject != null) {
                        int objectSize = tLObject.getObjectSize();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = zf4Var.d1;
                        if (j4 != 0 && elapsedRealtime - zf4Var.e1 <= 2000) {
                            long j5 = zf4Var.f1 + objectSize;
                            zf4Var.f1 = j5;
                            int i20 = zf4Var.g1 + 1;
                            zf4Var.g1 = i20;
                            if (i20 >= 2 && j5 >= 131072) {
                                long j6 = elapsedRealtime - j4;
                                if (j6 >= 500) {
                                    long j7 = j5 << 3;
                                    synchronized (eu3.class) {
                                        if (j7 > 0 && j6 > 0) {
                                            double d = (j7 * 1000.0d) / j6;
                                            long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                            long j8 = eu3.b;
                                            if (j8 != 0 && elapsedRealtime2 - j8 <= 60000) {
                                                d = (d * 0.3d) + (eu3.a * 0.7d);
                                            }
                                            eu3.a = d;
                                            eu3.b = elapsedRealtime2;
                                        }
                                    }
                                    zf4Var.d1 = elapsedRealtime;
                                    zf4Var.f1 = 0L;
                                    zf4Var.g1 = 0;
                                }
                            }
                        } else {
                            zf4Var.d1 = elapsedRealtime;
                            zf4Var.f1 = 0L;
                            zf4Var.g1 = 0;
                        }
                        zf4Var.e1 = elapsedRealtime;
                    }
                    zf4Var.n(yf4Var, tL_error);
                    Runnable runnable3 = yf4Var.m;
                    if (runnable3 != null) {
                        runnable3.run();
                        return;
                    }
                    return;
                }
            default:
                nm.h3(new z01((String) this.c, (Runnable[]) this.b, this.d, (String) this.f, tLObject, this.e, (byte) 4));
                return;
        }
    }

    public mo3(Object obj, Object obj2, int i, int i2, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = i;
        this.e = i2;
        this.f = tLMethod;
    }
}
