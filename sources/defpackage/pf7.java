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
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class pf7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public pf7(pa8 pa8Var, View view, ea9 ea9Var, boolean z, boolean z2) {
        this.a = (byte) 10;
        this.c = pa8Var;
        this.d = view;
        this.e = ea9Var;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        char c;
        int size;
        boolean z;
        boolean z2;
        zl6 zl6Var;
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
        boolean z5;
        Bitmap.CompressFormat compressFormat;
        boolean z6;
        String[] split;
        Object obj = null;
        Boolean bool = null;
        r8 = null;
        byte[] bArr3 = null;
        switch (this.a) {
            case 0:
                yg7 yg7Var = (yg7) this.c;
                boolean z7 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                if (z7) {
                    i = 0;
                    yg7Var.getNotificationCenter().k(2, 64);
                } else {
                    i = 0;
                }
                yg7Var.y5(i, -updates.chat_id, arrayList2);
                yg7Var.getNotificationCenter().k(3, new Object[i]);
                return;
            case 1:
                cg7 cg7Var = (cg7) this.c;
                TLObject tLObject = (TLObject) this.e;
                boolean z8 = this.b;
                int i9 = cg7Var.a;
                ArrayList arrayList3 = cg7Var.e;
                if (((int[]) this.d)[0] == cg7Var.f) {
                    cg7Var.c = false;
                    cg7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        yg7.s1(i9).b4(messages_chats.chats, false);
                        if (z8) {
                            arrayList3.clear();
                        }
                        arrayList3.addAll(messages_chats.chats);
                        if (messages_chats instanceof TLRPC.TL_messages_chatsSlice) {
                            size = messages_chats.count;
                        } else {
                            size = messages_chats.chats.size();
                        }
                        cg7Var.g = size;
                        if (arrayList3.size() >= cg7Var.g) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cg7Var.d = z;
                        c = 1;
                    } else {
                        c = 1;
                        cg7Var.d = true;
                    }
                    ds7 f = ds7.f(i9);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(cg7Var.b);
                    objArr[c] = cg7Var;
                    f.k(242, objArr);
                    return;
                }
                return;
            case 2:
                ((oj7) this.c).o1((List) this.d, (List) this.e, this.b);
                return;
            case 3:
                fr7 fr7Var = (fr7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                qn1 qn1Var = (qn1) this.e;
                boolean z9 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    fr7Var.a().i4(tL_contacts_resolvedPeer.users, false);
                    fr7Var.a().b4(tL_contacts_resolvedPeer.chats, false);
                    long n = uh3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        obj = fr7Var.a().X1(Long.valueOf(n));
                    } else {
                        obj = fr7Var.a().M0(Long.valueOf(-n));
                    }
                } else {
                    fr7Var.getClass();
                }
                qn1Var.a(obj, Boolean.valueOf(z9));
                return;
            case 4:
                eu7 eu7Var = (eu7) this.c;
                zl6 zl6Var2 = (zl6) this.d;
                boolean z10 = this.b;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = eu7Var.b;
                zl6 zl6Var3 = eu7Var.c;
                zl6 zl6Var4 = eu7Var.f;
                int i10 = eu7Var.J;
                eu7Var.getAccountInstance().d();
                Integer num5 = 0;
                int i11 = 0;
                while (i11 < zl6Var2.m()) {
                    long j = zl6Var2.j(i11);
                    SparseArray sparseArray = (SparseArray) zl6Var3.f(j);
                    if (sparseArray == null) {
                        zl6Var = zl6Var2;
                        z3 = z10;
                        num = num5;
                        i2 = i11;
                    } else {
                        ArrayList arrayList6 = (ArrayList) zl6Var2.f(j);
                        int i12 = 0;
                        for (int size2 = arrayList6.size(); i12 < size2; size2 = i4) {
                            zl6 zl6Var5 = zl6Var2;
                            int intValue = ((Integer) arrayList6.get(i12)).intValue();
                            boolean z11 = z10;
                            s87 s87Var = (s87) sparseArray.get(intValue);
                            Integer num6 = num5;
                            if (s87Var == null || s87Var.J || (z11 && !s87Var.I)) {
                                i3 = i11;
                                arrayList = arrayList6;
                                i4 = size2;
                            } else {
                                i3 = i11;
                                long B0 = s87.B0(s87Var.k);
                                Integer num7 = (Integer) zl6Var4.f(B0);
                                if (num7 == null) {
                                    num2 = num6;
                                } else {
                                    num2 = num7;
                                }
                                int intValue2 = num2.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList6;
                                    eu7Var.e.l(B0);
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
                                    if (!eu7Var.getMessagesController().n2(B0)) {
                                        boolean u2 = eu7Var.getMessagesController().u2(B0);
                                        int i13 = eu7Var.J;
                                        if (u2) {
                                            if (num10.intValue() > 0) {
                                                i5 = 1;
                                            } else {
                                                i5 = 0;
                                            }
                                            int i14 = i13 - i5;
                                            eu7Var.J = i14;
                                            if (num4.intValue() > 0) {
                                                i6 = 1;
                                            } else {
                                                i6 = 0;
                                            }
                                            eu7Var.J = i14 + i6;
                                        } else {
                                            int intValue3 = i13 - num10.intValue();
                                            eu7Var.J = intValue3;
                                            eu7Var.J = num4.intValue() + intValue3;
                                        }
                                    }
                                    zl6Var4.k(B0, num4);
                                }
                                if (num4.intValue() == 0) {
                                    zl6Var4.l(B0);
                                    eu7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList5.remove(s87Var);
                                eu7Var.a.remove(s87Var);
                                if (eu7.y(s87Var)) {
                                    eu7Var.K--;
                                }
                                arrayList4.add(s87Var);
                            }
                            i12++;
                            num5 = num6;
                            i11 = i3;
                            zl6Var2 = zl6Var5;
                            z10 = z11;
                            arrayList6 = arrayList;
                        }
                        zl6Var = zl6Var2;
                        z3 = z10;
                        num = num5;
                        i2 = i11;
                        if (sparseArray.size() == 0) {
                            zl6Var3.l(j);
                        }
                    }
                    i11 = i2 + 1;
                    num5 = num;
                    zl6Var2 = zl6Var;
                    z10 = z3;
                }
                if (!arrayList4.isEmpty()) {
                    ol.d3(new tt7(eu7Var, arrayList4, (byte) 1));
                }
                if (i10 != eu7Var.J) {
                    if (!eu7Var.L) {
                        arrayList5.clear();
                        eu7Var.Z(eu7Var.L);
                    } else {
                        if (eu7Var.M > eu7Var.getConnectionsManager().getCurrentTime()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        eu7Var.Q(z2);
                    }
                    ol.d3(new xt7(eu7Var, zl6Var4.m(), (byte) 1));
                }
                eu7Var.L = false;
                if (eu7Var.S) {
                    eu7Var.S(eu7Var.t());
                    return;
                }
                return;
            case 5:
                l28 l28Var = (l28) this.c;
                boolean z12 = this.b;
                l28Var.f.f(new j28(l28Var, (dy) this.d, (byte) 0));
                l28Var.f.f(new j28(l28Var, (dy) this.e, (byte) 0));
                l28Var.E = z12;
                return;
            case 6:
                p58 p58Var = (p58) this.c;
                boolean z13 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                a68 a68Var = p58Var.e;
                a68Var.e1 = ((TL_account.passwordSettings) this.d).email;
                if (z13) {
                    a68Var.f1 = a68Var.Q0;
                }
                byte[] bArr5 = a68Var.d1;
                byte[] bArr6 = a68Var.f1;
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
                if (a68.S0(bArr3, Long.valueOf(a68Var.c1)) && bArr4.length != 0 && a68Var.c1 != 0) {
                    if (a68Var.c == 0) {
                        ConnectionsManager.getInstance(a68.y0(a68Var)).sendRequest(new TL_account.getAllSecureValues(), new m58(p58Var, (byte) 1));
                        return;
                    } else {
                        p58Var.a();
                        return;
                    }
                } else if (z13) {
                    xgc.h(a68.x0(a68Var)).t();
                    a68Var.O0 = (byte) 0;
                    a68Var.V1();
                    return;
                } else {
                    TL_account.authorizationForm authorizationform = a68Var.E;
                    if (authorizationform != null) {
                        authorizationform.values.clear();
                        a68Var.E.errors.clear();
                    }
                    byte[] bArr10 = a68Var.d1;
                    if (bArr10 != null && bArr10.length != 0) {
                        p58Var.b();
                        return;
                    } else {
                        Utilities.e.c(new th7(p58Var, p58Var.b, p58Var.d, (byte) 24));
                        return;
                    }
                }
            case 7:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z14 = this.b;
                a68 a68Var2 = ((p58) this.c).e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    a68Var2.K = password;
                    TwoStepVerificationActivity.f0(password);
                    a68Var2.E1(z14);
                    return;
                }
                return;
            case 8:
                p58 p58Var2 = (p58) this.c;
                String str = (String) this.e;
                boolean z15 = this.b;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) ((TLObject) this.d);
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings.secure_settings;
                a68 a68Var3 = p58Var2.e;
                if (tL_secureSecretSettings != null) {
                    a68Var3.d1 = tL_secureSecretSettings.secure_secret;
                    a68Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        a68Var3.f1 = Utilities.s(bArr, ol.h1(str), bArr);
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                        byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                        a68Var3.f1 = Utilities.m(ol.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                        bArr2 = bArr11;
                        ol.d3(new pf7(p58Var2, passwordsettings, z15, bArr2, (byte) 6));
                        return;
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                        ol.d3(new nf7(p58Var2, (byte) 28));
                        return;
                    } else {
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = a68Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        a68Var3.f1 = Utilities.m(ol.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    a68Var3.d1 = null;
                    a68Var3.c1 = 0L;
                }
                bArr2 = bArr;
                ol.d3(new pf7(p58Var2, passwordsettings, z15, bArr2, (byte) 6));
                return;
            case 9:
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
            case 10:
                pa8 pa8Var = (pa8) this.c;
                ea9 ea9Var = (ea9) this.e;
                boolean z17 = this.b;
                nb8 nb8Var = pa8Var.a;
                qj.X(nb8Var.w2, nb8Var.v1, 1, new yw1(pa8Var, z17, ea9Var, (View) this.d));
                return;
            case 11:
                e eVar = (e) this.d;
                boolean z18 = this.b;
                un9 un9Var = (un9) this.e;
                String trim = ((EditTextBoldCursor) this.c).getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    ko9.k(eVar, z18, new ld8(un9Var, trim, (byte) 23));
                    return;
                }
                return;
            case 12:
                su9 su9Var = (su9) this.c;
                mt9 mt9Var = (mt9) this.d;
                boolean z19 = this.b;
                ou9 ou9Var = (ou9) this.e;
                long j2 = su9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    mt9Var.g();
                    long h = mt9Var.h();
                    dt9 dt9Var = su9Var.m;
                    r12 = new StringBuilder("active output finalized: size=");
                    r12.append(mt9Var.a.length());
                    r12.append(", durationMs=");
                    r12.append(h);
                    r12.append(", elapsedMs=");
                    r12.append(su9.f(nanoTime));
                    dt9Var.b(r12.toString());
                    su9Var.g();
                    if (h > j2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    try {
                        if (z19 && !z4) {
                            File file = mt9Var.a;
                            ?? r0 = su9Var.k;
                            ?? hu9Var = new hu9(su9Var, ou9Var, file, h, true);
                            r0.execute(hu9Var);
                            su9Var = hu9Var;
                        } else {
                            File file2 = mt9Var.a;
                            try {
                                synchronized (mt9Var) {
                                    try {
                                        i7 = mt9Var.t;
                                    } finally {
                                        th = th;
                                        File file3 = file2;
                                        while (true) {
                                            try {
                                                try {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    r4f.c(file3);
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
                                su9Var.u(file2, i7, 0L, min, z19, i8);
                                r4f.c(file2);
                                su9Var = su9Var;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        r12.i.post(new fu9(r12, e, (byte) 2));
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    r12 = su9Var;
                }
            case 13:
                zca zcaVar = (zca) this.c;
                bda bdaVar = (bda) this.e;
                boolean z20 = this.b;
                zcaVar.a = cda.B(((k5) this.d).a).z(bdaVar.c, bdaVar.a, bdaVar.x);
                if (z20 && bdaVar.r) {
                    new File(bdaVar.c).delete();
                }
                zcaVar.c.countDown();
                return;
            case 14:
                rfa rfaVar = (rfa) this.c;
                u13 u13Var = (u13) this.d;
                h74 h74Var = (h74) this.e;
                boolean z21 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                rfaVar.b.e(u13Var, h74Var.a, z21);
                return;
            case 15:
                s2b s2bVar = (s2b) this.c;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z22 = this.b;
                ArrayList arrayList7 = s2bVar.l;
                int i15 = s2bVar.a;
                if (((int[]) this.d)[0] == s2bVar.m) {
                    s2bVar.i = false;
                    s2bVar.m = -1;
                    if (tLObject5 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject5;
                        yg7.s1(i15).i4(tL_payments_savedStarGifts.users, false);
                        yg7.s1(i15).b4(tL_payments_savedStarGifts.chats, false);
                        if (z22) {
                            arrayList7.clear();
                        }
                        arrayList7.addAll(tL_payments_savedStarGifts.gifts);
                        s2bVar.k = tL_payments_savedStarGifts.next_offset;
                        s2bVar.n = tL_payments_savedStarGifts.count;
                        if ((tL_payments_savedStarGifts.flags & 2) != 0) {
                            bool = Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled);
                        }
                        s2bVar.h = bool;
                        if (arrayList7.size() <= s2bVar.n && s2bVar.k != null) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        s2bVar.j = z5;
                    } else {
                        s2bVar.j = true;
                    }
                    ds7.f(i15).k(232, Long.valueOf(s2bVar.b), s2bVar);
                    return;
                }
                return;
            case 16:
                TLObject tLObject6 = (TLObject) this.d;
                boolean z23 = this.b;
                pd pdVar = (pd) this.e;
                mab mabVar = ((bab) this.c).a;
                if (tLObject6 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    gw6.d0(xgc.t0).M1(tL_messages_stickerSet, true);
                    if (z23) {
                        gw6.d0(xgc.t0).i2(null, tLObject6, 0, null, false, false);
                    } else {
                        mabVar.I1 = tL_messages_stickerSet;
                        mabVar.G0();
                        mabVar.O0();
                    }
                }
                pdVar.dismiss();
                return;
            case 17:
                vdb vdbVar = (vdb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z24 = this.b;
                Runnable runnable = (Runnable) this.e;
                vdbVar.getClass();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(vdbVar.Z0);
                    if (z24) {
                        compressFormat = Bitmap.CompressFormat.WEBP;
                    } else {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    }
                    bitmap.compress(compressFormat, 90, fileOutputStream);
                } catch (Exception e3) {
                    ue4.g(e3, false);
                    if (z24) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(vdbVar.Z0));
                        } catch (Exception e4) {
                            ue4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                ol.d3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                vtb vtbVar = (vtb) this.d;
                boolean z25 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    wtb.f0 = wtb.km.get(wtb.g5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        wtb.g0 = str2;
                        String absolutePath = r1d.d(str2).getAbsolutePath();
                        try {
                            String str3 = vtbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(vtbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        vtbVar.c = absolutePath;
                        Uri parse = Uri.parse(wtb.g0);
                        vtbVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i16 = 0; i16 < split.length; i16++) {
                                if ("blur".equals(split[i16])) {
                                    vtbVar.h = true;
                                } else if ("motion".equals(split[i16])) {
                                    vtbVar.n = true;
                                }
                            }
                        }
                        Utilities.z(parse.getQueryParameter("intensity"));
                        vtbVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                vtbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && ol.R1(queryParameter2.charAt(6))) {
                                    vtbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && ol.R1(queryParameter2.charAt(13))) {
                                    vtbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && ol.R1(queryParameter2.charAt(20))) {
                                    vtbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                vtbVar.y = Utilities.z(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (vtbVar.c != null) {
                                new File(vtbVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        vtbVar.c = null;
                        wtb.g0 = null;
                    }
                    if (!z25 && wtb.M == null) {
                        wtb.K = vtbVar;
                        if (wtb.I == wtb.J) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            wtb.T = 2000;
                            wtb.U = SystemClock.elapsedRealtime();
                            ol.e3(new qk6((byte) 4), 2100L);
                        }
                    }
                    wtb.I = vtbVar;
                    wtb.r1(false, false);
                } catch (Exception e5) {
                    ue4.g(e5, true);
                }
                if (wtb.M == null && !wtb.Q) {
                    yg7.s1(vtbVar.F).H4(vtbVar, vtbVar.i(false), z25, false);
                }
                c1Var.run();
                return;
            case 19:
                ((odc) this.c).x0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.d, (TLRPC.TL_error) this.e, this.b);
                return;
        }
    }

    public pf7(yg7 yg7Var, boolean z, TLRPC.Updates updates, ArrayList arrayList) {
        this.a = (byte) 0;
        this.c = yg7Var;
        this.b = z;
        this.d = updates;
        this.e = arrayList;
    }

    public pf7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public pf7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
