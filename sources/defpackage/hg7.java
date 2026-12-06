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
public final class hg7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public hg7(gc8 gc8Var, View view, wb9 wb9Var, boolean z, boolean z2) {
        this.a = (byte) 12;
        this.c = gc8Var;
        this.d = view;
        this.e = wb9Var;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        char c;
        int size;
        boolean z;
        boolean z2;
        qm6 qm6Var;
        boolean z3;
        Integer num;
        int i2;
        int i3;
        ArrayList arrayList;
        int i4;
        Integer num2;
        Integer num3;
        Integer num4;
        int i5;
        int i6;
        byte[] bArr;
        byte[] bArr2;
        ?? r12;
        boolean z4;
        int i7;
        int i8;
        Bitmap.CompressFormat compressFormat;
        boolean z5;
        String[] split;
        Object obj = null;
        r8 = null;
        byte[] bArr3 = null;
        switch (this.a) {
            case 0:
                qh7 qh7Var = (qh7) this.c;
                boolean z6 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                if (z6) {
                    i = 0;
                    qh7Var.getNotificationCenter().k(2, 64);
                } else {
                    i = 0;
                }
                qh7Var.A5(i, -updates.chat_id, arrayList2);
                qh7Var.getNotificationCenter().k(3, new Object[i]);
                return;
            case 1:
                ug7 ug7Var = (ug7) this.c;
                TLObject tLObject = (TLObject) this.e;
                boolean z7 = this.b;
                int i9 = ug7Var.a;
                ArrayList arrayList3 = ug7Var.e;
                if (((int[]) this.d)[0] == ug7Var.f) {
                    ug7Var.c = false;
                    ug7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        qh7.s1(i9).d4(messages_chats.chats, false);
                        if (z7) {
                            arrayList3.clear();
                        }
                        arrayList3.addAll(messages_chats.chats);
                        if (messages_chats instanceof TLRPC.TL_messages_chatsSlice) {
                            size = messages_chats.count;
                        } else {
                            size = messages_chats.chats.size();
                        }
                        ug7Var.g = size;
                        if (arrayList3.size() >= ug7Var.g) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ug7Var.d = z;
                        c = 1;
                    } else {
                        c = 1;
                        ug7Var.d = true;
                    }
                    yt7 f = yt7.f(i9);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(ug7Var.b);
                    objArr[c] = ug7Var;
                    f.k(244, objArr);
                    return;
                }
                return;
            case 2:
                ((gk7) this.c).p1((List) this.d, (List) this.e, this.b);
                return;
            case 3:
                ((yr7) this.c).d0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 4:
                boolean z8 = this.b;
                mkc mkcVar = (mkc) this.d;
                HashSet hashSet = (HashSet) this.e;
                ul.v1((EditTextBoldCursor) this.c);
                if (z8 && mkcVar != null) {
                    mkcVar.a(hashSet);
                    return;
                }
                return;
            case 5:
                hs7 hs7Var = (hs7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                wn1 wn1Var = (wn1) this.e;
                boolean z9 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    hs7Var.a().k4(tL_contacts_resolvedPeer.users, false);
                    hs7Var.a().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = ai3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        obj = hs7Var.a().X1(Long.valueOf(n));
                    } else {
                        obj = hs7Var.a().M0(Long.valueOf(-n));
                    }
                } else {
                    hs7Var.getClass();
                }
                wn1Var.a(obj, Boolean.valueOf(z9));
                return;
            case 6:
                xv7 xv7Var = (xv7) this.c;
                qm6 qm6Var2 = (qm6) this.d;
                boolean z10 = this.b;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = xv7Var.b;
                qm6 qm6Var3 = xv7Var.c;
                qm6 qm6Var4 = xv7Var.f;
                int i10 = xv7Var.J;
                xv7Var.getAccountInstance().d();
                Integer num5 = 0;
                int i11 = 0;
                while (i11 < qm6Var2.m()) {
                    long j = qm6Var2.j(i11);
                    SparseArray sparseArray = (SparseArray) qm6Var3.f(j);
                    if (sparseArray == null) {
                        qm6Var = qm6Var2;
                        z3 = z10;
                        num = num5;
                        i2 = i11;
                    } else {
                        ArrayList arrayList6 = (ArrayList) qm6Var2.f(j);
                        int i12 = 0;
                        for (int size2 = arrayList6.size(); i12 < size2; size2 = i4) {
                            qm6 qm6Var5 = qm6Var2;
                            int intValue = ((Integer) arrayList6.get(i12)).intValue();
                            boolean z11 = z10;
                            k97 k97Var = (k97) sparseArray.get(intValue);
                            Integer num6 = num5;
                            if (k97Var == null || k97Var.J || (z11 && !k97Var.I)) {
                                i3 = i11;
                                arrayList = arrayList6;
                                i4 = size2;
                            } else {
                                i3 = i11;
                                long B0 = k97.B0(k97Var.k);
                                Integer num7 = (Integer) qm6Var4.f(B0);
                                if (num7 == null) {
                                    num2 = num6;
                                } else {
                                    num2 = num7;
                                }
                                int intValue2 = num2.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList6;
                                    xv7Var.e.l(B0);
                                    Integer num8 = num2;
                                    i4 = size2;
                                    num3 = num8;
                                    num4 = num6;
                                } else {
                                    arrayList = arrayList6;
                                    Integer num9 = num2;
                                    i4 = size2;
                                    num3 = num9;
                                    num4 = valueOf;
                                }
                                if (!num4.equals(num3)) {
                                    Integer num10 = num3;
                                    if (!xv7Var.getMessagesController().n2(B0)) {
                                        boolean v2 = xv7Var.getMessagesController().v2(B0);
                                        int i13 = xv7Var.J;
                                        if (v2) {
                                            if (num10.intValue() > 0) {
                                                i5 = 1;
                                            } else {
                                                i5 = 0;
                                            }
                                            int i14 = i13 - i5;
                                            xv7Var.J = i14;
                                            if (num4.intValue() > 0) {
                                                i6 = 1;
                                            } else {
                                                i6 = 0;
                                            }
                                            xv7Var.J = i14 + i6;
                                        } else {
                                            int intValue3 = i13 - num10.intValue();
                                            xv7Var.J = intValue3;
                                            xv7Var.J = num4.intValue() + intValue3;
                                        }
                                    }
                                    qm6Var4.k(B0, num4);
                                }
                                if (num4.intValue() == 0) {
                                    qm6Var4.l(B0);
                                    xv7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList5.remove(k97Var);
                                xv7Var.a.remove(k97Var);
                                if (xv7.y(k97Var)) {
                                    xv7Var.K--;
                                }
                                arrayList4.add(k97Var);
                            }
                            i12++;
                            num5 = num6;
                            i11 = i3;
                            qm6Var2 = qm6Var5;
                            z10 = z11;
                            arrayList6 = arrayList;
                        }
                        qm6Var = qm6Var2;
                        z3 = z10;
                        num = num5;
                        i2 = i11;
                        if (sparseArray.size() == 0) {
                            qm6Var3.l(j);
                        }
                    }
                    i11 = i2 + 1;
                    num5 = num;
                    qm6Var2 = qm6Var;
                    z10 = z3;
                }
                if (!arrayList4.isEmpty()) {
                    ul.e3(new mv7(xv7Var, arrayList4, (byte) 1));
                }
                if (i10 != xv7Var.J) {
                    if (!xv7Var.L) {
                        arrayList5.clear();
                        xv7Var.Z(xv7Var.L);
                    } else {
                        if (xv7Var.M > xv7Var.getConnectionsManager().getCurrentTime()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        xv7Var.Q(z2);
                    }
                    ul.e3(new qv7(xv7Var, qm6Var4.m(), (byte) 1));
                }
                xv7Var.L = false;
                if (xv7Var.S) {
                    xv7Var.S(xv7Var.t());
                    return;
                }
                return;
            case 7:
                a48 a48Var = (a48) this.c;
                boolean z12 = this.b;
                a48Var.f.f(new y38(a48Var, (jy) this.d, (byte) 0));
                a48Var.f.f(new y38(a48Var, (jy) this.e, (byte) 0));
                a48Var.E = z12;
                return;
            case 8:
                h78 h78Var = (h78) this.c;
                boolean z13 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                r78 r78Var = h78Var.e;
                r78Var.e1 = ((TL_account.passwordSettings) this.d).email;
                if (z13) {
                    r78Var.f1 = r78Var.Q0;
                }
                byte[] bArr5 = r78Var.d1;
                byte[] bArr6 = r78Var.f1;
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
                if (r78.S0(bArr3, Long.valueOf(r78Var.c1)) && bArr4.length != 0 && r78Var.c1 != 0) {
                    if (r78Var.c == 0) {
                        ConnectionsManager.getInstance(r78.y0(r78Var)).sendRequest(new TL_account.getAllSecureValues(), new e78(h78Var, (byte) 1));
                        return;
                    } else {
                        h78Var.a();
                        return;
                    }
                } else if (z13) {
                    uic.h(r78.x0(r78Var)).t();
                    r78Var.O0 = (byte) 0;
                    r78Var.V1();
                    return;
                } else {
                    TL_account.authorizationForm authorizationform = r78Var.E;
                    if (authorizationform != null) {
                        authorizationform.values.clear();
                        r78Var.E.errors.clear();
                    }
                    byte[] bArr10 = r78Var.d1;
                    if (bArr10 != null && bArr10.length != 0) {
                        h78Var.b();
                        return;
                    } else {
                        Utilities.e.b(new ci7(h78Var, h78Var.b, h78Var.d, (byte) 25));
                        return;
                    }
                }
            case 9:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z14 = this.b;
                r78 r78Var2 = ((h78) this.c).e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    r78Var2.K = password;
                    TwoStepVerificationActivity.f0(password);
                    r78Var2.E1(z14);
                    return;
                }
                return;
            case 10:
                h78 h78Var2 = (h78) this.c;
                String str = (String) this.e;
                boolean z15 = this.b;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) ((TLObject) this.d);
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings.secure_settings;
                r78 r78Var3 = h78Var2.e;
                if (tL_secureSecretSettings != null) {
                    r78Var3.d1 = tL_secureSecretSettings.secure_secret;
                    r78Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        r78Var3.f1 = Utilities.s(bArr, ul.i1(str), bArr);
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                        byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                        r78Var3.f1 = Utilities.m(ul.i1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                        bArr2 = bArr11;
                        ul.e3(new hg7(h78Var2, passwordsettings, z15, bArr2, (byte) 8));
                        return;
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                        ul.e3(new k58(h78Var2, (byte) 3));
                        return;
                    } else {
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = r78Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        r78Var3.f1 = Utilities.m(ul.i1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    r78Var3.d1 = null;
                    r78Var3.c1 = 0L;
                }
                bArr2 = bArr;
                ul.e3(new hg7(h78Var2, passwordsettings, z15, bArr2, (byte) 8));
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
                gc8 gc8Var = (gc8) this.c;
                wb9 wb9Var = (wb9) this.e;
                boolean z17 = this.b;
                dd8 dd8Var = gc8Var.a;
                xj.X(dd8Var.c2, dd8Var.b1, 1, new dx1(gc8Var, z17, wb9Var, (View) this.d));
                return;
            case 13:
                e eVar = (e) this.d;
                boolean z18 = this.b;
                lp9 lp9Var = (lp9) this.e;
                String trim = ((EditTextBoldCursor) this.c).getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    bq9.k(eVar, z18, new bf8(lp9Var, trim, (byte) 22));
                    return;
                }
                return;
            case 14:
                jw9 jw9Var = (jw9) this.c;
                dv9 dv9Var = (dv9) this.d;
                boolean z19 = this.b;
                fw9 fw9Var = (fw9) this.e;
                long j2 = jw9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    dv9Var.g();
                    long h = dv9Var.h();
                    uu9 uu9Var = jw9Var.m;
                    r12 = new StringBuilder("active output finalized: size=");
                    r12.append(dv9Var.a.length());
                    r12.append(", durationMs=");
                    r12.append(h);
                    r12.append(", elapsedMs=");
                    r12.append(jw9.f(nanoTime));
                    uu9Var.b(r12.toString());
                    jw9Var.g();
                    if (h > j2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    try {
                        if (z19 && !z4) {
                            File file = dv9Var.a;
                            ?? r0 = jw9Var.k;
                            ?? yv9Var = new yv9(jw9Var, fw9Var, file, h, true);
                            r0.execute(yv9Var);
                            jw9Var = yv9Var;
                        } else {
                            File file2 = dv9Var.a;
                            try {
                                synchronized (dv9Var) {
                                    try {
                                        i7 = dv9Var.t;
                                    } finally {
                                        th = th;
                                        File file3 = file2;
                                        while (true) {
                                            try {
                                                try {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    p6f.c(file3);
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
                                jw9Var.u(file2, i7, 0L, min, z19, i8);
                                p6f.c(file2);
                                jw9Var = jw9Var;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        r12.i.post(new wv9(r12, e, (byte) 2));
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    r12 = jw9Var;
                }
            case 15:
                sea seaVar = (sea) this.c;
                uea ueaVar = (uea) this.e;
                boolean z20 = this.b;
                seaVar.a = vea.B(((k5) this.d).a).z(ueaVar.c, ueaVar.a, ueaVar.x);
                if (z20 && ueaVar.r) {
                    new File(ueaVar.c).delete();
                }
                seaVar.c.countDown();
                return;
            case 16:
                kha khaVar = (kha) this.c;
                z13 z13Var = (z13) this.d;
                l74 l74Var = (l74) this.e;
                boolean z21 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                khaVar.b.e(z13Var, l74Var.a, z21);
                return;
            case 17:
                TLObject tLObject5 = (TLObject) this.d;
                boolean z22 = this.b;
                wd wdVar = (wd) this.e;
                icb icbVar = ((xbb) this.c).a;
                if (tLObject5 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject5;
                    yw6.d0(uic.t0).M1(tL_messages_stickerSet, true);
                    if (z22) {
                        yw6.d0(uic.t0).i2(null, tLObject5, 0, null, false, false);
                    } else {
                        icbVar.I1 = tL_messages_stickerSet;
                        icbVar.G0();
                        icbVar.O0();
                    }
                }
                wdVar.dismiss();
                return;
            case 18:
                ufb ufbVar = (ufb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z23 = this.b;
                Runnable runnable = (Runnable) this.e;
                ufbVar.getClass();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(ufbVar.Z0);
                    if (z23) {
                        compressFormat = Bitmap.CompressFormat.WEBP;
                    } else {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    }
                    bitmap.compress(compressFormat, 90, fileOutputStream);
                } catch (Exception e3) {
                    if4.g(e3, false);
                    if (z23) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(ufbVar.Z0));
                        } catch (Exception e4) {
                            if4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                ul.e3(runnable);
                return;
            case 19:
                String[] strArr = (String[]) this.c;
                rvb rvbVar = (rvb) this.d;
                boolean z24 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    svb.f0 = svb.im.get(svb.g5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        svb.g0 = str2;
                        String absolutePath = p3d.d(str2).getAbsolutePath();
                        try {
                            String str3 = rvbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(rvbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        rvbVar.c = absolutePath;
                        Uri parse = Uri.parse(svb.g0);
                        rvbVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i15 = 0; i15 < split.length; i15++) {
                                if ("blur".equals(split[i15])) {
                                    rvbVar.h = true;
                                } else if ("motion".equals(split[i15])) {
                                    rvbVar.n = true;
                                }
                            }
                        }
                        Utilities.z(parse.getQueryParameter("intensity"));
                        rvbVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                rvbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && ul.S1(queryParameter2.charAt(6))) {
                                    rvbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && ul.S1(queryParameter2.charAt(13))) {
                                    rvbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && ul.S1(queryParameter2.charAt(20))) {
                                    rvbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                rvbVar.y = Utilities.z(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (rvbVar.c != null) {
                                new File(rvbVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        rvbVar.c = null;
                        svb.g0 = null;
                    }
                    if (!z24 && svb.M == null) {
                        svb.K = rvbVar;
                        if (svb.I == svb.J) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            svb.T = 2000;
                            svb.U = SystemClock.elapsedRealtime();
                            ul.f3(new hl6((byte) 4), 2100L);
                        }
                    }
                    svb.I = rvbVar;
                    svb.t1(false, false);
                } catch (Exception e5) {
                    if4.g(e5, true);
                }
                if (svb.M == null && !svb.Q) {
                    qh7.s1(rvbVar.F).J4(rvbVar, rvbVar.i(false), z24, false);
                }
                c1Var.run();
                return;
            case 20:
                ((lfc) this.c).x0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.d, (TLRPC.TL_error) this.e, this.b);
                return;
        }
    }

    public hg7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public hg7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public hg7(Object obj, boolean z, Object obj2, AbstractCollection abstractCollection, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = abstractCollection;
    }
}
