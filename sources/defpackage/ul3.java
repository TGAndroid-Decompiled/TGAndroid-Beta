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
public final class ul3 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final int e;
    public final TLObject f;

    public ul3(Object obj, Object obj2, int i, int i2, TLObject tLObject, byte b) {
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
        switch (this.a) {
            case 0:
                fm3 fm3Var = (fm3) this.b;
                String str = (String) this.c;
                int i2 = this.d;
                int i3 = this.e;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) this.f;
                ArrayList arrayList = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    ik6 ik6Var = new ik6();
                    ik6 ik6Var2 = new ik6();
                    for (int i4 = 0; i4 < messages_messages.chats.size(); i4++) {
                        TLRPC.Chat chat = messages_messages.chats.get(i4);
                        ik6Var.k(chat.id, chat);
                    }
                    for (int i5 = 0; i5 < messages_messages.users.size(); i5++) {
                        TLRPC.User user = messages_messages.users.get(i5);
                        ik6Var2.k(user.id, user);
                    }
                    int i6 = 0;
                    while (i6 < messages_messages.messages.size()) {
                        ik6 ik6Var3 = ik6Var;
                        a77 a77Var = new a77(fm3Var.t0, messages_messages.messages.get(i6), ik6Var2, ik6Var3, false, true);
                        arrayList.add(a77Var);
                        a77Var.J5(str, true);
                        i6++;
                        ik6Var = ik6Var3;
                    }
                }
                hl.d3(new vl3(fm3Var, i2, i3, tL_error, str, tLObject, tL_messages_search, arrayList, (byte) 0));
                return;
            case 1:
                boolean z = true;
                fm3 fm3Var2 = (fm3) this.b;
                String str2 = (String) this.c;
                int i7 = this.d;
                int i8 = this.e;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) this.f;
                int i9 = fm3Var2.t0;
                ArrayList arrayList2 = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                    ik6 ik6Var4 = new ik6();
                    ik6 ik6Var5 = new ik6();
                    int i10 = 0;
                    while (i10 < messages_messages2.chats.size()) {
                        TLRPC.Chat chat2 = messages_messages2.chats.get(i10);
                        ik6Var4.k(chat2.id, chat2);
                        i10++;
                        arrayList2 = arrayList2;
                    }
                    ArrayList arrayList3 = arrayList2;
                    for (int i11 = 0; i11 < messages_messages2.users.size(); i11++) {
                        TLRPC.User user2 = messages_messages2.users.get(i11);
                        ik6Var5.k(user2.id, user2);
                    }
                    int i12 = 0;
                    while (i12 < messages_messages2.messages.size()) {
                        ik6 ik6Var6 = ik6Var4;
                        a77 a77Var2 = new a77(fm3Var2.t0, messages_messages2.messages.get(i12), ik6Var5, ik6Var6, false, true);
                        arrayList3.add(a77Var2);
                        a77Var2.J5(str2, z);
                        i12++;
                        ik6Var4 = ik6Var6;
                        z = true;
                    }
                    arrayList2 = arrayList3;
                }
                HashSet hashSet = new HashSet();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages3 = (TLRPC.messages_Messages) tLObject;
                    int i13 = 0;
                    while (i13 < messages_messages3.messages.size()) {
                        TLRPC.Message message = messages_messages3.messages.get(i13);
                        long B0 = a77.B0(message);
                        if (message.out) {
                            concurrentHashMap = ef7.s1(i9).Q;
                        } else {
                            concurrentHashMap = ef7.s1(i9).P;
                        }
                        TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = tL_messages_searchGlobal;
                        if (((Integer) concurrentHashMap.get(Long.valueOf(B0))) == null) {
                            hashSet.add(new Pair(Boolean.valueOf(message.out), Long.valueOf(B0)));
                        }
                        i13++;
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                }
                vl3 vl3Var = new vl3(fm3Var2, i7, i8, tL_error, str2, tLObject, tL_messages_searchGlobal, arrayList2, (byte) 1);
                if (hashSet.isEmpty()) {
                    hl.d3(vl3Var);
                    return;
                } else {
                    uh7.a0(i9).a.c(new nv2(fm3Var2, hashSet, vl3Var, (byte) 8));
                    return;
                }
            default:
                jc4 jc4Var = (jc4) this.b;
                ic4 ic4Var = (ic4) this.c;
                int i14 = this.d;
                int i15 = this.e;
                TLObject tLObject2 = this.f;
                if (ic4Var.k) {
                    ed4.d("received chunk but definitely cancelled offset=" + ic4Var.e + " size=" + ic4Var.c + " token=" + ic4Var.a);
                    return;
                }
                if (ic4Var.j) {
                    ed4.d("received cancelled chunk after cancelRequests! offset=" + ic4Var.e + " size=" + ic4Var.c + " token=" + ic4Var.a);
                }
                if (!jc4Var.G0.contains(ic4Var)) {
                    if (jc4Var.H0.contains(ic4Var)) {
                        int i16 = 0;
                        boolean z2 = false;
                        while (i16 < jc4Var.G0.size()) {
                            ic4 ic4Var2 = (ic4) jc4Var.G0.get(i16);
                            if (ic4Var2 != null && ic4Var2 != ic4Var && ic4Var2.e == ic4Var.e && ic4Var2.c == ic4Var.c) {
                                ed4.d("received cancelled chunk faster than new one! received=" + ic4Var.a + " new=" + ic4Var2.a);
                                ArrayList arrayList4 = jc4Var.G0;
                                if (!z2) {
                                    arrayList4.set(i16, ic4Var);
                                    z2 = true;
                                } else {
                                    arrayList4.remove(i16);
                                    i16--;
                                }
                            }
                            i16++;
                        }
                    } else {
                        return;
                    }
                }
                int i17 = 0;
                while (i17 < jc4Var.H0.size()) {
                    ic4 ic4Var3 = (ic4) jc4Var.H0.get(i17);
                    if (ic4Var3 != null && ic4Var3 != ic4Var && ic4Var3.e == ic4Var.e && ic4Var3.c == ic4Var.c) {
                        ed4.d("received new chunk faster than cancelled one! received=" + ic4Var.a + " cancelled=" + ic4Var3.a);
                        jc4Var.H0.remove(i17);
                        i17 += -1;
                    }
                    i17++;
                }
                if (g11.a) {
                    StringBuilder sb = new StringBuilder("debug_loading: ");
                    sb.append(jc4Var.L0.getName());
                    sb.append(" time=");
                    sb.append(System.currentTimeMillis() - ic4Var.b);
                    sb.append(" dcId=");
                    sb.append(i14);
                    sb.append(" cdn=");
                    sb.append(jc4Var.u0);
                    sb.append(" conType=");
                    sb.append(i15);
                    sb.append(" reqId");
                    b00.q(ic4Var.a, sb);
                }
                if (ic4Var == jc4Var.f0) {
                    tn8.q(jc4Var.f0.e, new StringBuilder("frame get request completed "));
                    jc4Var.f0 = null;
                }
                if (tL_error != null) {
                    Runnable runnable = ic4Var.l;
                    if (runnable != null) {
                        runnable.run();
                    }
                    if (tL_error.code == -2000) {
                        jc4Var.G0.remove(ic4Var);
                        long j = jc4Var.Q;
                        long j2 = ic4Var.c;
                        jc4Var.Q = j - j2;
                        ArrayList arrayList5 = jc4Var.O;
                        long j3 = ic4Var.e;
                        jc4.l(j3, j2 + j3, arrayList5);
                        return;
                    } else if (zd4.r(tL_error.text)) {
                        jc4Var.n(ic4Var);
                        return;
                    } else if ((tLObject2 instanceof TLRPC.TL_upload_getCdnFile) && tL_error.text.equals("FILE_TOKEN_INVALID")) {
                        jc4Var.u0 = false;
                        jc4Var.c(ic4Var, false, false);
                        jc4Var.q(i15);
                        return;
                    }
                }
                if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                    TLRPC.TL_upload_fileCdnRedirect tL_upload_fileCdnRedirect = (TLRPC.TL_upload_fileCdnRedirect) tLObject;
                    if (!tL_upload_fileCdnRedirect.file_hashes.isEmpty()) {
                        if (jc4Var.q0 == null) {
                            jc4Var.q0 = new HashMap();
                        }
                        for (int i18 = 0; i18 < tL_upload_fileCdnRedirect.file_hashes.size(); i18++) {
                            TLRPC.TL_fileHash tL_fileHash = tL_upload_fileCdnRedirect.file_hashes.get(i18);
                            jc4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    byte[] bArr2 = tL_upload_fileCdnRedirect.encryption_iv;
                    if (bArr2 != null && (bArr = tL_upload_fileCdnRedirect.encryption_key) != null && bArr2.length == 16 && bArr.length == 32) {
                        jc4Var.u0 = true;
                        if (jc4Var.P == null) {
                            ArrayList arrayList6 = new ArrayList();
                            jc4Var.P = arrayList6;
                            arrayList6.add(new hc4(0L, jc4Var.q));
                        }
                        jc4Var.y0 = tL_upload_fileCdnRedirect.dc_id;
                        jc4Var.v0 = tL_upload_fileCdnRedirect.encryption_iv;
                        jc4Var.w0 = tL_upload_fileCdnRedirect.encryption_key;
                        jc4Var.x0 = tL_upload_fileCdnRedirect.file_token;
                        jc4Var.c(ic4Var, false, false);
                        jc4Var.q(i15);
                        return;
                    }
                    Runnable runnable2 = ic4Var.l;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                    tL_error2.text = "bad redirect response";
                    tL_error2.code = 400;
                    jc4Var.k(ic4Var, tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_upload_cdnFileReuploadNeeded) {
                    if (!jc4Var.z0) {
                        jc4Var.c(ic4Var, false, false);
                        jc4Var.z0 = true;
                        TLRPC.TL_upload_reuploadCdnFile tL_upload_reuploadCdnFile = new TLRPC.TL_upload_reuploadCdnFile();
                        tL_upload_reuploadCdnFile.file_token = jc4Var.x0;
                        tL_upload_reuploadCdnFile.request_token = ((TLRPC.TL_upload_cdnFileReuploadNeeded) tLObject).request_token;
                        ConnectionsManager.getInstance(jc4Var.R).sendRequest(tL_upload_reuploadCdnFile, new rd7(jc4Var, i15, ic4Var, (byte) 6), null, null, 0, jc4Var.T, 1, true);
                        return;
                    }
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_upload_file) {
                        ic4Var.f = (TLRPC.TL_upload_file) tLObject;
                    } else if (tLObject instanceof TLRPC.TL_upload_webFile) {
                        TLRPC.TL_upload_webFile tL_upload_webFile = (TLRPC.TL_upload_webFile) tLObject;
                        ic4Var.g = tL_upload_webFile;
                        if (jc4Var.b0 == 0 && (i = tL_upload_webFile.size) != 0) {
                            jc4Var.b0 = i;
                        }
                    } else {
                        ic4Var.h = (TLRPC.TL_upload_cdnFile) tLObject;
                    }
                    if (tLObject != null) {
                        int i19 = jc4Var.b1;
                        if (i19 == 50331648) {
                            u5b.c(jc4Var.R).f(tLObject.networkType, 3, tLObject.getObjectSize() + 4);
                        } else if (i19 == 33554432) {
                            u5b.c(jc4Var.R).f(tLObject.networkType, 2, tLObject.getObjectSize() + 4);
                        } else if (i19 == 16777216) {
                            u5b.c(jc4Var.R).f(tLObject.networkType, 4, tLObject.getObjectSize() + 4);
                        } else if (i19 == 67108864) {
                            String str3 = jc4Var.P0;
                            if (str3 != null && (str3.toLowerCase().endsWith("mp3") || jc4Var.P0.toLowerCase().endsWith("m4a"))) {
                                u5b.c(jc4Var.R).f(tLObject.networkType, 7, tLObject.getObjectSize() + 4);
                            } else {
                                u5b.c(jc4Var.R).f(tLObject.networkType, 5, tLObject.getObjectSize() + 4);
                            }
                        }
                    }
                    if (tL_error == null && tLObject != null) {
                        int objectSize = tLObject.getObjectSize();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = jc4Var.g1;
                        if (j4 != 0 && elapsedRealtime - jc4Var.h1 <= 2000) {
                            long j5 = jc4Var.i1 + objectSize;
                            jc4Var.i1 = j5;
                            int i20 = jc4Var.j1 + 1;
                            jc4Var.j1 = i20;
                            if (i20 >= 2 && j5 >= 131072) {
                                long j6 = elapsedRealtime - j4;
                                if (j6 >= 500) {
                                    long j7 = j5 << 3;
                                    synchronized (cr3.class) {
                                        if (j7 > 0 && j6 > 0) {
                                            double d = (j7 * 1000.0d) / j6;
                                            long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                            long j8 = cr3.b;
                                            if (j8 != 0 && elapsedRealtime2 - j8 <= 60000) {
                                                d = (d * 0.3d) + (cr3.a * 0.7d);
                                            }
                                            cr3.a = d;
                                            cr3.b = elapsedRealtime2;
                                        }
                                    }
                                    jc4Var.g1 = elapsedRealtime;
                                    jc4Var.i1 = 0L;
                                    jc4Var.j1 = 0;
                                }
                            }
                        } else {
                            jc4Var.g1 = elapsedRealtime;
                            jc4Var.i1 = 0L;
                            jc4Var.j1 = 0;
                        }
                        jc4Var.h1 = elapsedRealtime;
                    }
                    jc4Var.k(ic4Var, tL_error);
                    Runnable runnable3 = ic4Var.l;
                    if (runnable3 != null) {
                        runnable3.run();
                        return;
                    }
                    return;
                }
        }
    }
}
