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
public final class nh7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public nh7(cd8 cd8Var, View view, sc9 sc9Var, boolean z, boolean z2) {
        this.a = (byte) 11;
        this.c = cd8Var;
        this.d = view;
        this.e = sc9Var;
        this.b = z;
    }

    @Override
    public final void run() {
        char c;
        int size;
        boolean z;
        boolean z2;
        vn6 vn6Var;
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
                oh7 oh7Var = (oh7) this.c;
                TLObject tLObject = (TLObject) this.e;
                boolean z6 = this.b;
                int i8 = oh7Var.a;
                ArrayList arrayList2 = oh7Var.e;
                if (((int[]) this.d)[0] == oh7Var.f) {
                    oh7Var.c = false;
                    oh7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        li7.s1(i8).d4(messages_chats.chats, false);
                        if (z6) {
                            arrayList2.clear();
                        }
                        arrayList2.addAll(messages_chats.chats);
                        if (messages_chats instanceof TLRPC.TL_messages_chatsSlice) {
                            size = messages_chats.count;
                        } else {
                            size = messages_chats.chats.size();
                        }
                        oh7Var.g = size;
                        if (arrayList2.size() >= oh7Var.g) {
                            z = true;
                        } else {
                            z = false;
                        }
                        oh7Var.d = z;
                        c = 1;
                    } else {
                        c = 1;
                        oh7Var.d = true;
                    }
                    ru7 f = ru7.f(i8);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(oh7Var.b);
                    objArr[c] = oh7Var;
                    f.k(244, objArr);
                    return;
                }
                return;
            case 1:
                ((zk7) this.c).p1((List) this.d, (List) this.e, this.b);
                return;
            case 2:
                ((ss7) this.c).e0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 3:
                boolean z7 = this.b;
                xkc xkcVar = (xkc) this.d;
                HashSet hashSet = (HashSet) this.e;
                am.w1((EditTextBoldCursor) this.c);
                if (z7 && xkcVar != null) {
                    xkcVar.a(hashSet);
                    return;
                }
                return;
            case 4:
                bt7 bt7Var = (bt7) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                yn1 yn1Var = (yn1) this.d;
                boolean z8 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    bt7Var.a().k4(tL_contacts_resolvedPeer.users, false);
                    bt7Var.a().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = fi3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        obj = bt7Var.a().X1(Long.valueOf(n));
                    } else {
                        obj = bt7Var.a().M0(Long.valueOf(-n));
                    }
                } else {
                    bt7Var.getClass();
                }
                yn1Var.a(obj, Boolean.valueOf(z8));
                return;
            case 5:
                pw7 pw7Var = (pw7) this.c;
                vn6 vn6Var2 = (vn6) this.d;
                boolean z9 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = pw7Var.b;
                vn6 vn6Var3 = pw7Var.c;
                vn6 vn6Var4 = pw7Var.f;
                int i9 = pw7Var.J;
                pw7Var.getAccountInstance().d();
                Integer num5 = 0;
                int i10 = 0;
                while (i10 < vn6Var2.m()) {
                    long j = vn6Var2.j(i10);
                    SparseArray sparseArray = (SparseArray) vn6Var3.f(j);
                    if (sparseArray == null) {
                        vn6Var = vn6Var2;
                        z3 = z9;
                        num = num5;
                        i = i10;
                    } else {
                        ArrayList arrayList5 = (ArrayList) vn6Var2.f(j);
                        int i11 = 0;
                        for (int size2 = arrayList5.size(); i11 < size2; size2 = i3) {
                            vn6 vn6Var5 = vn6Var2;
                            int intValue = ((Integer) arrayList5.get(i11)).intValue();
                            boolean z10 = z9;
                            ca7 ca7Var = (ca7) sparseArray.get(intValue);
                            Integer num6 = num5;
                            if (ca7Var == null || ca7Var.J || (z10 && !ca7Var.I)) {
                                i2 = i10;
                                arrayList = arrayList5;
                                i3 = size2;
                            } else {
                                i2 = i10;
                                long B0 = ca7.B0(ca7Var.k);
                                Integer num7 = (Integer) vn6Var4.f(B0);
                                if (num7 == null) {
                                    num2 = num6;
                                } else {
                                    num2 = num7;
                                }
                                int intValue2 = num2.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList5;
                                    pw7Var.e.l(B0);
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
                                    if (!pw7Var.getMessagesController().n2(B0)) {
                                        boolean v2 = pw7Var.getMessagesController().v2(B0);
                                        int i12 = pw7Var.J;
                                        if (v2) {
                                            if (num10.intValue() > 0) {
                                                i4 = 1;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i13 = i12 - i4;
                                            pw7Var.J = i13;
                                            if (num4.intValue() > 0) {
                                                i5 = 1;
                                            } else {
                                                i5 = 0;
                                            }
                                            pw7Var.J = i13 + i5;
                                        } else {
                                            int intValue3 = i12 - num10.intValue();
                                            pw7Var.J = intValue3;
                                            pw7Var.J = num4.intValue() + intValue3;
                                        }
                                    }
                                    vn6Var4.k(B0, num4);
                                }
                                if (num4.intValue() == 0) {
                                    vn6Var4.l(B0);
                                    pw7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList4.remove(ca7Var);
                                pw7Var.a.remove(ca7Var);
                                if (pw7.y(ca7Var)) {
                                    pw7Var.K--;
                                }
                                arrayList3.add(ca7Var);
                            }
                            i11++;
                            num5 = num6;
                            i10 = i2;
                            vn6Var2 = vn6Var5;
                            z9 = z10;
                            arrayList5 = arrayList;
                        }
                        vn6Var = vn6Var2;
                        z3 = z9;
                        num = num5;
                        i = i10;
                        if (sparseArray.size() == 0) {
                            vn6Var3.l(j);
                        }
                    }
                    i10 = i + 1;
                    num5 = num;
                    vn6Var2 = vn6Var;
                    z9 = z3;
                }
                if (!arrayList3.isEmpty()) {
                    am.f3(new fw7(pw7Var, arrayList3, (byte) 1));
                }
                if (i9 != pw7Var.J) {
                    if (!pw7Var.L) {
                        arrayList4.clear();
                        pw7Var.Z(pw7Var.L);
                    } else {
                        if (pw7Var.M > pw7Var.getConnectionsManager().getCurrentTime()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        pw7Var.Q(z2);
                    }
                    am.f3(new jw7(pw7Var, vn6Var4.m(), (byte) 1));
                }
                pw7Var.L = false;
                if (pw7Var.S) {
                    pw7Var.S(pw7Var.t());
                    return;
                }
                return;
            case 6:
                x48 x48Var = (x48) this.c;
                boolean z11 = this.b;
                x48Var.f.f(new u48(x48Var, (ny) this.d, (byte) 0));
                x48Var.f.f(new u48(x48Var, (ny) this.e, (byte) 0));
                x48Var.E = z11;
                return;
            case 7:
                c88 c88Var = (c88) this.c;
                boolean z12 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                m88 m88Var = c88Var.e;
                m88Var.e1 = ((TL_account.passwordSettings) this.d).email;
                if (z12) {
                    m88Var.f1 = m88Var.Q0;
                }
                byte[] bArr5 = m88Var.d1;
                byte[] bArr6 = m88Var.f1;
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
                if (m88.T0(bArr3, Long.valueOf(m88Var.c1)) && bArr4.length != 0 && m88Var.c1 != 0) {
                    if (m88Var.c == 0) {
                        ConnectionsManager.getInstance(m88.z0(m88Var)).sendRequest(new TL_account.getAllSecureValues(), new z78(c88Var, (byte) 1));
                        return;
                    } else {
                        c88Var.a();
                        return;
                    }
                } else if (z12) {
                    djc.h(m88.y0(m88Var)).t();
                    m88Var.O0 = (byte) 0;
                    m88Var.W1();
                    return;
                } else {
                    TL_account.authorizationForm authorizationform = m88Var.E;
                    if (authorizationform != null) {
                        authorizationform.values.clear();
                        m88Var.E.errors.clear();
                    }
                    byte[] bArr10 = m88Var.d1;
                    if (bArr10 != null && bArr10.length != 0) {
                        c88Var.b();
                        return;
                    } else {
                        Utilities.e.b(new fi7(c88Var, c88Var.b, c88Var.d, (byte) 26));
                        return;
                    }
                }
            case 8:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z13 = this.b;
                m88 m88Var2 = ((c88) this.c).e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    m88Var2.K = password;
                    TwoStepVerificationActivity.g0(password);
                    m88Var2.F1(z13);
                    return;
                }
                return;
            case 9:
                c88 c88Var2 = (c88) this.c;
                String str = (String) this.d;
                boolean z14 = this.b;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) ((TLObject) this.e);
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings.secure_settings;
                m88 m88Var3 = c88Var2.e;
                if (tL_secureSecretSettings != null) {
                    m88Var3.d1 = tL_secureSecretSettings.secure_secret;
                    m88Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        m88Var3.f1 = Utilities.s(bArr, am.j1(str), bArr);
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                        byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                        m88Var3.f1 = Utilities.m(am.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                        bArr2 = bArr11;
                        am.f3(new nh7(c88Var2, passwordsettings, z14, bArr2, (byte) 7));
                        return;
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                        am.f3(new w48(c88Var2, (byte) 5));
                        return;
                    } else {
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = m88Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        m88Var3.f1 = Utilities.m(am.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    m88Var3.d1 = null;
                    m88Var3.c1 = 0L;
                }
                bArr2 = bArr;
                am.f3(new nh7(c88Var2, passwordsettings, z14, bArr2, (byte) 7));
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
                cd8 cd8Var = (cd8) this.c;
                sc9 sc9Var = (sc9) this.e;
                boolean z16 = this.b;
                zd8 zd8Var = cd8Var.a;
                ck.X(zd8Var.c2, zd8Var.b1, 1, new ex1(cd8Var, z16, sc9Var, (View) this.d));
                return;
            case 12:
                e eVar = (e) this.d;
                boolean z17 = this.b;
                zp9 zp9Var = (zp9) this.e;
                String trim = ((EditTextBoldCursor) this.c).getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    pq9.k(eVar, z17, new ld8(zp9Var, trim, (byte) 23));
                    return;
                }
                return;
            case 13:
                ww9 ww9Var = (ww9) this.c;
                pv9 pv9Var = (pv9) this.d;
                boolean z18 = this.b;
                sw9 sw9Var = (sw9) this.e;
                long j2 = ww9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    pv9Var.g();
                    long h = pv9Var.h();
                    gv9 gv9Var = ww9Var.m;
                    r12 = new StringBuilder("active output finalized: size=");
                    r12.append(pv9Var.a.length());
                    r12.append(", durationMs=");
                    r12.append(h);
                    r12.append(", elapsedMs=");
                    r12.append(ww9.f(nanoTime));
                    gv9Var.b(r12.toString());
                    ww9Var.g();
                    if (h > j2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    try {
                        if (z18 && !z4) {
                            File file = pv9Var.a;
                            ?? r0 = ww9Var.k;
                            ?? kw9Var = new kw9(ww9Var, sw9Var, file, h, true);
                            r0.execute(kw9Var);
                            ww9Var = kw9Var;
                        } else {
                            File file2 = pv9Var.a;
                            try {
                                synchronized (pv9Var) {
                                    try {
                                        i6 = pv9Var.t;
                                    } finally {
                                        th = th;
                                        File file3 = file2;
                                        while (true) {
                                            try {
                                                try {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    b7f.c(file3);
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
                                ww9Var.u(file2, i6, 0L, min, z18, i7);
                                b7f.c(file2);
                                ww9Var = ww9Var;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        r12.i.post(new iw9(r12, e, (byte) 2));
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    r12 = ww9Var;
                }
            case 14:
                ffa ffaVar = (ffa) this.c;
                hfa hfaVar = (hfa) this.e;
                boolean z19 = this.b;
                ffaVar.a = ifa.B(((k5) this.d).a).z(hfaVar.c, hfaVar.a, hfaVar.x);
                if (z19 && hfaVar.r) {
                    new File(hfaVar.c).delete();
                }
                ffaVar.c.countDown();
                return;
            case 15:
                xha xhaVar = (xha) this.c;
                c23 c23Var = (c23) this.d;
                o74 o74Var = (o74) this.e;
                boolean z20 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                xhaVar.b.e(c23Var, o74Var.a, z20);
                return;
            case 16:
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                ce ceVar = (ce) this.d;
                adb adbVar = ((pcb) this.c).a;
                if (tLObject5 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject5;
                    rx6.d0(djc.t0).M1(tL_messages_stickerSet, true);
                    if (z21) {
                        rx6.d0(djc.t0).i2(null, tLObject5, 0, null, false, false);
                    } else {
                        adbVar.I1 = tL_messages_stickerSet;
                        adbVar.G0();
                        adbVar.O0();
                    }
                }
                ceVar.dismiss();
                return;
            case 17:
                kgb kgbVar = (kgb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z22 = this.b;
                Runnable runnable = (Runnable) this.e;
                kgbVar.getClass();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(kgbVar.Z0);
                    if (z22) {
                        compressFormat = Bitmap.CompressFormat.WEBP;
                    } else {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    }
                    bitmap.compress(compressFormat, 90, fileOutputStream);
                } catch (Exception e3) {
                    lf4.g(e3, false);
                    if (z22) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(kgbVar.Z0));
                        } catch (Exception e4) {
                            lf4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                am.f3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                iwb iwbVar = (iwb) this.d;
                boolean z23 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    jwb.f0 = jwb.im.get(jwb.g5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        jwb.g0 = str2;
                        String absolutePath = a4d.d(str2).getAbsolutePath();
                        try {
                            String str3 = iwbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(iwbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        iwbVar.c = absolutePath;
                        Uri parse = Uri.parse(jwb.g0);
                        iwbVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i14 = 0; i14 < split.length; i14++) {
                                if ("blur".equals(split[i14])) {
                                    iwbVar.h = true;
                                } else if ("motion".equals(split[i14])) {
                                    iwbVar.n = true;
                                }
                            }
                        }
                        Utilities.z(parse.getQueryParameter("intensity"));
                        iwbVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                iwbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && am.T1(queryParameter2.charAt(6))) {
                                    iwbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && am.T1(queryParameter2.charAt(13))) {
                                    iwbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && am.T1(queryParameter2.charAt(20))) {
                                    iwbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                iwbVar.y = Utilities.z(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (iwbVar.c != null) {
                                new File(iwbVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        iwbVar.c = null;
                        jwb.g0 = null;
                    }
                    if (!z23 && jwb.M == null) {
                        jwb.K = iwbVar;
                        if (jwb.I == jwb.J) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            jwb.T = 2000;
                            jwb.U = SystemClock.elapsedRealtime();
                            am.g3(new km6((byte) 5), 2100L);
                        }
                    }
                    jwb.I = iwbVar;
                    jwb.t1(false, false);
                } catch (Exception e5) {
                    lf4.g(e5, true);
                }
                if (jwb.M == null && !jwb.Q) {
                    li7.s1(iwbVar.F).J4(iwbVar, iwbVar.i(false), z23, false);
                }
                c1Var.run();
                return;
            case 19:
                ((tfc) this.c).s0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
        }
    }

    public nh7(pcb pcbVar, TLObject tLObject, boolean z, ce ceVar) {
        this.a = (byte) 16;
        this.c = pcbVar;
        this.e = tLObject;
        this.b = z;
        this.d = ceVar;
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

    public nh7(Object obj, TLObject tLObject, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.e = tLObject;
        this.d = obj2;
        this.b = z;
    }

    public nh7(EditTextBoldCursor editTextBoldCursor, boolean z, xkc xkcVar, HashSet hashSet) {
        this.a = (byte) 3;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = xkcVar;
        this.e = hashSet;
    }
}
