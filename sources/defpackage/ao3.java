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
                    to6 to6Var = new to6();
                    to6 to6Var2 = new to6();
                    for (int i4 = 0; i4 < messages_messages.chats.size(); i4++) {
                        TLRPC.Chat chat = messages_messages.chats.get(i4);
                        to6Var.k(chat.id, chat);
                    }
                    for (int i5 = 0; i5 < messages_messages.users.size(); i5++) {
                        TLRPC.User user = messages_messages.users.get(i5);
                        to6Var2.k(user.id, user);
                    }
                    for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                        ab7 ab7Var = new ab7(lo3Var.t0, messages_messages.messages.get(i6), to6Var2, to6Var, false, true);
                        arrayList.add(ab7Var);
                        ab7Var.O5(str, true);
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
                    to6 to6Var3 = new to6();
                    to6 to6Var4 = new to6();
                    int i10 = 0;
                    while (i10 < messages_messages2.chats.size()) {
                        TLRPC.Chat chat2 = messages_messages2.chats.get(i10);
                        to6Var3.k(chat2.id, chat2);
                        i10++;
                        arrayList2 = arrayList2;
                    }
                    ArrayList arrayList3 = arrayList2;
                    for (int i11 = 0; i11 < messages_messages2.users.size(); i11++) {
                        TLRPC.User user2 = messages_messages2.users.get(i11);
                        to6Var4.k(user2.id, user2);
                    }
                    int i12 = 0;
                    while (i12 < messages_messages2.messages.size()) {
                        to6 to6Var5 = to6Var3;
                        to6 to6Var6 = to6Var4;
                        ab7 ab7Var2 = new ab7(lo3Var2.t0, messages_messages2.messages.get(i12), to6Var6, to6Var5, false, true);
                        arrayList3.add(ab7Var2);
                        ab7Var2.O5(str2, z2);
                        i12++;
                        to6Var4 = to6Var6;
                        to6Var3 = to6Var5;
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
                        long B0 = ab7.B0(message);
                        if (message.out) {
                            concurrentHashMap = lj7.s1(i9).S;
                        } else {
                            concurrentHashMap = lj7.s1(i9).R;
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
                    zl7.a0(i9).a.b(new g33(lo3Var2, hashSet, bo3Var, (byte) 5));
                    return;
                }
            default:
                gf4 gf4Var = (gf4) this.b;
                ff4 ff4Var = (ff4) this.c;
                int i14 = this.d;
                int i15 = this.e;
                TLObject tLObject2 = this.f;
                if (ff4Var.k) {
                    bg4.d("received chunk but definitely cancelled offset=" + ff4Var.e + " size=" + ff4Var.c + " token=" + ff4Var.a);
                    return;
                }
                if (ff4Var.j) {
                    bg4.d("received cancelled chunk after cancelRequests! offset=" + ff4Var.e + " size=" + ff4Var.c + " token=" + ff4Var.a);
                }
                if (!gf4Var.G0.contains(ff4Var)) {
                    if (gf4Var.H0.contains(ff4Var)) {
                        int i16 = 0;
                        boolean z3 = false;
                        while (i16 < gf4Var.G0.size()) {
                            ff4 ff4Var2 = (ff4) gf4Var.G0.get(i16);
                            if (ff4Var2 != null && ff4Var2 != ff4Var) {
                                z = z3;
                                if (ff4Var2.e == ff4Var.e && ff4Var2.c == ff4Var.c) {
                                    bg4.d("received cancelled chunk faster than new one! received=" + ff4Var.a + " new=" + ff4Var2.a);
                                    ArrayList arrayList4 = gf4Var.G0;
                                    if (!z) {
                                        arrayList4.set(i16, ff4Var);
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
                while (i17 < gf4Var.H0.size()) {
                    ff4 ff4Var3 = (ff4) gf4Var.H0.get(i17);
                    if (ff4Var3 != null && ff4Var3 != ff4Var && ff4Var3.e == ff4Var.e && ff4Var3.c == ff4Var.c) {
                        bg4.d("received new chunk faster than cancelled one! received=" + ff4Var.a + " cancelled=" + ff4Var3.a);
                        gf4Var.H0.remove(i17);
                        i17 += -1;
                    }
                    i17++;
                }
                if (o21.a) {
                    StringBuilder sb = new StringBuilder("debug_loading: ");
                    sb.append(gf4Var.L0.getName());
                    sb.append(" time=");
                    sb.append(System.currentTimeMillis() - ff4Var.b);
                    sb.append(" dcId=");
                    sb.append(i14);
                    sb.append(" cdn=");
                    sb.append(gf4Var.u0);
                    sb.append(" conType=");
                    sb.append(i15);
                    sb.append(" reqId");
                    o40.q(ff4Var.a, sb);
                }
                if (ff4Var == gf4Var.f0) {
                    ct8.r(gf4Var.f0.e, new StringBuilder("frame get request completed "));
                    gf4Var.f0 = null;
                }
                if (tL_error != null) {
                    Runnable runnable = ff4Var.l;
                    if (runnable != null) {
                        runnable.run();
                    }
                    if (tL_error.code == -2000) {
                        gf4Var.G0.remove(ff4Var);
                        long j = gf4Var.Q;
                        long j2 = ff4Var.c;
                        gf4Var.Q = j - j2;
                        ArrayList arrayList5 = gf4Var.O;
                        long j3 = ff4Var.e;
                        gf4.l(j3, j2 + j3, arrayList5);
                        return;
                    } else if (xg4.r(tL_error.text)) {
                        gf4Var.n(ff4Var);
                        return;
                    } else if ((tLObject2 instanceof TLRPC.TL_upload_getCdnFile) && tL_error.text.equals("FILE_TOKEN_INVALID")) {
                        gf4Var.u0 = false;
                        gf4Var.c(ff4Var, false, false);
                        gf4Var.q(i15);
                        return;
                    }
                }
                if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                    TLRPC.TL_upload_fileCdnRedirect tL_upload_fileCdnRedirect = (TLRPC.TL_upload_fileCdnRedirect) tLObject;
                    if (!tL_upload_fileCdnRedirect.file_hashes.isEmpty()) {
                        if (gf4Var.q0 == null) {
                            gf4Var.q0 = new HashMap();
                        }
                        for (int i18 = 0; i18 < tL_upload_fileCdnRedirect.file_hashes.size(); i18++) {
                            TLRPC.TL_fileHash tL_fileHash = tL_upload_fileCdnRedirect.file_hashes.get(i18);
                            gf4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    byte[] bArr2 = tL_upload_fileCdnRedirect.encryption_iv;
                    if (bArr2 != null && (bArr = tL_upload_fileCdnRedirect.encryption_key) != null && bArr2.length == 16 && bArr.length == 32) {
                        gf4Var.u0 = true;
                        if (gf4Var.P == null) {
                            ArrayList arrayList6 = new ArrayList();
                            gf4Var.P = arrayList6;
                            arrayList6.add(new ef4(0L, gf4Var.q));
                        }
                        gf4Var.y0 = tL_upload_fileCdnRedirect.dc_id;
                        gf4Var.v0 = tL_upload_fileCdnRedirect.encryption_iv;
                        gf4Var.w0 = tL_upload_fileCdnRedirect.encryption_key;
                        gf4Var.x0 = tL_upload_fileCdnRedirect.file_token;
                        gf4Var.c(ff4Var, false, false);
                        gf4Var.q(i15);
                        return;
                    }
                    Runnable runnable2 = ff4Var.l;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                    tL_error2.text = "bad redirect response";
                    tL_error2.code = 400;
                    gf4Var.k(ff4Var, tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_upload_cdnFileReuploadNeeded) {
                    if (!gf4Var.z0) {
                        gf4Var.c(ff4Var, false, false);
                        gf4Var.z0 = true;
                        TLRPC.TL_upload_reuploadCdnFile tL_upload_reuploadCdnFile = new TLRPC.TL_upload_reuploadCdnFile();
                        tL_upload_reuploadCdnFile.file_token = gf4Var.x0;
                        tL_upload_reuploadCdnFile.request_token = ((TLRPC.TL_upload_cdnFileReuploadNeeded) tLObject).request_token;
                        ConnectionsManager.getInstance(gf4Var.R).sendRequest(tL_upload_reuploadCdnFile, new wh7(gf4Var, i15, ff4Var, (byte) 6), null, null, 0, gf4Var.T, 1, true);
                        return;
                    }
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_upload_file) {
                        ff4Var.f = (TLRPC.TL_upload_file) tLObject;
                    } else if (tLObject instanceof TLRPC.TL_upload_webFile) {
                        TLRPC.TL_upload_webFile tL_upload_webFile = (TLRPC.TL_upload_webFile) tLObject;
                        ff4Var.g = tL_upload_webFile;
                        if (gf4Var.b0 == 0 && (i = tL_upload_webFile.size) != 0) {
                            gf4Var.b0 = i;
                        }
                    } else {
                        ff4Var.h = (TLRPC.TL_upload_cdnFile) tLObject;
                    }
                    if (tLObject != null) {
                        int i19 = gf4Var.b1;
                        if (i19 == 50331648) {
                            wbb.c(gf4Var.R).f(tLObject.networkType, 3, tLObject.getObjectSize() + 4);
                        } else if (i19 == 33554432) {
                            wbb.c(gf4Var.R).f(tLObject.networkType, 2, tLObject.getObjectSize() + 4);
                        } else if (i19 == 16777216) {
                            wbb.c(gf4Var.R).f(tLObject.networkType, 4, tLObject.getObjectSize() + 4);
                        } else if (i19 == 67108864) {
                            String str3 = gf4Var.P0;
                            if (str3 != null && (str3.toLowerCase().endsWith("mp3") || gf4Var.P0.toLowerCase().endsWith("m4a"))) {
                                wbb.c(gf4Var.R).f(tLObject.networkType, 7, tLObject.getObjectSize() + 4);
                            } else {
                                wbb.c(gf4Var.R).f(tLObject.networkType, 5, tLObject.getObjectSize() + 4);
                            }
                        }
                    }
                    if (tL_error == null && tLObject != null) {
                        int objectSize = tLObject.getObjectSize();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = gf4Var.g1;
                        if (j4 != 0 && elapsedRealtime - gf4Var.h1 <= 2000) {
                            long j5 = gf4Var.i1 + objectSize;
                            gf4Var.i1 = j5;
                            int i20 = gf4Var.j1 + 1;
                            gf4Var.j1 = i20;
                            if (i20 >= 2 && j5 >= 131072) {
                                long j6 = elapsedRealtime - j4;
                                if (j6 >= 500) {
                                    long j7 = j5 << 3;
                                    synchronized (ot3.class) {
                                        if (j7 > 0 && j6 > 0) {
                                            double d = (j7 * 1000.0d) / j6;
                                            long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                            long j8 = ot3.b;
                                            if (j8 != 0 && elapsedRealtime2 - j8 <= 60000) {
                                                d = (d * 0.3d) + (ot3.a * 0.7d);
                                            }
                                            ot3.a = d;
                                            ot3.b = elapsedRealtime2;
                                        }
                                    }
                                    gf4Var.g1 = elapsedRealtime;
                                    gf4Var.i1 = 0L;
                                    gf4Var.j1 = 0;
                                }
                            }
                        } else {
                            gf4Var.g1 = elapsedRealtime;
                            gf4Var.i1 = 0L;
                            gf4Var.j1 = 0;
                        }
                        gf4Var.h1 = elapsedRealtime;
                    }
                    gf4Var.k(ff4Var, tL_error);
                    Runnable runnable3 = ff4Var.l;
                    if (runnable3 != null) {
                        runnable3.run();
                        return;
                    }
                    return;
                }
        }
    }
}
