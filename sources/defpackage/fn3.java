package defpackage;

import android.os.SystemClock;
import android.util.Pair;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fn3 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final int e;
    public final TLObject f;

    public fn3(Object obj, Object obj2, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ConcurrentHashMap concurrentHashMap;
        int i;
        byte[] bArr;
        boolean z;
        switch (this.a) {
            case 0:
                qn3 qn3Var = (qn3) this.b;
                String str = (String) this.c;
                int i2 = this.d;
                int i3 = this.e;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) this.f;
                ArrayList arrayList = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    zl6 zl6Var = new zl6();
                    zl6 zl6Var2 = new zl6();
                    for (int i4 = 0; i4 < messages_messages.chats.size(); i4++) {
                        TLRPC.Chat chat = messages_messages.chats.get(i4);
                        zl6Var.k(chat.id, chat);
                    }
                    for (int i5 = 0; i5 < messages_messages.users.size(); i5++) {
                        TLRPC.User user = messages_messages.users.get(i5);
                        zl6Var2.k(user.id, user);
                    }
                    for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                        s87 s87Var = new s87(qn3Var.t0, messages_messages.messages.get(i6), zl6Var2, zl6Var, false, true);
                        arrayList.add(s87Var);
                        s87Var.K5(str, true);
                    }
                }
                ol.d3(new gn3(qn3Var, i2, i3, tL_error, str, tLObject, tL_messages_search, arrayList, (byte) 0));
                return;
            case 1:
                boolean z2 = true;
                qn3 qn3Var2 = (qn3) this.b;
                String str2 = (String) this.c;
                int i7 = this.d;
                int i8 = this.e;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) this.f;
                int i9 = qn3Var2.t0;
                ArrayList arrayList2 = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                    zl6 zl6Var3 = new zl6();
                    zl6 zl6Var4 = new zl6();
                    int i10 = 0;
                    while (i10 < messages_messages2.chats.size()) {
                        TLRPC.Chat chat2 = messages_messages2.chats.get(i10);
                        zl6Var3.k(chat2.id, chat2);
                        i10++;
                        arrayList2 = arrayList2;
                    }
                    ArrayList arrayList3 = arrayList2;
                    for (int i11 = 0; i11 < messages_messages2.users.size(); i11++) {
                        TLRPC.User user2 = messages_messages2.users.get(i11);
                        zl6Var4.k(user2.id, user2);
                    }
                    int i12 = 0;
                    while (i12 < messages_messages2.messages.size()) {
                        zl6 zl6Var5 = zl6Var3;
                        zl6 zl6Var6 = zl6Var4;
                        s87 s87Var2 = new s87(qn3Var2.t0, messages_messages2.messages.get(i12), zl6Var6, zl6Var5, false, true);
                        arrayList3.add(s87Var2);
                        s87Var2.K5(str2, z2);
                        i12++;
                        zl6Var4 = zl6Var6;
                        zl6Var3 = zl6Var5;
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
                        long B0 = s87.B0(message);
                        if (message.out) {
                            concurrentHashMap = yg7.s1(i9).Q;
                        } else {
                            concurrentHashMap = yg7.s1(i9).P;
                        }
                        TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = tL_messages_searchGlobal;
                        if (((Integer) concurrentHashMap.get(Long.valueOf(B0))) == null) {
                            hashSet.add(new Pair(Boolean.valueOf(message.out), Long.valueOf(B0)));
                        }
                        i13++;
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                }
                gn3 gn3Var = new gn3(qn3Var2, i7, i8, tL_error, str2, tLObject, tL_messages_searchGlobal, arrayList2, (byte) 1);
                if (hashSet.isEmpty()) {
                    ol.d3(gn3Var);
                    return;
                } else {
                    oj7.a0(i9).a.c(new dx2(qn3Var2, hashSet, gn3Var, (byte) 7));
                    return;
                }
            default:
                zd4 zd4Var = (zd4) this.b;
                yd4 yd4Var = (yd4) this.c;
                int i14 = this.d;
                int i15 = this.e;
                TLObject tLObject2 = this.f;
                if (yd4Var.k) {
                    ue4.d("received chunk but definitely cancelled offset=" + yd4Var.e + " size=" + yd4Var.c + " token=" + yd4Var.a);
                    return;
                }
                if (yd4Var.j) {
                    ue4.d("received cancelled chunk after cancelRequests! offset=" + yd4Var.e + " size=" + yd4Var.c + " token=" + yd4Var.a);
                }
                if (!zd4Var.G0.contains(yd4Var)) {
                    if (zd4Var.H0.contains(yd4Var)) {
                        int i16 = 0;
                        boolean z3 = false;
                        while (i16 < zd4Var.G0.size()) {
                            yd4 yd4Var2 = (yd4) zd4Var.G0.get(i16);
                            if (yd4Var2 != null && yd4Var2 != yd4Var) {
                                z = z3;
                                if (yd4Var2.e == yd4Var.e && yd4Var2.c == yd4Var.c) {
                                    ue4.d("received cancelled chunk faster than new one! received=" + yd4Var.a + " new=" + yd4Var2.a);
                                    ArrayList arrayList4 = zd4Var.G0;
                                    if (!z) {
                                        arrayList4.set(i16, yd4Var);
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
                while (i17 < zd4Var.H0.size()) {
                    yd4 yd4Var3 = (yd4) zd4Var.H0.get(i17);
                    if (yd4Var3 != null && yd4Var3 != yd4Var && yd4Var3.e == yd4Var.e && yd4Var3.c == yd4Var.c) {
                        ue4.d("received new chunk faster than cancelled one! received=" + yd4Var.a + " cancelled=" + yd4Var3.a);
                        zd4Var.H0.remove(i17);
                        i17 += -1;
                    }
                    i17++;
                }
                if (d21.a) {
                    StringBuilder sb = new StringBuilder("debug_loading: ");
                    sb.append(zd4Var.L0.getName());
                    sb.append(" time=");
                    sb.append(System.currentTimeMillis() - yd4Var.b);
                    sb.append(" dcId=");
                    sb.append(i14);
                    sb.append(" cdn=");
                    sb.append(zd4Var.u0);
                    sb.append(" conType=");
                    sb.append(i15);
                    sb.append(" reqId");
                    z00.q(yd4Var.a, sb);
                }
                if (yd4Var == zd4Var.f0) {
                    np8.q(zd4Var.f0.e, new StringBuilder("frame get request completed "));
                    zd4Var.f0 = null;
                }
                if (tL_error != null) {
                    Runnable runnable = yd4Var.l;
                    if (runnable != null) {
                        runnable.run();
                    }
                    if (tL_error.code == -2000) {
                        zd4Var.G0.remove(yd4Var);
                        long j = zd4Var.Q;
                        long j2 = yd4Var.c;
                        zd4Var.Q = j - j2;
                        ArrayList arrayList5 = zd4Var.O;
                        long j3 = yd4Var.e;
                        zd4.l(j3, j2 + j3, arrayList5);
                        return;
                    } else if (pf4.r(tL_error.text)) {
                        zd4Var.n(yd4Var);
                        return;
                    } else if ((tLObject2 instanceof TLRPC.TL_upload_getCdnFile) && tL_error.text.equals("FILE_TOKEN_INVALID")) {
                        zd4Var.u0 = false;
                        zd4Var.c(yd4Var, false, false);
                        zd4Var.q(i15);
                        return;
                    }
                }
                if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                    TLRPC.TL_upload_fileCdnRedirect tL_upload_fileCdnRedirect = (TLRPC.TL_upload_fileCdnRedirect) tLObject;
                    if (!tL_upload_fileCdnRedirect.file_hashes.isEmpty()) {
                        if (zd4Var.q0 == null) {
                            zd4Var.q0 = new HashMap();
                        }
                        for (int i18 = 0; i18 < tL_upload_fileCdnRedirect.file_hashes.size(); i18++) {
                            TLRPC.TL_fileHash tL_fileHash = tL_upload_fileCdnRedirect.file_hashes.get(i18);
                            zd4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    byte[] bArr2 = tL_upload_fileCdnRedirect.encryption_iv;
                    if (bArr2 != null && (bArr = tL_upload_fileCdnRedirect.encryption_key) != null && bArr2.length == 16 && bArr.length == 32) {
                        zd4Var.u0 = true;
                        if (zd4Var.P == null) {
                            ArrayList arrayList6 = new ArrayList();
                            zd4Var.P = arrayList6;
                            arrayList6.add(new xd4(0L, zd4Var.q));
                        }
                        zd4Var.y0 = tL_upload_fileCdnRedirect.dc_id;
                        zd4Var.v0 = tL_upload_fileCdnRedirect.encryption_iv;
                        zd4Var.w0 = tL_upload_fileCdnRedirect.encryption_key;
                        zd4Var.x0 = tL_upload_fileCdnRedirect.file_token;
                        zd4Var.c(yd4Var, false, false);
                        zd4Var.q(i15);
                        return;
                    }
                    Runnable runnable2 = yd4Var.l;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                    tL_error2.text = "bad redirect response";
                    tL_error2.code = 400;
                    zd4Var.k(yd4Var, tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_upload_cdnFileReuploadNeeded) {
                    if (!zd4Var.z0) {
                        zd4Var.c(yd4Var, false, false);
                        zd4Var.z0 = true;
                        TLRPC.TL_upload_reuploadCdnFile tL_upload_reuploadCdnFile = new TLRPC.TL_upload_reuploadCdnFile();
                        tL_upload_reuploadCdnFile.file_token = zd4Var.x0;
                        tL_upload_reuploadCdnFile.request_token = ((TLRPC.TL_upload_cdnFileReuploadNeeded) tLObject).request_token;
                        ConnectionsManager.getInstance(zd4Var.R).sendRequest(tL_upload_reuploadCdnFile, new kf7(zd4Var, i15, yd4Var, (byte) 6), null, null, 0, zd4Var.T, 1, true);
                        return;
                    }
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_upload_file) {
                        yd4Var.f = (TLRPC.TL_upload_file) tLObject;
                    } else if (tLObject instanceof TLRPC.TL_upload_webFile) {
                        TLRPC.TL_upload_webFile tL_upload_webFile = (TLRPC.TL_upload_webFile) tLObject;
                        yd4Var.g = tL_upload_webFile;
                        if (zd4Var.b0 == 0 && (i = tL_upload_webFile.size) != 0) {
                            zd4Var.b0 = i;
                        }
                    } else {
                        yd4Var.h = (TLRPC.TL_upload_cdnFile) tLObject;
                    }
                    if (tLObject != null) {
                        int i19 = zd4Var.b1;
                        if (i19 == 50331648) {
                            s7b.c(zd4Var.R).f(tLObject.networkType, 3, tLObject.getObjectSize() + 4);
                        } else if (i19 == 33554432) {
                            s7b.c(zd4Var.R).f(tLObject.networkType, 2, tLObject.getObjectSize() + 4);
                        } else if (i19 == 16777216) {
                            s7b.c(zd4Var.R).f(tLObject.networkType, 4, tLObject.getObjectSize() + 4);
                        } else if (i19 == 67108864) {
                            String str3 = zd4Var.P0;
                            if (str3 != null && (str3.toLowerCase().endsWith("mp3") || zd4Var.P0.toLowerCase().endsWith("m4a"))) {
                                s7b.c(zd4Var.R).f(tLObject.networkType, 7, tLObject.getObjectSize() + 4);
                            } else {
                                s7b.c(zd4Var.R).f(tLObject.networkType, 5, tLObject.getObjectSize() + 4);
                            }
                        }
                    }
                    if (tL_error == null && tLObject != null) {
                        int objectSize = tLObject.getObjectSize();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = zd4Var.g1;
                        if (j4 != 0 && elapsedRealtime - zd4Var.h1 <= 2000) {
                            long j5 = zd4Var.i1 + objectSize;
                            zd4Var.i1 = j5;
                            int i20 = zd4Var.j1 + 1;
                            zd4Var.j1 = i20;
                            if (i20 >= 2 && j5 >= 131072) {
                                long j6 = elapsedRealtime - j4;
                                if (j6 >= 500) {
                                    long j7 = j5 << 3;
                                    synchronized (qs3.class) {
                                        if (j7 > 0 && j6 > 0) {
                                            double d = (j7 * 1000.0d) / j6;
                                            long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                            long j8 = qs3.b;
                                            if (j8 != 0 && elapsedRealtime2 - j8 <= 60000) {
                                                d = (d * 0.3d) + (qs3.a * 0.7d);
                                            }
                                            qs3.a = d;
                                            qs3.b = elapsedRealtime2;
                                        }
                                    }
                                    zd4Var.g1 = elapsedRealtime;
                                    zd4Var.i1 = 0L;
                                    zd4Var.j1 = 0;
                                }
                            }
                        } else {
                            zd4Var.g1 = elapsedRealtime;
                            zd4Var.i1 = 0L;
                            zd4Var.j1 = 0;
                        }
                        zd4Var.h1 = elapsedRealtime;
                    }
                    zd4Var.k(yd4Var, tL_error);
                    Runnable runnable3 = yd4Var.l;
                    if (runnable3 != null) {
                        runnable3.run();
                        return;
                    }
                    return;
                }
        }
    }
}
