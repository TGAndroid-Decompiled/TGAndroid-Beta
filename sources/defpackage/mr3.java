package defpackage;

import android.os.SystemClock;
import android.util.Pair;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mr3 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final int e;
    public final Object f;

    public mr3(String str, Runnable[] runnableArr, int i, String str2, int i2) {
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
        boolean z;
        switch (this.a) {
            case 0:
                yr3 yr3Var = (yr3) this.b;
                String str = (String) this.c;
                int i2 = this.d;
                int i3 = this.e;
                pad padVar = (pad) this.f;
                ArrayList arrayList = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    fv6 fv6Var = new fv6();
                    fv6 fv6Var2 = new fv6();
                    for (int i4 = 0; i4 < messages_messages.chats.size(); i4++) {
                        TLRPC.Chat chat = messages_messages.chats.get(i4);
                        fv6Var.k(chat.id, chat);
                    }
                    for (int i5 = 0; i5 < messages_messages.users.size(); i5++) {
                        TLRPC.User user = messages_messages.users.get(i5);
                        fv6Var2.k(user.id, user);
                    }
                    for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                        vh7 vh7Var = new vh7(yr3Var.w0, messages_messages.messages.get(i6), fv6Var2, fv6Var, false, true);
                        arrayList.add(vh7Var);
                        vh7Var.Y5(str, true);
                    }
                }
                an.h3(new nr3(yr3Var, i2, i3, tL_error, str, tLObject, padVar, arrayList, (byte) 1));
                return;
            case 1:
                boolean z2 = true;
                yr3 yr3Var2 = (yr3) this.b;
                String str2 = (String) this.c;
                int i7 = this.d;
                int i8 = this.e;
                sad sadVar = (sad) this.f;
                int i9 = yr3Var2.w0;
                ArrayList arrayList2 = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                    fv6 fv6Var3 = new fv6();
                    fv6 fv6Var4 = new fv6();
                    int i10 = 0;
                    while (i10 < messages_messages2.chats.size()) {
                        TLRPC.Chat chat2 = messages_messages2.chats.get(i10);
                        fv6Var3.k(chat2.id, chat2);
                        i10++;
                        arrayList2 = arrayList2;
                    }
                    ArrayList arrayList3 = arrayList2;
                    for (int i11 = 0; i11 < messages_messages2.users.size(); i11++) {
                        TLRPC.User user2 = messages_messages2.users.get(i11);
                        fv6Var4.k(user2.id, user2);
                    }
                    int i12 = 0;
                    while (i12 < messages_messages2.messages.size()) {
                        fv6 fv6Var5 = fv6Var3;
                        fv6 fv6Var6 = fv6Var4;
                        vh7 vh7Var2 = new vh7(yr3Var2.w0, messages_messages2.messages.get(i12), fv6Var6, fv6Var5, false, true);
                        arrayList3.add(vh7Var2);
                        vh7Var2.Y5(str2, z2);
                        i12++;
                        fv6Var4 = fv6Var6;
                        fv6Var3 = fv6Var5;
                        z2 = true;
                    }
                    arrayList2 = arrayList3;
                }
                HashSet hashSet = new HashSet();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages3 = (TLRPC.messages_Messages) tLObject;
                    int i13 = 0;
                    while (i13 < messages_messages3.messages.size()) {
                        TLRPC.Message message = messages_messages3.messages.get(i13);
                        long E0 = vh7.E0(message);
                        if (message.out) {
                            concurrentHashMap = kq7.w1(i9).V;
                        } else {
                            concurrentHashMap = kq7.w1(i9).U;
                        }
                        sad sadVar2 = sadVar;
                        if (((Integer) concurrentHashMap.get(Long.valueOf(E0))) == null) {
                            hashSet.add(new Pair(Boolean.valueOf(message.out), Long.valueOf(E0)));
                        }
                        i13++;
                        sadVar = sadVar2;
                    }
                }
                nr3 nr3Var = new nr3(yr3Var2, i7, i8, tL_error, str2, tLObject, sadVar, arrayList2, (byte) 0);
                if (hashSet.isEmpty()) {
                    an.h3(nr3Var);
                    return;
                } else {
                    at7.b0(i9).a.b(new p33(yr3Var2, hashSet, nr3Var, (byte) 6));
                    return;
                }
            case 2:
                rj4 rj4Var = (rj4) this.b;
                qj4 qj4Var = (qj4) this.c;
                int i14 = this.d;
                int i15 = this.e;
                TLMethod tLMethod = (TLMethod) this.f;
                if (qj4Var.k) {
                    mk4.d("received chunk but definitely cancelled offset=" + qj4Var.e + " size=" + qj4Var.c + " token=" + qj4Var.a);
                    return;
                }
                if (qj4Var.j) {
                    mk4.d("received cancelled chunk after cancelRequests! offset=" + qj4Var.e + " size=" + qj4Var.c + " token=" + qj4Var.a);
                }
                if (!rj4Var.H0.contains(qj4Var)) {
                    if (rj4Var.I0.contains(qj4Var)) {
                        int i16 = 0;
                        boolean z3 = false;
                        while (i16 < rj4Var.H0.size()) {
                            qj4 qj4Var2 = (qj4) rj4Var.H0.get(i16);
                            if (qj4Var2 != null && qj4Var2 != qj4Var) {
                                z = z3;
                                if (qj4Var2.e == qj4Var.e && qj4Var2.c == qj4Var.c) {
                                    mk4.d("received cancelled chunk faster than new one! received=" + qj4Var.a + " new=" + qj4Var2.a);
                                    ArrayList arrayList4 = rj4Var.H0;
                                    if (!z) {
                                        arrayList4.set(i16, qj4Var);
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
                while (i17 < rj4Var.I0.size()) {
                    qj4 qj4Var3 = (qj4) rj4Var.I0.get(i17);
                    if (qj4Var3 != null && qj4Var3 != qj4Var && qj4Var3.e == qj4Var.e && qj4Var3.c == qj4Var.c) {
                        mk4.d("received new chunk faster than cancelled one! received=" + qj4Var.a + " cancelled=" + qj4Var3.a);
                        rj4Var.I0.remove(i17);
                        i17 += -1;
                    }
                    i17++;
                }
                if (a41.a) {
                    StringBuilder sb = new StringBuilder("debug_loading: ");
                    sb.append(rj4Var.M0.getName());
                    sb.append(" time=");
                    sb.append(System.currentTimeMillis() - qj4Var.b);
                    sb.append(" dcId=");
                    sb.append(i14);
                    sb.append(" cdn=");
                    sb.append(rj4Var.v0);
                    sb.append(" conType=");
                    sb.append(i15);
                    sb.append(" reqId");
                    w50.q(qj4Var.a, sb);
                }
                if (qj4Var == rj4Var.g0) {
                    g19.r(rj4Var.g0.e, new StringBuilder("frame get request completed "));
                    rj4Var.g0 = null;
                }
                if (tL_error != null) {
                    Runnable runnable = qj4Var.l;
                    if (runnable != null) {
                        runnable.run();
                    }
                    if (tL_error.code == -2000) {
                        rj4Var.H0.remove(qj4Var);
                        long j = rj4Var.R;
                        long j2 = qj4Var.c;
                        rj4Var.R = j - j2;
                        ArrayList arrayList5 = rj4Var.P;
                        long j3 = qj4Var.e;
                        rj4.l(j3, j2 + j3, arrayList5);
                        return;
                    } else if (jl4.r(tL_error.text)) {
                        rj4Var.n(qj4Var);
                        return;
                    } else if ((tLMethod instanceof kjd) && tL_error.text.equals("FILE_TOKEN_INVALID")) {
                        rj4Var.v0 = false;
                        rj4Var.c(qj4Var, false, false);
                        rj4Var.q(i15);
                        return;
                    }
                }
                if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                    TLRPC.TL_upload_fileCdnRedirect tL_upload_fileCdnRedirect = (TLRPC.TL_upload_fileCdnRedirect) tLObject;
                    if (!tL_upload_fileCdnRedirect.file_hashes.isEmpty()) {
                        if (rj4Var.r0 == null) {
                            rj4Var.r0 = new HashMap();
                        }
                        for (int i18 = 0; i18 < tL_upload_fileCdnRedirect.file_hashes.size(); i18++) {
                            TLRPC.TL_fileHash tL_fileHash = tL_upload_fileCdnRedirect.file_hashes.get(i18);
                            rj4Var.r0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    byte[] bArr2 = tL_upload_fileCdnRedirect.encryption_iv;
                    if (bArr2 != null && (bArr = tL_upload_fileCdnRedirect.encryption_key) != null && bArr2.length == 16 && bArr.length == 32) {
                        rj4Var.v0 = true;
                        if (rj4Var.Q == null) {
                            ArrayList arrayList6 = new ArrayList();
                            rj4Var.Q = arrayList6;
                            arrayList6.add(new pj4(0L, rj4Var.r));
                        }
                        rj4Var.z0 = tL_upload_fileCdnRedirect.dc_id;
                        rj4Var.w0 = tL_upload_fileCdnRedirect.encryption_iv;
                        rj4Var.x0 = tL_upload_fileCdnRedirect.encryption_key;
                        rj4Var.y0 = tL_upload_fileCdnRedirect.file_token;
                        rj4Var.c(qj4Var, false, false);
                        rj4Var.q(i15);
                        return;
                    }
                    Runnable runnable2 = qj4Var.l;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                    tL_error2.text = "bad redirect response";
                    tL_error2.code = 400;
                    rj4Var.k(qj4Var, tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_upload_cdnFileReuploadNeeded) {
                    if (!rj4Var.A0) {
                        rj4Var.c(qj4Var, false, false);
                        rj4Var.A0 = true;
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.file_token = rj4Var.y0;
                        tLMethod2.request_token = ((TLRPC.TL_upload_cdnFileReuploadNeeded) tLObject).request_token;
                        ConnectionsManager.getInstance(rj4Var.S).sendRequest(tLMethod2, new wo7(rj4Var, i15, qj4Var, (byte) 6), null, null, 0, rj4Var.U, 1, true);
                        return;
                    }
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_upload_file) {
                        qj4Var.f = (TLRPC.TL_upload_file) tLObject;
                    } else if (tLObject instanceof TLRPC.TL_upload_webFile) {
                        TLRPC.TL_upload_webFile tL_upload_webFile = (TLRPC.TL_upload_webFile) tLObject;
                        qj4Var.g = tL_upload_webFile;
                        if (rj4Var.c0 == 0 && (i = tL_upload_webFile.size) != 0) {
                            rj4Var.c0 = i;
                        }
                    } else {
                        qj4Var.h = (TLRPC.TL_upload_cdnFile) tLObject;
                    }
                    if (tLObject != null) {
                        int i19 = rj4Var.c1;
                        if (i19 == 50331648) {
                            ilb.c(rj4Var.S).f(tLObject.networkType, 3, tLObject.getObjectSize() + 4);
                        } else if (i19 == 33554432) {
                            ilb.c(rj4Var.S).f(tLObject.networkType, 2, tLObject.getObjectSize() + 4);
                        } else if (i19 == 16777216) {
                            ilb.c(rj4Var.S).f(tLObject.networkType, 4, tLObject.getObjectSize() + 4);
                        } else if (i19 == 67108864) {
                            String str3 = rj4Var.Q0;
                            if (str3 != null && (str3.toLowerCase().endsWith("mp3") || rj4Var.Q0.toLowerCase().endsWith("m4a"))) {
                                ilb.c(rj4Var.S).f(tLObject.networkType, 7, tLObject.getObjectSize() + 4);
                            } else {
                                ilb.c(rj4Var.S).f(tLObject.networkType, 5, tLObject.getObjectSize() + 4);
                            }
                        }
                    }
                    if (tL_error == null && tLObject != null) {
                        int objectSize = tLObject.getObjectSize();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = rj4Var.h1;
                        if (j4 != 0 && elapsedRealtime - rj4Var.i1 <= 2000) {
                            long j5 = rj4Var.j1 + objectSize;
                            rj4Var.j1 = j5;
                            int i20 = rj4Var.k1 + 1;
                            rj4Var.k1 = i20;
                            if (i20 >= 2 && j5 >= 131072) {
                                long j6 = elapsedRealtime - j4;
                                if (j6 >= 500) {
                                    long j7 = j5 << 3;
                                    synchronized (gx3.class) {
                                        if (j7 > 0 && j6 > 0) {
                                            double d = (j7 * 1000.0d) / j6;
                                            long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                            long j8 = gx3.b;
                                            if (j8 != 0 && elapsedRealtime2 - j8 <= 60000) {
                                                d = (d * 0.3d) + (gx3.a * 0.7d);
                                            }
                                            gx3.a = d;
                                            gx3.b = elapsedRealtime2;
                                        }
                                    }
                                    rj4Var.h1 = elapsedRealtime;
                                    rj4Var.j1 = 0L;
                                    rj4Var.k1 = 0;
                                }
                            }
                        } else {
                            rj4Var.h1 = elapsedRealtime;
                            rj4Var.j1 = 0L;
                            rj4Var.k1 = 0;
                        }
                        rj4Var.i1 = elapsedRealtime;
                    }
                    rj4Var.k(qj4Var, tL_error);
                    Runnable runnable3 = qj4Var.l;
                    if (runnable3 != null) {
                        runnable3.run();
                        return;
                    }
                    return;
                }
            default:
                an.h3(new b21((String) this.c, (Runnable[]) this.b, this.d, (String) this.f, tLObject, this.e, (byte) 4));
                return;
        }
    }

    public mr3(Object obj, Object obj2, int i, int i2, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = i;
        this.e = i2;
        this.f = tLMethod;
    }
}
