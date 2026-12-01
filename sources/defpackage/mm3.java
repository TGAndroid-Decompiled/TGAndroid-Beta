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
                ym3 ym3Var = (ym3) this.b;
                String str = (String) this.c;
                int i2 = this.d;
                int i3 = this.e;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) this.f;
                ArrayList arrayList = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    gl6 gl6Var = new gl6();
                    gl6 gl6Var2 = new gl6();
                    for (int i4 = 0; i4 < messages_messages.chats.size(); i4++) {
                        TLRPC.Chat chat = messages_messages.chats.get(i4);
                        gl6Var.k(chat.id, chat);
                    }
                    for (int i5 = 0; i5 < messages_messages.users.size(); i5++) {
                        TLRPC.User user = messages_messages.users.get(i5);
                        gl6Var2.k(user.id, user);
                    }
                    for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                        a87 a87Var = new a87(ym3Var.t0, messages_messages.messages.get(i6), gl6Var2, gl6Var, false, true);
                        arrayList.add(a87Var);
                        a87Var.J5(str, true);
                    }
                }
                gl.d3(new nm3(ym3Var, i2, i3, tL_error, str, tLObject, tL_messages_search, arrayList, (byte) 0));
                return;
            case 1:
                boolean z2 = true;
                ym3 ym3Var2 = (ym3) this.b;
                String str2 = (String) this.c;
                int i7 = this.d;
                int i8 = this.e;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) this.f;
                int i9 = ym3Var2.t0;
                ArrayList arrayList2 = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                    gl6 gl6Var3 = new gl6();
                    gl6 gl6Var4 = new gl6();
                    int i10 = 0;
                    while (i10 < messages_messages2.chats.size()) {
                        TLRPC.Chat chat2 = messages_messages2.chats.get(i10);
                        gl6Var3.k(chat2.id, chat2);
                        i10++;
                        arrayList2 = arrayList2;
                    }
                    ArrayList arrayList3 = arrayList2;
                    for (int i11 = 0; i11 < messages_messages2.users.size(); i11++) {
                        TLRPC.User user2 = messages_messages2.users.get(i11);
                        gl6Var4.k(user2.id, user2);
                    }
                    int i12 = 0;
                    while (i12 < messages_messages2.messages.size()) {
                        gl6 gl6Var5 = gl6Var3;
                        gl6 gl6Var6 = gl6Var4;
                        a87 a87Var2 = new a87(ym3Var2.t0, messages_messages2.messages.get(i12), gl6Var6, gl6Var5, false, true);
                        arrayList3.add(a87Var2);
                        a87Var2.J5(str2, z2);
                        i12++;
                        gl6Var4 = gl6Var6;
                        gl6Var3 = gl6Var5;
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
                        long B0 = a87.B0(message);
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
                nm3 nm3Var = new nm3(ym3Var2, i7, i8, tL_error, str2, tLObject, tL_messages_searchGlobal, arrayList2, (byte) 1);
                if (hashSet.isEmpty()) {
                    gl.d3(nm3Var);
                    return;
                } else {
                    vi7.a0(i9).a.c(new kw2(ym3Var2, hashSet, nm3Var, (byte) 7));
                    return;
                }
            default:
                fd4 fd4Var = (fd4) this.b;
                ed4 ed4Var = (ed4) this.c;
                int i14 = this.d;
                int i15 = this.e;
                TLObject tLObject2 = this.f;
                if (ed4Var.k) {
                    ae4.d("received chunk but definitely cancelled offset=" + ed4Var.e + " size=" + ed4Var.c + " token=" + ed4Var.a);
                    return;
                }
                if (ed4Var.j) {
                    ae4.d("received cancelled chunk after cancelRequests! offset=" + ed4Var.e + " size=" + ed4Var.c + " token=" + ed4Var.a);
                }
                if (!fd4Var.G0.contains(ed4Var)) {
                    if (fd4Var.H0.contains(ed4Var)) {
                        int i16 = 0;
                        boolean z3 = false;
                        while (i16 < fd4Var.G0.size()) {
                            ed4 ed4Var2 = (ed4) fd4Var.G0.get(i16);
                            if (ed4Var2 != null && ed4Var2 != ed4Var) {
                                z = z3;
                                if (ed4Var2.e == ed4Var.e && ed4Var2.c == ed4Var.c) {
                                    ae4.d("received cancelled chunk faster than new one! received=" + ed4Var.a + " new=" + ed4Var2.a);
                                    ArrayList arrayList4 = fd4Var.G0;
                                    if (!z) {
                                        arrayList4.set(i16, ed4Var);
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
                while (i17 < fd4Var.H0.size()) {
                    ed4 ed4Var3 = (ed4) fd4Var.H0.get(i17);
                    if (ed4Var3 != null && ed4Var3 != ed4Var && ed4Var3.e == ed4Var.e && ed4Var3.c == ed4Var.c) {
                        ae4.d("received new chunk faster than cancelled one! received=" + ed4Var.a + " cancelled=" + ed4Var3.a);
                        fd4Var.H0.remove(i17);
                        i17 += -1;
                    }
                    i17++;
                }
                if (r11.a) {
                    StringBuilder sb = new StringBuilder("debug_loading: ");
                    sb.append(fd4Var.L0.getName());
                    sb.append(" time=");
                    sb.append(System.currentTimeMillis() - ed4Var.b);
                    sb.append(" dcId=");
                    sb.append(i14);
                    sb.append(" cdn=");
                    sb.append(fd4Var.u0);
                    sb.append(" conType=");
                    sb.append(i15);
                    sb.append(" reqId");
                    m00.q(ed4Var.a, sb);
                }
                if (ed4Var == fd4Var.f0) {
                    yo8.q(fd4Var.f0.e, new StringBuilder("frame get request completed "));
                    fd4Var.f0 = null;
                }
                if (tL_error != null) {
                    Runnable runnable = ed4Var.l;
                    if (runnable != null) {
                        runnable.run();
                    }
                    if (tL_error.code == -2000) {
                        fd4Var.G0.remove(ed4Var);
                        long j = fd4Var.Q;
                        long j2 = ed4Var.c;
                        fd4Var.Q = j - j2;
                        ArrayList arrayList5 = fd4Var.O;
                        long j3 = ed4Var.e;
                        fd4.l(j3, j2 + j3, arrayList5);
                        return;
                    } else if (ve4.r(tL_error.text)) {
                        fd4Var.n(ed4Var);
                        return;
                    } else if ((tLObject2 instanceof TLRPC.TL_upload_getCdnFile) && tL_error.text.equals("FILE_TOKEN_INVALID")) {
                        fd4Var.u0 = false;
                        fd4Var.c(ed4Var, false, false);
                        fd4Var.q(i15);
                        return;
                    }
                }
                if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                    TLRPC.TL_upload_fileCdnRedirect tL_upload_fileCdnRedirect = (TLRPC.TL_upload_fileCdnRedirect) tLObject;
                    if (!tL_upload_fileCdnRedirect.file_hashes.isEmpty()) {
                        if (fd4Var.q0 == null) {
                            fd4Var.q0 = new HashMap();
                        }
                        for (int i18 = 0; i18 < tL_upload_fileCdnRedirect.file_hashes.size(); i18++) {
                            TLRPC.TL_fileHash tL_fileHash = tL_upload_fileCdnRedirect.file_hashes.get(i18);
                            fd4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    byte[] bArr2 = tL_upload_fileCdnRedirect.encryption_iv;
                    if (bArr2 != null && (bArr = tL_upload_fileCdnRedirect.encryption_key) != null && bArr2.length == 16 && bArr.length == 32) {
                        fd4Var.u0 = true;
                        if (fd4Var.P == null) {
                            ArrayList arrayList6 = new ArrayList();
                            fd4Var.P = arrayList6;
                            arrayList6.add(new dd4(0L, fd4Var.q));
                        }
                        fd4Var.y0 = tL_upload_fileCdnRedirect.dc_id;
                        fd4Var.v0 = tL_upload_fileCdnRedirect.encryption_iv;
                        fd4Var.w0 = tL_upload_fileCdnRedirect.encryption_key;
                        fd4Var.x0 = tL_upload_fileCdnRedirect.file_token;
                        fd4Var.c(ed4Var, false, false);
                        fd4Var.q(i15);
                        return;
                    }
                    Runnable runnable2 = ed4Var.l;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                    tL_error2.text = "bad redirect response";
                    tL_error2.code = 400;
                    fd4Var.k(ed4Var, tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_upload_cdnFileReuploadNeeded) {
                    if (!fd4Var.z0) {
                        fd4Var.c(ed4Var, false, false);
                        fd4Var.z0 = true;
                        TLRPC.TL_upload_reuploadCdnFile tL_upload_reuploadCdnFile = new TLRPC.TL_upload_reuploadCdnFile();
                        tL_upload_reuploadCdnFile.file_token = fd4Var.x0;
                        tL_upload_reuploadCdnFile.request_token = ((TLRPC.TL_upload_cdnFileReuploadNeeded) tLObject).request_token;
                        ConnectionsManager.getInstance(fd4Var.R).sendRequest(tL_upload_reuploadCdnFile, new se7(fd4Var, i15, ed4Var, (byte) 6), null, null, 0, fd4Var.T, 1, true);
                        return;
                    }
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_upload_file) {
                        ed4Var.f = (TLRPC.TL_upload_file) tLObject;
                    } else if (tLObject instanceof TLRPC.TL_upload_webFile) {
                        TLRPC.TL_upload_webFile tL_upload_webFile = (TLRPC.TL_upload_webFile) tLObject;
                        ed4Var.g = tL_upload_webFile;
                        if (fd4Var.b0 == 0 && (i = tL_upload_webFile.size) != 0) {
                            fd4Var.b0 = i;
                        }
                    } else {
                        ed4Var.h = (TLRPC.TL_upload_cdnFile) tLObject;
                    }
                    if (tLObject != null) {
                        int i19 = fd4Var.b1;
                        if (i19 == 50331648) {
                            z6b.c(fd4Var.R).f(tLObject.networkType, 3, tLObject.getObjectSize() + 4);
                        } else if (i19 == 33554432) {
                            z6b.c(fd4Var.R).f(tLObject.networkType, 2, tLObject.getObjectSize() + 4);
                        } else if (i19 == 16777216) {
                            z6b.c(fd4Var.R).f(tLObject.networkType, 4, tLObject.getObjectSize() + 4);
                        } else if (i19 == 67108864) {
                            String str3 = fd4Var.P0;
                            if (str3 != null && (str3.toLowerCase().endsWith("mp3") || fd4Var.P0.toLowerCase().endsWith("m4a"))) {
                                z6b.c(fd4Var.R).f(tLObject.networkType, 7, tLObject.getObjectSize() + 4);
                            } else {
                                z6b.c(fd4Var.R).f(tLObject.networkType, 5, tLObject.getObjectSize() + 4);
                            }
                        }
                    }
                    if (tL_error == null && tLObject != null) {
                        int objectSize = tLObject.getObjectSize();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = fd4Var.g1;
                        if (j4 != 0 && elapsedRealtime - fd4Var.h1 <= 2000) {
                            long j5 = fd4Var.i1 + objectSize;
                            fd4Var.i1 = j5;
                            int i20 = fd4Var.j1 + 1;
                            fd4Var.j1 = i20;
                            if (i20 >= 2 && j5 >= 131072) {
                                long j6 = elapsedRealtime - j4;
                                if (j6 >= 500) {
                                    long j7 = j5 << 3;
                                    synchronized (xr3.class) {
                                        if (j7 > 0 && j6 > 0) {
                                            double d = (j7 * 1000.0d) / j6;
                                            long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                            long j8 = xr3.b;
                                            if (j8 != 0 && elapsedRealtime2 - j8 <= 60000) {
                                                d = (d * 0.3d) + (xr3.a * 0.7d);
                                            }
                                            xr3.a = d;
                                            xr3.b = elapsedRealtime2;
                                        }
                                    }
                                    fd4Var.g1 = elapsedRealtime;
                                    fd4Var.i1 = 0L;
                                    fd4Var.j1 = 0;
                                }
                            }
                        } else {
                            fd4Var.g1 = elapsedRealtime;
                            fd4Var.i1 = 0L;
                            fd4Var.j1 = 0;
                        }
                        fd4Var.h1 = elapsedRealtime;
                    }
                    fd4Var.k(ed4Var, tL_error);
                    Runnable runnable3 = ed4Var.l;
                    if (runnable3 != null) {
                        runnable3.run();
                        return;
                    }
                    return;
                }
        }
    }
}
