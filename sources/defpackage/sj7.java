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
import org.telegram.tlgen.TLMethod_account_getAllSecureValues;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class sj7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public sj7(zf8 zf8Var, View view, vf9 vf9Var, boolean z, boolean z2) {
        this.a = (byte) 11;
        this.c = zf8Var;
        this.d = view;
        this.e = vf9Var;
        this.b = z;
    }

    @Override
    public final void run() {
        char c;
        int size;
        boolean z;
        boolean z2;
        kp6 kp6Var;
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
        ?? r13;
        long h;
        boolean z4;
        int i6;
        int i7;
        Bitmap.CompressFormat compressFormat;
        boolean z5;
        String[] split;
        Object obj = null;
        r9 = null;
        byte[] bArr3 = null;
        switch (this.a) {
            case 0:
                tj7 tj7Var = (tj7) this.c;
                TLObject tLObject = (TLObject) this.e;
                boolean z6 = this.b;
                int i8 = tj7Var.a;
                ArrayList arrayList2 = tj7Var.e;
                if (((int[]) this.d)[0] == tj7Var.f) {
                    tj7Var.c = false;
                    tj7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        pk7.u1(i8).f4(messages_chats.chats, false);
                        if (z6) {
                            arrayList2.clear();
                        }
                        arrayList2.addAll(messages_chats.chats);
                        if (messages_chats instanceof TLRPC.TL_messages_chatsSlice) {
                            size = messages_chats.count;
                        } else {
                            size = messages_chats.chats.size();
                        }
                        tj7Var.g = size;
                        if (arrayList2.size() >= tj7Var.g) {
                            z = true;
                        } else {
                            z = false;
                        }
                        tj7Var.d = z;
                        c = 1;
                    } else {
                        c = 1;
                        tj7Var.d = true;
                    }
                    xw7 f = xw7.f(i8);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(tj7Var.b);
                    objArr[c] = tj7Var;
                    f.k(247, objArr);
                    return;
                }
                return;
            case 1:
                ((en7) this.c).r1((List) this.d, (List) this.e, this.b);
                return;
            case 2:
                ((yu7) this.c).d0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 3:
                boolean z7 = this.b;
                cqc cqcVar = (cqc) this.d;
                HashSet hashSet = (HashSet) this.e;
                bm.x1((EditTextBoldCursor) this.c);
                if (z7 && cqcVar != null) {
                    cqcVar.a(hashSet);
                    return;
                }
                return;
            case 4:
                hv7 hv7Var = (hv7) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                tn1 tn1Var = (tn1) this.d;
                boolean z8 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    hv7Var.a().m4(tL_contacts_resolvedPeer.users, false);
                    hv7Var.a().f4(tL_contacts_resolvedPeer.chats, false);
                    long n = qi3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        obj = hv7Var.a().Z1(Long.valueOf(n));
                    } else {
                        obj = hv7Var.a().M0(Long.valueOf(-n));
                    }
                } else {
                    hv7Var.getClass();
                }
                tn1Var.a(obj, Boolean.valueOf(z8));
                return;
            case 5:
                vy7 vy7Var = (vy7) this.c;
                kp6 kp6Var2 = (kp6) this.d;
                boolean z9 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = vy7Var.b;
                kp6 kp6Var3 = vy7Var.c;
                kp6 kp6Var4 = vy7Var.f;
                int i9 = vy7Var.J;
                vy7Var.getAccountInstance().d();
                Integer num5 = 0;
                int i10 = 0;
                while (i10 < kp6Var2.m()) {
                    long j = kp6Var2.j(i10);
                    SparseArray sparseArray = (SparseArray) kp6Var3.f(j);
                    if (sparseArray == null) {
                        kp6Var = kp6Var2;
                        z3 = z9;
                        num = num5;
                        i = i10;
                    } else {
                        ArrayList arrayList5 = (ArrayList) kp6Var2.f(j);
                        int i11 = 0;
                        for (int size2 = arrayList5.size(); i11 < size2; size2 = i3) {
                            kp6 kp6Var5 = kp6Var2;
                            int intValue = ((Integer) arrayList5.get(i11)).intValue();
                            boolean z10 = z9;
                            fc7 fc7Var = (fc7) sparseArray.get(intValue);
                            Integer num6 = num5;
                            if (fc7Var == null || fc7Var.J || (z10 && !fc7Var.I)) {
                                i2 = i10;
                                arrayList = arrayList5;
                                i3 = size2;
                            } else {
                                i2 = i10;
                                long E0 = fc7.E0(fc7Var.k);
                                Integer num7 = (Integer) kp6Var4.f(E0);
                                if (num7 == null) {
                                    num2 = num6;
                                } else {
                                    num2 = num7;
                                }
                                int intValue2 = num2.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList5;
                                    vy7Var.e.l(E0);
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
                                    if (!vy7Var.getMessagesController().p2(E0)) {
                                        boolean w2 = vy7Var.getMessagesController().w2(E0);
                                        int i12 = vy7Var.J;
                                        if (w2) {
                                            if (num10.intValue() > 0) {
                                                i4 = 1;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i13 = i12 - i4;
                                            vy7Var.J = i13;
                                            if (num4.intValue() > 0) {
                                                i5 = 1;
                                            } else {
                                                i5 = 0;
                                            }
                                            vy7Var.J = i13 + i5;
                                        } else {
                                            int intValue3 = i12 - num10.intValue();
                                            vy7Var.J = intValue3;
                                            vy7Var.J = num4.intValue() + intValue3;
                                        }
                                    }
                                    kp6Var4.k(E0, num4);
                                }
                                if (num4.intValue() == 0) {
                                    kp6Var4.l(E0);
                                    vy7Var.r.l(E0);
                                }
                                sparseArray.remove(intValue);
                                arrayList4.remove(fc7Var);
                                vy7Var.a.remove(fc7Var);
                                if (vy7.y(fc7Var)) {
                                    vy7Var.K--;
                                }
                                arrayList3.add(fc7Var);
                            }
                            i11++;
                            num5 = num6;
                            i10 = i2;
                            kp6Var2 = kp6Var5;
                            z9 = z10;
                            arrayList5 = arrayList;
                        }
                        kp6Var = kp6Var2;
                        z3 = z9;
                        num = num5;
                        i = i10;
                        if (sparseArray.size() == 0) {
                            kp6Var3.l(j);
                        }
                    }
                    i10 = i + 1;
                    num5 = num;
                    kp6Var2 = kp6Var;
                    z9 = z3;
                }
                if (!arrayList3.isEmpty()) {
                    bm.g3(new ly7(vy7Var, arrayList3, (byte) 1));
                }
                if (i9 != vy7Var.J) {
                    if (!vy7Var.L) {
                        arrayList4.clear();
                        vy7Var.Z(vy7Var.L);
                    } else {
                        if (vy7Var.M > vy7Var.getConnectionsManager().getCurrentTime()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        vy7Var.Q(z2);
                    }
                    bm.g3(new py7(vy7Var, kp6Var4.m(), (byte) 1));
                }
                vy7Var.L = false;
                if (vy7Var.S) {
                    vy7Var.S(vy7Var.t());
                    return;
                }
                return;
            case 6:
                v78 v78Var = (v78) this.c;
                boolean z11 = this.b;
                v78Var.f.f(new t78(v78Var, (oy) this.d, (byte) 0));
                v78Var.f.f(new t78(v78Var, (oy) this.e, (byte) 0));
                v78Var.E = z11;
                return;
            case 7:
                za8 za8Var = (za8) this.c;
                boolean z12 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                jb8 jb8Var = za8Var.e;
                jb8Var.e1 = ((TL_account.passwordSettings) this.d).email;
                if (z12) {
                    jb8Var.f1 = jb8Var.Q0;
                }
                byte[] bArr5 = jb8Var.d1;
                byte[] bArr6 = jb8Var.f1;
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
                if (jb8.T0(bArr3, Long.valueOf(jb8Var.c1)) && bArr4.length != 0 && jb8Var.c1 != 0) {
                    if (jb8Var.c == 0) {
                        ConnectionsManager.getInstance(jb8.z0(jb8Var)).sendRequest(new TLMethod_account_getAllSecureValues(), new wa8(za8Var, (byte) 1));
                        return;
                    } else {
                        za8Var.a();
                        return;
                    }
                } else if (z12) {
                    znc.h(jb8.y0(jb8Var)).t();
                    jb8Var.O0 = (byte) 0;
                    jb8Var.W1();
                    return;
                } else {
                    TL_account.authorizationForm authorizationform = jb8Var.E;
                    if (authorizationform != null) {
                        authorizationform.values.clear();
                        jb8Var.E.errors.clear();
                    }
                    byte[] bArr10 = jb8Var.d1;
                    if (bArr10 != null && bArr10.length != 0) {
                        za8Var.b();
                        return;
                    } else {
                        Utilities.e.b(new w38(za8Var, za8Var.b, za8Var.d, (byte) 3));
                        return;
                    }
                }
            case 8:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z13 = this.b;
                jb8 jb8Var2 = ((za8) this.c).e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    jb8Var2.K = password;
                    TwoStepVerificationActivity.f0(password);
                    jb8Var2.F1(z13);
                    return;
                }
                return;
            case 9:
                za8 za8Var2 = (za8) this.c;
                String str = (String) this.d;
                boolean z14 = this.b;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) ((TLObject) this.e);
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings.secure_settings;
                jb8 jb8Var3 = za8Var2.e;
                if (tL_secureSecretSettings != null) {
                    jb8Var3.d1 = tL_secureSecretSettings.secure_secret;
                    jb8Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        jb8Var3.f1 = Utilities.s(bArr, bm.k1(str), bArr);
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                        byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                        jb8Var3.f1 = Utilities.m(bm.k1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                        bArr2 = bArr11;
                        bm.g3(new sj7(za8Var2, passwordsettings, z14, bArr2, (byte) 7));
                        return;
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                        bm.g3(new a58(za8Var2, (byte) 7));
                        return;
                    } else {
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = jb8Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        jb8Var3.f1 = Utilities.m(bm.k1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    jb8Var3.d1 = null;
                    jb8Var3.c1 = 0L;
                }
                bArr2 = bArr;
                bm.g3(new sj7(za8Var2, passwordsettings, z14, bArr2, (byte) 7));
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
                    TwoStepVerificationActivity.f0(password2);
                    pVar.H0(z15);
                    return;
                }
                return;
            case 11:
                zf8 zf8Var = (zf8) this.c;
                vf9 vf9Var = (vf9) this.e;
                boolean z16 = this.b;
                vg8 vg8Var = zf8Var.a;
                dk.X(vg8Var.d2, vg8Var.c1, 1, new xw1(zf8Var, z16, vf9Var, (View) this.d));
                return;
            case 12:
                e eVar = (e) this.d;
                boolean z17 = this.b;
                et9 et9Var = (et9) this.e;
                String trim = ((EditTextBoldCursor) this.c).getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    ut9.k(eVar, z17, new if8(et9Var, trim, (byte) 25));
                    return;
                }
                return;
            case 13:
                c0a c0aVar = (c0a) this.c;
                xy9 xy9Var = (xy9) this.d;
                boolean z18 = this.b;
                yz9 yz9Var = (yz9) this.e;
                long j2 = c0aVar.r;
                long nanoTime = System.nanoTime();
                try {
                    xy9Var.g();
                    h = xy9Var.h();
                    r13 = c0aVar.m;
                    r13.b("active output finalized: size=" + xy9Var.a.length() + ", durationMs=" + h + ", elapsedMs=" + c0a.f(nanoTime));
                    c0aVar.g();
                    if (h > j2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                } catch (Exception e) {
                    e = e;
                    r13 = c0aVar;
                }
                try {
                    if (z18 && !z4) {
                        File file = xy9Var.a;
                        ?? r0 = c0aVar.k;
                        ?? rz9Var = new rz9(c0aVar, yz9Var, file, h, true);
                        r0.execute(rz9Var);
                        c0aVar = rz9Var;
                    } else {
                        File file2 = xy9Var.a;
                        try {
                            synchronized (xy9Var) {
                                try {
                                    i6 = xy9Var.t;
                                } finally {
                                    th = th;
                                    File file3 = file2;
                                    while (true) {
                                        try {
                                            try {
                                            } catch (Throwable th) {
                                                th = th;
                                                pcf.c(file3);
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
                            c0aVar.u(file2, i6, 0L, min, z18, i7);
                            pcf.c(file2);
                            c0aVar = c0aVar;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                    return;
                } catch (Exception e2) {
                    e = e2;
                    r13.i.post(new pz9(r13, e, (byte) 2));
                    return;
                }
            case 14:
                mia miaVar = (mia) this.c;
                oia oiaVar = (oia) this.e;
                boolean z19 = this.b;
                miaVar.a = pia.B(((k5) this.d).a).z(oiaVar.c, oiaVar.a, oiaVar.x);
                if (z19 && oiaVar.r) {
                    new File(oiaVar.c).delete();
                }
                miaVar.c.countDown();
                return;
            case 15:
                lla llaVar = (lla) this.c;
                m23 m23Var = (m23) this.d;
                c84 c84Var = (c84) this.e;
                boolean z20 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                llaVar.b.e(m23Var, c84Var.a, z20);
                return;
            case 16:
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                de deVar = (de) this.d;
                ngb ngbVar = ((cgb) this.c).a;
                if (tLObject5 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject5;
                    uz6.e0(znc.t0).N1(tL_messages_stickerSet, true);
                    if (z21) {
                        uz6.e0(znc.t0).j2(null, tLObject5, 0, null, false, false);
                    } else {
                        ngbVar.I1 = tL_messages_stickerSet;
                        ngbVar.H0();
                        ngbVar.P0();
                    }
                }
                deVar.dismiss();
                return;
            case 17:
                hkb hkbVar = (hkb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z22 = this.b;
                Runnable runnable = (Runnable) this.e;
                hkbVar.getClass();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(hkbVar.Z0);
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
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(hkbVar.Z0));
                        } catch (Exception e4) {
                            zf4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                bm.g3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                o0c o0cVar = (o0c) this.d;
                boolean z23 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    p0c.d0 = p0c.cm.get(p0c.a5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        p0c.e0 = str2;
                        String absolutePath = o9d.d(str2).getAbsolutePath();
                        try {
                            String str3 = o0cVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(o0cVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        o0cVar.c = absolutePath;
                        Uri parse = Uri.parse(p0c.e0);
                        o0cVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i14 = 0; i14 < split.length; i14++) {
                                if ("blur".equals(split[i14])) {
                                    o0cVar.h = true;
                                } else if ("motion".equals(split[i14])) {
                                    o0cVar.n = true;
                                }
                            }
                        }
                        Utilities.z(parse.getQueryParameter("intensity"));
                        o0cVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                o0cVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && bm.U1(queryParameter2.charAt(6))) {
                                    o0cVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && bm.U1(queryParameter2.charAt(13))) {
                                    o0cVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && bm.U1(queryParameter2.charAt(20))) {
                                    o0cVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                o0cVar.y = Utilities.z(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (o0cVar.c != null) {
                                new File(o0cVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        o0cVar.c = null;
                        p0c.e0 = null;
                    }
                    if (!z23 && p0c.M == null) {
                        p0c.K = o0cVar;
                        if (p0c.I == p0c.J) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            p0c.T = 2000;
                            p0c.U = SystemClock.elapsedRealtime();
                            bm.h3(new ft6((byte) 3), 2100L);
                        }
                    }
                    p0c.I = o0cVar;
                    p0c.r1(false, false);
                } catch (Exception e5) {
                    zf4.g(e5, true);
                }
                if (p0c.M == null && !p0c.Q) {
                    pk7.u1(o0cVar.F).L4(o0cVar, o0cVar.i(false), z23, false);
                }
                c1Var.run();
                return;
            case 19:
                ((lkc) this.c).s0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
        }
    }

    public sj7(cgb cgbVar, TLObject tLObject, boolean z, de deVar) {
        this.a = (byte) 16;
        this.c = cgbVar;
        this.e = tLObject;
        this.b = z;
        this.d = deVar;
    }

    public sj7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public sj7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public sj7(Object obj, TLObject tLObject, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.e = tLObject;
        this.d = obj2;
        this.b = z;
    }

    public sj7(EditTextBoldCursor editTextBoldCursor, boolean z, cqc cqcVar, HashSet hashSet) {
        this.a = (byte) 3;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = cqcVar;
        this.e = hashSet;
    }
}
