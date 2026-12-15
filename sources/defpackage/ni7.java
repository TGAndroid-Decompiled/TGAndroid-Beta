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
public final class ni7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ni7(he8 he8Var, View view, xd9 xd9Var, boolean z, boolean z2) {
        this.a = (byte) 11;
        this.c = he8Var;
        this.d = view;
        this.e = xd9Var;
        this.b = z;
    }

    @Override
    public final void run() {
        char c;
        int size;
        boolean z;
        boolean z2;
        to6 to6Var;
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
                oi7 oi7Var = (oi7) this.c;
                TLObject tLObject = (TLObject) this.e;
                boolean z6 = this.b;
                int i8 = oi7Var.a;
                ArrayList arrayList2 = oi7Var.e;
                if (((int[]) this.d)[0] == oi7Var.f) {
                    oi7Var.c = false;
                    oi7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        lj7.s1(i8).d4(messages_chats.chats, false);
                        if (z6) {
                            arrayList2.clear();
                        }
                        arrayList2.addAll(messages_chats.chats);
                        if (messages_chats instanceof TLRPC.TL_messages_chatsSlice) {
                            size = messages_chats.count;
                        } else {
                            size = messages_chats.chats.size();
                        }
                        oi7Var.g = size;
                        if (arrayList2.size() >= oi7Var.g) {
                            z = true;
                        } else {
                            z = false;
                        }
                        oi7Var.d = z;
                        c = 1;
                    } else {
                        c = 1;
                        oi7Var.d = true;
                    }
                    rv7 f = rv7.f(i8);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(oi7Var.b);
                    objArr[c] = oi7Var;
                    f.k(244, objArr);
                    return;
                }
                return;
            case 1:
                ((zl7) this.c).r1((List) this.d, (List) this.e, this.b);
                return;
            case 2:
                ((st7) this.c).e0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 3:
                boolean z7 = this.b;
                xmc xmcVar = (xmc) this.d;
                HashSet hashSet = (HashSet) this.e;
                bm.w1((EditTextBoldCursor) this.c);
                if (z7 && xmcVar != null) {
                    xmcVar.a(hashSet);
                    return;
                }
                return;
            case 4:
                bu7 bu7Var = (bu7) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                xn1 xn1Var = (xn1) this.d;
                boolean z8 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    bu7Var.a().k4(tL_contacts_resolvedPeer.users, false);
                    bu7Var.a().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = si3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        obj = bu7Var.a().X1(Long.valueOf(n));
                    } else {
                        obj = bu7Var.a().M0(Long.valueOf(-n));
                    }
                } else {
                    bu7Var.getClass();
                }
                xn1Var.a(obj, Boolean.valueOf(z8));
                return;
            case 5:
                px7 px7Var = (px7) this.c;
                to6 to6Var2 = (to6) this.d;
                boolean z9 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = px7Var.b;
                to6 to6Var3 = px7Var.c;
                to6 to6Var4 = px7Var.f;
                int i9 = px7Var.J;
                px7Var.getAccountInstance().d();
                Integer num5 = 0;
                int i10 = 0;
                while (i10 < to6Var2.m()) {
                    long j = to6Var2.j(i10);
                    SparseArray sparseArray = (SparseArray) to6Var3.f(j);
                    if (sparseArray == null) {
                        to6Var = to6Var2;
                        z3 = z9;
                        num = num5;
                        i = i10;
                    } else {
                        ArrayList arrayList5 = (ArrayList) to6Var2.f(j);
                        int i11 = 0;
                        for (int size2 = arrayList5.size(); i11 < size2; size2 = i3) {
                            to6 to6Var5 = to6Var2;
                            int intValue = ((Integer) arrayList5.get(i11)).intValue();
                            boolean z10 = z9;
                            ab7 ab7Var = (ab7) sparseArray.get(intValue);
                            Integer num6 = num5;
                            if (ab7Var == null || ab7Var.J || (z10 && !ab7Var.I)) {
                                i2 = i10;
                                arrayList = arrayList5;
                                i3 = size2;
                            } else {
                                i2 = i10;
                                long B0 = ab7.B0(ab7Var.k);
                                Integer num7 = (Integer) to6Var4.f(B0);
                                if (num7 == null) {
                                    num2 = num6;
                                } else {
                                    num2 = num7;
                                }
                                int intValue2 = num2.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList5;
                                    px7Var.e.l(B0);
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
                                    if (!px7Var.getMessagesController().n2(B0)) {
                                        boolean v2 = px7Var.getMessagesController().v2(B0);
                                        int i12 = px7Var.J;
                                        if (v2) {
                                            if (num10.intValue() > 0) {
                                                i4 = 1;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i13 = i12 - i4;
                                            px7Var.J = i13;
                                            if (num4.intValue() > 0) {
                                                i5 = 1;
                                            } else {
                                                i5 = 0;
                                            }
                                            px7Var.J = i13 + i5;
                                        } else {
                                            int intValue3 = i12 - num10.intValue();
                                            px7Var.J = intValue3;
                                            px7Var.J = num4.intValue() + intValue3;
                                        }
                                    }
                                    to6Var4.k(B0, num4);
                                }
                                if (num4.intValue() == 0) {
                                    to6Var4.l(B0);
                                    px7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList4.remove(ab7Var);
                                px7Var.a.remove(ab7Var);
                                if (px7.y(ab7Var)) {
                                    px7Var.K--;
                                }
                                arrayList3.add(ab7Var);
                            }
                            i11++;
                            num5 = num6;
                            i10 = i2;
                            to6Var2 = to6Var5;
                            z9 = z10;
                            arrayList5 = arrayList;
                        }
                        to6Var = to6Var2;
                        z3 = z9;
                        num = num5;
                        i = i10;
                        if (sparseArray.size() == 0) {
                            to6Var3.l(j);
                        }
                    }
                    i10 = i + 1;
                    num5 = num;
                    to6Var2 = to6Var;
                    z9 = z3;
                }
                if (!arrayList3.isEmpty()) {
                    bm.f3(new fx7(px7Var, arrayList3, (byte) 1));
                }
                if (i9 != px7Var.J) {
                    if (!px7Var.L) {
                        arrayList4.clear();
                        px7Var.Z(px7Var.L);
                    } else {
                        if (px7Var.M > px7Var.getConnectionsManager().getCurrentTime()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        px7Var.Q(z2);
                    }
                    bm.f3(new jx7(px7Var, to6Var4.m(), (byte) 1));
                }
                px7Var.L = false;
                if (px7Var.S) {
                    px7Var.S(px7Var.t());
                    return;
                }
                return;
            case 6:
                b68 b68Var = (b68) this.c;
                boolean z11 = this.b;
                b68Var.f.f(new z58(b68Var, (oy) this.d, (byte) 0));
                b68Var.f.f(new z58(b68Var, (oy) this.e, (byte) 0));
                b68Var.E = z11;
                return;
            case 7:
                h98 h98Var = (h98) this.c;
                boolean z12 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                r98 r98Var = h98Var.e;
                r98Var.e1 = ((TL_account.passwordSettings) this.d).email;
                if (z12) {
                    r98Var.f1 = r98Var.Q0;
                }
                byte[] bArr5 = r98Var.d1;
                byte[] bArr6 = r98Var.f1;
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
                if (r98.T0(bArr3, Long.valueOf(r98Var.c1)) && bArr4.length != 0 && r98Var.c1 != 0) {
                    if (r98Var.c == 0) {
                        ConnectionsManager.getInstance(r98.z0(r98Var)).sendRequest(new TL_account.getAllSecureValues(), new e98(h98Var, (byte) 1));
                        return;
                    } else {
                        h98Var.a();
                        return;
                    }
                } else if (z12) {
                    dlc.h(r98.y0(r98Var)).t();
                    r98Var.O0 = (byte) 0;
                    r98Var.W1();
                    return;
                } else {
                    TL_account.authorizationForm authorizationform = r98Var.E;
                    if (authorizationform != null) {
                        authorizationform.values.clear();
                        r98Var.E.errors.clear();
                    }
                    byte[] bArr10 = r98Var.d1;
                    if (bArr10 != null && bArr10.length != 0) {
                        h98Var.b();
                        return;
                    } else {
                        Utilities.e.b(new fj7(h98Var, h98Var.b, h98Var.d, (byte) 28));
                        return;
                    }
                }
            case 8:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z13 = this.b;
                r98 r98Var2 = ((h98) this.c).e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    r98Var2.K = password;
                    TwoStepVerificationActivity.g0(password);
                    r98Var2.F1(z13);
                    return;
                }
                return;
            case 9:
                h98 h98Var2 = (h98) this.c;
                String str = (String) this.d;
                boolean z14 = this.b;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) ((TLObject) this.e);
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings.secure_settings;
                r98 r98Var3 = h98Var2.e;
                if (tL_secureSecretSettings != null) {
                    r98Var3.d1 = tL_secureSecretSettings.secure_secret;
                    r98Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        r98Var3.f1 = Utilities.s(bArr, bm.j1(str), bArr);
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                        byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                        r98Var3.f1 = Utilities.m(bm.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                        bArr2 = bArr11;
                        bm.f3(new ni7(h98Var2, passwordsettings, z14, bArr2, (byte) 7));
                        return;
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                        bm.f3(new i38(h98Var2, (byte) 7));
                        return;
                    } else {
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = r98Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        r98Var3.f1 = Utilities.m(bm.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    r98Var3.d1 = null;
                    r98Var3.c1 = 0L;
                }
                bArr2 = bArr;
                bm.f3(new ni7(h98Var2, passwordsettings, z14, bArr2, (byte) 7));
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
                he8 he8Var = (he8) this.c;
                xd9 xd9Var = (xd9) this.e;
                boolean z16 = this.b;
                ef8 ef8Var = he8Var.a;
                dk.X(ef8Var.d2, ef8Var.c1, 1, new ex1(he8Var, z16, xd9Var, (View) this.d));
                return;
            case 12:
                e eVar = (e) this.d;
                boolean z17 = this.b;
                gr9 gr9Var = (gr9) this.e;
                String trim = ((EditTextBoldCursor) this.c).getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    wr9.k(eVar, z17, new pe8(gr9Var, trim, (byte) 24));
                    return;
                }
                return;
            case 13:
                fy9 fy9Var = (fy9) this.c;
                zw9 zw9Var = (zw9) this.d;
                boolean z18 = this.b;
                by9 by9Var = (by9) this.e;
                long j2 = fy9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    zw9Var.g();
                    long h = zw9Var.h();
                    qw9 qw9Var = fy9Var.m;
                    r12 = new StringBuilder("active output finalized: size=");
                    r12.append(zw9Var.a.length());
                    r12.append(", durationMs=");
                    r12.append(h);
                    r12.append(", elapsedMs=");
                    r12.append(fy9.f(nanoTime));
                    qw9Var.b(r12.toString());
                    fy9Var.g();
                    if (h > j2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    try {
                        if (z18 && !z4) {
                            File file = zw9Var.a;
                            ?? r0 = fy9Var.k;
                            ?? ux9Var = new ux9(fy9Var, by9Var, file, h, true);
                            r0.execute(ux9Var);
                            fy9Var = ux9Var;
                        } else {
                            File file2 = zw9Var.a;
                            try {
                                synchronized (zw9Var) {
                                    try {
                                        i6 = zw9Var.t;
                                    } finally {
                                        th = th;
                                        File file3 = file2;
                                        while (true) {
                                            try {
                                                try {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    h9f.c(file3);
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
                                fy9Var.u(file2, i6, 0L, min, z18, i7);
                                h9f.c(file2);
                                fy9Var = fy9Var;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        r12.i.post(new sx9(r12, e, (byte) 2));
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    r12 = fy9Var;
                }
            case 14:
                nga ngaVar = (nga) this.c;
                pga pgaVar = (pga) this.e;
                boolean z19 = this.b;
                ngaVar.a = qga.B(((k5) this.d).a).z(pgaVar.c, pgaVar.a, pgaVar.x);
                if (z19 && pgaVar.r) {
                    new File(pgaVar.c).delete();
                }
                ngaVar.c.countDown();
                return;
            case 15:
                lja ljaVar = (lja) this.c;
                o23 o23Var = (o23) this.d;
                e84 e84Var = (e84) this.e;
                boolean z20 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                ljaVar.b.e(o23Var, e84Var.a, z20);
                return;
            case 16:
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                de deVar = (de) this.d;
                peb pebVar = ((eeb) this.c).a;
                if (tLObject5 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject5;
                    py6.d0(dlc.t0).M1(tL_messages_stickerSet, true);
                    if (z21) {
                        py6.d0(dlc.t0).i2(null, tLObject5, 0, null, false, false);
                    } else {
                        pebVar.I1 = tL_messages_stickerSet;
                        pebVar.G0();
                        pebVar.O0();
                    }
                }
                deVar.dismiss();
                return;
            case 17:
                dib dibVar = (dib) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z22 = this.b;
                Runnable runnable = (Runnable) this.e;
                dibVar.getClass();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(dibVar.Z0);
                    if (z22) {
                        compressFormat = Bitmap.CompressFormat.WEBP;
                    } else {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    }
                    bitmap.compress(compressFormat, 90, fileOutputStream);
                } catch (Exception e3) {
                    bg4.g(e3, false);
                    if (z22) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(dibVar.Z0));
                        } catch (Exception e4) {
                            bg4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                bm.f3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                byb bybVar = (byb) this.d;
                boolean z23 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    cyb.d0 = cyb.cm.get(cyb.a5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        cyb.e0 = str2;
                        String absolutePath = d6d.d(str2).getAbsolutePath();
                        try {
                            String str3 = bybVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(bybVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        bybVar.c = absolutePath;
                        Uri parse = Uri.parse(cyb.e0);
                        bybVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i14 = 0; i14 < split.length; i14++) {
                                if ("blur".equals(split[i14])) {
                                    bybVar.h = true;
                                } else if ("motion".equals(split[i14])) {
                                    bybVar.n = true;
                                }
                            }
                        }
                        Utilities.z(parse.getQueryParameter("intensity"));
                        bybVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                bybVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && bm.T1(queryParameter2.charAt(6))) {
                                    bybVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && bm.T1(queryParameter2.charAt(13))) {
                                    bybVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && bm.T1(queryParameter2.charAt(20))) {
                                    bybVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                bybVar.y = Utilities.z(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (bybVar.c != null) {
                                new File(bybVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        bybVar.c = null;
                        cyb.e0 = null;
                    }
                    if (!z23 && cyb.M == null) {
                        cyb.K = bybVar;
                        if (cyb.I == cyb.J) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            cyb.T = 2000;
                            cyb.U = SystemClock.elapsedRealtime();
                            bm.g3(new kn6((byte) 4), 2100L);
                        }
                    }
                    cyb.I = bybVar;
                    cyb.r1(false, false);
                } catch (Exception e5) {
                    bg4.g(e5, true);
                }
                if (cyb.M == null && !cyb.Q) {
                    lj7.s1(bybVar.F).J4(bybVar, bybVar.i(false), z23, false);
                }
                c1Var.run();
                return;
            case 19:
                ((thc) this.c).s0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
        }
    }

    public ni7(eeb eebVar, TLObject tLObject, boolean z, de deVar) {
        this.a = (byte) 16;
        this.c = eebVar;
        this.e = tLObject;
        this.b = z;
        this.d = deVar;
    }

    public ni7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public ni7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public ni7(Object obj, TLObject tLObject, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.e = tLObject;
        this.d = obj2;
        this.b = z;
    }

    public ni7(EditTextBoldCursor editTextBoldCursor, boolean z, xmc xmcVar, HashSet hashSet) {
        this.a = (byte) 3;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = xmcVar;
        this.e = hashSet;
    }
}
