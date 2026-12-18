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
public final class oq3 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final int e;
    public final TLObject f;

    public oq3(Object obj, Object obj2, int i, int i2, TLObject tLObject, byte b) {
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
                ar3 ar3Var = (ar3) this.b;
                String str = (String) this.c;
                int i2 = this.d;
                int i3 = this.e;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) this.f;
                ArrayList arrayList = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    cu6 cu6Var = new cu6();
                    cu6 cu6Var2 = new cu6();
                    for (int i4 = 0; i4 < messages_messages.chats.size(); i4++) {
                        TLRPC.Chat chat = messages_messages.chats.get(i4);
                        cu6Var.k(chat.id, chat);
                    }
                    for (int i5 = 0; i5 < messages_messages.users.size(); i5++) {
                        TLRPC.User user = messages_messages.users.get(i5);
                        cu6Var2.k(user.id, user);
                    }
                    for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                        ug7 ug7Var = new ug7(ar3Var.w0, messages_messages.messages.get(i6), cu6Var2, cu6Var, false, true);
                        arrayList.add(ug7Var);
                        ug7Var.R5(str, true);
                    }
                }
                cm.f3(new pq3(ar3Var, i2, i3, tL_error, str, tLObject, tL_messages_search, arrayList, (byte) 0));
                return;
            case 1:
                boolean z2 = true;
                ar3 ar3Var2 = (ar3) this.b;
                String str2 = (String) this.c;
                int i7 = this.d;
                int i8 = this.e;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) this.f;
                int i9 = ar3Var2.w0;
                ArrayList arrayList2 = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                    cu6 cu6Var3 = new cu6();
                    cu6 cu6Var4 = new cu6();
                    int i10 = 0;
                    while (i10 < messages_messages2.chats.size()) {
                        TLRPC.Chat chat2 = messages_messages2.chats.get(i10);
                        cu6Var3.k(chat2.id, chat2);
                        i10++;
                        arrayList2 = arrayList2;
                    }
                    ArrayList arrayList3 = arrayList2;
                    for (int i11 = 0; i11 < messages_messages2.users.size(); i11++) {
                        TLRPC.User user2 = messages_messages2.users.get(i11);
                        cu6Var4.k(user2.id, user2);
                    }
                    int i12 = 0;
                    while (i12 < messages_messages2.messages.size()) {
                        cu6 cu6Var5 = cu6Var3;
                        cu6 cu6Var6 = cu6Var4;
                        ug7 ug7Var2 = new ug7(ar3Var2.w0, messages_messages2.messages.get(i12), cu6Var6, cu6Var5, false, true);
                        arrayList3.add(ug7Var2);
                        ug7Var2.R5(str2, z2);
                        i12++;
                        cu6Var4 = cu6Var6;
                        cu6Var3 = cu6Var5;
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
                        long B0 = ug7.B0(message);
                        if (message.out) {
                            concurrentHashMap = ep7.s1(i9).V;
                        } else {
                            concurrentHashMap = ep7.s1(i9).U;
                        }
                        TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = tL_messages_searchGlobal;
                        if (((Integer) concurrentHashMap.get(Long.valueOf(B0))) == null) {
                            hashSet.add(new Pair(Boolean.valueOf(message.out), Long.valueOf(B0)));
                        }
                        i13++;
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                }
                pq3 pq3Var = new pq3(ar3Var2, i7, i8, tL_error, str2, tLObject, tL_messages_searchGlobal, arrayList2, (byte) 1);
                if (hashSet.isEmpty()) {
                    cm.f3(pq3Var);
                    return;
                } else {
                    sr7.a0(i9).a.b(new l43(ar3Var2, hashSet, pq3Var, (byte) 5));
                    return;
                }
            default:
                ui4 ui4Var = (ui4) this.b;
                ti4 ti4Var = (ti4) this.c;
                int i14 = this.d;
                int i15 = this.e;
                TLObject tLObject2 = this.f;
                if (ti4Var.k) {
                    pj4.d("received chunk but definitely cancelled offset=" + ti4Var.e + " size=" + ti4Var.c + " token=" + ti4Var.a);
                    return;
                }
                if (ti4Var.j) {
                    pj4.d("received cancelled chunk after cancelRequests! offset=" + ti4Var.e + " size=" + ti4Var.c + " token=" + ti4Var.a);
                }
                if (!ui4Var.G0.contains(ti4Var)) {
                    if (ui4Var.H0.contains(ti4Var)) {
                        int i16 = 0;
                        boolean z3 = false;
                        while (i16 < ui4Var.G0.size()) {
                            ti4 ti4Var2 = (ti4) ui4Var.G0.get(i16);
                            if (ti4Var2 != null && ti4Var2 != ti4Var) {
                                z = z3;
                                if (ti4Var2.e == ti4Var.e && ti4Var2.c == ti4Var.c) {
                                    pj4.d("received cancelled chunk faster than new one! received=" + ti4Var.a + " new=" + ti4Var2.a);
                                    ArrayList arrayList4 = ui4Var.G0;
                                    if (!z) {
                                        arrayList4.set(i16, ti4Var);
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
                while (i17 < ui4Var.H0.size()) {
                    ti4 ti4Var3 = (ti4) ui4Var.H0.get(i17);
                    if (ti4Var3 != null && ti4Var3 != ti4Var && ti4Var3.e == ti4Var.e && ti4Var3.c == ti4Var.c) {
                        pj4.d("received new chunk faster than cancelled one! received=" + ti4Var.a + " cancelled=" + ti4Var3.a);
                        ui4Var.H0.remove(i17);
                        i17 += -1;
                    }
                    i17++;
                }
                if (g31.a) {
                    StringBuilder sb = new StringBuilder("debug_loading: ");
                    sb.append(ui4Var.L0.getName());
                    sb.append(" time=");
                    sb.append(System.currentTimeMillis() - ti4Var.b);
                    sb.append(" dcId=");
                    sb.append(i14);
                    sb.append(" cdn=");
                    sb.append(ui4Var.u0);
                    sb.append(" conType=");
                    sb.append(i15);
                    sb.append(" reqId");
                    y40.q(ti4Var.a, sb);
                }
                if (ti4Var == ui4Var.f0) {
                    wz8.r(ui4Var.f0.e, new StringBuilder("frame get request completed "));
                    ui4Var.f0 = null;
                }
                if (tL_error != null) {
                    Runnable runnable = ti4Var.l;
                    if (runnable != null) {
                        runnable.run();
                    }
                    if (tL_error.code == -2000) {
                        ui4Var.G0.remove(ti4Var);
                        long j = ui4Var.Q;
                        long j2 = ti4Var.c;
                        ui4Var.Q = j - j2;
                        ArrayList arrayList5 = ui4Var.O;
                        long j3 = ti4Var.e;
                        ui4.l(j3, j2 + j3, arrayList5);
                        return;
                    } else if (mk4.r(tL_error.text)) {
                        ui4Var.n(ti4Var);
                        return;
                    } else if ((tLObject2 instanceof TLRPC.TL_upload_getCdnFile) && tL_error.text.equals("FILE_TOKEN_INVALID")) {
                        ui4Var.u0 = false;
                        ui4Var.c(ti4Var, false, false);
                        ui4Var.q(i15);
                        return;
                    }
                }
                if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                    TLRPC.TL_upload_fileCdnRedirect tL_upload_fileCdnRedirect = (TLRPC.TL_upload_fileCdnRedirect) tLObject;
                    if (!tL_upload_fileCdnRedirect.file_hashes.isEmpty()) {
                        if (ui4Var.q0 == null) {
                            ui4Var.q0 = new HashMap();
                        }
                        for (int i18 = 0; i18 < tL_upload_fileCdnRedirect.file_hashes.size(); i18++) {
                            TLRPC.TL_fileHash tL_fileHash = tL_upload_fileCdnRedirect.file_hashes.get(i18);
                            ui4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    byte[] bArr2 = tL_upload_fileCdnRedirect.encryption_iv;
                    if (bArr2 != null && (bArr = tL_upload_fileCdnRedirect.encryption_key) != null && bArr2.length == 16 && bArr.length == 32) {
                        ui4Var.u0 = true;
                        if (ui4Var.P == null) {
                            ArrayList arrayList6 = new ArrayList();
                            ui4Var.P = arrayList6;
                            arrayList6.add(new si4(0L, ui4Var.q));
                        }
                        ui4Var.y0 = tL_upload_fileCdnRedirect.dc_id;
                        ui4Var.v0 = tL_upload_fileCdnRedirect.encryption_iv;
                        ui4Var.w0 = tL_upload_fileCdnRedirect.encryption_key;
                        ui4Var.x0 = tL_upload_fileCdnRedirect.file_token;
                        ui4Var.c(ti4Var, false, false);
                        ui4Var.q(i15);
                        return;
                    }
                    Runnable runnable2 = ti4Var.l;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                    tL_error2.text = "bad redirect response";
                    tL_error2.code = 400;
                    ui4Var.k(ti4Var, tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_upload_cdnFileReuploadNeeded) {
                    if (!ui4Var.z0) {
                        ui4Var.c(ti4Var, false, false);
                        ui4Var.z0 = true;
                        TLRPC.TL_upload_reuploadCdnFile tL_upload_reuploadCdnFile = new TLRPC.TL_upload_reuploadCdnFile();
                        tL_upload_reuploadCdnFile.file_token = ui4Var.x0;
                        tL_upload_reuploadCdnFile.request_token = ((TLRPC.TL_upload_cdnFileReuploadNeeded) tLObject).request_token;
                        ConnectionsManager.getInstance(ui4Var.R).sendRequest(tL_upload_reuploadCdnFile, new qn7(ui4Var, i15, ti4Var, (byte) 6), null, null, 0, ui4Var.T, 1, true);
                        return;
                    }
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_upload_file) {
                        ti4Var.f = (TLRPC.TL_upload_file) tLObject;
                    } else if (tLObject instanceof TLRPC.TL_upload_webFile) {
                        TLRPC.TL_upload_webFile tL_upload_webFile = (TLRPC.TL_upload_webFile) tLObject;
                        ti4Var.g = tL_upload_webFile;
                        if (ui4Var.b0 == 0 && (i = tL_upload_webFile.size) != 0) {
                            ui4Var.b0 = i;
                        }
                    } else {
                        ti4Var.h = (TLRPC.TL_upload_cdnFile) tLObject;
                    }
                    if (tLObject != null) {
                        int i19 = ui4Var.b1;
                        if (i19 == 50331648) {
                            rjb.c(ui4Var.R).f(tLObject.networkType, 3, tLObject.getObjectSize() + 4);
                        } else if (i19 == 33554432) {
                            rjb.c(ui4Var.R).f(tLObject.networkType, 2, tLObject.getObjectSize() + 4);
                        } else if (i19 == 16777216) {
                            rjb.c(ui4Var.R).f(tLObject.networkType, 4, tLObject.getObjectSize() + 4);
                        } else if (i19 == 67108864) {
                            String str3 = ui4Var.P0;
                            if (str3 != null && (str3.toLowerCase().endsWith("mp3") || ui4Var.P0.toLowerCase().endsWith("m4a"))) {
                                rjb.c(ui4Var.R).f(tLObject.networkType, 7, tLObject.getObjectSize() + 4);
                            } else {
                                rjb.c(ui4Var.R).f(tLObject.networkType, 5, tLObject.getObjectSize() + 4);
                            }
                        }
                    }
                    if (tL_error == null && tLObject != null) {
                        int objectSize = tLObject.getObjectSize();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ui4Var.g1;
                        if (j4 != 0 && elapsedRealtime - ui4Var.h1 <= 2000) {
                            long j5 = ui4Var.i1 + objectSize;
                            ui4Var.i1 = j5;
                            int i20 = ui4Var.j1 + 1;
                            ui4Var.j1 = i20;
                            if (i20 >= 2 && j5 >= 131072) {
                                long j6 = elapsedRealtime - j4;
                                if (j6 >= 500) {
                                    long j7 = j5 << 3;
                                    synchronized (fw3.class) {
                                        if (j7 > 0 && j6 > 0) {
                                            double d = (j7 * 1000.0d) / j6;
                                            long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                            long j8 = fw3.b;
                                            if (j8 != 0 && elapsedRealtime2 - j8 <= 60000) {
                                                d = (d * 0.3d) + (fw3.a * 0.7d);
                                            }
                                            fw3.a = d;
                                            fw3.b = elapsedRealtime2;
                                        }
                                    }
                                    ui4Var.g1 = elapsedRealtime;
                                    ui4Var.i1 = 0L;
                                    ui4Var.j1 = 0;
                                }
                            }
                        } else {
                            ui4Var.g1 = elapsedRealtime;
                            ui4Var.i1 = 0L;
                            ui4Var.j1 = 0;
                        }
                        ui4Var.h1 = elapsedRealtime;
                    }
                    ui4Var.k(ti4Var, tL_error);
                    Runnable runnable3 = ti4Var.l;
                    if (runnable3 != null) {
                        runnable3.run();
                        return;
                    }
                    return;
                }
        }
    }
}
