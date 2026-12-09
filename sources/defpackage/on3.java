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
public final class on3 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final int e;
    public final TLObject f;

    public on3(Object obj, Object obj2, int i, int i2, TLObject tLObject, byte b) {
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
                zn3 zn3Var = (zn3) this.b;
                String str = (String) this.c;
                int i2 = this.d;
                int i3 = this.e;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) this.f;
                ArrayList arrayList = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    wn6 wn6Var = new wn6();
                    wn6 wn6Var2 = new wn6();
                    for (int i4 = 0; i4 < messages_messages.chats.size(); i4++) {
                        TLRPC.Chat chat = messages_messages.chats.get(i4);
                        wn6Var.k(chat.id, chat);
                    }
                    for (int i5 = 0; i5 < messages_messages.users.size(); i5++) {
                        TLRPC.User user = messages_messages.users.get(i5);
                        wn6Var2.k(user.id, user);
                    }
                    for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                        pa7 pa7Var = new pa7(zn3Var.t0, messages_messages.messages.get(i6), wn6Var2, wn6Var, false, true);
                        arrayList.add(pa7Var);
                        pa7Var.L5(str, true);
                    }
                }
                bm.f3(new pn3(zn3Var, i2, i3, tL_error, str, tLObject, tL_messages_search, arrayList, (byte) 0));
                return;
            case 1:
                boolean z2 = true;
                zn3 zn3Var2 = (zn3) this.b;
                String str2 = (String) this.c;
                int i7 = this.d;
                int i8 = this.e;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) this.f;
                int i9 = zn3Var2.t0;
                ArrayList arrayList2 = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                    wn6 wn6Var3 = new wn6();
                    wn6 wn6Var4 = new wn6();
                    int i10 = 0;
                    while (i10 < messages_messages2.chats.size()) {
                        TLRPC.Chat chat2 = messages_messages2.chats.get(i10);
                        wn6Var3.k(chat2.id, chat2);
                        i10++;
                        arrayList2 = arrayList2;
                    }
                    ArrayList arrayList3 = arrayList2;
                    for (int i11 = 0; i11 < messages_messages2.users.size(); i11++) {
                        TLRPC.User user2 = messages_messages2.users.get(i11);
                        wn6Var4.k(user2.id, user2);
                    }
                    int i12 = 0;
                    while (i12 < messages_messages2.messages.size()) {
                        wn6 wn6Var5 = wn6Var3;
                        wn6 wn6Var6 = wn6Var4;
                        pa7 pa7Var2 = new pa7(zn3Var2.t0, messages_messages2.messages.get(i12), wn6Var6, wn6Var5, false, true);
                        arrayList3.add(pa7Var2);
                        pa7Var2.L5(str2, z2);
                        i12++;
                        wn6Var4 = wn6Var6;
                        wn6Var3 = wn6Var5;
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
                        long B0 = pa7.B0(message);
                        if (message.out) {
                            concurrentHashMap = xi7.s1(i9).S;
                        } else {
                            concurrentHashMap = xi7.s1(i9).R;
                        }
                        TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = tL_messages_searchGlobal;
                        if (((Integer) concurrentHashMap.get(Long.valueOf(B0))) == null) {
                            hashSet.add(new Pair(Boolean.valueOf(message.out), Long.valueOf(B0)));
                        }
                        i13++;
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                }
                pn3 pn3Var = new pn3(zn3Var2, i7, i8, tL_error, str2, tLObject, tL_messages_searchGlobal, arrayList2, (byte) 1);
                if (hashSet.isEmpty()) {
                    bm.f3(pn3Var);
                    return;
                } else {
                    ml7.a0(i9).a.b(new nx2(zn3Var2, hashSet, pn3Var, (byte) 7));
                    return;
                }
            default:
                re4 re4Var = (re4) this.b;
                qe4 qe4Var = (qe4) this.c;
                int i14 = this.d;
                int i15 = this.e;
                TLObject tLObject2 = this.f;
                if (qe4Var.k) {
                    mf4.d("received chunk but definitely cancelled offset=" + qe4Var.e + " size=" + qe4Var.c + " token=" + qe4Var.a);
                    return;
                }
                if (qe4Var.j) {
                    mf4.d("received cancelled chunk after cancelRequests! offset=" + qe4Var.e + " size=" + qe4Var.c + " token=" + qe4Var.a);
                }
                if (!re4Var.G0.contains(qe4Var)) {
                    if (re4Var.H0.contains(qe4Var)) {
                        int i16 = 0;
                        boolean z3 = false;
                        while (i16 < re4Var.G0.size()) {
                            qe4 qe4Var2 = (qe4) re4Var.G0.get(i16);
                            if (qe4Var2 != null && qe4Var2 != qe4Var) {
                                z = z3;
                                if (qe4Var2.e == qe4Var.e && qe4Var2.c == qe4Var.c) {
                                    mf4.d("received cancelled chunk faster than new one! received=" + qe4Var.a + " new=" + qe4Var2.a);
                                    ArrayList arrayList4 = re4Var.G0;
                                    if (!z) {
                                        arrayList4.set(i16, qe4Var);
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
                while (i17 < re4Var.H0.size()) {
                    qe4 qe4Var3 = (qe4) re4Var.H0.get(i17);
                    if (qe4Var3 != null && qe4Var3 != qe4Var && qe4Var3.e == qe4Var.e && qe4Var3.c == qe4Var.c) {
                        mf4.d("received new chunk faster than cancelled one! received=" + qe4Var.a + " cancelled=" + qe4Var3.a);
                        re4Var.H0.remove(i17);
                        i17 += -1;
                    }
                    i17++;
                }
                if (o21.a) {
                    StringBuilder sb = new StringBuilder("debug_loading: ");
                    sb.append(re4Var.L0.getName());
                    sb.append(" time=");
                    sb.append(System.currentTimeMillis() - qe4Var.b);
                    sb.append(" dcId=");
                    sb.append(i14);
                    sb.append(" cdn=");
                    sb.append(re4Var.u0);
                    sb.append(" conType=");
                    sb.append(i15);
                    sb.append(" reqId");
                    k10.q(qe4Var.a, sb);
                }
                if (qe4Var == re4Var.f0) {
                    js8.q(re4Var.f0.e, new StringBuilder("frame get request completed "));
                    re4Var.f0 = null;
                }
                if (tL_error != null) {
                    Runnable runnable = qe4Var.l;
                    if (runnable != null) {
                        runnable.run();
                    }
                    if (tL_error.code == -2000) {
                        re4Var.G0.remove(qe4Var);
                        long j = re4Var.Q;
                        long j2 = qe4Var.c;
                        re4Var.Q = j - j2;
                        ArrayList arrayList5 = re4Var.O;
                        long j3 = qe4Var.e;
                        re4.l(j3, j2 + j3, arrayList5);
                        return;
                    } else if (ig4.r(tL_error.text)) {
                        re4Var.n(qe4Var);
                        return;
                    } else if ((tLObject2 instanceof TLRPC.TL_upload_getCdnFile) && tL_error.text.equals("FILE_TOKEN_INVALID")) {
                        re4Var.u0 = false;
                        re4Var.c(qe4Var, false, false);
                        re4Var.q(i15);
                        return;
                    }
                }
                if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                    TLRPC.TL_upload_fileCdnRedirect tL_upload_fileCdnRedirect = (TLRPC.TL_upload_fileCdnRedirect) tLObject;
                    if (!tL_upload_fileCdnRedirect.file_hashes.isEmpty()) {
                        if (re4Var.q0 == null) {
                            re4Var.q0 = new HashMap();
                        }
                        for (int i18 = 0; i18 < tL_upload_fileCdnRedirect.file_hashes.size(); i18++) {
                            TLRPC.TL_fileHash tL_fileHash = tL_upload_fileCdnRedirect.file_hashes.get(i18);
                            re4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    byte[] bArr2 = tL_upload_fileCdnRedirect.encryption_iv;
                    if (bArr2 != null && (bArr = tL_upload_fileCdnRedirect.encryption_key) != null && bArr2.length == 16 && bArr.length == 32) {
                        re4Var.u0 = true;
                        if (re4Var.P == null) {
                            ArrayList arrayList6 = new ArrayList();
                            re4Var.P = arrayList6;
                            arrayList6.add(new pe4(0L, re4Var.q));
                        }
                        re4Var.y0 = tL_upload_fileCdnRedirect.dc_id;
                        re4Var.v0 = tL_upload_fileCdnRedirect.encryption_iv;
                        re4Var.w0 = tL_upload_fileCdnRedirect.encryption_key;
                        re4Var.x0 = tL_upload_fileCdnRedirect.file_token;
                        re4Var.c(qe4Var, false, false);
                        re4Var.q(i15);
                        return;
                    }
                    Runnable runnable2 = qe4Var.l;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                    tL_error2.text = "bad redirect response";
                    tL_error2.code = 400;
                    re4Var.k(qe4Var, tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_upload_cdnFileReuploadNeeded) {
                    if (!re4Var.z0) {
                        re4Var.c(qe4Var, false, false);
                        re4Var.z0 = true;
                        TLRPC.TL_upload_reuploadCdnFile tL_upload_reuploadCdnFile = new TLRPC.TL_upload_reuploadCdnFile();
                        tL_upload_reuploadCdnFile.file_token = re4Var.x0;
                        tL_upload_reuploadCdnFile.request_token = ((TLRPC.TL_upload_cdnFileReuploadNeeded) tLObject).request_token;
                        ConnectionsManager.getInstance(re4Var.R).sendRequest(tL_upload_reuploadCdnFile, new jh7(re4Var, i15, qe4Var, (byte) 6), null, null, 0, re4Var.T, 1, true);
                        return;
                    }
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_upload_file) {
                        qe4Var.f = (TLRPC.TL_upload_file) tLObject;
                    } else if (tLObject instanceof TLRPC.TL_upload_webFile) {
                        TLRPC.TL_upload_webFile tL_upload_webFile = (TLRPC.TL_upload_webFile) tLObject;
                        qe4Var.g = tL_upload_webFile;
                        if (re4Var.b0 == 0 && (i = tL_upload_webFile.size) != 0) {
                            re4Var.b0 = i;
                        }
                    } else {
                        qe4Var.h = (TLRPC.TL_upload_cdnFile) tLObject;
                    }
                    if (tLObject != null) {
                        int i19 = re4Var.b1;
                        if (i19 == 50331648) {
                            lab.c(re4Var.R).f(tLObject.networkType, 3, tLObject.getObjectSize() + 4);
                        } else if (i19 == 33554432) {
                            lab.c(re4Var.R).f(tLObject.networkType, 2, tLObject.getObjectSize() + 4);
                        } else if (i19 == 16777216) {
                            lab.c(re4Var.R).f(tLObject.networkType, 4, tLObject.getObjectSize() + 4);
                        } else if (i19 == 67108864) {
                            String str3 = re4Var.P0;
                            if (str3 != null && (str3.toLowerCase().endsWith("mp3") || re4Var.P0.toLowerCase().endsWith("m4a"))) {
                                lab.c(re4Var.R).f(tLObject.networkType, 7, tLObject.getObjectSize() + 4);
                            } else {
                                lab.c(re4Var.R).f(tLObject.networkType, 5, tLObject.getObjectSize() + 4);
                            }
                        }
                    }
                    if (tL_error == null && tLObject != null) {
                        int objectSize = tLObject.getObjectSize();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = re4Var.g1;
                        if (j4 != 0 && elapsedRealtime - re4Var.h1 <= 2000) {
                            long j5 = re4Var.i1 + objectSize;
                            re4Var.i1 = j5;
                            int i20 = re4Var.j1 + 1;
                            re4Var.j1 = i20;
                            if (i20 >= 2 && j5 >= 131072) {
                                long j6 = elapsedRealtime - j4;
                                if (j6 >= 500) {
                                    long j7 = j5 << 3;
                                    synchronized (at3.class) {
                                        if (j7 > 0 && j6 > 0) {
                                            double d = (j7 * 1000.0d) / j6;
                                            long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                            long j8 = at3.b;
                                            if (j8 != 0 && elapsedRealtime2 - j8 <= 60000) {
                                                d = (d * 0.3d) + (at3.a * 0.7d);
                                            }
                                            at3.a = d;
                                            at3.b = elapsedRealtime2;
                                        }
                                    }
                                    re4Var.g1 = elapsedRealtime;
                                    re4Var.i1 = 0L;
                                    re4Var.j1 = 0;
                                }
                            }
                        } else {
                            re4Var.g1 = elapsedRealtime;
                            re4Var.i1 = 0L;
                            re4Var.j1 = 0;
                        }
                        re4Var.h1 = elapsedRealtime;
                    }
                    re4Var.k(qe4Var, tL_error);
                    Runnable runnable3 = qe4Var.l;
                    if (runnable3 != null) {
                        runnable3.run();
                        return;
                    }
                    return;
                }
        }
    }
}
