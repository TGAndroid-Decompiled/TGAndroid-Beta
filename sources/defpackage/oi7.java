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
public final class oi7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public oi7(ie8 ie8Var, View view, yd9 yd9Var, boolean z, boolean z2) {
        this.a = (byte) 11;
        this.c = ie8Var;
        this.d = view;
        this.e = yd9Var;
        this.b = z;
    }

    @Override
    public final void run() {
        char c;
        int size;
        boolean z;
        boolean z2;
        uo6 uo6Var;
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
                pi7 pi7Var = (pi7) this.c;
                TLObject tLObject = (TLObject) this.e;
                boolean z6 = this.b;
                int i8 = pi7Var.a;
                ArrayList arrayList2 = pi7Var.e;
                if (((int[]) this.d)[0] == pi7Var.f) {
                    pi7Var.c = false;
                    pi7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        mj7.s1(i8).d4(messages_chats.chats, false);
                        if (z6) {
                            arrayList2.clear();
                        }
                        arrayList2.addAll(messages_chats.chats);
                        if (messages_chats instanceof TLRPC.TL_messages_chatsSlice) {
                            size = messages_chats.count;
                        } else {
                            size = messages_chats.chats.size();
                        }
                        pi7Var.g = size;
                        if (arrayList2.size() >= pi7Var.g) {
                            z = true;
                        } else {
                            z = false;
                        }
                        pi7Var.d = z;
                        c = 1;
                    } else {
                        c = 1;
                        pi7Var.d = true;
                    }
                    sv7 f = sv7.f(i8);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(pi7Var.b);
                    objArr[c] = pi7Var;
                    f.k(244, objArr);
                    return;
                }
                return;
            case 1:
                ((am7) this.c).r1((List) this.d, (List) this.e, this.b);
                return;
            case 2:
                ((tt7) this.c).e0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 3:
                boolean z7 = this.b;
                zmc zmcVar = (zmc) this.d;
                HashSet hashSet = (HashSet) this.e;
                bm.w1((EditTextBoldCursor) this.c);
                if (z7 && zmcVar != null) {
                    zmcVar.a(hashSet);
                    return;
                }
                return;
            case 4:
                cu7 cu7Var = (cu7) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                xn1 xn1Var = (xn1) this.d;
                boolean z8 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    cu7Var.a().k4(tL_contacts_resolvedPeer.users, false);
                    cu7Var.a().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = si3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        obj = cu7Var.a().X1(Long.valueOf(n));
                    } else {
                        obj = cu7Var.a().M0(Long.valueOf(-n));
                    }
                } else {
                    cu7Var.getClass();
                }
                xn1Var.a(obj, Boolean.valueOf(z8));
                return;
            case 5:
                qx7 qx7Var = (qx7) this.c;
                uo6 uo6Var2 = (uo6) this.d;
                boolean z9 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = qx7Var.b;
                uo6 uo6Var3 = qx7Var.c;
                uo6 uo6Var4 = qx7Var.f;
                int i9 = qx7Var.J;
                qx7Var.getAccountInstance().d();
                Integer num5 = 0;
                int i10 = 0;
                while (i10 < uo6Var2.m()) {
                    long j = uo6Var2.j(i10);
                    SparseArray sparseArray = (SparseArray) uo6Var3.f(j);
                    if (sparseArray == null) {
                        uo6Var = uo6Var2;
                        z3 = z9;
                        num = num5;
                        i = i10;
                    } else {
                        ArrayList arrayList5 = (ArrayList) uo6Var2.f(j);
                        int i11 = 0;
                        for (int size2 = arrayList5.size(); i11 < size2; size2 = i3) {
                            uo6 uo6Var5 = uo6Var2;
                            int intValue = ((Integer) arrayList5.get(i11)).intValue();
                            boolean z10 = z9;
                            bb7 bb7Var = (bb7) sparseArray.get(intValue);
                            Integer num6 = num5;
                            if (bb7Var == null || bb7Var.J || (z10 && !bb7Var.I)) {
                                i2 = i10;
                                arrayList = arrayList5;
                                i3 = size2;
                            } else {
                                i2 = i10;
                                long B0 = bb7.B0(bb7Var.k);
                                Integer num7 = (Integer) uo6Var4.f(B0);
                                if (num7 == null) {
                                    num2 = num6;
                                } else {
                                    num2 = num7;
                                }
                                int intValue2 = num2.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList5;
                                    qx7Var.e.l(B0);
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
                                    if (!qx7Var.getMessagesController().n2(B0)) {
                                        boolean v2 = qx7Var.getMessagesController().v2(B0);
                                        int i12 = qx7Var.J;
                                        if (v2) {
                                            if (num10.intValue() > 0) {
                                                i4 = 1;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i13 = i12 - i4;
                                            qx7Var.J = i13;
                                            if (num4.intValue() > 0) {
                                                i5 = 1;
                                            } else {
                                                i5 = 0;
                                            }
                                            qx7Var.J = i13 + i5;
                                        } else {
                                            int intValue3 = i12 - num10.intValue();
                                            qx7Var.J = intValue3;
                                            qx7Var.J = num4.intValue() + intValue3;
                                        }
                                    }
                                    uo6Var4.k(B0, num4);
                                }
                                if (num4.intValue() == 0) {
                                    uo6Var4.l(B0);
                                    qx7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList4.remove(bb7Var);
                                qx7Var.a.remove(bb7Var);
                                if (qx7.y(bb7Var)) {
                                    qx7Var.K--;
                                }
                                arrayList3.add(bb7Var);
                            }
                            i11++;
                            num5 = num6;
                            i10 = i2;
                            uo6Var2 = uo6Var5;
                            z9 = z10;
                            arrayList5 = arrayList;
                        }
                        uo6Var = uo6Var2;
                        z3 = z9;
                        num = num5;
                        i = i10;
                        if (sparseArray.size() == 0) {
                            uo6Var3.l(j);
                        }
                    }
                    i10 = i + 1;
                    num5 = num;
                    uo6Var2 = uo6Var;
                    z9 = z3;
                }
                if (!arrayList3.isEmpty()) {
                    bm.f3(new gx7(qx7Var, arrayList3, (byte) 1));
                }
                if (i9 != qx7Var.J) {
                    if (!qx7Var.L) {
                        arrayList4.clear();
                        qx7Var.Z(qx7Var.L);
                    } else {
                        if (qx7Var.M > qx7Var.getConnectionsManager().getCurrentTime()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        qx7Var.Q(z2);
                    }
                    bm.f3(new kx7(qx7Var, uo6Var4.m(), (byte) 1));
                }
                qx7Var.L = false;
                if (qx7Var.S) {
                    qx7Var.S(qx7Var.t());
                    return;
                }
                return;
            case 6:
                c68 c68Var = (c68) this.c;
                boolean z11 = this.b;
                c68Var.f.f(new a68(c68Var, (oy) this.d, (byte) 0));
                c68Var.f.f(new a68(c68Var, (oy) this.e, (byte) 0));
                c68Var.E = z11;
                return;
            case 7:
                i98 i98Var = (i98) this.c;
                boolean z12 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                s98 s98Var = i98Var.e;
                s98Var.e1 = ((TL_account.passwordSettings) this.d).email;
                if (z12) {
                    s98Var.f1 = s98Var.Q0;
                }
                byte[] bArr5 = s98Var.d1;
                byte[] bArr6 = s98Var.f1;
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
                if (s98.T0(bArr3, Long.valueOf(s98Var.c1)) && bArr4.length != 0 && s98Var.c1 != 0) {
                    if (s98Var.c == 0) {
                        ConnectionsManager.getInstance(s98.z0(s98Var)).sendRequest(new TL_account.getAllSecureValues(), new f98(i98Var, (byte) 1));
                        return;
                    } else {
                        i98Var.a();
                        return;
                    }
                } else if (z12) {
                    glc.h(s98.y0(s98Var)).t();
                    s98Var.O0 = (byte) 0;
                    s98Var.W1();
                    return;
                } else {
                    TL_account.authorizationForm authorizationform = s98Var.E;
                    if (authorizationform != null) {
                        authorizationform.values.clear();
                        s98Var.E.errors.clear();
                    }
                    byte[] bArr10 = s98Var.d1;
                    if (bArr10 != null && bArr10.length != 0) {
                        i98Var.b();
                        return;
                    } else {
                        Utilities.e.b(new gj7(i98Var, i98Var.b, i98Var.d, (byte) 28));
                        return;
                    }
                }
            case 8:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z13 = this.b;
                s98 s98Var2 = ((i98) this.c).e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    s98Var2.K = password;
                    TwoStepVerificationActivity.g0(password);
                    s98Var2.F1(z13);
                    return;
                }
                return;
            case 9:
                i98 i98Var2 = (i98) this.c;
                String str = (String) this.d;
                boolean z14 = this.b;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) ((TLObject) this.e);
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings.secure_settings;
                s98 s98Var3 = i98Var2.e;
                if (tL_secureSecretSettings != null) {
                    s98Var3.d1 = tL_secureSecretSettings.secure_secret;
                    s98Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        s98Var3.f1 = Utilities.s(bArr, bm.j1(str), bArr);
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                        byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                        s98Var3.f1 = Utilities.m(bm.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                        bArr2 = bArr11;
                        bm.f3(new oi7(i98Var2, passwordsettings, z14, bArr2, (byte) 7));
                        return;
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                        bm.f3(new j38(i98Var2, (byte) 7));
                        return;
                    } else {
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = s98Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        s98Var3.f1 = Utilities.m(bm.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    s98Var3.d1 = null;
                    s98Var3.c1 = 0L;
                }
                bArr2 = bArr;
                bm.f3(new oi7(i98Var2, passwordsettings, z14, bArr2, (byte) 7));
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
                ie8 ie8Var = (ie8) this.c;
                yd9 yd9Var = (yd9) this.e;
                boolean z16 = this.b;
                ff8 ff8Var = ie8Var.a;
                dk.X(ff8Var.d2, ff8Var.c1, 1, new ex1(ie8Var, z16, yd9Var, (View) this.d));
                return;
            case 12:
                e eVar = (e) this.d;
                boolean z17 = this.b;
                hr9 hr9Var = (hr9) this.e;
                String trim = ((EditTextBoldCursor) this.c).getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    xr9.k(eVar, z17, new qe8(hr9Var, trim, (byte) 24));
                    return;
                }
                return;
            case 13:
                gy9 gy9Var = (gy9) this.c;
                ax9 ax9Var = (ax9) this.d;
                boolean z18 = this.b;
                cy9 cy9Var = (cy9) this.e;
                long j2 = gy9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    ax9Var.g();
                    long h = ax9Var.h();
                    rw9 rw9Var = gy9Var.m;
                    r12 = new StringBuilder("active output finalized: size=");
                    r12.append(ax9Var.a.length());
                    r12.append(", durationMs=");
                    r12.append(h);
                    r12.append(", elapsedMs=");
                    r12.append(gy9.f(nanoTime));
                    rw9Var.b(r12.toString());
                    gy9Var.g();
                    if (h > j2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    try {
                        if (z18 && !z4) {
                            File file = ax9Var.a;
                            ?? r0 = gy9Var.k;
                            ?? vx9Var = new vx9(gy9Var, cy9Var, file, h, true);
                            r0.execute(vx9Var);
                            gy9Var = vx9Var;
                        } else {
                            File file2 = ax9Var.a;
                            try {
                                synchronized (ax9Var) {
                                    try {
                                        i6 = ax9Var.t;
                                    } finally {
                                        th = th;
                                        File file3 = file2;
                                        while (true) {
                                            try {
                                                try {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    j9f.c(file3);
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
                                gy9Var.u(file2, i6, 0L, min, z18, i7);
                                j9f.c(file2);
                                gy9Var = gy9Var;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        r12.i.post(new tx9(r12, e, (byte) 2));
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    r12 = gy9Var;
                }
            case 14:
                oga ogaVar = (oga) this.c;
                qga qgaVar = (qga) this.e;
                boolean z19 = this.b;
                ogaVar.a = rga.B(((k5) this.d).a).z(qgaVar.c, qgaVar.a, qgaVar.x);
                if (z19 && qgaVar.r) {
                    new File(qgaVar.c).delete();
                }
                ogaVar.c.countDown();
                return;
            case 15:
                mja mjaVar = (mja) this.c;
                o23 o23Var = (o23) this.d;
                f84 f84Var = (f84) this.e;
                boolean z20 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                mjaVar.b.e(o23Var, f84Var.a, z20);
                return;
            case 16:
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                de deVar = (de) this.d;
                qeb qebVar = ((feb) this.c).a;
                if (tLObject5 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject5;
                    qy6.d0(glc.t0).M1(tL_messages_stickerSet, true);
                    if (z21) {
                        qy6.d0(glc.t0).i2(null, tLObject5, 0, null, false, false);
                    } else {
                        qebVar.I1 = tL_messages_stickerSet;
                        qebVar.G0();
                        qebVar.O0();
                    }
                }
                deVar.dismiss();
                return;
            case 17:
                gib gibVar = (gib) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z22 = this.b;
                Runnable runnable = (Runnable) this.e;
                gibVar.getClass();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(gibVar.Z0);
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
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(gibVar.Z0));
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
                dyb dybVar = (dyb) this.d;
                boolean z23 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    eyb.d0 = eyb.cm.get(eyb.a5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        eyb.e0 = str2;
                        String absolutePath = f6d.d(str2).getAbsolutePath();
                        try {
                            String str3 = dybVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(dybVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        dybVar.c = absolutePath;
                        Uri parse = Uri.parse(eyb.e0);
                        dybVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i14 = 0; i14 < split.length; i14++) {
                                if ("blur".equals(split[i14])) {
                                    dybVar.h = true;
                                } else if ("motion".equals(split[i14])) {
                                    dybVar.n = true;
                                }
                            }
                        }
                        Utilities.z(parse.getQueryParameter("intensity"));
                        dybVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                dybVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && bm.T1(queryParameter2.charAt(6))) {
                                    dybVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && bm.T1(queryParameter2.charAt(13))) {
                                    dybVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && bm.T1(queryParameter2.charAt(20))) {
                                    dybVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                dybVar.y = Utilities.z(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (dybVar.c != null) {
                                new File(dybVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        dybVar.c = null;
                        eyb.e0 = null;
                    }
                    if (!z23 && eyb.M == null) {
                        eyb.K = dybVar;
                        if (eyb.I == eyb.J) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            eyb.T = 2000;
                            eyb.U = SystemClock.elapsedRealtime();
                            bm.g3(new ln6((byte) 4), 2100L);
                        }
                    }
                    eyb.I = dybVar;
                    eyb.r1(false, false);
                } catch (Exception e5) {
                    cg4.g(e5, true);
                }
                if (eyb.M == null && !eyb.Q) {
                    mj7.s1(dybVar.F).J4(dybVar, dybVar.i(false), z23, false);
                }
                c1Var.run();
                return;
            case 19:
                ((vhc) this.c).s0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
        }
    }

    public oi7(feb febVar, TLObject tLObject, boolean z, de deVar) {
        this.a = (byte) 16;
        this.c = febVar;
        this.e = tLObject;
        this.b = z;
        this.d = deVar;
    }

    public oi7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public oi7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public oi7(Object obj, TLObject tLObject, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.e = tLObject;
        this.d = obj2;
        this.b = z;
    }

    public oi7(EditTextBoldCursor editTextBoldCursor, boolean z, zmc zmcVar, HashSet hashSet) {
        this.a = (byte) 3;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = zmcVar;
        this.e = hashSet;
    }
}
