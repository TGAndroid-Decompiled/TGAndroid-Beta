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
public final class ao3 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final int e;
    public final TLObject f;

    public ao3(Object obj, Object obj2, int i, int i2, TLObject tLObject, byte b) {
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
                lo3 lo3Var = (lo3) this.b;
                String str = (String) this.c;
                int i2 = this.d;
                int i3 = this.e;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) this.f;
                ArrayList arrayList = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    ro6 ro6Var = new ro6();
                    ro6 ro6Var2 = new ro6();
                    for (int i4 = 0; i4 < messages_messages.chats.size(); i4++) {
                        TLRPC.Chat chat = messages_messages.chats.get(i4);
                        ro6Var.k(chat.id, chat);
                    }
                    for (int i5 = 0; i5 < messages_messages.users.size(); i5++) {
                        TLRPC.User user = messages_messages.users.get(i5);
                        ro6Var2.k(user.id, user);
                    }
                    for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                        xa7 xa7Var = new xa7(lo3Var.t0, messages_messages.messages.get(i6), ro6Var2, ro6Var, false, true);
                        arrayList.add(xa7Var);
                        xa7Var.O5(str, true);
                    }
                }
                bm.f3(new bo3(lo3Var, i2, i3, tL_error, str, tLObject, tL_messages_search, arrayList, (byte) 0));
                return;
            case 1:
                boolean z2 = true;
                lo3 lo3Var2 = (lo3) this.b;
                String str2 = (String) this.c;
                int i7 = this.d;
                int i8 = this.e;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) this.f;
                int i9 = lo3Var2.t0;
                ArrayList arrayList2 = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                    ro6 ro6Var3 = new ro6();
                    ro6 ro6Var4 = new ro6();
                    int i10 = 0;
                    while (i10 < messages_messages2.chats.size()) {
                        TLRPC.Chat chat2 = messages_messages2.chats.get(i10);
                        ro6Var3.k(chat2.id, chat2);
                        i10++;
                        arrayList2 = arrayList2;
                    }
                    ArrayList arrayList3 = arrayList2;
                    for (int i11 = 0; i11 < messages_messages2.users.size(); i11++) {
                        TLRPC.User user2 = messages_messages2.users.get(i11);
                        ro6Var4.k(user2.id, user2);
                    }
                    int i12 = 0;
                    while (i12 < messages_messages2.messages.size()) {
                        ro6 ro6Var5 = ro6Var3;
                        ro6 ro6Var6 = ro6Var4;
                        xa7 xa7Var2 = new xa7(lo3Var2.t0, messages_messages2.messages.get(i12), ro6Var6, ro6Var5, false, true);
                        arrayList3.add(xa7Var2);
                        xa7Var2.O5(str2, z2);
                        i12++;
                        ro6Var4 = ro6Var6;
                        ro6Var3 = ro6Var5;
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
                        long B0 = xa7.B0(message);
                        if (message.out) {
                            concurrentHashMap = ij7.s1(i9).S;
                        } else {
                            concurrentHashMap = ij7.s1(i9).R;
                        }
                        TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = tL_messages_searchGlobal;
                        if (((Integer) concurrentHashMap.get(Long.valueOf(B0))) == null) {
                            hashSet.add(new Pair(Boolean.valueOf(message.out), Long.valueOf(B0)));
                        }
                        i13++;
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                }
                bo3 bo3Var = new bo3(lo3Var2, i7, i8, tL_error, str2, tLObject, tL_messages_searchGlobal, arrayList2, (byte) 1);
                if (hashSet.isEmpty()) {
                    bm.f3(bo3Var);
                    return;
                } else {
                    wl7.a0(i9).a.b(new g33(lo3Var2, hashSet, bo3Var, (byte) 5));
                    return;
                }
            default:
                ef4 ef4Var = (ef4) this.b;
                df4 df4Var = (df4) this.c;
                int i14 = this.d;
                int i15 = this.e;
                TLObject tLObject2 = this.f;
                if (df4Var.k) {
                    zf4.d("received chunk but definitely cancelled offset=" + df4Var.e + " size=" + df4Var.c + " token=" + df4Var.a);
                    return;
                }
                if (df4Var.j) {
                    zf4.d("received cancelled chunk after cancelRequests! offset=" + df4Var.e + " size=" + df4Var.c + " token=" + df4Var.a);
                }
                if (!ef4Var.G0.contains(df4Var)) {
                    if (ef4Var.H0.contains(df4Var)) {
                        int i16 = 0;
                        boolean z3 = false;
                        while (i16 < ef4Var.G0.size()) {
                            df4 df4Var2 = (df4) ef4Var.G0.get(i16);
                            if (df4Var2 != null && df4Var2 != df4Var) {
                                z = z3;
                                if (df4Var2.e == df4Var.e && df4Var2.c == df4Var.c) {
                                    zf4.d("received cancelled chunk faster than new one! received=" + df4Var.a + " new=" + df4Var2.a);
                                    ArrayList arrayList4 = ef4Var.G0;
                                    if (!z) {
                                        arrayList4.set(i16, df4Var);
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
                while (i17 < ef4Var.H0.size()) {
                    df4 df4Var3 = (df4) ef4Var.H0.get(i17);
                    if (df4Var3 != null && df4Var3 != df4Var && df4Var3.e == df4Var.e && df4Var3.c == df4Var.c) {
                        zf4.d("received new chunk faster than cancelled one! received=" + df4Var.a + " cancelled=" + df4Var3.a);
                        ef4Var.H0.remove(i17);
                        i17 += -1;
                    }
                    i17++;
                }
                if (o21.a) {
                    StringBuilder sb = new StringBuilder("debug_loading: ");
                    sb.append(ef4Var.L0.getName());
                    sb.append(" time=");
                    sb.append(System.currentTimeMillis() - df4Var.b);
                    sb.append(" dcId=");
                    sb.append(i14);
                    sb.append(" cdn=");
                    sb.append(ef4Var.u0);
                    sb.append(" conType=");
                    sb.append(i15);
                    sb.append(" reqId");
                    o40.q(df4Var.a, sb);
                }
                if (df4Var == ef4Var.f0) {
                    zs8.r(ef4Var.f0.e, new StringBuilder("frame get request completed "));
                    ef4Var.f0 = null;
                }
                if (tL_error != null) {
                    Runnable runnable = df4Var.l;
                    if (runnable != null) {
                        runnable.run();
                    }
                    if (tL_error.code == -2000) {
                        ef4Var.G0.remove(df4Var);
                        long j = ef4Var.Q;
                        long j2 = df4Var.c;
                        ef4Var.Q = j - j2;
                        ArrayList arrayList5 = ef4Var.O;
                        long j3 = df4Var.e;
                        ef4.l(j3, j2 + j3, arrayList5);
                        return;
                    } else if (vg4.r(tL_error.text)) {
                        ef4Var.n(df4Var);
                        return;
                    } else if ((tLObject2 instanceof TLRPC.TL_upload_getCdnFile) && tL_error.text.equals("FILE_TOKEN_INVALID")) {
                        ef4Var.u0 = false;
                        ef4Var.c(df4Var, false, false);
                        ef4Var.q(i15);
                        return;
                    }
                }
                if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                    TLRPC.TL_upload_fileCdnRedirect tL_upload_fileCdnRedirect = (TLRPC.TL_upload_fileCdnRedirect) tLObject;
                    if (!tL_upload_fileCdnRedirect.file_hashes.isEmpty()) {
                        if (ef4Var.q0 == null) {
                            ef4Var.q0 = new HashMap();
                        }
                        for (int i18 = 0; i18 < tL_upload_fileCdnRedirect.file_hashes.size(); i18++) {
                            TLRPC.TL_fileHash tL_fileHash = tL_upload_fileCdnRedirect.file_hashes.get(i18);
                            ef4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    byte[] bArr2 = tL_upload_fileCdnRedirect.encryption_iv;
                    if (bArr2 != null && (bArr = tL_upload_fileCdnRedirect.encryption_key) != null && bArr2.length == 16 && bArr.length == 32) {
                        ef4Var.u0 = true;
                        if (ef4Var.P == null) {
                            ArrayList arrayList6 = new ArrayList();
                            ef4Var.P = arrayList6;
                            arrayList6.add(new cf4(0L, ef4Var.q));
                        }
                        ef4Var.y0 = tL_upload_fileCdnRedirect.dc_id;
                        ef4Var.v0 = tL_upload_fileCdnRedirect.encryption_iv;
                        ef4Var.w0 = tL_upload_fileCdnRedirect.encryption_key;
                        ef4Var.x0 = tL_upload_fileCdnRedirect.file_token;
                        ef4Var.c(df4Var, false, false);
                        ef4Var.q(i15);
                        return;
                    }
                    Runnable runnable2 = df4Var.l;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                    tL_error2.text = "bad redirect response";
                    tL_error2.code = 400;
                    ef4Var.k(df4Var, tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_upload_cdnFileReuploadNeeded) {
                    if (!ef4Var.z0) {
                        ef4Var.c(df4Var, false, false);
                        ef4Var.z0 = true;
                        TLRPC.TL_upload_reuploadCdnFile tL_upload_reuploadCdnFile = new TLRPC.TL_upload_reuploadCdnFile();
                        tL_upload_reuploadCdnFile.file_token = ef4Var.x0;
                        tL_upload_reuploadCdnFile.request_token = ((TLRPC.TL_upload_cdnFileReuploadNeeded) tLObject).request_token;
                        ConnectionsManager.getInstance(ef4Var.R).sendRequest(tL_upload_reuploadCdnFile, new th7(ef4Var, i15, df4Var, (byte) 6), null, null, 0, ef4Var.T, 1, true);
                        return;
                    }
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_upload_file) {
                        df4Var.f = (TLRPC.TL_upload_file) tLObject;
                    } else if (tLObject instanceof TLRPC.TL_upload_webFile) {
                        TLRPC.TL_upload_webFile tL_upload_webFile = (TLRPC.TL_upload_webFile) tLObject;
                        df4Var.g = tL_upload_webFile;
                        if (ef4Var.b0 == 0 && (i = tL_upload_webFile.size) != 0) {
                            ef4Var.b0 = i;
                        }
                    } else {
                        df4Var.h = (TLRPC.TL_upload_cdnFile) tLObject;
                    }
                    if (tLObject != null) {
                        int i19 = ef4Var.b1;
                        if (i19 == 50331648) {
                            tbb.c(ef4Var.R).f(tLObject.networkType, 3, tLObject.getObjectSize() + 4);
                        } else if (i19 == 33554432) {
                            tbb.c(ef4Var.R).f(tLObject.networkType, 2, tLObject.getObjectSize() + 4);
                        } else if (i19 == 16777216) {
                            tbb.c(ef4Var.R).f(tLObject.networkType, 4, tLObject.getObjectSize() + 4);
                        } else if (i19 == 67108864) {
                            String str3 = ef4Var.P0;
                            if (str3 != null && (str3.toLowerCase().endsWith("mp3") || ef4Var.P0.toLowerCase().endsWith("m4a"))) {
                                tbb.c(ef4Var.R).f(tLObject.networkType, 7, tLObject.getObjectSize() + 4);
                            } else {
                                tbb.c(ef4Var.R).f(tLObject.networkType, 5, tLObject.getObjectSize() + 4);
                            }
                        }
                    }
                    if (tL_error == null && tLObject != null) {
                        int objectSize = tLObject.getObjectSize();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ef4Var.g1;
                        if (j4 != 0 && elapsedRealtime - ef4Var.h1 <= 2000) {
                            long j5 = ef4Var.i1 + objectSize;
                            ef4Var.i1 = j5;
                            int i20 = ef4Var.j1 + 1;
                            ef4Var.j1 = i20;
                            if (i20 >= 2 && j5 >= 131072) {
                                long j6 = elapsedRealtime - j4;
                                if (j6 >= 500) {
                                    long j7 = j5 << 3;
                                    synchronized (mt3.class) {
                                        if (j7 > 0 && j6 > 0) {
                                            double d = (j7 * 1000.0d) / j6;
                                            long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                            long j8 = mt3.b;
                                            if (j8 != 0 && elapsedRealtime2 - j8 <= 60000) {
                                                d = (d * 0.3d) + (mt3.a * 0.7d);
                                            }
                                            mt3.a = d;
                                            mt3.b = elapsedRealtime2;
                                        }
                                    }
                                    ef4Var.g1 = elapsedRealtime;
                                    ef4Var.i1 = 0L;
                                    ef4Var.j1 = 0;
                                }
                            }
                        } else {
                            ef4Var.g1 = elapsedRealtime;
                            ef4Var.i1 = 0L;
                            ef4Var.j1 = 0;
                        }
                        ef4Var.h1 = elapsedRealtime;
                    }
                    ef4Var.k(df4Var, tL_error);
                    Runnable runnable3 = df4Var.l;
                    if (runnable3 != null) {
                        runnable3.run();
                        return;
                    }
                    return;
                }
        }
    }
}
