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
public final class pd7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public pd7(z78 z78Var, View view, l79 l79Var, boolean z, boolean z2) {
        this.a = (byte) 9;
        this.c = z78Var;
        this.d = view;
        this.e = l79Var;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        char c;
        int size;
        boolean z;
        boolean z2;
        zj6 zj6Var;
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
        byte[] bArr3 = null;
        Boolean bool = null;
        bArr3 = null;
        switch (this.a) {
            case 0:
                ye7 ye7Var = (ye7) this.c;
                boolean z7 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                if (z7) {
                    i = 0;
                    ye7Var.getNotificationCenter().k(2, 64);
                } else {
                    i = 0;
                }
                ye7Var.A5(i, -updates.chat_id, arrayList2);
                ye7Var.getNotificationCenter().k(3, new Object[i]);
                return;
            case 1:
                ce7 ce7Var = (ce7) this.c;
                TLObject tLObject = (TLObject) this.e;
                boolean z8 = this.b;
                int i9 = ce7Var.a;
                ArrayList arrayList3 = ce7Var.e;
                if (((int[]) this.d)[0] == ce7Var.f) {
                    ce7Var.c = false;
                    ce7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        ye7.t1(i9).d4(messages_chats.chats, false);
                        if (z8) {
                            arrayList3.clear();
                        }
                        arrayList3.addAll(messages_chats.chats);
                        if (messages_chats instanceof TLRPC.TL_messages_chatsSlice) {
                            size = messages_chats.count;
                        } else {
                            size = messages_chats.chats.size();
                        }
                        ce7Var.g = size;
                        if (arrayList3.size() >= ce7Var.g) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ce7Var.d = z;
                        c = 1;
                    } else {
                        c = 1;
                        ce7Var.d = true;
                    }
                    op7 f = op7.f(i9);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(ce7Var.b);
                    objArr[c] = ce7Var;
                    f.k(242, objArr);
                    return;
                }
                return;
            case 2:
                ((nh7) this.c).o1((List) this.d, (List) this.e, this.b);
                return;
            case 3:
                nr7 nr7Var = (nr7) this.c;
                zj6 zj6Var2 = (zj6) this.d;
                boolean z9 = this.b;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = nr7Var.b;
                zj6 zj6Var3 = nr7Var.c;
                zj6 zj6Var4 = nr7Var.f;
                int i10 = nr7Var.J;
                nr7Var.getAccountInstance().d();
                Integer num5 = 0;
                int i11 = 0;
                while (i11 < zj6Var2.m()) {
                    long j = zj6Var2.j(i11);
                    SparseArray sparseArray = (SparseArray) zj6Var3.f(j);
                    if (sparseArray == null) {
                        zj6Var = zj6Var2;
                        z3 = z9;
                        num = num5;
                        i2 = i11;
                    } else {
                        ArrayList arrayList6 = (ArrayList) zj6Var2.f(j);
                        int i12 = 0;
                        for (int size2 = arrayList6.size(); i12 < size2; size2 = i4) {
                            zj6 zj6Var5 = zj6Var2;
                            int intValue = ((Integer) arrayList6.get(i12)).intValue();
                            boolean z10 = z9;
                            s67 s67Var = (s67) sparseArray.get(intValue);
                            Integer num6 = num5;
                            if (s67Var == null || s67Var.J || (z10 && !s67Var.I)) {
                                i3 = i11;
                                arrayList = arrayList6;
                                i4 = size2;
                            } else {
                                i3 = i11;
                                long B0 = s67.B0(s67Var.k);
                                Integer num7 = (Integer) zj6Var4.f(B0);
                                if (num7 == null) {
                                    num2 = num6;
                                } else {
                                    num2 = num7;
                                }
                                int intValue2 = num2.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList6;
                                    nr7Var.e.l(B0);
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
                                    if (!nr7Var.getMessagesController().o2(B0)) {
                                        boolean w2 = nr7Var.getMessagesController().w2(B0);
                                        int i13 = nr7Var.J;
                                        if (w2) {
                                            if (num10.intValue() > 0) {
                                                i5 = 1;
                                            } else {
                                                i5 = 0;
                                            }
                                            int i14 = i13 - i5;
                                            nr7Var.J = i14;
                                            if (num4.intValue() > 0) {
                                                i6 = 1;
                                            } else {
                                                i6 = 0;
                                            }
                                            nr7Var.J = i14 + i6;
                                        } else {
                                            int intValue3 = i13 - num10.intValue();
                                            nr7Var.J = intValue3;
                                            nr7Var.J = num4.intValue() + intValue3;
                                        }
                                    }
                                    zj6Var4.k(B0, num4);
                                }
                                if (num4.intValue() == 0) {
                                    zj6Var4.l(B0);
                                    nr7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList5.remove(s67Var);
                                nr7Var.a.remove(s67Var);
                                if (nr7.y(s67Var)) {
                                    nr7Var.K--;
                                }
                                arrayList4.add(s67Var);
                            }
                            i12++;
                            num5 = num6;
                            i11 = i3;
                            zj6Var2 = zj6Var5;
                            z9 = z10;
                            arrayList6 = arrayList;
                        }
                        zj6Var = zj6Var2;
                        z3 = z9;
                        num = num5;
                        i2 = i11;
                        if (sparseArray.size() == 0) {
                            zj6Var3.l(j);
                        }
                    }
                    i11 = i2 + 1;
                    num5 = num;
                    zj6Var2 = zj6Var;
                    z9 = z3;
                }
                if (!arrayList4.isEmpty()) {
                    hm.c3(new cr7(nr7Var, arrayList4, (byte) 1));
                }
                if (i10 != nr7Var.J) {
                    if (!nr7Var.L) {
                        arrayList5.clear();
                        nr7Var.Z(nr7Var.L);
                    } else {
                        if (nr7Var.M > nr7Var.getConnectionsManager().getCurrentTime()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        nr7Var.Q(z2);
                    }
                    hm.c3(new gr7(nr7Var, zj6Var4.m(), (byte) 1));
                }
                nr7Var.L = false;
                if (nr7Var.S) {
                    nr7Var.S(nr7Var.t());
                    return;
                }
                return;
            case 4:
                wz7 wz7Var = (wz7) this.c;
                boolean z11 = this.b;
                wz7Var.f.f(new uz7(wz7Var, (ry) this.d, (byte) 0));
                wz7Var.f.f(new uz7(wz7Var, (ry) this.e, (byte) 0));
                wz7Var.E = z11;
                return;
            case 5:
                z28 z28Var = (z28) this.c;
                boolean z12 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                j38 j38Var = z28Var.e;
                j38Var.e1 = ((TL_account.passwordSettings) this.d).email;
                if (z12) {
                    j38Var.f1 = j38Var.Q0;
                }
                byte[] bArr5 = j38Var.d1;
                byte[] bArr6 = j38Var.f1;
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
                if (j38.S0(bArr3, Long.valueOf(j38Var.c1)) && bArr4.length != 0 && j38Var.c1 != 0) {
                    if (j38Var.c == 0) {
                        ConnectionsManager.getInstance(j38.y0(j38Var)).sendRequest(new TL_account.getAllSecureValues(), new w28(z28Var, (byte) 1));
                        return;
                    } else {
                        z28Var.a();
                        return;
                    }
                } else if (z12) {
                    aec.h(j38.x0(j38Var)).t();
                    j38Var.O0 = (byte) 0;
                    j38Var.V1();
                    return;
                } else {
                    TL_account.authorizationForm authorizationform = j38Var.E;
                    if (authorizationform != null) {
                        authorizationform.values.clear();
                        j38Var.E.errors.clear();
                    }
                    byte[] bArr10 = j38Var.d1;
                    if (bArr10 != null && bArr10.length != 0) {
                        z28Var.b();
                        return;
                    } else {
                        Utilities.e.c(new kf7(z28Var, z28Var.b, z28Var.d, (byte) 19));
                        return;
                    }
                }
            case 6:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z13 = this.b;
                j38 j38Var2 = ((z28) this.c).e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    j38Var2.K = password;
                    TwoStepVerificationActivity.f0(password);
                    j38Var2.E1(z13);
                    return;
                }
                return;
            case 7:
                z28 z28Var2 = (z28) this.c;
                String str = (String) this.e;
                boolean z14 = this.b;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) ((TLObject) this.d);
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings.secure_settings;
                j38 j38Var3 = z28Var2.e;
                if (tL_secureSecretSettings != null) {
                    j38Var3.d1 = tL_secureSecretSettings.secure_secret;
                    j38Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        j38Var3.f1 = Utilities.s(bArr, hm.g1(str), bArr);
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                        byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                        j38Var3.f1 = Utilities.m(hm.g1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                        bArr2 = bArr11;
                        hm.c3(new pd7(z28Var2, passwordsettings, z14, bArr2, (byte) 5));
                        return;
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                        hm.c3(new c97(z28Var2, (byte) 26));
                        return;
                    } else {
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = j38Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        j38Var3.f1 = Utilities.m(hm.g1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    j38Var3.d1 = null;
                    j38Var3.c1 = 0L;
                }
                bArr2 = bArr;
                hm.c3(new pd7(z28Var2, passwordsettings, z14, bArr2, (byte) 5));
                return;
            case 8:
                p pVar = (p) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z15 = this.b;
                pVar.getClass();
                if (tL_error2 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    pVar.b0 = password2;
                    TwoStepVerificationActivity.f0(password2);
                    pVar.G0(z15);
                    return;
                }
                return;
            case 9:
                z78 z78Var = (z78) this.c;
                l79 l79Var = (l79) this.e;
                boolean z16 = this.b;
                x88 x88Var = z78Var.a;
                jk.X(x88Var.s2, x88Var.r1, 1, new xw1(z78Var, z16, l79Var, (View) this.d));
                return;
            case 10:
                e eVar = (e) this.d;
                boolean z17 = this.b;
                el9 el9Var = (el9) this.e;
                String trim = ((EditTextBoldCursor) this.c).getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    ul9.k(eVar, z17, new va8(el9Var, trim, (byte) 23));
                    return;
                }
                return;
            case 11:
                bs9 bs9Var = (bs9) this.c;
                vq9 vq9Var = (vq9) this.d;
                boolean z18 = this.b;
                xr9 xr9Var = (xr9) this.e;
                long j2 = bs9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    vq9Var.g();
                    long h = vq9Var.h();
                    mq9 mq9Var = bs9Var.m;
                    r12 = new StringBuilder("active output finalized: size=");
                    r12.append(vq9Var.a.length());
                    r12.append(", durationMs=");
                    r12.append(h);
                    r12.append(", elapsedMs=");
                    r12.append(bs9.f(nanoTime));
                    mq9Var.b(r12.toString());
                    bs9Var.g();
                    if (h > j2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    try {
                        if (z18 && !z4) {
                            File file = vq9Var.a;
                            ?? r0 = bs9Var.k;
                            ?? qr9Var = new qr9(bs9Var, xr9Var, file, h, true);
                            r0.execute(qr9Var);
                            bs9Var = qr9Var;
                        } else {
                            File file2 = vq9Var.a;
                            try {
                                synchronized (vq9Var) {
                                    try {
                                        i7 = vq9Var.t;
                                    } finally {
                                        th = th;
                                        File file3 = file2;
                                        while (true) {
                                            try {
                                                try {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    g1f.c(file3);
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
                                bs9Var.u(file2, i7, 0L, min, z18, i8);
                                g1f.c(file2);
                                bs9Var = bs9Var;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        r12.i.post(new or9(r12, e, (byte) 2));
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    r12 = bs9Var;
                }
            case 12:
                gaa gaaVar = (gaa) this.c;
                iaa iaaVar = (iaa) this.e;
                boolean z19 = this.b;
                gaaVar.a = jaa.B(((k5) this.d).a).z(iaaVar.c, iaaVar.a, iaaVar.x);
                if (z19 && iaaVar.r) {
                    new File(iaaVar.c).delete();
                }
                gaaVar.c.countDown();
                return;
            case 13:
                yca ycaVar = (yca) this.c;
                d13 d13Var = (d13) this.d;
                k64 k64Var = (k64) this.e;
                boolean z20 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                ycaVar.b.e(d13Var, k64Var.a, z20);
                return;
            case 14:
                vza vzaVar = (vza) this.c;
                TLObject tLObject4 = (TLObject) this.e;
                boolean z21 = this.b;
                ArrayList arrayList7 = vzaVar.l;
                int i15 = vzaVar.a;
                if (((int[]) this.d)[0] == vzaVar.m) {
                    vzaVar.i = false;
                    vzaVar.m = -1;
                    if (tLObject4 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject4;
                        ye7.t1(i15).k4(tL_payments_savedStarGifts.users, false);
                        ye7.t1(i15).d4(tL_payments_savedStarGifts.chats, false);
                        if (z21) {
                            arrayList7.clear();
                        }
                        arrayList7.addAll(tL_payments_savedStarGifts.gifts);
                        vzaVar.k = tL_payments_savedStarGifts.next_offset;
                        vzaVar.n = tL_payments_savedStarGifts.count;
                        if ((tL_payments_savedStarGifts.flags & 2) != 0) {
                            bool = Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled);
                        }
                        vzaVar.h = bool;
                        if (arrayList7.size() <= vzaVar.n && vzaVar.k != null) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        vzaVar.j = z5;
                    } else {
                        vzaVar.j = true;
                    }
                    op7.f(i15).k(232, Long.valueOf(vzaVar.b), vzaVar);
                    return;
                }
                return;
            case 15:
                TLObject tLObject5 = (TLObject) this.d;
                boolean z22 = this.b;
                ie ieVar = (ie) this.e;
                p7b p7bVar = ((e7b) this.c).a;
                if (tLObject5 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject5;
                    iu6.d0(aec.t0).M1(tL_messages_stickerSet, true);
                    if (z22) {
                        iu6.d0(aec.t0).i2(null, tLObject5, 0, null, false, false);
                    } else {
                        p7bVar.M1 = tL_messages_stickerSet;
                        p7bVar.M0();
                        p7bVar.U0();
                    }
                }
                ieVar.dismiss();
                return;
            case 16:
                zab zabVar = (zab) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z23 = this.b;
                Runnable runnable = (Runnable) this.e;
                zabVar.getClass();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(zabVar.Z0);
                    if (z23) {
                        compressFormat = Bitmap.CompressFormat.WEBP;
                    } else {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    }
                    bitmap.compress(compressFormat, 90, fileOutputStream);
                } catch (Exception e3) {
                    fd4.g(e3, false);
                    if (z23) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(zabVar.Z0));
                        } catch (Exception e4) {
                            fd4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                hm.c3(runnable);
                return;
            case 17:
                String[] strArr = (String[]) this.c;
                arb arbVar = (arb) this.d;
                boolean z24 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    brb.f0 = brb.km.get(brb.g5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        brb.g0 = str2;
                        String absolutePath = lyc.d(str2).getAbsolutePath();
                        try {
                            String str3 = arbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(arbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        arbVar.c = absolutePath;
                        Uri parse = Uri.parse(brb.g0);
                        arbVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i16 = 0; i16 < split.length; i16++) {
                                if ("blur".equals(split[i16])) {
                                    arbVar.h = true;
                                } else if ("motion".equals(split[i16])) {
                                    arbVar.n = true;
                                }
                            }
                        }
                        Utilities.z(parse.getQueryParameter("intensity"));
                        arbVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                arbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && hm.Q1(queryParameter2.charAt(6))) {
                                    arbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && hm.Q1(queryParameter2.charAt(13))) {
                                    arbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && hm.Q1(queryParameter2.charAt(20))) {
                                    arbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                arbVar.y = Utilities.z(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (arbVar.c != null) {
                                new File(arbVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        arbVar.c = null;
                        brb.g0 = null;
                    }
                    if (!z24 && brb.M == null) {
                        brb.K = arbVar;
                        if (brb.I == brb.J) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            brb.T = 2000;
                            brb.U = SystemClock.elapsedRealtime();
                            hm.d3(new qi6((byte) 4), 2100L);
                        }
                    }
                    brb.I = arbVar;
                    brb.r1(false, false);
                } catch (Exception e5) {
                    fd4.g(e5, true);
                }
                if (brb.M == null && !brb.Q) {
                    ye7.t1(arbVar.F).J4(arbVar, arbVar.i(false), z24, false);
                }
                c1Var.run();
                return;
            case 18:
                ((rac) this.c).x0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.d, (TLRPC.TL_error) this.e, this.b);
                return;
        }
    }

    public pd7(ye7 ye7Var, boolean z, TLRPC.Updates updates, ArrayList arrayList) {
        this.a = (byte) 0;
        this.c = ye7Var;
        this.b = z;
        this.d = updates;
        this.e = arrayList;
    }

    public pd7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public pd7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
