package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import java.io.File;
import java.io.FileOutputStream;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class nh7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public nh7(ld8 ld8Var, View view, bd9 bd9Var, boolean z, boolean z2) {
        this.a = (byte) 12;
        this.c = ld8Var;
        this.d = view;
        this.e = bd9Var;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        char c;
        int size;
        boolean z;
        boolean z2;
        wn6 wn6Var;
        boolean z3;
        Integer num;
        int i2;
        int i3;
        int i4;
        ArrayList arrayList;
        Integer num2;
        Integer num3;
        Integer num4;
        int i5;
        int i6;
        byte[] bArr;
        byte[] bArr2;
        ?? r13;
        long h;
        boolean z4;
        int i7;
        int i8;
        Bitmap.CompressFormat compressFormat;
        boolean z5;
        String[] split;
        Object obj = null;
        r9 = null;
        byte[] bArr3 = null;
        switch (this.a) {
            case 0:
                xi7 xi7Var = (xi7) this.c;
                boolean z6 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                if (z6) {
                    i = 0;
                    xi7Var.getNotificationCenter().k(2, 64);
                } else {
                    i = 0;
                }
                xi7Var.A5(i, -updates.chat_id, arrayList2);
                xi7Var.getNotificationCenter().k(3, new Object[i]);
                return;
            case 1:
                bi7 bi7Var = (bi7) this.c;
                TLObject tLObject = (TLObject) this.e;
                boolean z7 = this.b;
                int i9 = bi7Var.a;
                ArrayList arrayList3 = bi7Var.e;
                if (((int[]) this.d)[0] == bi7Var.f) {
                    bi7Var.c = false;
                    bi7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        xi7.s1(i9).d4(messages_chats.chats, false);
                        if (z7) {
                            arrayList3.clear();
                        }
                        arrayList3.addAll(messages_chats.chats);
                        if (messages_chats instanceof TLRPC.TL_messages_chatsSlice) {
                            size = messages_chats.count;
                        } else {
                            size = messages_chats.chats.size();
                        }
                        bi7Var.g = size;
                        if (arrayList3.size() >= bi7Var.g) {
                            z = true;
                        } else {
                            z = false;
                        }
                        bi7Var.d = z;
                        c = 1;
                    } else {
                        c = 1;
                        bi7Var.d = true;
                    }
                    dv7 f = dv7.f(i9);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(bi7Var.b);
                    objArr[c] = bi7Var;
                    f.k(244, objArr);
                    return;
                }
                return;
            case 2:
                ((ml7) this.c).p1((List) this.d, (List) this.e, this.b);
                return;
            case 3:
                ((ft7) this.c).d0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 4:
                boolean z8 = this.b;
                glc glcVar = (glc) this.d;
                HashSet hashSet = (HashSet) this.e;
                bm.w1((EditTextBoldCursor) this.c);
                if (z8 && glcVar != null) {
                    glcVar.a(hashSet);
                    return;
                }
                return;
            case 5:
                nt7 nt7Var = (nt7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                bo1 bo1Var = (bo1) this.e;
                boolean z9 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    nt7Var.a().k4(tL_contacts_resolvedPeer.users, false);
                    nt7Var.a().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = gi3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        obj = nt7Var.a().X1(Long.valueOf(n));
                    } else {
                        obj = nt7Var.a().M0(Long.valueOf(-n));
                    }
                } else {
                    nt7Var.getClass();
                }
                bo1Var.a(obj, Boolean.valueOf(z9));
                return;
            case 6:
                cx7 cx7Var = (cx7) this.c;
                wn6 wn6Var2 = (wn6) this.d;
                boolean z10 = this.b;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = cx7Var.b;
                wn6 wn6Var3 = cx7Var.c;
                wn6 wn6Var4 = cx7Var.f;
                int i10 = cx7Var.J;
                cx7Var.getAccountInstance().d();
                Integer num5 = 0;
                int i11 = 0;
                while (i11 < wn6Var2.m()) {
                    long j = wn6Var2.j(i11);
                    SparseArray sparseArray = (SparseArray) wn6Var3.f(j);
                    if (sparseArray == null) {
                        wn6Var = wn6Var2;
                        z3 = z10;
                        num = num5;
                        i2 = i11;
                    } else {
                        ArrayList arrayList6 = (ArrayList) wn6Var2.f(j);
                        int size2 = arrayList6.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            wn6 wn6Var5 = wn6Var2;
                            int intValue = ((Integer) arrayList6.get(i12)).intValue();
                            boolean z11 = z10;
                            pa7 pa7Var = (pa7) sparseArray.get(intValue);
                            Integer num6 = num5;
                            if (pa7Var == null || pa7Var.J || (z11 && !pa7Var.I)) {
                                i3 = i11;
                                i4 = size2;
                                arrayList = arrayList6;
                            } else {
                                i3 = i11;
                                long B0 = pa7.B0(pa7Var.k);
                                Integer num7 = (Integer) wn6Var4.f(B0);
                                if (num7 == null) {
                                    num2 = num6;
                                } else {
                                    num2 = num7;
                                }
                                int intValue2 = num2.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    i4 = size2;
                                    cx7Var.e.l(B0);
                                    Integer num8 = num2;
                                    arrayList = arrayList6;
                                    num3 = num8;
                                    num4 = num6;
                                } else {
                                    i4 = size2;
                                    Integer num9 = num2;
                                    arrayList = arrayList6;
                                    num3 = num9;
                                    num4 = valueOf;
                                }
                                if (!num4.equals(num3)) {
                                    Integer num10 = num3;
                                    if (!cx7Var.getMessagesController().n2(B0)) {
                                        boolean v2 = cx7Var.getMessagesController().v2(B0);
                                        int i13 = cx7Var.J;
                                        if (v2) {
                                            if (num10.intValue() > 0) {
                                                i5 = 1;
                                            } else {
                                                i5 = 0;
                                            }
                                            int i14 = i13 - i5;
                                            cx7Var.J = i14;
                                            if (num4.intValue() > 0) {
                                                i6 = 1;
                                            } else {
                                                i6 = 0;
                                            }
                                            cx7Var.J = i14 + i6;
                                        } else {
                                            int intValue3 = i13 - num10.intValue();
                                            cx7Var.J = intValue3;
                                            cx7Var.J = num4.intValue() + intValue3;
                                        }
                                    }
                                    wn6Var4.k(B0, num4);
                                }
                                if (num4.intValue() == 0) {
                                    wn6Var4.l(B0);
                                    cx7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList5.remove(pa7Var);
                                cx7Var.a.remove(pa7Var);
                                if (cx7.y(pa7Var)) {
                                    cx7Var.K--;
                                }
                                arrayList4.add(pa7Var);
                            }
                            i12++;
                            num5 = num6;
                            i11 = i3;
                            wn6Var2 = wn6Var5;
                            z10 = z11;
                            size2 = i4;
                            arrayList6 = arrayList;
                        }
                        wn6Var = wn6Var2;
                        z3 = z10;
                        num = num5;
                        i2 = i11;
                        if (sparseArray.size() == 0) {
                            wn6Var3.l(j);
                        }
                    }
                    i11 = i2 + 1;
                    num5 = num;
                    wn6Var2 = wn6Var;
                    z10 = z3;
                }
                if (!arrayList4.isEmpty()) {
                    bm.f3(new rw7(cx7Var, arrayList4, (byte) 1));
                }
                if (i10 != cx7Var.J) {
                    if (!cx7Var.L) {
                        arrayList5.clear();
                        cx7Var.Z(cx7Var.L);
                    } else {
                        if (cx7Var.M > cx7Var.getConnectionsManager().getCurrentTime()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        cx7Var.Q(z2);
                    }
                    bm.f3(new vw7(cx7Var, wn6Var4.m(), (byte) 1));
                }
                cx7Var.L = false;
                if (cx7Var.S) {
                    cx7Var.S(cx7Var.t());
                    return;
                }
                return;
            case 7:
                i58 i58Var = (i58) this.c;
                boolean z12 = this.b;
                i58Var.f.f(new g58(i58Var, (oy) this.d, (byte) 0));
                i58Var.f.f(new g58(i58Var, (oy) this.e, (byte) 0));
                i58Var.E = z12;
                return;
            case 8:
                m88 m88Var = (m88) this.c;
                boolean z13 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                w88 w88Var = m88Var.e;
                w88Var.e1 = ((TL_account.passwordSettings) this.d).email;
                if (z13) {
                    w88Var.f1 = w88Var.Q0;
                }
                byte[] bArr5 = w88Var.d1;
                byte[] bArr6 = w88Var.f1;
                if (bArr5 != null && bArr5.length == 32) {
                    byte[] bArr7 = new byte[32];
                    System.arraycopy(bArr6, 0, bArr7, 0, 32);
                    byte[] bArr8 = new byte[16];
                    System.arraycopy(bArr6, 32, bArr8, 0, 16);
                    byte[] bArr9 = new byte[32];
                    System.arraycopy(bArr5, 0, bArr9, 0, 32);
                    Utilities.b(bArr9, bArr7, bArr8, 0, 32, 0, 0);
                    bArr3 = bArr9;
                }
                if (w88.S0(bArr3, Long.valueOf(w88Var.c1)) && bArr4.length != 0 && w88Var.c1 != 0) {
                    if (w88Var.c == 0) {
                        ConnectionsManager.getInstance(w88.y0(w88Var)).sendRequest(new TL_account.getAllSecureValues(), new j88(m88Var, (byte) 1));
                        return;
                    } else {
                        m88Var.a();
                        return;
                    }
                } else if (z13) {
                    njc.h(w88.x0(w88Var)).t();
                    w88Var.O0 = (byte) 0;
                    w88Var.V1();
                    return;
                } else {
                    TL_account.authorizationForm authorizationform = w88Var.E;
                    if (authorizationform != null) {
                        authorizationform.values.clear();
                        w88Var.E.errors.clear();
                    }
                    byte[] bArr10 = w88Var.d1;
                    if (bArr10 != null && bArr10.length != 0) {
                        m88Var.b();
                        return;
                    } else {
                        Utilities.e.b(new sj7(m88Var, m88Var.b, m88Var.d, (byte) 24));
                        return;
                    }
                }
            case 9:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z14 = this.b;
                w88 w88Var2 = ((m88) this.c).e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    w88Var2.K = password;
                    TwoStepVerificationActivity.f0(password);
                    w88Var2.E1(z14);
                    return;
                }
                return;
            case 10:
                m88 m88Var2 = (m88) this.c;
                String str = (String) this.e;
                boolean z15 = this.b;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) ((TLObject) this.d);
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings.secure_settings;
                w88 w88Var3 = m88Var2.e;
                if (tL_secureSecretSettings != null) {
                    w88Var3.d1 = tL_secureSecretSettings.secure_secret;
                    w88Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        w88Var3.f1 = Utilities.s(bArr, bm.j1(str), bArr);
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                        byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                        w88Var3.f1 = Utilities.m(bm.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                        bArr2 = bArr11;
                        bm.f3(new nh7(m88Var2, passwordsettings, z15, bArr2, (byte) 8));
                        return;
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                        bm.f3(new o28(m88Var2, (byte) 7));
                        return;
                    } else {
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = w88Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        w88Var3.f1 = Utilities.m(bm.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    w88Var3.d1 = null;
                    w88Var3.c1 = 0L;
                }
                bArr2 = bArr;
                bm.f3(new nh7(m88Var2, passwordsettings, z15, bArr2, (byte) 8));
                return;
            case 11:
                p pVar = (p) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                boolean z16 = this.b;
                pVar.getClass();
                if (tL_error2 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject4;
                    pVar.b0 = password2;
                    TwoStepVerificationActivity.f0(password2);
                    pVar.G0(z16);
                    return;
                }
                return;
            case 12:
                ld8 ld8Var = (ld8) this.c;
                bd9 bd9Var = (bd9) this.e;
                boolean z17 = this.b;
                ie8 ie8Var = ld8Var.a;
                dk.X(ie8Var.c2, ie8Var.b1, 1, new hx1(ld8Var, z17, bd9Var, (View) this.d));
                return;
            case 13:
                e eVar = (e) this.d;
                boolean z18 = this.b;
                gq9 gq9Var = (gq9) this.e;
                String trim = ((EditTextBoldCursor) this.c).getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    wq9.k(eVar, z18, new gg8(gq9Var, trim, (byte) 22));
                    return;
                }
                return;
            case 14:
                fx9 fx9Var = (fx9) this.c;
                zv9 zv9Var = (zv9) this.d;
                boolean z19 = this.b;
                bx9 bx9Var = (bx9) this.e;
                long j2 = fx9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    zv9Var.g();
                    h = zv9Var.h();
                    qv9 qv9Var = fx9Var.m;
                    ?? sb = new StringBuilder("active output finalized: size=");
                    r13 = zv9Var.a.length();
                    sb.append(r13);
                    sb.append(", durationMs=");
                    sb.append(h);
                    sb.append(", elapsedMs=");
                    sb.append(fx9.f(nanoTime));
                    qv9Var.b(sb.toString());
                    fx9Var.g();
                    if (h > j2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                } catch (Exception e) {
                    e = e;
                    r13 = fx9Var;
                }
                try {
                    if (z19 && !z4) {
                        File file = zv9Var.a;
                        ?? r0 = fx9Var.k;
                        ?? uw9Var = new uw9(fx9Var, bx9Var, file, h, true);
                        r0.execute(uw9Var);
                        fx9Var = uw9Var;
                    } else {
                        File file2 = zv9Var.a;
                        try {
                            synchronized (zv9Var) {
                                try {
                                    i7 = zv9Var.t;
                                } finally {
                                    th = th;
                                    File file3 = file2;
                                    while (true) {
                                        try {
                                            try {
                                            } catch (Throwable th) {
                                                th = th;
                                                k7f.c(file3);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    }
                                }
                            }
                            long min = Math.min(j2, h);
                            if (z4) {
                                i8 = 1;
                            } else {
                                i8 = 2;
                            }
                            fx9Var.u(file2, i7, 0L, min, z19, i8);
                            k7f.c(file2);
                            fx9Var = fx9Var;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                    return;
                } catch (Exception e2) {
                    e = e2;
                    r13.i.post(new sw9(r13, e, (byte) 2));
                    return;
                }
            case 15:
                nfa nfaVar = (nfa) this.c;
                pfa pfaVar = (pfa) this.e;
                boolean z20 = this.b;
                nfaVar.a = qfa.B(((k5) this.d).a).z(pfaVar.c, pfaVar.a, pfaVar.x);
                if (z20 && pfaVar.r) {
                    new File(pfaVar.c).delete();
                }
                nfaVar.c.countDown();
                return;
            case 16:
                fia fiaVar = (fia) this.c;
                e23 e23Var = (e23) this.d;
                p74 p74Var = (p74) this.e;
                boolean z21 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                fiaVar.b.e(e23Var, p74Var.a, z21);
                return;
            case 17:
                TLObject tLObject5 = (TLObject) this.d;
                boolean z22 = this.b;
                de deVar = (de) this.e;
                fdb fdbVar = ((ucb) this.c).a;
                if (tLObject5 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject5;
                    dy6.d0(njc.t0).M1(tL_messages_stickerSet, true);
                    if (z22) {
                        dy6.d0(njc.t0).i2(null, tLObject5, 0, null, false, false);
                    } else {
                        fdbVar.I1 = tL_messages_stickerSet;
                        fdbVar.G0();
                        fdbVar.O0();
                    }
                }
                deVar.dismiss();
                return;
            case 18:
                pgb pgbVar = (pgb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z23 = this.b;
                Runnable runnable = (Runnable) this.e;
                pgbVar.getClass();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(pgbVar.Z0);
                    if (z23) {
                        compressFormat = Bitmap.CompressFormat.WEBP;
                    } else {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    }
                    bitmap.compress(compressFormat, 90, fileOutputStream);
                } catch (Exception e3) {
                    mf4.g(e3, false);
                    if (z23) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(pgbVar.Z0));
                        } catch (Exception e4) {
                            mf4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                bm.f3(runnable);
                return;
            case 19:
                String[] strArr = (String[]) this.c;
                mwb mwbVar = (mwb) this.d;
                boolean z24 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    nwb.f0 = nwb.im.get(nwb.g5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        nwb.g0 = str2;
                        String absolutePath = k4d.d(str2).getAbsolutePath();
                        try {
                            String str3 = mwbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(mwbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        mwbVar.c = absolutePath;
                        Uri parse = Uri.parse(nwb.g0);
                        mwbVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i15 = 0; i15 < split.length; i15++) {
                                if ("blur".equals(split[i15])) {
                                    mwbVar.h = true;
                                } else if ("motion".equals(split[i15])) {
                                    mwbVar.n = true;
                                }
                            }
                        }
                        Utilities.z(parse.getQueryParameter("intensity"));
                        mwbVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                mwbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && bm.T1(queryParameter2.charAt(6))) {
                                    mwbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && bm.T1(queryParameter2.charAt(13))) {
                                    mwbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && bm.T1(queryParameter2.charAt(20))) {
                                    mwbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                mwbVar.y = Utilities.z(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (mwbVar.c != null) {
                                new File(mwbVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        mwbVar.c = null;
                        nwb.g0 = null;
                    }
                    if (!z24 && nwb.M == null) {
                        nwb.K = mwbVar;
                        if (nwb.I == nwb.J) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            nwb.T = 2000;
                            nwb.U = SystemClock.elapsedRealtime();
                            bm.g3(new lm6((byte) 5), 2100L);
                        }
                    }
                    nwb.I = mwbVar;
                    nwb.t1(false, false);
                } catch (Exception e5) {
                    mf4.g(e5, true);
                }
                if (nwb.M == null && !nwb.Q) {
                    xi7.s1(mwbVar.F).J4(mwbVar, mwbVar.i(false), z24, false);
                }
                c1Var.run();
                return;
            case 20:
                ((fgc) this.c).x0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.d, (TLRPC.TL_error) this.e, this.b);
                return;
        }
    }

    public nh7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public nh7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public nh7(Object obj, boolean z, Object obj2, AbstractCollection abstractCollection, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = abstractCollection;
    }
}
