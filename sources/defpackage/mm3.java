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
public final class mm3 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final int e;
    public final TLObject f;

    public mm3(Object obj, Object obj2, int i, int i2, TLObject tLObject, byte b) {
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
                xm3 xm3Var = (xm3) this.b;
                String str = (String) this.c;
                int i2 = this.d;
                int i3 = this.e;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) this.f;
                ArrayList arrayList = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    fl6 fl6Var = new fl6();
                    fl6 fl6Var2 = new fl6();
                    for (int i4 = 0; i4 < messages_messages.chats.size(); i4++) {
                        TLRPC.Chat chat = messages_messages.chats.get(i4);
                        fl6Var.k(chat.id, chat);
                    }
                    for (int i5 = 0; i5 < messages_messages.users.size(); i5++) {
                        TLRPC.User user = messages_messages.users.get(i5);
                        fl6Var2.k(user.id, user);
                    }
                    for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                        z77 z77Var = new z77(xm3Var.t0, messages_messages.messages.get(i6), fl6Var2, fl6Var, false, true);
                        arrayList.add(z77Var);
                        z77Var.J5(str, true);
                    }
                }
                gl.d3(new nm3(xm3Var, i2, i3, tL_error, str, tLObject, tL_messages_search, arrayList, (byte) 0));
                return;
            case 1:
                boolean z2 = true;
                xm3 xm3Var2 = (xm3) this.b;
                String str2 = (String) this.c;
                int i7 = this.d;
                int i8 = this.e;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) this.f;
                int i9 = xm3Var2.t0;
                ArrayList arrayList2 = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                    fl6 fl6Var3 = new fl6();
                    fl6 fl6Var4 = new fl6();
                    int i10 = 0;
                    while (i10 < messages_messages2.chats.size()) {
                        TLRPC.Chat chat2 = messages_messages2.chats.get(i10);
                        fl6Var3.k(chat2.id, chat2);
                        i10++;
                        arrayList2 = arrayList2;
                    }
                    ArrayList arrayList3 = arrayList2;
                    for (int i11 = 0; i11 < messages_messages2.users.size(); i11++) {
                        TLRPC.User user2 = messages_messages2.users.get(i11);
                        fl6Var4.k(user2.id, user2);
                    }
                    int i12 = 0;
                    while (i12 < messages_messages2.messages.size()) {
                        fl6 fl6Var5 = fl6Var3;
                        fl6 fl6Var6 = fl6Var4;
                        z77 z77Var2 = new z77(xm3Var2.t0, messages_messages2.messages.get(i12), fl6Var6, fl6Var5, false, true);
                        arrayList3.add(z77Var2);
                        z77Var2.J5(str2, z2);
                        i12++;
                        fl6Var4 = fl6Var6;
                        fl6Var3 = fl6Var5;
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
                        long B0 = z77.B0(message);
                        if (message.out) {
                            concurrentHashMap = fg7.s1(i9).Q;
                        } else {
                            concurrentHashMap = fg7.s1(i9).P;
                        }
                        TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = tL_messages_searchGlobal;
                        if (((Integer) concurrentHashMap.get(Long.valueOf(B0))) == null) {
                            hashSet.add(new Pair(Boolean.valueOf(message.out), Long.valueOf(B0)));
                        }
                        i13++;
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                }
                nm3 nm3Var = new nm3(xm3Var2, i7, i8, tL_error, str2, tLObject, tL_messages_searchGlobal, arrayList2, (byte) 1);
                if (hashSet.isEmpty()) {
                    gl.d3(nm3Var);
                    return;
                } else {
                    vi7.a0(i9).a.c(new kw2(xm3Var2, hashSet, nm3Var, (byte) 7));
                    return;
                }
            default:
                ed4 ed4Var = (ed4) this.b;
                dd4 dd4Var = (dd4) this.c;
                int i14 = this.d;
                int i15 = this.e;
                TLObject tLObject2 = this.f;
                if (dd4Var.k) {
                    zd4.d("received chunk but definitely cancelled offset=" + dd4Var.e + " size=" + dd4Var.c + " token=" + dd4Var.a);
                    return;
                }
                if (dd4Var.j) {
                    zd4.d("received cancelled chunk after cancelRequests! offset=" + dd4Var.e + " size=" + dd4Var.c + " token=" + dd4Var.a);
                }
                if (!ed4Var.G0.contains(dd4Var)) {
                    if (ed4Var.H0.contains(dd4Var)) {
                        int i16 = 0;
                        boolean z3 = false;
                        while (i16 < ed4Var.G0.size()) {
                            dd4 dd4Var2 = (dd4) ed4Var.G0.get(i16);
                            if (dd4Var2 != null && dd4Var2 != dd4Var) {
                                z = z3;
                                if (dd4Var2.e == dd4Var.e && dd4Var2.c == dd4Var.c) {
                                    zd4.d("received cancelled chunk faster than new one! received=" + dd4Var.a + " new=" + dd4Var2.a);
                                    ArrayList arrayList4 = ed4Var.G0;
                                    if (!z) {
                                        arrayList4.set(i16, dd4Var);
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
                while (i17 < ed4Var.H0.size()) {
                    dd4 dd4Var3 = (dd4) ed4Var.H0.get(i17);
                    if (dd4Var3 != null && dd4Var3 != dd4Var && dd4Var3.e == dd4Var.e && dd4Var3.c == dd4Var.c) {
                        zd4.d("received new chunk faster than cancelled one! received=" + dd4Var.a + " cancelled=" + dd4Var3.a);
                        ed4Var.H0.remove(i17);
                        i17 += -1;
                    }
                    i17++;
                }
                if (r11.a) {
                    StringBuilder sb = new StringBuilder("debug_loading: ");
                    sb.append(ed4Var.L0.getName());
                    sb.append(" time=");
                    sb.append(System.currentTimeMillis() - dd4Var.b);
                    sb.append(" dcId=");
                    sb.append(i14);
                    sb.append(" cdn=");
                    sb.append(ed4Var.u0);
                    sb.append(" conType=");
                    sb.append(i15);
                    sb.append(" reqId");
                    m00.q(dd4Var.a, sb);
                }
                if (dd4Var == ed4Var.f0) {
                    zo8.q(ed4Var.f0.e, new StringBuilder("frame get request completed "));
                    ed4Var.f0 = null;
                }
                if (tL_error != null) {
                    Runnable runnable = dd4Var.l;
                    if (runnable != null) {
                        runnable.run();
                    }
                    if (tL_error.code == -2000) {
                        ed4Var.G0.remove(dd4Var);
                        long j = ed4Var.Q;
                        long j2 = dd4Var.c;
                        ed4Var.Q = j - j2;
                        ArrayList arrayList5 = ed4Var.O;
                        long j3 = dd4Var.e;
                        ed4.l(j3, j2 + j3, arrayList5);
                        return;
                    } else if (ue4.r(tL_error.text)) {
                        ed4Var.n(dd4Var);
                        return;
                    } else if ((tLObject2 instanceof TLRPC.TL_upload_getCdnFile) && tL_error.text.equals("FILE_TOKEN_INVALID")) {
                        ed4Var.u0 = false;
                        ed4Var.c(dd4Var, false, false);
                        ed4Var.q(i15);
                        return;
                    }
                }
                if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                    TLRPC.TL_upload_fileCdnRedirect tL_upload_fileCdnRedirect = (TLRPC.TL_upload_fileCdnRedirect) tLObject;
                    if (!tL_upload_fileCdnRedirect.file_hashes.isEmpty()) {
                        if (ed4Var.q0 == null) {
                            ed4Var.q0 = new HashMap();
                        }
                        for (int i18 = 0; i18 < tL_upload_fileCdnRedirect.file_hashes.size(); i18++) {
                            TLRPC.TL_fileHash tL_fileHash = tL_upload_fileCdnRedirect.file_hashes.get(i18);
                            ed4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    byte[] bArr2 = tL_upload_fileCdnRedirect.encryption_iv;
                    if (bArr2 != null && (bArr = tL_upload_fileCdnRedirect.encryption_key) != null && bArr2.length == 16 && bArr.length == 32) {
                        ed4Var.u0 = true;
                        if (ed4Var.P == null) {
                            ArrayList arrayList6 = new ArrayList();
                            ed4Var.P = arrayList6;
                            arrayList6.add(new cd4(0L, ed4Var.q));
                        }
                        ed4Var.y0 = tL_upload_fileCdnRedirect.dc_id;
                        ed4Var.v0 = tL_upload_fileCdnRedirect.encryption_iv;
                        ed4Var.w0 = tL_upload_fileCdnRedirect.encryption_key;
                        ed4Var.x0 = tL_upload_fileCdnRedirect.file_token;
                        ed4Var.c(dd4Var, false, false);
                        ed4Var.q(i15);
                        return;
                    }
                    Runnable runnable2 = dd4Var.l;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                    tL_error2.text = "bad redirect response";
                    tL_error2.code = 400;
                    ed4Var.k(dd4Var, tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_upload_cdnFileReuploadNeeded) {
                    if (!ed4Var.z0) {
                        ed4Var.c(dd4Var, false, false);
                        ed4Var.z0 = true;
                        TLRPC.TL_upload_reuploadCdnFile tL_upload_reuploadCdnFile = new TLRPC.TL_upload_reuploadCdnFile();
                        tL_upload_reuploadCdnFile.file_token = ed4Var.x0;
                        tL_upload_reuploadCdnFile.request_token = ((TLRPC.TL_upload_cdnFileReuploadNeeded) tLObject).request_token;
                        ConnectionsManager.getInstance(ed4Var.R).sendRequest(tL_upload_reuploadCdnFile, new se7(ed4Var, i15, dd4Var, (byte) 6), null, null, 0, ed4Var.T, 1, true);
                        return;
                    }
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_upload_file) {
                        dd4Var.f = (TLRPC.TL_upload_file) tLObject;
                    } else if (tLObject instanceof TLRPC.TL_upload_webFile) {
                        TLRPC.TL_upload_webFile tL_upload_webFile = (TLRPC.TL_upload_webFile) tLObject;
                        dd4Var.g = tL_upload_webFile;
                        if (ed4Var.b0 == 0 && (i = tL_upload_webFile.size) != 0) {
                            ed4Var.b0 = i;
                        }
                    } else {
                        dd4Var.h = (TLRPC.TL_upload_cdnFile) tLObject;
                    }
                    if (tLObject != null) {
                        int i19 = ed4Var.b1;
                        if (i19 == 50331648) {
                            a7b.c(ed4Var.R).f(tLObject.networkType, 3, tLObject.getObjectSize() + 4);
                        } else if (i19 == 33554432) {
                            a7b.c(ed4Var.R).f(tLObject.networkType, 2, tLObject.getObjectSize() + 4);
                        } else if (i19 == 16777216) {
                            a7b.c(ed4Var.R).f(tLObject.networkType, 4, tLObject.getObjectSize() + 4);
                        } else if (i19 == 67108864) {
                            String str3 = ed4Var.P0;
                            if (str3 != null && (str3.toLowerCase().endsWith("mp3") || ed4Var.P0.toLowerCase().endsWith("m4a"))) {
                                a7b.c(ed4Var.R).f(tLObject.networkType, 7, tLObject.getObjectSize() + 4);
                            } else {
                                a7b.c(ed4Var.R).f(tLObject.networkType, 5, tLObject.getObjectSize() + 4);
                            }
                        }
                    }
                    if (tL_error == null && tLObject != null) {
                        int objectSize = tLObject.getObjectSize();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ed4Var.g1;
                        if (j4 != 0 && elapsedRealtime - ed4Var.h1 <= 2000) {
                            long j5 = ed4Var.i1 + objectSize;
                            ed4Var.i1 = j5;
                            int i20 = ed4Var.j1 + 1;
                            ed4Var.j1 = i20;
                            if (i20 >= 2 && j5 >= 131072) {
                                long j6 = elapsedRealtime - j4;
                                if (j6 >= 500) {
                                    long j7 = j5 << 3;
                                    synchronized (wr3.class) {
                                        if (j7 > 0 && j6 > 0) {
                                            double d = (j7 * 1000.0d) / j6;
                                            long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                            long j8 = wr3.b;
                                            if (j8 != 0 && elapsedRealtime2 - j8 <= 60000) {
                                                d = (d * 0.3d) + (wr3.a * 0.7d);
                                            }
                                            wr3.a = d;
                                            wr3.b = elapsedRealtime2;
                                        }
                                    }
                                    ed4Var.g1 = elapsedRealtime;
                                    ed4Var.i1 = 0L;
                                    ed4Var.j1 = 0;
                                }
                            }
                        } else {
                            ed4Var.g1 = elapsedRealtime;
                            ed4Var.i1 = 0L;
                            ed4Var.j1 = 0;
                        }
                        ed4Var.h1 = elapsedRealtime;
                    }
                    ed4Var.k(dd4Var, tL_error);
                    Runnable runnable3 = dd4Var.l;
                    if (runnable3 != null) {
                        runnable3.run();
                        return;
                    }
                    return;
                }
        }
    }
}
