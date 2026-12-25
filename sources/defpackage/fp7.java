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
public final class fp7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public fp7(nl8 nl8Var, View view, pl9 pl9Var, boolean z, boolean z2) {
        this.a = (byte) 11;
        this.c = nl8Var;
        this.d = view;
        this.e = pl9Var;
        this.b = z;
    }

    @Override
    public final void run() {
        char c;
        int size;
        boolean z;
        boolean z2;
        byte b;
        jv6 jv6Var;
        boolean z3;
        Integer num;
        int i;
        int i2;
        int i3;
        int i4;
        Integer num2;
        Integer num3;
        Integer num4;
        byte b2;
        byte b3;
        int i5;
        int i6;
        byte[] bArr;
        byte[] bArr2;
        int i7;
        Bitmap.CompressFormat compressFormat;
        Object[] objArr;
        String[] split;
        Object obj = null;
        r8 = null;
        byte[] bArr3 = null;
        byte b4 = 1;
        boolean z4 = false;
        switch (this.a) {
            case 0:
                gp7 gp7Var = (gp7) this.c;
                TLObject tLObject = (TLObject) this.e;
                boolean z5 = this.b;
                int i8 = gp7Var.a;
                ArrayList arrayList = gp7Var.e;
                if (((int[]) this.d)[0] == gp7Var.f) {
                    gp7Var.c = false;
                    gp7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        cq7.w1(i8).i4(messages_chats.chats, false);
                        if (z5) {
                            arrayList.clear();
                        }
                        arrayList.addAll(messages_chats.chats);
                        if (messages_chats instanceof TLRPC.TL_messages_chatsSlice) {
                            size = messages_chats.count;
                        } else {
                            size = messages_chats.chats.size();
                        }
                        gp7Var.g = size;
                        if (arrayList.size() >= gp7Var.g) {
                            z = true;
                        } else {
                            z = false;
                        }
                        gp7Var.d = z;
                        c = 1;
                    } else {
                        c = 1;
                        gp7Var.d = true;
                    }
                    v28 f = v28.f(i8);
                    Object[] objArr2 = new Object[2];
                    objArr2[0] = Long.valueOf(gp7Var.b);
                    objArr2[c] = gp7Var;
                    f.k(247, objArr2);
                    return;
                }
                return;
            case 1:
                ((qs7) this.c).r1((List) this.d, (List) this.e, this.b);
                return;
            case 2:
                ((u08) this.c).k0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 3:
                boolean z6 = this.b;
                cxc cxcVar = (cxc) this.d;
                HashSet hashSet = (HashSet) this.e;
                cn.x1((EditTextBoldCursor) this.c);
                if (z6 && cxcVar != null) {
                    cxcVar.a(hashSet);
                    return;
                }
                return;
            case 4:
                d18 d18Var = (d18) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                op1 op1Var = (op1) this.d;
                boolean z7 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    d18Var.a().p4(tL_contacts_resolvedPeer.users, false);
                    d18Var.a().i4(tL_contacts_resolvedPeer.chats, false);
                    long n = im3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        obj = d18Var.a().b2(Long.valueOf(n));
                    } else {
                        obj = d18Var.a().O0(Long.valueOf(-n));
                    }
                } else {
                    d18Var.getClass();
                }
                op1Var.a(obj, Boolean.valueOf(z7));
                return;
            case 5:
                t48 t48Var = (t48) this.c;
                jv6 jv6Var2 = (jv6) this.d;
                boolean z8 = this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = t48Var.b;
                jv6 jv6Var3 = t48Var.c;
                jv6 jv6Var4 = t48Var.f;
                int i9 = t48Var.M;
                t48Var.getAccountInstance().d();
                Integer num5 = 0;
                int i10 = 0;
                while (i10 < jv6Var2.m()) {
                    long j = jv6Var2.j(i10);
                    SparseArray sparseArray = (SparseArray) jv6Var3.f(j);
                    if (sparseArray == null) {
                        jv6Var = jv6Var2;
                        z3 = z8;
                        num = num5;
                        b = b4;
                        i = i10;
                    } else {
                        ArrayList arrayList4 = (ArrayList) jv6Var2.f(j);
                        int size2 = arrayList4.size();
                        b = b4;
                        int i11 = 0;
                        while (i11 < size2) {
                            jv6 jv6Var5 = jv6Var2;
                            int intValue = ((Integer) arrayList4.get(i11)).intValue();
                            boolean z9 = z8;
                            qh7 qh7Var = (qh7) sparseArray.get(intValue);
                            Integer num6 = num5;
                            if (qh7Var == null || qh7Var.J || (z9 && !qh7Var.I)) {
                                i2 = i11;
                                i3 = size2;
                                i4 = i10;
                            } else {
                                i2 = i11;
                                long E0 = qh7.E0(qh7Var.k);
                                Integer num7 = (Integer) jv6Var4.f(E0);
                                if (num7 == null) {
                                    num2 = num6;
                                } else {
                                    num2 = num7;
                                }
                                int intValue2 = num2.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    i3 = size2;
                                    t48Var.e.l(E0);
                                    Integer num8 = num2;
                                    i4 = i10;
                                    num3 = num8;
                                    num4 = num6;
                                } else {
                                    i3 = size2;
                                    Integer num9 = num2;
                                    i4 = i10;
                                    num3 = num9;
                                    num4 = valueOf;
                                }
                                if (!num4.equals(num3)) {
                                    Integer num10 = num3;
                                    if (!t48Var.getMessagesController().r2(E0)) {
                                        boolean z22 = t48Var.getMessagesController().z2(E0);
                                        int i12 = t48Var.M;
                                        if (z22) {
                                            if (num10.intValue() > 0) {
                                                b2 = b;
                                            } else {
                                                b2 = 0;
                                            }
                                            int i13 = i12 - b2;
                                            t48Var.M = i13;
                                            if (num4.intValue() > 0) {
                                                b3 = b;
                                            } else {
                                                b3 = 0;
                                            }
                                            t48Var.M = i13 + b3;
                                        } else {
                                            int intValue3 = i12 - num10.intValue();
                                            t48Var.M = intValue3;
                                            t48Var.M = num4.intValue() + intValue3;
                                        }
                                    }
                                    jv6Var4.k(E0, num4);
                                }
                                if (num4.intValue() == 0) {
                                    jv6Var4.l(E0);
                                    t48Var.r.l(E0);
                                }
                                sparseArray.remove(intValue);
                                arrayList3.remove(qh7Var);
                                t48Var.a.remove(qh7Var);
                                if (t48.y(qh7Var)) {
                                    t48Var.N--;
                                }
                                arrayList2.add(qh7Var);
                            }
                            i11 = i2 + 1;
                            num5 = num6;
                            jv6Var2 = jv6Var5;
                            z8 = z9;
                            size2 = i3;
                            i10 = i4;
                        }
                        jv6Var = jv6Var2;
                        z3 = z8;
                        num = num5;
                        i = i10;
                        if (sparseArray.size() == 0) {
                            jv6Var3.l(j);
                        }
                    }
                    i10 = i + 1;
                    num5 = num;
                    b4 = b;
                    jv6Var2 = jv6Var;
                    z8 = z3;
                }
                byte b5 = b4;
                if (!arrayList2.isEmpty()) {
                    cn.g3(new j48(t48Var, arrayList2, b5));
                }
                if (i9 != t48Var.M) {
                    if (!t48Var.O) {
                        arrayList3.clear();
                        t48Var.Z(t48Var.O);
                    } else {
                        if (t48Var.P > t48Var.getConnectionsManager().getCurrentTime()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        t48Var.Q(z2);
                    }
                    cn.g3(new n48(t48Var, jv6Var4.m(), (byte) 1));
                }
                t48Var.O = false;
                if (t48Var.V) {
                    t48Var.S(t48Var.t());
                    return;
                }
                return;
            case 6:
                hd8 hd8Var = (hd8) this.c;
                boolean z10 = this.b;
                hd8Var.f.f(new fd8(hd8Var, (tz) this.d, (byte) 0));
                hd8Var.f.f(new fd8(hd8Var, (tz) this.e, (byte) 0));
                hd8Var.E = z10;
                return;
            case 7:
                mg8 mg8Var = (mg8) this.c;
                boolean z11 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                wg8 wg8Var = mg8Var.e;
                wg8Var.h1 = ((TL_account.passwordSettings) this.d).email;
                if (z11) {
                    wg8Var.i1 = wg8Var.T0;
                }
                byte[] bArr5 = wg8Var.g1;
                byte[] bArr6 = wg8Var.i1;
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
                if (wg8.a1(bArr3, Long.valueOf(wg8Var.f1)) && bArr4.length != 0 && wg8Var.f1 != 0) {
                    if (wg8Var.c == 0) {
                        TLMethod_account_getAllSecureValues tLMethod_account_getAllSecureValues = new TLMethod_account_getAllSecureValues();
                        i6 = ((e) wg8Var).currentAccount;
                        ConnectionsManager.getInstance(i6).sendRequest(tLMethod_account_getAllSecureValues, new jg8(mg8Var, (byte) 1));
                        return;
                    }
                    mg8Var.a();
                    return;
                } else if (z11) {
                    i5 = ((e) wg8Var).currentAccount;
                    yuc.h(i5).t();
                    wg8Var.R0 = (byte) 0;
                    wg8Var.d2();
                    return;
                } else {
                    TL_account.authorizationForm authorizationform = wg8Var.H;
                    if (authorizationform != null) {
                        authorizationform.values.clear();
                        wg8Var.H.errors.clear();
                    }
                    byte[] bArr10 = wg8Var.g1;
                    if (bArr10 != null && bArr10.length != 0) {
                        mg8Var.b();
                        return;
                    } else {
                        Utilities.e.b(new m98(mg8Var, mg8Var.b, mg8Var.d, (byte) 3));
                        return;
                    }
                }
            case 8:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z12 = this.b;
                wg8 wg8Var2 = ((mg8) this.c).e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    wg8Var2.N = password;
                    TwoStepVerificationActivity.m0(password);
                    wg8Var2.M1(z12);
                    return;
                }
                return;
            case 9:
                mg8 mg8Var2 = (mg8) this.c;
                String str = (String) this.d;
                boolean z13 = this.b;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) ((TLObject) this.e);
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings.secure_settings;
                wg8 wg8Var3 = mg8Var2.e;
                if (tL_secureSecretSettings != null) {
                    wg8Var3.g1 = tL_secureSecretSettings.secure_secret;
                    wg8Var3.f1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        wg8Var3.i1 = Utilities.s(bArr, cn.k1(str), bArr);
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                        byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                        wg8Var3.i1 = Utilities.m(cn.k1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                        bArr2 = bArr11;
                        cn.g3(new fp7(mg8Var2, passwordsettings, z13, bArr2, (byte) 7));
                        return;
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                        cn.g3(new p18(mg8Var2, (byte) 17));
                        return;
                    } else {
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = wg8Var3.N.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        wg8Var3.i1 = Utilities.m(cn.k1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    wg8Var3.g1 = null;
                    wg8Var3.f1 = 0L;
                }
                bArr2 = bArr;
                cn.g3(new fp7(mg8Var2, passwordsettings, z13, bArr2, (byte) 7));
                return;
            case 10:
                p pVar = (p) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                boolean z14 = this.b;
                pVar.getClass();
                if (tL_error2 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject4;
                    pVar.e0 = password2;
                    TwoStepVerificationActivity.m0(password2);
                    pVar.O0(z14);
                    return;
                }
                return;
            case 11:
                nl8 nl8Var = (nl8) this.c;
                pl9 pl9Var = (pl9) this.e;
                boolean z15 = this.b;
                jm8 jm8Var = nl8Var.a;
                el.X(jm8Var.g2, jm8Var.f1, 1, new wy1(nl8Var, z15, pl9Var, (View) this.d));
                return;
            case 12:
                e eVar = (e) this.d;
                boolean z16 = this.b;
                xy9 xy9Var = (xy9) this.e;
                String trim = ((EditTextBoldCursor) this.c).getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    nz9.k(eVar, z16, new nk8(xy9Var, trim, (byte) 26));
                    return;
                }
                return;
            case 13:
                f6a f6aVar = (f6a) this.c;
                y4a y4aVar = (y4a) this.d;
                boolean z17 = this.b;
                b6a b6aVar = (b6a) this.e;
                long nanoTime = System.nanoTime();
                try {
                    y4aVar.g();
                    long h = y4aVar.h();
                    f6aVar.o.b("active output finalized: size=" + y4aVar.a.length() + ", durationMs=" + h + ", elapsedMs=" + f6a.i(nanoTime));
                    f6aVar.k();
                    long j2 = (long) f6aVar.t;
                    if (h > j2) {
                        z4 = true;
                    }
                    if (z17 && !z4) {
                        f6aVar.d(b6aVar, y4aVar.a, h, true);
                    } else {
                        File file = y4aVar.a;
                        long min = Math.min(j2, h);
                        if (z4) {
                            i7 = 1;
                        } else {
                            i7 = 2;
                        }
                        f6aVar.D(file, y4aVar, 0L, min, z17, i7);
                        hlf.c(file);
                    }
                    return;
                } catch (Exception e) {
                    f6aVar.i.post(new r5a(f6aVar, e, (byte) 2));
                    return;
                }
            case 14:
                bpa bpaVar = (bpa) this.c;
                dpa dpaVar = (dpa) this.e;
                boolean z18 = this.b;
                bpaVar.a = epa.B(((k5) this.d).a).z(dpaVar.c, dpaVar.a, dpaVar.x);
                if (z18 && dpaVar.r) {
                    new File(dpaVar.c).delete();
                }
                bpaVar.c.countDown();
                return;
            case 15:
                bsa bsaVar = (bsa) this.c;
                u43 u43Var = (u43) this.d;
                gc4 gc4Var = (gc4) this.e;
                boolean z19 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                bsaVar.b.e(u43Var, gc4Var.a, z19);
                return;
            case 16:
                TLObject tLObject5 = (TLObject) this.e;
                boolean z20 = this.b;
                ef efVar = (ef) this.d;
                jnb jnbVar = ((ymb) this.c).a;
                if (tLObject5 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject5;
                    i57.e0(yuc.w0).N1(tL_messages_stickerSet, true);
                    if (z20) {
                        i57.e0(yuc.w0).j2(null, tLObject5, 0, null, false, false);
                    } else {
                        jnbVar.L1 = tL_messages_stickerSet;
                        jnbVar.H0();
                        jnbVar.P0();
                    }
                }
                efVar.dismiss();
                return;
            case 17:
                crb crbVar = (crb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z21 = this.b;
                Runnable runnable = (Runnable) this.e;
                crbVar.getClass();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(crbVar.Z0);
                    if (z21) {
                        compressFormat = Bitmap.CompressFormat.WEBP;
                    } else {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    }
                    bitmap.compress(compressFormat, 90, fileOutputStream);
                } catch (Exception e2) {
                    rk4.g(e2, false);
                    if (z21) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(crbVar.Z0));
                        } catch (Exception e3) {
                            rk4.g(e3, false);
                        }
                    }
                }
                bitmap.recycle();
                cn.g3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                c7c c7cVar = (c7c) this.d;
                boolean z23 = this.b;
                b1 b1Var = (b1) this.e;
                try {
                    d7c.d0 = d7c.cm.get(d7c.a5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        d7c.e0 = str2;
                        String absolutePath = uhd.d(str2).getAbsolutePath();
                        try {
                            String str3 = c7cVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(c7cVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        c7cVar.c = absolutePath;
                        Uri parse = Uri.parse(d7c.e0);
                        c7cVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i14 = 0; i14 < split.length; i14++) {
                                if ("blur".equals(split[i14])) {
                                    c7cVar.h = true;
                                } else if ("motion".equals(split[i14])) {
                                    c7cVar.n = true;
                                }
                            }
                        }
                        Utilities.z(parse.getQueryParameter("intensity"));
                        c7cVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                c7cVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && cn.U1(queryParameter2.charAt(6))) {
                                    c7cVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && cn.U1(queryParameter2.charAt(13))) {
                                    c7cVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && cn.U1(queryParameter2.charAt(20))) {
                                    c7cVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                c7cVar.y = Utilities.z(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (c7cVar.c != null) {
                                new File(c7cVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        c7cVar.c = null;
                        d7c.e0 = null;
                    }
                    if (!z23 && d7c.M == null) {
                        d7c.K = c7cVar;
                        if (d7c.I == d7c.J) {
                            objArr = 1;
                        } else {
                            objArr = null;
                        }
                        if (objArr != null) {
                            d7c.T = 2000;
                            d7c.U = SystemClock.elapsedRealtime();
                            cn.h3(new sy6((byte) 3), 2100L);
                        }
                    }
                    d7c.I = c7cVar;
                    d7c.s1(false, false);
                } catch (Exception e4) {
                    rk4.g(e4, true);
                }
                if (d7c.M == null && !d7c.Q) {
                    cq7.w1(c7cVar.I).O4(c7cVar, c7cVar.i(false), z23, false);
                }
                b1Var.run();
                return;
            case 19:
                ((lrc) this.c).z0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
        }
    }

    public fp7(ymb ymbVar, TLObject tLObject, boolean z, ef efVar) {
        this.a = (byte) 16;
        this.c = ymbVar;
        this.e = tLObject;
        this.b = z;
        this.d = efVar;
    }

    public fp7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public fp7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public fp7(Object obj, TLObject tLObject, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.e = tLObject;
        this.d = obj2;
        this.b = z;
    }

    public fp7(EditTextBoldCursor editTextBoldCursor, boolean z, cxc cxcVar, HashSet hashSet) {
        this.a = (byte) 3;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = cxcVar;
        this.e = hashSet;
    }
}
