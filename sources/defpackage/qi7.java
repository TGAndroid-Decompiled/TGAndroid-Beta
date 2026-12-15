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
public final class qi7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public qi7(ke8 ke8Var, View view, ae9 ae9Var, boolean z, boolean z2) {
        this.a = (byte) 11;
        this.c = ke8Var;
        this.d = view;
        this.e = ae9Var;
        this.b = z;
    }

    @Override
    public final void run() {
        char c;
        int size;
        boolean z;
        boolean z2;
        wo6 wo6Var;
        boolean z3;
        Integer num;
        int i;
        int i2;
        int i3;
        ArrayList arrayList;
        Integer num2;
        Integer num3;
        Integer num4;
        int i4;
        int i5;
        byte[] bArr;
        byte[] bArr2;
        iy9 iy9Var;
        boolean z4;
        int i6;
        int i7;
        Bitmap.CompressFormat compressFormat;
        boolean z5;
        String[] split;
        Object obj = null;
        r7 = null;
        byte[] bArr3 = null;
        switch (this.a) {
            case 0:
                ri7 ri7Var = (ri7) this.c;
                TLObject tLObject = (TLObject) this.e;
                boolean z6 = this.b;
                int i8 = ri7Var.a;
                ArrayList arrayList2 = ri7Var.e;
                if (((int[]) this.d)[0] == ri7Var.f) {
                    ri7Var.c = false;
                    ri7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        oj7.s1(i8).d4(messages_chats.chats, false);
                        if (z6) {
                            arrayList2.clear();
                        }
                        arrayList2.addAll(messages_chats.chats);
                        if (messages_chats instanceof TLRPC.TL_messages_chatsSlice) {
                            size = messages_chats.count;
                        } else {
                            size = messages_chats.chats.size();
                        }
                        ri7Var.g = size;
                        if (arrayList2.size() >= ri7Var.g) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ri7Var.d = z;
                        c = 1;
                    } else {
                        c = 1;
                        ri7Var.d = true;
                    }
                    uv7 f = uv7.f(i8);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(ri7Var.b);
                    objArr[c] = ri7Var;
                    f.k(244, objArr);
                    return;
                }
                return;
            case 1:
                ((cm7) this.c).r1((List) this.d, (List) this.e, this.b);
                return;
            case 2:
                ((vt7) this.c).e0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 3:
                boolean z7 = this.b;
                cnc cncVar = (cnc) this.d;
                HashSet hashSet = (HashSet) this.e;
                bm.w1((EditTextBoldCursor) this.c);
                if (z7 && cncVar != null) {
                    cncVar.a(hashSet);
                    return;
                }
                return;
            case 4:
                eu7 eu7Var = (eu7) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                xn1 xn1Var = (xn1) this.d;
                boolean z8 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    eu7Var.a().k4(tL_contacts_resolvedPeer.users, false);
                    eu7Var.a().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = si3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        obj = eu7Var.a().X1(Long.valueOf(n));
                    } else {
                        obj = eu7Var.a().M0(Long.valueOf(-n));
                    }
                } else {
                    eu7Var.getClass();
                }
                xn1Var.a(obj, Boolean.valueOf(z8));
                return;
            case 5:
                sx7 sx7Var = (sx7) this.c;
                wo6 wo6Var2 = (wo6) this.d;
                boolean z9 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = sx7Var.b;
                wo6 wo6Var3 = sx7Var.c;
                wo6 wo6Var4 = sx7Var.f;
                int i9 = sx7Var.J;
                sx7Var.getAccountInstance().d();
                Integer num5 = 0;
                int i10 = 0;
                while (i10 < wo6Var2.m()) {
                    long j = wo6Var2.j(i10);
                    SparseArray sparseArray = (SparseArray) wo6Var3.f(j);
                    if (sparseArray == null) {
                        wo6Var = wo6Var2;
                        z3 = z9;
                        num = num5;
                        i = i10;
                    } else {
                        ArrayList arrayList5 = (ArrayList) wo6Var2.f(j);
                        int size2 = arrayList5.size();
                        int i11 = 0;
                        while (i11 < size2) {
                            wo6 wo6Var5 = wo6Var2;
                            int intValue = ((Integer) arrayList5.get(i11)).intValue();
                            boolean z10 = z9;
                            db7 db7Var = (db7) sparseArray.get(intValue);
                            Integer num6 = num5;
                            if (db7Var == null || db7Var.J || (z10 && !db7Var.I)) {
                                i2 = i10;
                                i3 = size2;
                                arrayList = arrayList5;
                            } else {
                                i2 = i10;
                                long B0 = db7.B0(db7Var.k);
                                Integer num7 = (Integer) wo6Var4.f(B0);
                                if (num7 == null) {
                                    num2 = num6;
                                } else {
                                    num2 = num7;
                                }
                                int intValue2 = num2.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    i3 = size2;
                                    sx7Var.e.l(B0);
                                    Integer num8 = num2;
                                    arrayList = arrayList5;
                                    num3 = num8;
                                    num4 = num6;
                                } else {
                                    i3 = size2;
                                    Integer num9 = num2;
                                    arrayList = arrayList5;
                                    num3 = num9;
                                    num4 = valueOf;
                                }
                                if (!num4.equals(num3)) {
                                    Integer num10 = num3;
                                    if (!sx7Var.getMessagesController().n2(B0)) {
                                        boolean v2 = sx7Var.getMessagesController().v2(B0);
                                        int i12 = sx7Var.J;
                                        if (v2) {
                                            if (num10.intValue() > 0) {
                                                i4 = 1;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i13 = i12 - i4;
                                            sx7Var.J = i13;
                                            if (num4.intValue() > 0) {
                                                i5 = 1;
                                            } else {
                                                i5 = 0;
                                            }
                                            sx7Var.J = i13 + i5;
                                        } else {
                                            int intValue3 = i12 - num10.intValue();
                                            sx7Var.J = intValue3;
                                            sx7Var.J = num4.intValue() + intValue3;
                                        }
                                    }
                                    wo6Var4.k(B0, num4);
                                }
                                if (num4.intValue() == 0) {
                                    wo6Var4.l(B0);
                                    sx7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList4.remove(db7Var);
                                sx7Var.a.remove(db7Var);
                                if (sx7.y(db7Var)) {
                                    sx7Var.K--;
                                }
                                arrayList3.add(db7Var);
                            }
                            i11++;
                            num5 = num6;
                            wo6Var2 = wo6Var5;
                            z9 = z10;
                            i10 = i2;
                            size2 = i3;
                            arrayList5 = arrayList;
                        }
                        wo6Var = wo6Var2;
                        z3 = z9;
                        num = num5;
                        i = i10;
                        if (sparseArray.size() == 0) {
                            wo6Var3.l(j);
                        }
                    }
                    i10 = i + 1;
                    num5 = num;
                    wo6Var2 = wo6Var;
                    z9 = z3;
                }
                if (!arrayList3.isEmpty()) {
                    bm.f3(new ix7(sx7Var, arrayList3, (byte) 1));
                }
                if (i9 != sx7Var.J) {
                    if (!sx7Var.L) {
                        arrayList4.clear();
                        sx7Var.Z(sx7Var.L);
                    } else {
                        if (sx7Var.M > sx7Var.getConnectionsManager().getCurrentTime()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        sx7Var.Q(z2);
                    }
                    bm.f3(new mx7(sx7Var, wo6Var4.m(), (byte) 1));
                }
                sx7Var.L = false;
                if (sx7Var.S) {
                    sx7Var.S(sx7Var.t());
                    return;
                }
                return;
            case 6:
                e68 e68Var = (e68) this.c;
                boolean z11 = this.b;
                e68Var.f.f(new c68(e68Var, (oy) this.d, (byte) 0));
                e68Var.f.f(new c68(e68Var, (oy) this.e, (byte) 0));
                e68Var.E = z11;
                return;
            case 7:
                k98 k98Var = (k98) this.c;
                boolean z12 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                u98 u98Var = k98Var.e;
                u98Var.e1 = ((TL_account.passwordSettings) this.d).email;
                if (z12) {
                    u98Var.f1 = u98Var.Q0;
                }
                byte[] bArr5 = u98Var.d1;
                byte[] bArr6 = u98Var.f1;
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
                if (u98.T0(bArr3, Long.valueOf(u98Var.c1)) && bArr4.length != 0 && u98Var.c1 != 0) {
                    if (u98Var.c == 0) {
                        ConnectionsManager.getInstance(u98.z0(u98Var)).sendRequest(new TL_account.getAllSecureValues(), new h98(k98Var, (byte) 1));
                        return;
                    } else {
                        k98Var.a();
                        return;
                    }
                } else if (z12) {
                    ilc.h(u98.y0(u98Var)).t();
                    u98Var.O0 = (byte) 0;
                    u98Var.W1();
                    return;
                } else {
                    TL_account.authorizationForm authorizationform = u98Var.E;
                    if (authorizationform != null) {
                        authorizationform.values.clear();
                        u98Var.E.errors.clear();
                    }
                    byte[] bArr10 = u98Var.d1;
                    if (bArr10 != null && bArr10.length != 0) {
                        k98Var.b();
                        return;
                    } else {
                        Utilities.e.b(new ij7(k98Var, k98Var.b, k98Var.d, (byte) 28));
                        return;
                    }
                }
            case 8:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z13 = this.b;
                u98 u98Var2 = ((k98) this.c).e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    u98Var2.K = password;
                    TwoStepVerificationActivity.g0(password);
                    u98Var2.F1(z13);
                    return;
                }
                return;
            case 9:
                k98 k98Var2 = (k98) this.c;
                String str = (String) this.d;
                boolean z14 = this.b;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) ((TLObject) this.e);
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings.secure_settings;
                u98 u98Var3 = k98Var2.e;
                if (tL_secureSecretSettings != null) {
                    u98Var3.d1 = tL_secureSecretSettings.secure_secret;
                    u98Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        u98Var3.f1 = Utilities.s(bArr, bm.j1(str), bArr);
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                        byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                        u98Var3.f1 = Utilities.m(bm.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                        bArr2 = bArr11;
                        bm.f3(new qi7(k98Var2, passwordsettings, z14, bArr2, (byte) 7));
                        return;
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                        bm.f3(new j28(k98Var2, (byte) 8));
                        return;
                    } else {
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = u98Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        u98Var3.f1 = Utilities.m(bm.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    u98Var3.d1 = null;
                    u98Var3.c1 = 0L;
                }
                bArr2 = bArr;
                bm.f3(new qi7(k98Var2, passwordsettings, z14, bArr2, (byte) 7));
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
                ke8 ke8Var = (ke8) this.c;
                ae9 ae9Var = (ae9) this.e;
                boolean z16 = this.b;
                hf8 hf8Var = ke8Var.a;
                dk.X(hf8Var.d2, hf8Var.c1, 1, new ex1(ke8Var, z16, ae9Var, (View) this.d));
                return;
            case 12:
                e eVar = (e) this.d;
                boolean z17 = this.b;
                jr9 jr9Var = (jr9) this.e;
                String trim = ((EditTextBoldCursor) this.c).getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    zr9.k(eVar, z17, new se8(jr9Var, trim, (byte) 24));
                    return;
                }
                return;
            case 13:
                iy9 iy9Var2 = (iy9) this.c;
                cx9 cx9Var = (cx9) this.d;
                boolean z18 = this.b;
                ey9 ey9Var = (ey9) this.e;
                long j2 = iy9Var2.r;
                long nanoTime = System.nanoTime();
                try {
                    cx9Var.g();
                    long h = cx9Var.h();
                    iy9Var2.m.b("active output finalized: size=" + cx9Var.a.length() + ", durationMs=" + h + ", elapsedMs=" + iy9.f(nanoTime));
                    iy9Var2.g();
                    if (h > j2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    try {
                        if (z18 && !z4) {
                            File file = cx9Var.a;
                            ?? r0 = iy9Var2.k;
                            ?? xx9Var = new xx9(iy9Var2, ey9Var, file, h, true);
                            r0.execute(xx9Var);
                            iy9Var2 = xx9Var;
                        } else {
                            File file2 = cx9Var.a;
                            try {
                                synchronized (cx9Var) {
                                    try {
                                        i6 = cx9Var.t;
                                    } finally {
                                        th = th;
                                        File file3 = file2;
                                        while (true) {
                                            try {
                                                try {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    l9f.c(file3);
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
                                iy9Var2.u(file2, i6, 0L, min, z18, i7);
                                l9f.c(file2);
                                iy9Var2 = iy9Var2;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        iy9Var.i.post(new vx9(iy9Var, e, (byte) 2));
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    iy9Var = iy9Var2;
                }
            case 14:
                qga qgaVar = (qga) this.c;
                sga sgaVar = (sga) this.e;
                boolean z19 = this.b;
                qgaVar.a = tga.B(((k5) this.d).a).z(sgaVar.c, sgaVar.a, sgaVar.x);
                if (z19 && sgaVar.r) {
                    new File(sgaVar.c).delete();
                }
                qgaVar.c.countDown();
                return;
            case 15:
                oja ojaVar = (oja) this.c;
                o23 o23Var = (o23) this.d;
                f84 f84Var = (f84) this.e;
                boolean z20 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                ojaVar.b.e(o23Var, f84Var.a, z20);
                return;
            case 16:
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                de deVar = (de) this.d;
                seb sebVar = ((heb) this.c).a;
                if (tLObject5 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject5;
                    sy6.d0(ilc.t0).M1(tL_messages_stickerSet, true);
                    if (z21) {
                        sy6.d0(ilc.t0).i2(null, tLObject5, 0, null, false, false);
                    } else {
                        sebVar.I1 = tL_messages_stickerSet;
                        sebVar.G0();
                        sebVar.O0();
                    }
                }
                deVar.dismiss();
                return;
            case 17:
                iib iibVar = (iib) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z22 = this.b;
                Runnable runnable = (Runnable) this.e;
                iibVar.getClass();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(iibVar.Z0);
                    if (z22) {
                        compressFormat = Bitmap.CompressFormat.WEBP;
                    } else {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    }
                    bitmap.compress(compressFormat, 90, fileOutputStream);
                } catch (Exception e3) {
                    cg4.g(e3, false);
                    if (z22) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(iibVar.Z0));
                        } catch (Exception e4) {
                            cg4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                bm.f3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                fyb fybVar = (fyb) this.d;
                boolean z23 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    gyb.d0 = gyb.cm.get(gyb.a5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        gyb.e0 = str2;
                        String absolutePath = h6d.d(str2).getAbsolutePath();
                        try {
                            String str3 = fybVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(fybVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        fybVar.c = absolutePath;
                        Uri parse = Uri.parse(gyb.e0);
                        fybVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i14 = 0; i14 < split.length; i14++) {
                                if ("blur".equals(split[i14])) {
                                    fybVar.h = true;
                                } else if ("motion".equals(split[i14])) {
                                    fybVar.n = true;
                                }
                            }
                        }
                        Utilities.z(parse.getQueryParameter("intensity"));
                        fybVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                fybVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && bm.T1(queryParameter2.charAt(6))) {
                                    fybVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && bm.T1(queryParameter2.charAt(13))) {
                                    fybVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && bm.T1(queryParameter2.charAt(20))) {
                                    fybVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                fybVar.y = Utilities.z(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (fybVar.c != null) {
                                new File(fybVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        fybVar.c = null;
                        gyb.e0 = null;
                    }
                    if (!z23 && gyb.M == null) {
                        gyb.K = fybVar;
                        if (gyb.I == gyb.J) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            gyb.T = 2000;
                            gyb.U = SystemClock.elapsedRealtime();
                            bm.g3(new nn6((byte) 4), 2100L);
                        }
                    }
                    gyb.I = fybVar;
                    gyb.r1(false, false);
                } catch (Exception e5) {
                    cg4.g(e5, true);
                }
                if (gyb.M == null && !gyb.Q) {
                    oj7.s1(fybVar.F).J4(fybVar, fybVar.i(false), z23, false);
                }
                c1Var.run();
                return;
            case 19:
                ((xhc) this.c).s0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
        }
    }

    public qi7(heb hebVar, TLObject tLObject, boolean z, de deVar) {
        this.a = (byte) 16;
        this.c = hebVar;
        this.e = tLObject;
        this.b = z;
        this.d = deVar;
    }

    public qi7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public qi7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public qi7(Object obj, TLObject tLObject, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.e = tLObject;
        this.d = obj2;
        this.b = z;
    }

    public qi7(EditTextBoldCursor editTextBoldCursor, boolean z, cnc cncVar, HashSet hashSet) {
        this.a = (byte) 3;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = cncVar;
        this.e = hashSet;
    }
}
