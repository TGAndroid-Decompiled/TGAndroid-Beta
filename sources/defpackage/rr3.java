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
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;
import org.telegram.tlgen.TLMethod_upload_getCdnFile;
import org.telegram.tlgen.TLMethod_upload_reuploadCdnFile;
public final class rr3 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final int e;
    public final Object f;

    public rr3(String str, Runnable[] runnableArr, int i, String str2, int i2) {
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
                cs3 cs3Var = (cs3) this.b;
                String str = (String) this.c;
                int i2 = this.d;
                int i3 = this.e;
                TLMethod_messages_search tLMethod_messages_search = (TLMethod_messages_search) this.f;
                ArrayList arrayList = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    jv6 jv6Var = new jv6();
                    jv6 jv6Var2 = new jv6();
                    for (int i4 = 0; i4 < messages_messages.chats.size(); i4++) {
                        TLRPC.Chat chat = messages_messages.chats.get(i4);
                        jv6Var.k(chat.id, chat);
                    }
                    for (int i5 = 0; i5 < messages_messages.users.size(); i5++) {
                        TLRPC.User user = messages_messages.users.get(i5);
                        jv6Var2.k(user.id, user);
                    }
                    for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                        qh7 qh7Var = new qh7(cs3Var.w0, messages_messages.messages.get(i6), jv6Var2, jv6Var, false, true);
                        arrayList.add(qh7Var);
                        qh7Var.Y5(str, true);
                    }
                }
                cn.g3(new sr3(cs3Var, i2, i3, tL_error, str, tLObject, tLMethod_messages_search, arrayList, (byte) 1));
                return;
            case 1:
                boolean z2 = true;
                cs3 cs3Var2 = (cs3) this.b;
                String str2 = (String) this.c;
                int i7 = this.d;
                int i8 = this.e;
                TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal = (TLMethod_messages_searchGlobal) this.f;
                int i9 = cs3Var2.w0;
                ArrayList arrayList2 = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                    jv6 jv6Var3 = new jv6();
                    jv6 jv6Var4 = new jv6();
                    int i10 = 0;
                    while (i10 < messages_messages2.chats.size()) {
                        TLRPC.Chat chat2 = messages_messages2.chats.get(i10);
                        jv6Var3.k(chat2.id, chat2);
                        i10++;
                        arrayList2 = arrayList2;
                    }
                    ArrayList arrayList3 = arrayList2;
                    for (int i11 = 0; i11 < messages_messages2.users.size(); i11++) {
                        TLRPC.User user2 = messages_messages2.users.get(i11);
                        jv6Var4.k(user2.id, user2);
                    }
                    int i12 = 0;
                    while (i12 < messages_messages2.messages.size()) {
                        jv6 jv6Var5 = jv6Var3;
                        jv6 jv6Var6 = jv6Var4;
                        qh7 qh7Var2 = new qh7(cs3Var2.w0, messages_messages2.messages.get(i12), jv6Var6, jv6Var5, false, true);
                        arrayList3.add(qh7Var2);
                        qh7Var2.Y5(str2, z2);
                        i12++;
                        jv6Var4 = jv6Var6;
                        jv6Var3 = jv6Var5;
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
                        long E0 = qh7.E0(message);
                        if (message.out) {
                            concurrentHashMap = cq7.w1(i9).V;
                        } else {
                            concurrentHashMap = cq7.w1(i9).U;
                        }
                        TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal2 = tLMethod_messages_searchGlobal;
                        if (((Integer) concurrentHashMap.get(Long.valueOf(E0))) == null) {
                            hashSet.add(new Pair(Boolean.valueOf(message.out), Long.valueOf(E0)));
                        }
                        i13++;
                        tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                    }
                }
                sr3 sr3Var = new sr3(cs3Var2, i7, i8, tL_error, str2, tLObject, tLMethod_messages_searchGlobal, arrayList2, (byte) 0);
                if (hashSet.isEmpty()) {
                    cn.g3(sr3Var);
                    return;
                } else {
                    qs7.a0(i9).a.b(new v33(cs3Var2, hashSet, sr3Var, (byte) 6));
                    return;
                }
            case 2:
                wj4 wj4Var = (wj4) this.b;
                vj4 vj4Var = (vj4) this.c;
                int i14 = this.d;
                int i15 = this.e;
                TLMethod tLMethod = (TLMethod) this.f;
                if (vj4Var.k) {
                    rk4.d("received chunk but definitely cancelled offset=" + vj4Var.e + " size=" + vj4Var.c + " token=" + vj4Var.a);
                    return;
                }
                if (vj4Var.j) {
                    rk4.d("received cancelled chunk after cancelRequests! offset=" + vj4Var.e + " size=" + vj4Var.c + " token=" + vj4Var.a);
                }
                if (!wj4Var.H0.contains(vj4Var)) {
                    if (wj4Var.I0.contains(vj4Var)) {
                        int i16 = 0;
                        boolean z3 = false;
                        while (i16 < wj4Var.H0.size()) {
                            vj4 vj4Var2 = (vj4) wj4Var.H0.get(i16);
                            if (vj4Var2 != null && vj4Var2 != vj4Var) {
                                z = z3;
                                if (vj4Var2.e == vj4Var.e && vj4Var2.c == vj4Var.c) {
                                    rk4.d("received cancelled chunk faster than new one! received=" + vj4Var.a + " new=" + vj4Var2.a);
                                    ArrayList arrayList4 = wj4Var.H0;
                                    if (!z) {
                                        arrayList4.set(i16, vj4Var);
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
                while (i17 < wj4Var.I0.size()) {
                    vj4 vj4Var3 = (vj4) wj4Var.I0.get(i17);
                    if (vj4Var3 != null && vj4Var3 != vj4Var && vj4Var3.e == vj4Var.e && vj4Var3.c == vj4Var.c) {
                        rk4.d("received new chunk faster than cancelled one! received=" + vj4Var.a + " cancelled=" + vj4Var3.a);
                        wj4Var.I0.remove(i17);
                        i17 += -1;
                    }
                    i17++;
                }
                if (e41.a) {
                    StringBuilder sb = new StringBuilder("debug_loading: ");
                    sb.append(wj4Var.M0.getName());
                    sb.append(" time=");
                    sb.append(System.currentTimeMillis() - vj4Var.b);
                    sb.append(" dcId=");
                    sb.append(i14);
                    sb.append(" cdn=");
                    sb.append(wj4Var.v0);
                    sb.append(" conType=");
                    sb.append(i15);
                    sb.append(" reqId");
                    y50.q(vj4Var.a, sb);
                }
                if (vj4Var == wj4Var.g0) {
                    k09.r(wj4Var.g0.e, new StringBuilder("frame get request completed "));
                    wj4Var.g0 = null;
                }
                if (tL_error != null) {
                    Runnable runnable = vj4Var.l;
                    if (runnable != null) {
                        runnable.run();
                    }
                    if (tL_error.code == -2000) {
                        wj4Var.H0.remove(vj4Var);
                        long j = wj4Var.R;
                        long j2 = vj4Var.c;
                        wj4Var.R = j - j2;
                        ArrayList arrayList5 = wj4Var.P;
                        long j3 = vj4Var.e;
                        wj4.l(j3, j2 + j3, arrayList5);
                        return;
                    } else if (ol4.r(tL_error.text)) {
                        wj4Var.n(vj4Var);
                        return;
                    } else if ((tLMethod instanceof TLMethod_upload_getCdnFile) && tL_error.text.equals("FILE_TOKEN_INVALID")) {
                        wj4Var.v0 = false;
                        wj4Var.c(vj4Var, false, false);
                        wj4Var.q(i15);
                        return;
                    }
                }
                if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                    TLRPC.TL_upload_fileCdnRedirect tL_upload_fileCdnRedirect = (TLRPC.TL_upload_fileCdnRedirect) tLObject;
                    if (!tL_upload_fileCdnRedirect.file_hashes.isEmpty()) {
                        if (wj4Var.r0 == null) {
                            wj4Var.r0 = new HashMap();
                        }
                        for (int i18 = 0; i18 < tL_upload_fileCdnRedirect.file_hashes.size(); i18++) {
                            TLRPC.TL_fileHash tL_fileHash = tL_upload_fileCdnRedirect.file_hashes.get(i18);
                            wj4Var.r0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    byte[] bArr2 = tL_upload_fileCdnRedirect.encryption_iv;
                    if (bArr2 != null && (bArr = tL_upload_fileCdnRedirect.encryption_key) != null && bArr2.length == 16 && bArr.length == 32) {
                        wj4Var.v0 = true;
                        if (wj4Var.Q == null) {
                            ArrayList arrayList6 = new ArrayList();
                            wj4Var.Q = arrayList6;
                            arrayList6.add(new uj4(0L, wj4Var.r));
                        }
                        wj4Var.z0 = tL_upload_fileCdnRedirect.dc_id;
                        wj4Var.w0 = tL_upload_fileCdnRedirect.encryption_iv;
                        wj4Var.x0 = tL_upload_fileCdnRedirect.encryption_key;
                        wj4Var.y0 = tL_upload_fileCdnRedirect.file_token;
                        wj4Var.c(vj4Var, false, false);
                        wj4Var.q(i15);
                        return;
                    }
                    Runnable runnable2 = vj4Var.l;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                    tL_error2.text = "bad redirect response";
                    tL_error2.code = 400;
                    wj4Var.k(vj4Var, tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_upload_cdnFileReuploadNeeded) {
                    if (!wj4Var.A0) {
                        wj4Var.c(vj4Var, false, false);
                        wj4Var.A0 = true;
                        TLMethod_upload_reuploadCdnFile tLMethod_upload_reuploadCdnFile = new TLMethod_upload_reuploadCdnFile();
                        tLMethod_upload_reuploadCdnFile.file_token = wj4Var.y0;
                        tLMethod_upload_reuploadCdnFile.request_token = ((TLRPC.TL_upload_cdnFileReuploadNeeded) tLObject).request_token;
                        ConnectionsManager.getInstance(wj4Var.S).sendRequest(tLMethod_upload_reuploadCdnFile, new no7(wj4Var, i15, vj4Var, (byte) 6), null, null, 0, wj4Var.U, 1, true);
                        return;
                    }
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_upload_file) {
                        vj4Var.f = (TLRPC.TL_upload_file) tLObject;
                    } else if (tLObject instanceof TLRPC.TL_upload_webFile) {
                        TLRPC.TL_upload_webFile tL_upload_webFile = (TLRPC.TL_upload_webFile) tLObject;
                        vj4Var.g = tL_upload_webFile;
                        if (wj4Var.c0 == 0 && (i = tL_upload_webFile.size) != 0) {
                            wj4Var.c0 = i;
                        }
                    } else {
                        vj4Var.h = (TLRPC.TL_upload_cdnFile) tLObject;
                    }
                    if (tLObject != null) {
                        int i19 = wj4Var.c1;
                        if (i19 == 50331648) {
                            qkb.c(wj4Var.S).f(tLObject.networkType, 3, tLObject.getObjectSize() + 4);
                        } else if (i19 == 33554432) {
                            qkb.c(wj4Var.S).f(tLObject.networkType, 2, tLObject.getObjectSize() + 4);
                        } else if (i19 == 16777216) {
                            qkb.c(wj4Var.S).f(tLObject.networkType, 4, tLObject.getObjectSize() + 4);
                        } else if (i19 == 67108864) {
                            String str3 = wj4Var.Q0;
                            if (str3 != null && (str3.toLowerCase().endsWith("mp3") || wj4Var.Q0.toLowerCase().endsWith("m4a"))) {
                                qkb.c(wj4Var.S).f(tLObject.networkType, 7, tLObject.getObjectSize() + 4);
                            } else {
                                qkb.c(wj4Var.S).f(tLObject.networkType, 5, tLObject.getObjectSize() + 4);
                            }
                        }
                    }
                    if (tL_error == null && tLObject != null) {
                        int objectSize = tLObject.getObjectSize();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = wj4Var.h1;
                        if (j4 != 0 && elapsedRealtime - wj4Var.i1 <= 2000) {
                            long j5 = wj4Var.j1 + objectSize;
                            wj4Var.j1 = j5;
                            int i20 = wj4Var.k1 + 1;
                            wj4Var.k1 = i20;
                            if (i20 >= 2 && j5 >= 131072) {
                                long j6 = elapsedRealtime - j4;
                                if (j6 >= 500) {
                                    long j7 = j5 << 3;
                                    synchronized (kx3.class) {
                                        if (j7 > 0 && j6 > 0) {
                                            double d = (j7 * 1000.0d) / j6;
                                            long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                            long j8 = kx3.b;
                                            if (j8 != 0 && elapsedRealtime2 - j8 <= 60000) {
                                                d = (d * 0.3d) + (kx3.a * 0.7d);
                                            }
                                            kx3.a = d;
                                            kx3.b = elapsedRealtime2;
                                        }
                                    }
                                    wj4Var.h1 = elapsedRealtime;
                                    wj4Var.j1 = 0L;
                                    wj4Var.k1 = 0;
                                }
                            }
                        } else {
                            wj4Var.h1 = elapsedRealtime;
                            wj4Var.j1 = 0L;
                            wj4Var.k1 = 0;
                        }
                        wj4Var.i1 = elapsedRealtime;
                    }
                    wj4Var.k(vj4Var, tL_error);
                    Runnable runnable3 = vj4Var.l;
                    if (runnable3 != null) {
                        runnable3.run();
                        return;
                    }
                    return;
                }
            default:
                cn.g3(new f21((String) this.c, (Runnable[]) this.b, this.d, (String) this.f, tLObject, this.e, (byte) 4));
                return;
        }
    }

    public rr3(Object obj, Object obj2, int i, int i2, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = i;
        this.e = i2;
        this.f = tLMethod;
    }
}
