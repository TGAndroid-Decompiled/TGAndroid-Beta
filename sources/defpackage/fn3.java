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
                    lm6 lm6Var = new lm6();
                    lm6 lm6Var2 = new lm6();
                    for (int i4 = 0; i4 < messages_messages.chats.size(); i4++) {
                        TLRPC.Chat chat = messages_messages.chats.get(i4);
                        lm6Var.k(chat.id, chat);
                    }
                    for (int i5 = 0; i5 < messages_messages.users.size(); i5++) {
                        TLRPC.User user = messages_messages.users.get(i5);
                        lm6Var2.k(user.id, user);
                    }
                    for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                        e97 e97Var = new e97(qn3Var.t0, messages_messages.messages.get(i6), lm6Var2, lm6Var, false, true);
                        arrayList.add(e97Var);
                        e97Var.L5(str, true);
                    }
                }
                pl.e3(new gn3(qn3Var, i2, i3, tL_error, str, tLObject, tL_messages_search, arrayList, (byte) 0));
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
                    lm6 lm6Var3 = new lm6();
                    lm6 lm6Var4 = new lm6();
                    int i10 = 0;
                    while (i10 < messages_messages2.chats.size()) {
                        TLRPC.Chat chat2 = messages_messages2.chats.get(i10);
                        lm6Var3.k(chat2.id, chat2);
                        i10++;
                        arrayList2 = arrayList2;
                    }
                    ArrayList arrayList3 = arrayList2;
                    for (int i11 = 0; i11 < messages_messages2.users.size(); i11++) {
                        TLRPC.User user2 = messages_messages2.users.get(i11);
                        lm6Var4.k(user2.id, user2);
                    }
                    int i12 = 0;
                    while (i12 < messages_messages2.messages.size()) {
                        lm6 lm6Var5 = lm6Var3;
                        lm6 lm6Var6 = lm6Var4;
                        e97 e97Var2 = new e97(qn3Var2.t0, messages_messages2.messages.get(i12), lm6Var6, lm6Var5, false, true);
                        arrayList3.add(e97Var2);
                        e97Var2.L5(str2, z2);
                        i12++;
                        lm6Var4 = lm6Var6;
                        lm6Var3 = lm6Var5;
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
                        long B0 = e97.B0(message);
                        if (message.out) {
                            concurrentHashMap = kh7.s1(i9).S;
                        } else {
                            concurrentHashMap = kh7.s1(i9).R;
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
                    pl.e3(gn3Var);
                    return;
                } else {
                    ak7.a0(i9).a.b(new dx2(qn3Var2, hashSet, gn3Var, (byte) 7));
                    return;
                }
            default:
                je4 je4Var = (je4) this.b;
                ie4 ie4Var = (ie4) this.c;
                int i14 = this.d;
                int i15 = this.e;
                TLObject tLObject2 = this.f;
                if (ie4Var.k) {
                    ef4.d("received chunk but definitely cancelled offset=" + ie4Var.e + " size=" + ie4Var.c + " token=" + ie4Var.a);
                    return;
                }
                if (ie4Var.j) {
                    ef4.d("received cancelled chunk after cancelRequests! offset=" + ie4Var.e + " size=" + ie4Var.c + " token=" + ie4Var.a);
                }
                if (!je4Var.G0.contains(ie4Var)) {
                    if (je4Var.H0.contains(ie4Var)) {
                        int i16 = 0;
                        boolean z3 = false;
                        while (i16 < je4Var.G0.size()) {
                            ie4 ie4Var2 = (ie4) je4Var.G0.get(i16);
                            if (ie4Var2 != null && ie4Var2 != ie4Var) {
                                z = z3;
                                if (ie4Var2.e == ie4Var.e && ie4Var2.c == ie4Var.c) {
                                    ef4.d("received cancelled chunk faster than new one! received=" + ie4Var.a + " new=" + ie4Var2.a);
                                    ArrayList arrayList4 = je4Var.G0;
                                    if (!z) {
                                        arrayList4.set(i16, ie4Var);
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
                while (i17 < je4Var.H0.size()) {
                    ie4 ie4Var3 = (ie4) je4Var.H0.get(i17);
                    if (ie4Var3 != null && ie4Var3 != ie4Var && ie4Var3.e == ie4Var.e && ie4Var3.c == ie4Var.c) {
                        ef4.d("received new chunk faster than cancelled one! received=" + ie4Var.a + " cancelled=" + ie4Var3.a);
                        je4Var.H0.remove(i17);
                        i17 += -1;
                    }
                    i17++;
                }
                if (e21.a) {
                    StringBuilder sb = new StringBuilder("debug_loading: ");
                    sb.append(je4Var.L0.getName());
                    sb.append(" time=");
                    sb.append(System.currentTimeMillis() - ie4Var.b);
                    sb.append(" dcId=");
                    sb.append(i14);
                    sb.append(" cdn=");
                    sb.append(je4Var.u0);
                    sb.append(" conType=");
                    sb.append(i15);
                    sb.append(" reqId");
                    a10.q(ie4Var.a, sb);
                }
                if (ie4Var == je4Var.f0) {
                    xq8.q(je4Var.f0.e, new StringBuilder("frame get request completed "));
                    je4Var.f0 = null;
                }
                if (tL_error != null) {
                    Runnable runnable = ie4Var.l;
                    if (runnable != null) {
                        runnable.run();
                    }
                    if (tL_error.code == -2000) {
                        je4Var.G0.remove(ie4Var);
                        long j = je4Var.Q;
                        long j2 = ie4Var.c;
                        je4Var.Q = j - j2;
                        ArrayList arrayList5 = je4Var.O;
                        long j3 = ie4Var.e;
                        je4.l(j3, j2 + j3, arrayList5);
                        return;
                    } else if (ag4.r(tL_error.text)) {
                        je4Var.n(ie4Var);
                        return;
                    } else if ((tLObject2 instanceof TLRPC.TL_upload_getCdnFile) && tL_error.text.equals("FILE_TOKEN_INVALID")) {
                        je4Var.u0 = false;
                        je4Var.c(ie4Var, false, false);
                        je4Var.q(i15);
                        return;
                    }
                }
                if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                    TLRPC.TL_upload_fileCdnRedirect tL_upload_fileCdnRedirect = (TLRPC.TL_upload_fileCdnRedirect) tLObject;
                    if (!tL_upload_fileCdnRedirect.file_hashes.isEmpty()) {
                        if (je4Var.q0 == null) {
                            je4Var.q0 = new HashMap();
                        }
                        for (int i18 = 0; i18 < tL_upload_fileCdnRedirect.file_hashes.size(); i18++) {
                            TLRPC.TL_fileHash tL_fileHash = tL_upload_fileCdnRedirect.file_hashes.get(i18);
                            je4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    byte[] bArr2 = tL_upload_fileCdnRedirect.encryption_iv;
                    if (bArr2 != null && (bArr = tL_upload_fileCdnRedirect.encryption_key) != null && bArr2.length == 16 && bArr.length == 32) {
                        je4Var.u0 = true;
                        if (je4Var.P == null) {
                            ArrayList arrayList6 = new ArrayList();
                            je4Var.P = arrayList6;
                            arrayList6.add(new he4(0L, je4Var.q));
                        }
                        je4Var.y0 = tL_upload_fileCdnRedirect.dc_id;
                        je4Var.v0 = tL_upload_fileCdnRedirect.encryption_iv;
                        je4Var.w0 = tL_upload_fileCdnRedirect.encryption_key;
                        je4Var.x0 = tL_upload_fileCdnRedirect.file_token;
                        je4Var.c(ie4Var, false, false);
                        je4Var.q(i15);
                        return;
                    }
                    Runnable runnable2 = ie4Var.l;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                    tL_error2.text = "bad redirect response";
                    tL_error2.code = 400;
                    je4Var.k(ie4Var, tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_upload_cdnFileReuploadNeeded) {
                    if (!je4Var.z0) {
                        je4Var.c(ie4Var, false, false);
                        je4Var.z0 = true;
                        TLRPC.TL_upload_reuploadCdnFile tL_upload_reuploadCdnFile = new TLRPC.TL_upload_reuploadCdnFile();
                        tL_upload_reuploadCdnFile.file_token = je4Var.x0;
                        tL_upload_reuploadCdnFile.request_token = ((TLRPC.TL_upload_cdnFileReuploadNeeded) tLObject).request_token;
                        ConnectionsManager.getInstance(je4Var.R).sendRequest(tL_upload_reuploadCdnFile, new vf7(je4Var, i15, ie4Var, (byte) 6), null, null, 0, je4Var.T, 1, true);
                        return;
                    }
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_upload_file) {
                        ie4Var.f = (TLRPC.TL_upload_file) tLObject;
                    } else if (tLObject instanceof TLRPC.TL_upload_webFile) {
                        TLRPC.TL_upload_webFile tL_upload_webFile = (TLRPC.TL_upload_webFile) tLObject;
                        ie4Var.g = tL_upload_webFile;
                        if (je4Var.b0 == 0 && (i = tL_upload_webFile.size) != 0) {
                            je4Var.b0 = i;
                        }
                    } else {
                        ie4Var.h = (TLRPC.TL_upload_cdnFile) tLObject;
                    }
                    if (tLObject != null) {
                        int i19 = je4Var.b1;
                        if (i19 == 50331648) {
                            g9b.c(je4Var.R).f(tLObject.networkType, 3, tLObject.getObjectSize() + 4);
                        } else if (i19 == 33554432) {
                            g9b.c(je4Var.R).f(tLObject.networkType, 2, tLObject.getObjectSize() + 4);
                        } else if (i19 == 16777216) {
                            g9b.c(je4Var.R).f(tLObject.networkType, 4, tLObject.getObjectSize() + 4);
                        } else if (i19 == 67108864) {
                            String str3 = je4Var.P0;
                            if (str3 != null && (str3.toLowerCase().endsWith("mp3") || je4Var.P0.toLowerCase().endsWith("m4a"))) {
                                g9b.c(je4Var.R).f(tLObject.networkType, 7, tLObject.getObjectSize() + 4);
                            } else {
                                g9b.c(je4Var.R).f(tLObject.networkType, 5, tLObject.getObjectSize() + 4);
                            }
                        }
                    }
                    if (tL_error == null && tLObject != null) {
                        int objectSize = tLObject.getObjectSize();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = je4Var.g1;
                        if (j4 != 0 && elapsedRealtime - je4Var.h1 <= 2000) {
                            long j5 = je4Var.i1 + objectSize;
                            je4Var.i1 = j5;
                            int i20 = je4Var.j1 + 1;
                            je4Var.j1 = i20;
                            if (i20 >= 2 && j5 >= 131072) {
                                long j6 = elapsedRealtime - j4;
                                if (j6 >= 500) {
                                    long j7 = j5 << 3;
                                    synchronized (ss3.class) {
                                        if (j7 > 0 && j6 > 0) {
                                            double d = (j7 * 1000.0d) / j6;
                                            long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                            long j8 = ss3.b;
                                            if (j8 != 0 && elapsedRealtime2 - j8 <= 60000) {
                                                d = (d * 0.3d) + (ss3.a * 0.7d);
                                            }
                                            ss3.a = d;
                                            ss3.b = elapsedRealtime2;
                                        }
                                    }
                                    je4Var.g1 = elapsedRealtime;
                                    je4Var.i1 = 0L;
                                    je4Var.j1 = 0;
                                }
                            }
                        } else {
                            je4Var.g1 = elapsedRealtime;
                            je4Var.i1 = 0L;
                            je4Var.j1 = 0;
                        }
                        je4Var.h1 = elapsedRealtime;
                    }
                    je4Var.k(ie4Var, tL_error);
                    Runnable runnable3 = ie4Var.l;
                    if (runnable3 != null) {
                        runnable3.run();
                        return;
                    }
                    return;
                }
        }
    }
}
