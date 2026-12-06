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
public final class ln3 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final int e;
    public final TLObject f;

    public ln3(Object obj, Object obj2, int i, int i2, TLObject tLObject, byte b) {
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
                wn3 wn3Var = (wn3) this.b;
                String str = (String) this.c;
                int i2 = this.d;
                int i3 = this.e;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) this.f;
                ArrayList arrayList = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    qm6 qm6Var = new qm6();
                    qm6 qm6Var2 = new qm6();
                    for (int i4 = 0; i4 < messages_messages.chats.size(); i4++) {
                        TLRPC.Chat chat = messages_messages.chats.get(i4);
                        qm6Var.k(chat.id, chat);
                    }
                    for (int i5 = 0; i5 < messages_messages.users.size(); i5++) {
                        TLRPC.User user = messages_messages.users.get(i5);
                        qm6Var2.k(user.id, user);
                    }
                    for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                        k97 k97Var = new k97(wn3Var.t0, messages_messages.messages.get(i6), qm6Var2, qm6Var, false, true);
                        arrayList.add(k97Var);
                        k97Var.L5(str, true);
                    }
                }
                ul.e3(new mn3(wn3Var, i2, i3, tL_error, str, tLObject, tL_messages_search, arrayList, (byte) 0));
                return;
            case 1:
                boolean z2 = true;
                wn3 wn3Var2 = (wn3) this.b;
                String str2 = (String) this.c;
                int i7 = this.d;
                int i8 = this.e;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) this.f;
                int i9 = wn3Var2.t0;
                ArrayList arrayList2 = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                    qm6 qm6Var3 = new qm6();
                    qm6 qm6Var4 = new qm6();
                    int i10 = 0;
                    while (i10 < messages_messages2.chats.size()) {
                        TLRPC.Chat chat2 = messages_messages2.chats.get(i10);
                        qm6Var3.k(chat2.id, chat2);
                        i10++;
                        arrayList2 = arrayList2;
                    }
                    ArrayList arrayList3 = arrayList2;
                    for (int i11 = 0; i11 < messages_messages2.users.size(); i11++) {
                        TLRPC.User user2 = messages_messages2.users.get(i11);
                        qm6Var4.k(user2.id, user2);
                    }
                    int i12 = 0;
                    while (i12 < messages_messages2.messages.size()) {
                        qm6 qm6Var5 = qm6Var3;
                        qm6 qm6Var6 = qm6Var4;
                        k97 k97Var2 = new k97(wn3Var2.t0, messages_messages2.messages.get(i12), qm6Var6, qm6Var5, false, true);
                        arrayList3.add(k97Var2);
                        k97Var2.L5(str2, z2);
                        i12++;
                        qm6Var4 = qm6Var6;
                        qm6Var3 = qm6Var5;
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
                        long B0 = k97.B0(message);
                        if (message.out) {
                            concurrentHashMap = qh7.s1(i9).S;
                        } else {
                            concurrentHashMap = qh7.s1(i9).R;
                        }
                        TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = tL_messages_searchGlobal;
                        if (((Integer) concurrentHashMap.get(Long.valueOf(B0))) == null) {
                            hashSet.add(new Pair(Boolean.valueOf(message.out), Long.valueOf(B0)));
                        }
                        i13++;
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                }
                mn3 mn3Var = new mn3(wn3Var2, i7, i8, tL_error, str2, tLObject, tL_messages_searchGlobal, arrayList2, (byte) 1);
                if (hashSet.isEmpty()) {
                    ul.e3(mn3Var);
                    return;
                } else {
                    gk7.a0(i9).a.b(new ix2(wn3Var2, hashSet, mn3Var, (byte) 7));
                    return;
                }
            default:
                ne4 ne4Var = (ne4) this.b;
                me4 me4Var = (me4) this.c;
                int i14 = this.d;
                int i15 = this.e;
                TLObject tLObject2 = this.f;
                if (me4Var.k) {
                    if4.d("received chunk but definitely cancelled offset=" + me4Var.e + " size=" + me4Var.c + " token=" + me4Var.a);
                    return;
                }
                if (me4Var.j) {
                    if4.d("received cancelled chunk after cancelRequests! offset=" + me4Var.e + " size=" + me4Var.c + " token=" + me4Var.a);
                }
                if (!ne4Var.G0.contains(me4Var)) {
                    if (ne4Var.H0.contains(me4Var)) {
                        int i16 = 0;
                        boolean z3 = false;
                        while (i16 < ne4Var.G0.size()) {
                            me4 me4Var2 = (me4) ne4Var.G0.get(i16);
                            if (me4Var2 != null && me4Var2 != me4Var) {
                                z = z3;
                                if (me4Var2.e == me4Var.e && me4Var2.c == me4Var.c) {
                                    if4.d("received cancelled chunk faster than new one! received=" + me4Var.a + " new=" + me4Var2.a);
                                    ArrayList arrayList4 = ne4Var.G0;
                                    if (!z) {
                                        arrayList4.set(i16, me4Var);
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
                while (i17 < ne4Var.H0.size()) {
                    me4 me4Var3 = (me4) ne4Var.H0.get(i17);
                    if (me4Var3 != null && me4Var3 != me4Var && me4Var3.e == me4Var.e && me4Var3.c == me4Var.c) {
                        if4.d("received new chunk faster than cancelled one! received=" + me4Var.a + " cancelled=" + me4Var3.a);
                        ne4Var.H0.remove(i17);
                        i17 += -1;
                    }
                    i17++;
                }
                if (j21.a) {
                    StringBuilder sb = new StringBuilder("debug_loading: ");
                    sb.append(ne4Var.L0.getName());
                    sb.append(" time=");
                    sb.append(System.currentTimeMillis() - me4Var.b);
                    sb.append(" dcId=");
                    sb.append(i14);
                    sb.append(" cdn=");
                    sb.append(ne4Var.u0);
                    sb.append(" conType=");
                    sb.append(i15);
                    sb.append(" reqId");
                    f10.q(me4Var.a, sb);
                }
                if (me4Var == ne4Var.f0) {
                    er8.q(ne4Var.f0.e, new StringBuilder("frame get request completed "));
                    ne4Var.f0 = null;
                }
                if (tL_error != null) {
                    Runnable runnable = me4Var.l;
                    if (runnable != null) {
                        runnable.run();
                    }
                    if (tL_error.code == -2000) {
                        ne4Var.G0.remove(me4Var);
                        long j = ne4Var.Q;
                        long j2 = me4Var.c;
                        ne4Var.Q = j - j2;
                        ArrayList arrayList5 = ne4Var.O;
                        long j3 = me4Var.e;
                        ne4.l(j3, j2 + j3, arrayList5);
                        return;
                    } else if (eg4.r(tL_error.text)) {
                        ne4Var.n(me4Var);
                        return;
                    } else if ((tLObject2 instanceof TLRPC.TL_upload_getCdnFile) && tL_error.text.equals("FILE_TOKEN_INVALID")) {
                        ne4Var.u0 = false;
                        ne4Var.c(me4Var, false, false);
                        ne4Var.q(i15);
                        return;
                    }
                }
                if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                    TLRPC.TL_upload_fileCdnRedirect tL_upload_fileCdnRedirect = (TLRPC.TL_upload_fileCdnRedirect) tLObject;
                    if (!tL_upload_fileCdnRedirect.file_hashes.isEmpty()) {
                        if (ne4Var.q0 == null) {
                            ne4Var.q0 = new HashMap();
                        }
                        for (int i18 = 0; i18 < tL_upload_fileCdnRedirect.file_hashes.size(); i18++) {
                            TLRPC.TL_fileHash tL_fileHash = tL_upload_fileCdnRedirect.file_hashes.get(i18);
                            ne4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    byte[] bArr2 = tL_upload_fileCdnRedirect.encryption_iv;
                    if (bArr2 != null && (bArr = tL_upload_fileCdnRedirect.encryption_key) != null && bArr2.length == 16 && bArr.length == 32) {
                        ne4Var.u0 = true;
                        if (ne4Var.P == null) {
                            ArrayList arrayList6 = new ArrayList();
                            ne4Var.P = arrayList6;
                            arrayList6.add(new le4(0L, ne4Var.q));
                        }
                        ne4Var.y0 = tL_upload_fileCdnRedirect.dc_id;
                        ne4Var.v0 = tL_upload_fileCdnRedirect.encryption_iv;
                        ne4Var.w0 = tL_upload_fileCdnRedirect.encryption_key;
                        ne4Var.x0 = tL_upload_fileCdnRedirect.file_token;
                        ne4Var.c(me4Var, false, false);
                        ne4Var.q(i15);
                        return;
                    }
                    Runnable runnable2 = me4Var.l;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                    tL_error2.text = "bad redirect response";
                    tL_error2.code = 400;
                    ne4Var.k(me4Var, tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_upload_cdnFileReuploadNeeded) {
                    if (!ne4Var.z0) {
                        ne4Var.c(me4Var, false, false);
                        ne4Var.z0 = true;
                        TLRPC.TL_upload_reuploadCdnFile tL_upload_reuploadCdnFile = new TLRPC.TL_upload_reuploadCdnFile();
                        tL_upload_reuploadCdnFile.file_token = ne4Var.x0;
                        tL_upload_reuploadCdnFile.request_token = ((TLRPC.TL_upload_cdnFileReuploadNeeded) tLObject).request_token;
                        ConnectionsManager.getInstance(ne4Var.R).sendRequest(tL_upload_reuploadCdnFile, new dg7(ne4Var, i15, me4Var, (byte) 6), null, null, 0, ne4Var.T, 1, true);
                        return;
                    }
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_upload_file) {
                        me4Var.f = (TLRPC.TL_upload_file) tLObject;
                    } else if (tLObject instanceof TLRPC.TL_upload_webFile) {
                        TLRPC.TL_upload_webFile tL_upload_webFile = (TLRPC.TL_upload_webFile) tLObject;
                        me4Var.g = tL_upload_webFile;
                        if (ne4Var.b0 == 0 && (i = tL_upload_webFile.size) != 0) {
                            ne4Var.b0 = i;
                        }
                    } else {
                        me4Var.h = (TLRPC.TL_upload_cdnFile) tLObject;
                    }
                    if (tLObject != null) {
                        int i19 = ne4Var.b1;
                        if (i19 == 50331648) {
                            p9b.c(ne4Var.R).f(tLObject.networkType, 3, tLObject.getObjectSize() + 4);
                        } else if (i19 == 33554432) {
                            p9b.c(ne4Var.R).f(tLObject.networkType, 2, tLObject.getObjectSize() + 4);
                        } else if (i19 == 16777216) {
                            p9b.c(ne4Var.R).f(tLObject.networkType, 4, tLObject.getObjectSize() + 4);
                        } else if (i19 == 67108864) {
                            String str3 = ne4Var.P0;
                            if (str3 != null && (str3.toLowerCase().endsWith("mp3") || ne4Var.P0.toLowerCase().endsWith("m4a"))) {
                                p9b.c(ne4Var.R).f(tLObject.networkType, 7, tLObject.getObjectSize() + 4);
                            } else {
                                p9b.c(ne4Var.R).f(tLObject.networkType, 5, tLObject.getObjectSize() + 4);
                            }
                        }
                    }
                    if (tL_error == null && tLObject != null) {
                        int objectSize = tLObject.getObjectSize();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ne4Var.g1;
                        if (j4 != 0 && elapsedRealtime - ne4Var.h1 <= 2000) {
                            long j5 = ne4Var.i1 + objectSize;
                            ne4Var.i1 = j5;
                            int i20 = ne4Var.j1 + 1;
                            ne4Var.j1 = i20;
                            if (i20 >= 2 && j5 >= 131072) {
                                long j6 = elapsedRealtime - j4;
                                if (j6 >= 500) {
                                    long j7 = j5 << 3;
                                    synchronized (ws3.class) {
                                        if (j7 > 0 && j6 > 0) {
                                            double d = (j7 * 1000.0d) / j6;
                                            long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                            long j8 = ws3.b;
                                            if (j8 != 0 && elapsedRealtime2 - j8 <= 60000) {
                                                d = (d * 0.3d) + (ws3.a * 0.7d);
                                            }
                                            ws3.a = d;
                                            ws3.b = elapsedRealtime2;
                                        }
                                    }
                                    ne4Var.g1 = elapsedRealtime;
                                    ne4Var.i1 = 0L;
                                    ne4Var.j1 = 0;
                                }
                            }
                        } else {
                            ne4Var.g1 = elapsedRealtime;
                            ne4Var.i1 = 0L;
                            ne4Var.j1 = 0;
                        }
                        ne4Var.h1 = elapsedRealtime;
                    }
                    ne4Var.k(me4Var, tL_error);
                    Runnable runnable3 = me4Var.l;
                    if (runnable3 != null) {
                        runnable3.run();
                        return;
                    }
                    return;
                }
        }
    }
}
