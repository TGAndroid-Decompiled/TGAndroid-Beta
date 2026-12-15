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
public final class ki7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ki7(ee8 ee8Var, View view, ud9 ud9Var, boolean z, boolean z2) {
        this.a = (byte) 11;
        this.c = ee8Var;
        this.d = view;
        this.e = ud9Var;
        this.b = z;
    }

    @Override
    public final void run() {
        char c;
        int size;
        boolean z;
        boolean z2;
        ro6 ro6Var;
        boolean z3;
        Integer num;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        Integer num2;
        Integer num3;
        Integer num4;
        int i4;
        int i5;
        byte[] bArr;
        byte[] bArr2;
        ?? r12;
        boolean z4;
        int i6;
        int i7;
        Bitmap.CompressFormat compressFormat;
        boolean z5;
        String[] split;
        Object obj = null;
        r8 = null;
        byte[] bArr3 = null;
        switch (this.a) {
            case 0:
                li7 li7Var = (li7) this.c;
                TLObject tLObject = (TLObject) this.e;
                boolean z6 = this.b;
                int i8 = li7Var.a;
                ArrayList arrayList2 = li7Var.e;
                if (((int[]) this.d)[0] == li7Var.f) {
                    li7Var.c = false;
                    li7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        ij7.s1(i8).d4(messages_chats.chats, false);
                        if (z6) {
                            arrayList2.clear();
                        }
                        arrayList2.addAll(messages_chats.chats);
                        if (messages_chats instanceof TLRPC.TL_messages_chatsSlice) {
                            size = messages_chats.count;
                        } else {
                            size = messages_chats.chats.size();
                        }
                        li7Var.g = size;
                        if (arrayList2.size() >= li7Var.g) {
                            z = true;
                        } else {
                            z = false;
                        }
                        li7Var.d = z;
                        c = 1;
                    } else {
                        c = 1;
                        li7Var.d = true;
                    }
                    ov7 f = ov7.f(i8);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(li7Var.b);
                    objArr[c] = li7Var;
                    f.k(244, objArr);
                    return;
                }
                return;
            case 1:
                ((wl7) this.c).q1((List) this.d, (List) this.e, this.b);
                return;
            case 2:
                ((pt7) this.c).e0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 3:
                boolean z7 = this.b;
                qmc qmcVar = (qmc) this.d;
                HashSet hashSet = (HashSet) this.e;
                bm.w1((EditTextBoldCursor) this.c);
                if (z7 && qmcVar != null) {
                    qmcVar.a(hashSet);
                    return;
                }
                return;
            case 4:
                yt7 yt7Var = (yt7) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                xn1 xn1Var = (xn1) this.d;
                boolean z8 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    yt7Var.a().k4(tL_contacts_resolvedPeer.users, false);
                    yt7Var.a().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = ri3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        obj = yt7Var.a().X1(Long.valueOf(n));
                    } else {
                        obj = yt7Var.a().M0(Long.valueOf(-n));
                    }
                } else {
                    yt7Var.getClass();
                }
                xn1Var.a(obj, Boolean.valueOf(z8));
                return;
            case 5:
                mx7 mx7Var = (mx7) this.c;
                ro6 ro6Var2 = (ro6) this.d;
                boolean z9 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = mx7Var.b;
                ro6 ro6Var3 = mx7Var.c;
                ro6 ro6Var4 = mx7Var.f;
                int i9 = mx7Var.J;
                mx7Var.getAccountInstance().d();
                Integer num5 = 0;
                int i10 = 0;
                while (i10 < ro6Var2.m()) {
                    long j = ro6Var2.j(i10);
                    SparseArray sparseArray = (SparseArray) ro6Var3.f(j);
                    if (sparseArray == null) {
                        ro6Var = ro6Var2;
                        z3 = z9;
                        num = num5;
                        i = i10;
                    } else {
                        ArrayList arrayList5 = (ArrayList) ro6Var2.f(j);
                        int i11 = 0;
                        for (int size2 = arrayList5.size(); i11 < size2; size2 = i3) {
                            ro6 ro6Var5 = ro6Var2;
                            int intValue = ((Integer) arrayList5.get(i11)).intValue();
                            boolean z10 = z9;
                            xa7 xa7Var = (xa7) sparseArray.get(intValue);
                            Integer num6 = num5;
                            if (xa7Var == null || xa7Var.J || (z10 && !xa7Var.I)) {
                                i2 = i10;
                                arrayList = arrayList5;
                                i3 = size2;
                            } else {
                                i2 = i10;
                                long B0 = xa7.B0(xa7Var.k);
                                Integer num7 = (Integer) ro6Var4.f(B0);
                                if (num7 == null) {
                                    num2 = num6;
                                } else {
                                    num2 = num7;
                                }
                                int intValue2 = num2.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList5;
                                    mx7Var.e.l(B0);
                                    Integer num8 = num2;
                                    i3 = size2;
                                    num3 = num8;
                                    num4 = num6;
                                } else {
                                    arrayList = arrayList5;
                                    Integer num9 = num2;
                                    i3 = size2;
                                    num3 = num9;
                                    num4 = valueOf;
                                }
                                if (!num4.equals(num3)) {
                                    Integer num10 = num3;
                                    if (!mx7Var.getMessagesController().n2(B0)) {
                                        boolean v2 = mx7Var.getMessagesController().v2(B0);
                                        int i12 = mx7Var.J;
                                        if (v2) {
                                            if (num10.intValue() > 0) {
                                                i4 = 1;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i13 = i12 - i4;
                                            mx7Var.J = i13;
                                            if (num4.intValue() > 0) {
                                                i5 = 1;
                                            } else {
                                                i5 = 0;
                                            }
                                            mx7Var.J = i13 + i5;
                                        } else {
                                            int intValue3 = i12 - num10.intValue();
                                            mx7Var.J = intValue3;
                                            mx7Var.J = num4.intValue() + intValue3;
                                        }
                                    }
                                    ro6Var4.k(B0, num4);
                                }
                                if (num4.intValue() == 0) {
                                    ro6Var4.l(B0);
                                    mx7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList4.remove(xa7Var);
                                mx7Var.a.remove(xa7Var);
                                if (mx7.y(xa7Var)) {
                                    mx7Var.K--;
                                }
                                arrayList3.add(xa7Var);
                            }
                            i11++;
                            num5 = num6;
                            i10 = i2;
                            ro6Var2 = ro6Var5;
                            z9 = z10;
                            arrayList5 = arrayList;
                        }
                        ro6Var = ro6Var2;
                        z3 = z9;
                        num = num5;
                        i = i10;
                        if (sparseArray.size() == 0) {
                            ro6Var3.l(j);
                        }
                    }
                    i10 = i + 1;
                    num5 = num;
                    ro6Var2 = ro6Var;
                    z9 = z3;
                }
                if (!arrayList3.isEmpty()) {
                    bm.f3(new cx7(mx7Var, arrayList3, (byte) 1));
                }
                if (i9 != mx7Var.J) {
                    if (!mx7Var.L) {
                        arrayList4.clear();
                        mx7Var.Z(mx7Var.L);
                    } else {
                        if (mx7Var.M > mx7Var.getConnectionsManager().getCurrentTime()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        mx7Var.Q(z2);
                    }
                    bm.f3(new gx7(mx7Var, ro6Var4.m(), (byte) 1));
                }
                mx7Var.L = false;
                if (mx7Var.S) {
                    mx7Var.S(mx7Var.t());
                    return;
                }
                return;
            case 6:
                y58 y58Var = (y58) this.c;
                boolean z11 = this.b;
                y58Var.f.f(new w58(y58Var, (oy) this.d, (byte) 0));
                y58Var.f.f(new w58(y58Var, (oy) this.e, (byte) 0));
                y58Var.E = z11;
                return;
            case 7:
                e98 e98Var = (e98) this.c;
                boolean z12 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                o98 o98Var = e98Var.e;
                o98Var.e1 = ((TL_account.passwordSettings) this.d).email;
                if (z12) {
                    o98Var.f1 = o98Var.Q0;
                }
                byte[] bArr5 = o98Var.d1;
                byte[] bArr6 = o98Var.f1;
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
                if (o98.T0(bArr3, Long.valueOf(o98Var.c1)) && bArr4.length != 0 && o98Var.c1 != 0) {
                    if (o98Var.c == 0) {
                        ConnectionsManager.getInstance(o98.z0(o98Var)).sendRequest(new TL_account.getAllSecureValues(), new b98(e98Var, (byte) 1));
                        return;
                    } else {
                        e98Var.a();
                        return;
                    }
                } else if (z12) {
                    wkc.h(o98.y0(o98Var)).t();
                    o98Var.O0 = (byte) 0;
                    o98Var.W1();
                    return;
                } else {
                    TL_account.authorizationForm authorizationform = o98Var.E;
                    if (authorizationform != null) {
                        authorizationform.values.clear();
                        o98Var.E.errors.clear();
                    }
                    byte[] bArr10 = o98Var.d1;
                    if (bArr10 != null && bArr10.length != 0) {
                        e98Var.b();
                        return;
                    } else {
                        Utilities.e.b(new cj7(e98Var, e98Var.b, e98Var.d, (byte) 28));
                        return;
                    }
                }
            case 8:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z13 = this.b;
                o98 o98Var2 = ((e98) this.c).e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    o98Var2.K = password;
                    TwoStepVerificationActivity.g0(password);
                    o98Var2.F1(z13);
                    return;
                }
                return;
            case 9:
                e98 e98Var2 = (e98) this.c;
                String str = (String) this.d;
                boolean z14 = this.b;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) ((TLObject) this.e);
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings.secure_settings;
                o98 o98Var3 = e98Var2.e;
                if (tL_secureSecretSettings != null) {
                    o98Var3.d1 = tL_secureSecretSettings.secure_secret;
                    o98Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        o98Var3.f1 = Utilities.s(bArr, bm.j1(str), bArr);
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                        byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                        o98Var3.f1 = Utilities.m(bm.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                        bArr2 = bArr11;
                        bm.f3(new ki7(e98Var2, passwordsettings, z14, bArr2, (byte) 7));
                        return;
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                        bm.f3(new e38(e98Var2, (byte) 7));
                        return;
                    } else {
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = o98Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        o98Var3.f1 = Utilities.m(bm.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    o98Var3.d1 = null;
                    o98Var3.c1 = 0L;
                }
                bArr2 = bArr;
                bm.f3(new ki7(e98Var2, passwordsettings, z14, bArr2, (byte) 7));
                return;
            case 10:
                p pVar = (p) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                boolean z15 = this.b;
                pVar.getClass();
                if (tL_error2 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject4;
                    pVar.b0 = password2;
                    TwoStepVerificationActivity.g0(password2);
                    pVar.H0(z15);
                    return;
                }
                return;
            case 11:
                ee8 ee8Var = (ee8) this.c;
                ud9 ud9Var = (ud9) this.e;
                boolean z16 = this.b;
                bf8 bf8Var = ee8Var.a;
                dk.X(bf8Var.d2, bf8Var.c1, 1, new ex1(ee8Var, z16, ud9Var, (View) this.d));
                return;
            case 12:
                e eVar = (e) this.d;
                boolean z17 = this.b;
                dr9 dr9Var = (dr9) this.e;
                String trim = ((EditTextBoldCursor) this.c).getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    tr9.k(eVar, z17, new me8(dr9Var, trim, (byte) 24));
                    return;
                }
                return;
            case 13:
                cy9 cy9Var = (cy9) this.c;
                ww9 ww9Var = (ww9) this.d;
                boolean z18 = this.b;
                yx9 yx9Var = (yx9) this.e;
                long j2 = cy9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    ww9Var.g();
                    long h = ww9Var.h();
                    nw9 nw9Var = cy9Var.m;
                    r12 = new StringBuilder("active output finalized: size=");
                    r12.append(ww9Var.a.length());
                    r12.append(", durationMs=");
                    r12.append(h);
                    r12.append(", elapsedMs=");
                    r12.append(cy9.f(nanoTime));
                    nw9Var.b(r12.toString());
                    cy9Var.g();
                    if (h > j2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    try {
                        if (z18 && !z4) {
                            File file = ww9Var.a;
                            ?? r0 = cy9Var.k;
                            ?? rx9Var = new rx9(cy9Var, yx9Var, file, h, true);
                            r0.execute(rx9Var);
                            cy9Var = rx9Var;
                        } else {
                            File file2 = ww9Var.a;
                            try {
                                synchronized (ww9Var) {
                                    try {
                                        i6 = ww9Var.t;
                                    } finally {
                                        th = th;
                                        File file3 = file2;
                                        while (true) {
                                            try {
                                                try {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    x8f.c(file3);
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
                                    i7 = 1;
                                } else {
                                    i7 = 2;
                                }
                                cy9Var.u(file2, i6, 0L, min, z18, i7);
                                x8f.c(file2);
                                cy9Var = cy9Var;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        r12.i.post(new px9(r12, e, (byte) 2));
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    r12 = cy9Var;
                }
            case 14:
                kga kgaVar = (kga) this.c;
                mga mgaVar = (mga) this.e;
                boolean z19 = this.b;
                kgaVar.a = nga.B(((k5) this.d).a).z(mgaVar.c, mgaVar.a, mgaVar.x);
                if (z19 && mgaVar.r) {
                    new File(mgaVar.c).delete();
                }
                kgaVar.c.countDown();
                return;
            case 15:
                ija ijaVar = (ija) this.c;
                o23 o23Var = (o23) this.d;
                c84 c84Var = (c84) this.e;
                boolean z20 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                ijaVar.b.e(o23Var, c84Var.a, z20);
                return;
            case 16:
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                de deVar = (de) this.d;
                meb mebVar = ((beb) this.c).a;
                if (tLObject5 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject5;
                    my6.d0(wkc.t0).M1(tL_messages_stickerSet, true);
                    if (z21) {
                        my6.d0(wkc.t0).i2(null, tLObject5, 0, null, false, false);
                    } else {
                        mebVar.I1 = tL_messages_stickerSet;
                        mebVar.G0();
                        mebVar.O0();
                    }
                }
                deVar.dismiss();
                return;
            case 17:
                whb whbVar = (whb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z22 = this.b;
                Runnable runnable = (Runnable) this.e;
                whbVar.getClass();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(whbVar.Z0);
                    if (z22) {
                        compressFormat = Bitmap.CompressFormat.WEBP;
                    } else {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    }
                    bitmap.compress(compressFormat, 90, fileOutputStream);
                } catch (Exception e3) {
                    zf4.g(e3, false);
                    if (z22) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(whbVar.Z0));
                        } catch (Exception e4) {
                            zf4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                bm.f3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                uxb uxbVar = (uxb) this.d;
                boolean z23 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    vxb.d0 = vxb.cm.get(vxb.a5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        vxb.e0 = str2;
                        String absolutePath = t5d.d(str2).getAbsolutePath();
                        try {
                            String str3 = uxbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(uxbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        uxbVar.c = absolutePath;
                        Uri parse = Uri.parse(vxb.e0);
                        uxbVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i14 = 0; i14 < split.length; i14++) {
                                if ("blur".equals(split[i14])) {
                                    uxbVar.h = true;
                                } else if ("motion".equals(split[i14])) {
                                    uxbVar.n = true;
                                }
                            }
                        }
                        Utilities.z(parse.getQueryParameter("intensity"));
                        uxbVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                uxbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && bm.T1(queryParameter2.charAt(6))) {
                                    uxbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && bm.T1(queryParameter2.charAt(13))) {
                                    uxbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && bm.T1(queryParameter2.charAt(20))) {
                                    uxbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                uxbVar.y = Utilities.z(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (uxbVar.c != null) {
                                new File(uxbVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        uxbVar.c = null;
                        vxb.e0 = null;
                    }
                    if (!z23 && vxb.M == null) {
                        vxb.K = uxbVar;
                        if (vxb.I == vxb.J) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            vxb.T = 2000;
                            vxb.U = SystemClock.elapsedRealtime();
                            bm.g3(new in6((byte) 4), 2100L);
                        }
                    }
                    vxb.I = uxbVar;
                    vxb.r1(false, false);
                } catch (Exception e5) {
                    zf4.g(e5, true);
                }
                if (vxb.M == null && !vxb.Q) {
                    ij7.s1(uxbVar.F).J4(uxbVar, uxbVar.i(false), z23, false);
                }
                c1Var.run();
                return;
            case 19:
                ((mhc) this.c).s0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
        }
    }

    public ki7(beb bebVar, TLObject tLObject, boolean z, de deVar) {
        this.a = (byte) 16;
        this.c = bebVar;
        this.e = tLObject;
        this.b = z;
        this.d = deVar;
    }

    public ki7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public ki7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public ki7(Object obj, TLObject tLObject, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.e = tLObject;
        this.d = obj2;
        this.b = z;
    }

    public ki7(EditTextBoldCursor editTextBoldCursor, boolean z, qmc qmcVar, HashSet hashSet) {
        this.a = (byte) 3;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = qmcVar;
        this.e = hashSet;
    }
}
