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
public final class sp7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public sp7(nm8 nm8Var, View view, pm9 pm9Var, boolean z, boolean z2) {
        this.a = (byte) 11;
        this.c = nm8Var;
        this.d = view;
        this.e = pm9Var;
        this.b = z;
    }

    @Override
    public final void run() {
        char c;
        int size;
        boolean z;
        boolean z2;
        mv6 mv6Var;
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
        int i6;
        int i7;
        byte[] bArr;
        byte[] bArr2;
        boolean z4;
        int i8;
        Bitmap.CompressFormat compressFormat;
        Object[] objArr;
        String[] split;
        Object obj = null;
        r8 = null;
        byte[] bArr3 = null;
        switch (this.a) {
            case 0:
                tp7 tp7Var = (tp7) this.c;
                TLObject tLObject = (TLObject) this.e;
                boolean z5 = this.b;
                int i9 = tp7Var.a;
                ArrayList arrayList2 = tp7Var.e;
                if (((int[]) this.d)[0] == tp7Var.f) {
                    tp7Var.c = false;
                    tp7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        pq7.v1(i9).h4(messages_chats.chats, false);
                        if (z5) {
                            arrayList2.clear();
                        }
                        arrayList2.addAll(messages_chats.chats);
                        if (messages_chats instanceof TLRPC.TL_messages_chatsSlice) {
                            size = messages_chats.count;
                        } else {
                            size = messages_chats.chats.size();
                        }
                        tp7Var.g = size;
                        if (arrayList2.size() >= tp7Var.g) {
                            z = true;
                        } else {
                            z = false;
                        }
                        tp7Var.d = z;
                        c = 1;
                    } else {
                        c = 1;
                        tp7Var.d = true;
                    }
                    j38 f = j38.f(i9);
                    Object[] objArr2 = new Object[2];
                    objArr2[0] = Long.valueOf(tp7Var.b);
                    objArr2[c] = tp7Var;
                    f.k(247, objArr2);
                    return;
                }
                return;
            case 1:
                ((et7) this.c).r1((List) this.d, (List) this.e, this.b);
                return;
            case 2:
                ((i18) this.c).k0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 3:
                boolean z6 = this.b;
                kyc kycVar = (kyc) this.d;
                HashSet hashSet = (HashSet) this.e;
                cn.x1((EditTextBoldCursor) this.c);
                if (z6 && kycVar != null) {
                    kycVar.a(hashSet);
                    return;
                }
                return;
            case 4:
                r18 r18Var = (r18) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                qp1 qp1Var = (qp1) this.d;
                boolean z7 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    r18Var.a().o4(tL_contacts_resolvedPeer.users, false);
                    r18Var.a().h4(tL_contacts_resolvedPeer.chats, false);
                    long n = km3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        obj = r18Var.a().a2(Long.valueOf(n));
                    } else {
                        obj = r18Var.a().N0(Long.valueOf(-n));
                    }
                } else {
                    r18Var.getClass();
                }
                qp1Var.a(obj, Boolean.valueOf(z7));
                return;
            case 5:
                h58 h58Var = (h58) this.c;
                mv6 mv6Var2 = (mv6) this.d;
                boolean z8 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = h58Var.b;
                mv6 mv6Var3 = h58Var.c;
                mv6 mv6Var4 = h58Var.f;
                int i10 = h58Var.M;
                h58Var.getAccountInstance().d();
                Integer num5 = 0;
                int i11 = 0;
                while (i11 < mv6Var2.m()) {
                    long j = mv6Var2.j(i11);
                    SparseArray sparseArray = (SparseArray) mv6Var3.f(j);
                    if (sparseArray == null) {
                        mv6Var = mv6Var2;
                        z3 = z8;
                        num = num5;
                        i = i11;
                    } else {
                        ArrayList arrayList5 = (ArrayList) mv6Var2.f(j);
                        int i12 = 0;
                        for (int size2 = arrayList5.size(); i12 < size2; size2 = i3) {
                            mv6 mv6Var5 = mv6Var2;
                            int intValue = ((Integer) arrayList5.get(i12)).intValue();
                            boolean z9 = z8;
                            fi7 fi7Var = (fi7) sparseArray.get(intValue);
                            Integer num6 = num5;
                            if (fi7Var == null || fi7Var.J || (z9 && !fi7Var.I)) {
                                i2 = i11;
                                arrayList = arrayList5;
                                i3 = size2;
                            } else {
                                i2 = i11;
                                long E0 = fi7.E0(fi7Var.k);
                                Integer num7 = (Integer) mv6Var4.f(E0);
                                if (num7 == null) {
                                    num2 = num6;
                                } else {
                                    num2 = num7;
                                }
                                int intValue2 = num2.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList5;
                                    h58Var.e.l(E0);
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
                                    if (!h58Var.getMessagesController().q2(E0)) {
                                        boolean y2 = h58Var.getMessagesController().y2(E0);
                                        int i13 = h58Var.M;
                                        if (y2) {
                                            if (num10.intValue() > 0) {
                                                i4 = 1;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i14 = i13 - i4;
                                            h58Var.M = i14;
                                            if (num4.intValue() > 0) {
                                                i5 = 1;
                                            } else {
                                                i5 = 0;
                                            }
                                            h58Var.M = i14 + i5;
                                        } else {
                                            int intValue3 = i13 - num10.intValue();
                                            h58Var.M = intValue3;
                                            h58Var.M = num4.intValue() + intValue3;
                                        }
                                    }
                                    mv6Var4.k(E0, num4);
                                }
                                if (num4.intValue() == 0) {
                                    mv6Var4.l(E0);
                                    h58Var.r.l(E0);
                                }
                                sparseArray.remove(intValue);
                                arrayList4.remove(fi7Var);
                                h58Var.a.remove(fi7Var);
                                if (h58.y(fi7Var)) {
                                    h58Var.N--;
                                }
                                arrayList3.add(fi7Var);
                            }
                            i12++;
                            num5 = num6;
                            i11 = i2;
                            mv6Var2 = mv6Var5;
                            z8 = z9;
                            arrayList5 = arrayList;
                        }
                        mv6Var = mv6Var2;
                        z3 = z8;
                        num = num5;
                        i = i11;
                        if (sparseArray.size() == 0) {
                            mv6Var3.l(j);
                        }
                    }
                    i11 = i + 1;
                    num5 = num;
                    mv6Var2 = mv6Var;
                    z8 = z3;
                }
                if (!arrayList3.isEmpty()) {
                    cn.g3(new x48(h58Var, arrayList3, (byte) 1));
                }
                if (i10 != h58Var.M) {
                    if (!h58Var.O) {
                        arrayList4.clear();
                        h58Var.Z(h58Var.O);
                    } else {
                        if (h58Var.P > h58Var.getConnectionsManager().getCurrentTime()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        h58Var.Q(z2);
                    }
                    cn.g3(new b58(h58Var, mv6Var4.m(), (byte) 1));
                }
                h58Var.O = false;
                if (h58Var.V) {
                    h58Var.S(h58Var.t());
                    return;
                }
                return;
            case 6:
                he8 he8Var = (he8) this.c;
                boolean z10 = this.b;
                he8Var.f.f(new fe8(he8Var, (tz) this.d, (byte) 0));
                he8Var.f.f(new fe8(he8Var, (tz) this.e, (byte) 0));
                he8Var.E = z10;
                return;
            case 7:
                mh8 mh8Var = (mh8) this.c;
                boolean z11 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                wh8 wh8Var = mh8Var.e;
                wh8Var.h1 = ((TL_account.passwordSettings) this.d).email;
                if (z11) {
                    wh8Var.i1 = wh8Var.T0;
                }
                byte[] bArr5 = wh8Var.g1;
                byte[] bArr6 = wh8Var.i1;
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
                if (wh8.a1(bArr3, Long.valueOf(wh8Var.f1)) && bArr4.length != 0 && wh8Var.f1 != 0) {
                    if (wh8Var.c == 0) {
                        TLMethod_account_getAllSecureValues tLMethod_account_getAllSecureValues = new TLMethod_account_getAllSecureValues();
                        i7 = ((e) wh8Var).currentAccount;
                        ConnectionsManager.getInstance(i7).sendRequest(tLMethod_account_getAllSecureValues, new jh8(mh8Var, (byte) 1));
                        return;
                    }
                    mh8Var.a();
                    return;
                } else if (z11) {
                    i6 = ((e) wh8Var).currentAccount;
                    hwc.h(i6).t();
                    wh8Var.R0 = (byte) 0;
                    wh8Var.d2();
                    return;
                } else {
                    TL_account.authorizationForm authorizationform = wh8Var.H;
                    if (authorizationform != null) {
                        authorizationform.values.clear();
                        wh8Var.H.errors.clear();
                    }
                    byte[] bArr10 = wh8Var.g1;
                    if (bArr10 != null && bArr10.length != 0) {
                        mh8Var.b();
                        return;
                    } else {
                        Utilities.e.b(new r98(mh8Var, mh8Var.b, mh8Var.d, (byte) 4));
                        return;
                    }
                }
            case 8:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z12 = this.b;
                wh8 wh8Var2 = ((mh8) this.c).e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    wh8Var2.N = password;
                    TwoStepVerificationActivity.m0(password);
                    wh8Var2.M1(z12);
                    return;
                }
                return;
            case 9:
                mh8 mh8Var2 = (mh8) this.c;
                String str = (String) this.d;
                boolean z13 = this.b;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) ((TLObject) this.e);
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings.secure_settings;
                wh8 wh8Var3 = mh8Var2.e;
                if (tL_secureSecretSettings != null) {
                    wh8Var3.g1 = tL_secureSecretSettings.secure_secret;
                    wh8Var3.f1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        wh8Var3.i1 = Utilities.s(bArr, cn.k1(str), bArr);
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                        byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                        wh8Var3.i1 = Utilities.m(cn.k1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                        bArr2 = bArr11;
                        cn.g3(new sp7(mh8Var2, passwordsettings, z13, bArr2, (byte) 7));
                        return;
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                        cn.g3(new x28(mh8Var2, (byte) 15));
                        return;
                    } else {
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = wh8Var3.N.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        wh8Var3.i1 = Utilities.m(cn.k1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    wh8Var3.g1 = null;
                    wh8Var3.f1 = 0L;
                }
                bArr2 = bArr;
                cn.g3(new sp7(mh8Var2, passwordsettings, z13, bArr2, (byte) 7));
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
                nm8 nm8Var = (nm8) this.c;
                pm9 pm9Var = (pm9) this.e;
                boolean z15 = this.b;
                jn8 jn8Var = nm8Var.a;
                el.X(jn8Var.g2, jn8Var.f1, 1, new yy1(nm8Var, z15, pm9Var, (View) this.d));
                return;
            case 12:
                e eVar = (e) this.d;
                boolean z16 = this.b;
                yz9 yz9Var = (yz9) this.e;
                String trim = ((EditTextBoldCursor) this.c).getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    o0a.k(eVar, z16, new ol8(yz9Var, trim, (byte) 26));
                    return;
                }
                return;
            case 13:
                f7a f7aVar = (f7a) this.c;
                z5a z5aVar = (z5a) this.d;
                boolean z17 = this.b;
                b7a b7aVar = (b7a) this.e;
                long nanoTime = System.nanoTime();
                try {
                    z5aVar.g();
                    long h = z5aVar.h();
                    f7aVar.o.b("active output finalized: size=" + z5aVar.a.length() + ", durationMs=" + h + ", elapsedMs=" + f7a.h(nanoTime));
                    f7aVar.j();
                    long j2 = (long) f7aVar.t;
                    if (h > j2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z17 && !z4) {
                        f7aVar.d(b7aVar, z5aVar.a, h, true);
                    } else {
                        File file = z5aVar.a;
                        long min = Math.min(j2, h);
                        if (z4) {
                            i8 = 1;
                        } else {
                            i8 = 2;
                        }
                        f7aVar.B(file, z5aVar, 0L, min, z17, i8);
                        pmf.c(file);
                    }
                    return;
                } catch (Exception e) {
                    f7aVar.i.post(new s6a(f7aVar, e, (byte) 2));
                    return;
                }
            case 14:
                bqa bqaVar = (bqa) this.c;
                dqa dqaVar = (dqa) this.e;
                boolean z18 = this.b;
                bqaVar.a = eqa.B(((k5) this.d).a).z(dqaVar.c, dqaVar.a, dqaVar.x);
                if (z18 && dqaVar.r) {
                    new File(dqaVar.c).delete();
                }
                bqaVar.c.countDown();
                return;
            case 15:
                bta btaVar = (bta) this.c;
                w43 w43Var = (w43) this.d;
                ic4 ic4Var = (ic4) this.e;
                boolean z19 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                btaVar.b.e(w43Var, ic4Var.a, z19);
                return;
            case 16:
                TLObject tLObject5 = (TLObject) this.e;
                boolean z20 = this.b;
                ef efVar = (ef) this.d;
                iob iobVar = ((xnb) this.c).a;
                if (tLObject5 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject5;
                    x57.e0(hwc.w0).N1(tL_messages_stickerSet, true);
                    if (z20) {
                        x57.e0(hwc.w0).j2(null, tLObject5, 0, null, false, false);
                    } else {
                        iobVar.L1 = tL_messages_stickerSet;
                        iobVar.H0();
                        iobVar.P0();
                    }
                }
                efVar.dismiss();
                return;
            case 17:
                bsb bsbVar = (bsb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z21 = this.b;
                Runnable runnable = (Runnable) this.e;
                bsbVar.getClass();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(bsbVar.Z0);
                    if (z21) {
                        compressFormat = Bitmap.CompressFormat.WEBP;
                    } else {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    }
                    bitmap.compress(compressFormat, 90, fileOutputStream);
                } catch (Exception e2) {
                    tk4.g(e2, false);
                    if (z21) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(bsbVar.Z0));
                        } catch (Exception e3) {
                            tk4.g(e3, false);
                        }
                    }
                }
                bitmap.recycle();
                cn.g3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                k8c k8cVar = (k8c) this.d;
                boolean z22 = this.b;
                b1 b1Var = (b1) this.e;
                try {
                    l8c.d0 = l8c.cm.get(l8c.a5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        l8c.e0 = str2;
                        String absolutePath = ejd.d(str2).getAbsolutePath();
                        try {
                            String str3 = k8cVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(k8cVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        k8cVar.c = absolutePath;
                        Uri parse = Uri.parse(l8c.e0);
                        k8cVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i15 = 0; i15 < split.length; i15++) {
                                if ("blur".equals(split[i15])) {
                                    k8cVar.h = true;
                                } else if ("motion".equals(split[i15])) {
                                    k8cVar.n = true;
                                }
                            }
                        }
                        Utilities.z(parse.getQueryParameter("intensity"));
                        k8cVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                k8cVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && cn.U1(queryParameter2.charAt(6))) {
                                    k8cVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && cn.U1(queryParameter2.charAt(13))) {
                                    k8cVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && cn.U1(queryParameter2.charAt(20))) {
                                    k8cVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                k8cVar.y = Utilities.z(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (k8cVar.c != null) {
                                new File(k8cVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        k8cVar.c = null;
                        l8c.e0 = null;
                    }
                    if (!z22 && l8c.M == null) {
                        l8c.K = k8cVar;
                        if (l8c.I == l8c.J) {
                            objArr = 1;
                        } else {
                            objArr = null;
                        }
                        if (objArr != null) {
                            l8c.T = 2000;
                            l8c.U = SystemClock.elapsedRealtime();
                            cn.h3(new hz6((byte) 3), 2100L);
                        }
                    }
                    l8c.I = k8cVar;
                    l8c.s1(false, false);
                } catch (Exception e4) {
                    tk4.g(e4, true);
                }
                if (l8c.M == null && !l8c.Q) {
                    pq7.v1(k8cVar.I).N4(k8cVar, k8cVar.i(false), z22, false);
                }
                b1Var.run();
                return;
            case 19:
                ((usc) this.c).z0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
        }
    }

    public sp7(xnb xnbVar, TLObject tLObject, boolean z, ef efVar) {
        this.a = (byte) 16;
        this.c = xnbVar;
        this.e = tLObject;
        this.b = z;
        this.d = efVar;
    }

    public sp7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public sp7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public sp7(Object obj, TLObject tLObject, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.e = tLObject;
        this.d = obj2;
        this.b = z;
    }

    public sp7(EditTextBoldCursor editTextBoldCursor, boolean z, kyc kycVar, HashSet hashSet) {
        this.a = (byte) 3;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = kycVar;
        this.e = hashSet;
    }
}
