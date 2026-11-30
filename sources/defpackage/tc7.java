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
public final class tc7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public tc7(p78 p78Var, View view, e79 e79Var, boolean z, boolean z2) {
        this.a = (byte) 10;
        this.c = p78Var;
        this.d = view;
        this.e = e79Var;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        char c;
        int size;
        boolean z;
        boolean z2;
        ej6 ej6Var;
        boolean z3;
        Integer num;
        int i2;
        int i3;
        int i4;
        ArrayList arrayList;
        Integer num2;
        Integer num3;
        Integer num4;
        int i5;
        int i6;
        byte[] bArr;
        byte[] bArr2;
        ?? r13;
        long h;
        boolean z4;
        int i7;
        int i8;
        boolean z5;
        Bitmap.CompressFormat compressFormat;
        boolean z6;
        String[] split;
        Object obj = null;
        Boolean bool = null;
        r9 = null;
        byte[] bArr3 = null;
        switch (this.a) {
            case 0:
                ce7 ce7Var = (ce7) this.c;
                boolean z7 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                if (z7) {
                    i = 0;
                    ce7Var.getNotificationCenter().k(2, 64);
                } else {
                    i = 0;
                }
                ce7Var.z5(i, -updates.chat_id, arrayList2);
                ce7Var.getNotificationCenter().k(3, new Object[i]);
                return;
            case 1:
                gd7 gd7Var = (gd7) this.c;
                TLObject tLObject = (TLObject) this.e;
                boolean z8 = this.b;
                int i9 = gd7Var.a;
                ArrayList arrayList3 = gd7Var.e;
                if (((int[]) this.d)[0] == gd7Var.f) {
                    gd7Var.c = false;
                    gd7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        ce7.s1(i9).c4(messages_chats.chats, false);
                        if (z8) {
                            arrayList3.clear();
                        }
                        arrayList3.addAll(messages_chats.chats);
                        if (messages_chats instanceof TLRPC.TL_messages_chatsSlice) {
                            size = messages_chats.count;
                        } else {
                            size = messages_chats.chats.size();
                        }
                        gd7Var.g = size;
                        if (arrayList3.size() >= gd7Var.g) {
                            z = true;
                        } else {
                            z = false;
                        }
                        gd7Var.d = z;
                        c = 1;
                    } else {
                        c = 1;
                        gd7Var.d = true;
                    }
                    ep7 f = ep7.f(i9);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(gd7Var.b);
                    objArr[c] = gd7Var;
                    f.k(243, objArr);
                    return;
                }
                return;
            case 2:
                ((rg7) this.c).o1((List) this.d, (List) this.e, this.b);
                return;
            case 3:
                go7 go7Var = (go7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                rm1 rm1Var = (rm1) this.e;
                boolean z9 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    go7Var.a().j4(tL_contacts_resolvedPeer.users, false);
                    go7Var.a().c4(tL_contacts_resolvedPeer.chats, false);
                    long n = fg3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        obj = go7Var.a().X1(Long.valueOf(n));
                    } else {
                        obj = go7Var.a().M0(Long.valueOf(-n));
                    }
                } else {
                    go7Var.getClass();
                }
                rm1Var.a(obj, Boolean.valueOf(z9));
                return;
            case 4:
                dr7 dr7Var = (dr7) this.c;
                ej6 ej6Var2 = (ej6) this.d;
                boolean z10 = this.b;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = dr7Var.b;
                ej6 ej6Var3 = dr7Var.c;
                ej6 ej6Var4 = dr7Var.f;
                int i10 = dr7Var.J;
                dr7Var.getAccountInstance().d();
                Integer num5 = 0;
                int i11 = 0;
                while (i11 < ej6Var2.m()) {
                    long j = ej6Var2.j(i11);
                    SparseArray sparseArray = (SparseArray) ej6Var3.f(j);
                    if (sparseArray == null) {
                        ej6Var = ej6Var2;
                        z3 = z10;
                        num = num5;
                        i2 = i11;
                    } else {
                        ArrayList arrayList6 = (ArrayList) ej6Var2.f(j);
                        int size2 = arrayList6.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            ej6 ej6Var5 = ej6Var2;
                            int intValue = ((Integer) arrayList6.get(i12)).intValue();
                            boolean z11 = z10;
                            y57 y57Var = (y57) sparseArray.get(intValue);
                            Integer num6 = num5;
                            if (y57Var == null || y57Var.J || (z11 && !y57Var.I)) {
                                i3 = i11;
                                i4 = size2;
                                arrayList = arrayList6;
                            } else {
                                i3 = i11;
                                long B0 = y57.B0(y57Var.k);
                                Integer num7 = (Integer) ej6Var4.f(B0);
                                if (num7 == null) {
                                    num2 = num6;
                                } else {
                                    num2 = num7;
                                }
                                int intValue2 = num2.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    i4 = size2;
                                    dr7Var.e.l(B0);
                                    Integer num8 = num2;
                                    arrayList = arrayList6;
                                    num3 = num8;
                                    num4 = num6;
                                } else {
                                    i4 = size2;
                                    Integer num9 = num2;
                                    arrayList = arrayList6;
                                    num3 = num9;
                                    num4 = valueOf;
                                }
                                if (!num4.equals(num3)) {
                                    Integer num10 = num3;
                                    if (!dr7Var.getMessagesController().n2(B0)) {
                                        boolean v2 = dr7Var.getMessagesController().v2(B0);
                                        int i13 = dr7Var.J;
                                        if (v2) {
                                            if (num10.intValue() > 0) {
                                                i5 = 1;
                                            } else {
                                                i5 = 0;
                                            }
                                            int i14 = i13 - i5;
                                            dr7Var.J = i14;
                                            if (num4.intValue() > 0) {
                                                i6 = 1;
                                            } else {
                                                i6 = 0;
                                            }
                                            dr7Var.J = i14 + i6;
                                        } else {
                                            int intValue3 = i13 - num10.intValue();
                                            dr7Var.J = intValue3;
                                            dr7Var.J = num4.intValue() + intValue3;
                                        }
                                    }
                                    ej6Var4.k(B0, num4);
                                }
                                if (num4.intValue() == 0) {
                                    ej6Var4.l(B0);
                                    dr7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList5.remove(y57Var);
                                dr7Var.a.remove(y57Var);
                                if (dr7.y(y57Var)) {
                                    dr7Var.K--;
                                }
                                arrayList4.add(y57Var);
                            }
                            i12++;
                            num5 = num6;
                            i11 = i3;
                            ej6Var2 = ej6Var5;
                            z10 = z11;
                            size2 = i4;
                            arrayList6 = arrayList;
                        }
                        ej6Var = ej6Var2;
                        z3 = z10;
                        num = num5;
                        i2 = i11;
                        if (sparseArray.size() == 0) {
                            ej6Var3.l(j);
                        }
                    }
                    i11 = i2 + 1;
                    num5 = num;
                    ej6Var2 = ej6Var;
                    z10 = z3;
                }
                if (!arrayList4.isEmpty()) {
                    gl.d3(new sq7(dr7Var, arrayList4, (byte) 1));
                }
                if (i10 != dr7Var.J) {
                    if (!dr7Var.L) {
                        arrayList5.clear();
                        dr7Var.Z(dr7Var.L);
                    } else {
                        if (dr7Var.M > dr7Var.getConnectionsManager().getCurrentTime()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        dr7Var.Q(z2);
                    }
                    gl.d3(new wq7(dr7Var, ej6Var4.m(), (byte) 1));
                }
                dr7Var.L = false;
                if (dr7Var.S) {
                    dr7Var.S(dr7Var.t());
                    return;
                }
                return;
            case 5:
                kz7 kz7Var = (kz7) this.c;
                boolean z12 = this.b;
                kz7Var.f.f(new iz7(kz7Var, (qx) this.d, (byte) 0));
                kz7Var.f.f(new iz7(kz7Var, (qx) this.e, (byte) 0));
                kz7Var.E = z12;
                return;
            case 6:
                p28 p28Var = (p28) this.c;
                boolean z13 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                z28 z28Var = p28Var.e;
                z28Var.e1 = ((TL_account.passwordSettings) this.d).email;
                if (z13) {
                    z28Var.f1 = z28Var.Q0;
                }
                byte[] bArr5 = z28Var.d1;
                byte[] bArr6 = z28Var.f1;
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
                if (z28.R0(bArr3, Long.valueOf(z28Var.c1)) && bArr4.length != 0 && z28Var.c1 != 0) {
                    if (z28Var.c == 0) {
                        ConnectionsManager.getInstance(z28.x0(z28Var)).sendRequest(new TL_account.getAllSecureValues(), new m28(p28Var, (byte) 1));
                        return;
                    } else {
                        p28Var.a();
                        return;
                    }
                } else if (z13) {
                    pdc.h(z28.w0(z28Var)).t();
                    z28Var.O0 = (byte) 0;
                    z28Var.U1();
                    return;
                } else {
                    TL_account.authorizationForm authorizationform = z28Var.E;
                    if (authorizationform != null) {
                        authorizationform.values.clear();
                        z28Var.E.errors.clear();
                    }
                    byte[] bArr10 = z28Var.d1;
                    if (bArr10 != null && bArr10.length != 0) {
                        p28Var.b();
                        return;
                    } else {
                        Utilities.e.c(new oe7(p28Var, p28Var.b, p28Var.d, (byte) 24));
                        return;
                    }
                }
            case 7:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z14 = this.b;
                z28 z28Var2 = ((p28) this.c).e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    z28Var2.K = password;
                    TwoStepVerificationActivity.d0(password);
                    z28Var2.D1(z14);
                    return;
                }
                return;
            case 8:
                p28 p28Var2 = (p28) this.c;
                String str = (String) this.e;
                boolean z15 = this.b;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) ((TLObject) this.d);
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings.secure_settings;
                z28 z28Var3 = p28Var2.e;
                if (tL_secureSecretSettings != null) {
                    z28Var3.d1 = tL_secureSecretSettings.secure_secret;
                    z28Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        z28Var3.f1 = Utilities.s(bArr, gl.h1(str), bArr);
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                        byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                        z28Var3.f1 = Utilities.m(gl.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                        bArr2 = bArr11;
                        gl.d3(new tc7(p28Var2, passwordsettings, z15, bArr2, (byte) 6));
                        return;
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                        gl.d3(new vi7(p28Var2, (byte) 24));
                        return;
                    } else {
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = z28Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        z28Var3.f1 = Utilities.m(gl.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    z28Var3.d1 = null;
                    z28Var3.c1 = 0L;
                }
                bArr2 = bArr;
                gl.d3(new tc7(p28Var2, passwordsettings, z15, bArr2, (byte) 6));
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
                    TwoStepVerificationActivity.d0(password2);
                    pVar.F0(z16);
                    return;
                }
                return;
            case 10:
                p78 p78Var = (p78) this.c;
                e79 e79Var = (e79) this.e;
                boolean z17 = this.b;
                m88 m88Var = p78Var.a;
                ij.X(m88Var.m2, m88Var.l1, 1, new zv1(p78Var, z17, e79Var, (View) this.d));
                return;
            case 11:
                e eVar = (e) this.d;
                boolean z18 = this.b;
                uk9 uk9Var = (uk9) this.e;
                String trim = ((EditTextBoldCursor) this.c).getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    kl9.k(eVar, z18, new ka8(uk9Var, trim, (byte) 23));
                    return;
                }
                return;
            case 12:
                tr9 tr9Var = (tr9) this.c;
                lq9 lq9Var = (lq9) this.d;
                boolean z19 = this.b;
                pr9 pr9Var = (pr9) this.e;
                long j2 = tr9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    lq9Var.g();
                    h = lq9Var.h();
                    cq9 cq9Var = tr9Var.m;
                    ?? sb = new StringBuilder("active output finalized: size=");
                    r13 = lq9Var.a.length();
                    sb.append(r13);
                    sb.append(", durationMs=");
                    sb.append(h);
                    sb.append(", elapsedMs=");
                    sb.append(tr9.f(nanoTime));
                    cq9Var.b(sb.toString());
                    tr9Var.g();
                    if (h > j2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                } catch (Exception e) {
                    e = e;
                    r13 = tr9Var;
                }
                try {
                    if (z19 && !z4) {
                        File file = lq9Var.a;
                        ?? r0 = tr9Var.k;
                        ?? ir9Var = new ir9(tr9Var, pr9Var, file, h, true);
                        r0.execute(ir9Var);
                        tr9Var = ir9Var;
                    } else {
                        File file2 = lq9Var.a;
                        try {
                            synchronized (lq9Var) {
                                try {
                                    i7 = lq9Var.t;
                                } finally {
                                    th = th;
                                    File file3 = file2;
                                    while (true) {
                                        try {
                                            try {
                                            } catch (Throwable th) {
                                                th = th;
                                                u0f.c(file3);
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
                            tr9Var.u(file2, i7, 0L, min, z19, i8);
                            u0f.c(file2);
                            tr9Var = tr9Var;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                    return;
                } catch (Exception e2) {
                    e = e2;
                    r13.i.post(new gr9(r13, e, (byte) 2));
                    return;
                }
            case 13:
                baa baaVar = (baa) this.c;
                daa daaVar = (daa) this.e;
                boolean z20 = this.b;
                baaVar.a = eaa.B(((k5) this.d).a).z(daaVar.c, daaVar.a, daaVar.x);
                if (z20 && daaVar.r) {
                    new File(daaVar.c).delete();
                }
                baaVar.c.countDown();
                return;
            case 14:
                sca scaVar = (sca) this.c;
                h03 h03Var = (h03) this.d;
                p54 p54Var = (p54) this.e;
                boolean z21 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                scaVar.b.e(h03Var, p54Var.a, z21);
                return;
            case 15:
                nza nzaVar = (nza) this.c;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z22 = this.b;
                ArrayList arrayList7 = nzaVar.l;
                int i15 = nzaVar.a;
                if (((int[]) this.d)[0] == nzaVar.m) {
                    nzaVar.i = false;
                    nzaVar.m = -1;
                    if (tLObject5 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject5;
                        ce7.s1(i15).j4(tL_payments_savedStarGifts.users, false);
                        ce7.s1(i15).c4(tL_payments_savedStarGifts.chats, false);
                        if (z22) {
                            arrayList7.clear();
                        }
                        arrayList7.addAll(tL_payments_savedStarGifts.gifts);
                        nzaVar.k = tL_payments_savedStarGifts.next_offset;
                        nzaVar.n = tL_payments_savedStarGifts.count;
                        if ((tL_payments_savedStarGifts.flags & 2) != 0) {
                            bool = Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled);
                        }
                        nzaVar.h = bool;
                        if (arrayList7.size() <= nzaVar.n && nzaVar.k != null) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        nzaVar.j = z5;
                    } else {
                        nzaVar.j = true;
                    }
                    ep7.f(i15).k(233, Long.valueOf(nzaVar.b), nzaVar);
                    return;
                }
                return;
            case 16:
                TLObject tLObject6 = (TLObject) this.d;
                boolean z23 = this.b;
                hd hdVar = (hd) this.e;
                i7b i7bVar = ((x6b) this.c).a;
                if (tLObject6 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    ot6.d0(pdc.t0).M1(tL_messages_stickerSet, true);
                    if (z23) {
                        ot6.d0(pdc.t0).i2(null, tLObject6, 0, null, false, false);
                    } else {
                        i7bVar.M1 = tL_messages_stickerSet;
                        i7bVar.M0();
                        i7bVar.U0();
                    }
                }
                hdVar.dismiss();
                return;
            case 17:
                rab rabVar = (rab) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z24 = this.b;
                Runnable runnable = (Runnable) this.e;
                rabVar.getClass();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(rabVar.Z0);
                    if (z24) {
                        compressFormat = Bitmap.CompressFormat.WEBP;
                    } else {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    }
                    bitmap.compress(compressFormat, 90, fileOutputStream);
                } catch (Exception e3) {
                    yc4.g(e3, false);
                    if (z24) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(rabVar.Z0));
                        } catch (Exception e4) {
                            yc4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                gl.d3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                oqb oqbVar = (oqb) this.d;
                boolean z25 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    pqb.f0 = pqb.km.get(pqb.g5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        pqb.g0 = str2;
                        String absolutePath = byc.d(str2).getAbsolutePath();
                        try {
                            String str3 = oqbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(oqbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        oqbVar.c = absolutePath;
                        Uri parse = Uri.parse(pqb.g0);
                        oqbVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i16 = 0; i16 < split.length; i16++) {
                                if ("blur".equals(split[i16])) {
                                    oqbVar.h = true;
                                } else if ("motion".equals(split[i16])) {
                                    oqbVar.n = true;
                                }
                            }
                        }
                        Utilities.z(parse.getQueryParameter("intensity"));
                        oqbVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                oqbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && gl.R1(queryParameter2.charAt(6))) {
                                    oqbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && gl.R1(queryParameter2.charAt(13))) {
                                    oqbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && gl.R1(queryParameter2.charAt(20))) {
                                    oqbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                oqbVar.y = Utilities.z(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (oqbVar.c != null) {
                                new File(oqbVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        oqbVar.c = null;
                        pqb.g0 = null;
                    }
                    if (!z25 && pqb.M == null) {
                        pqb.K = oqbVar;
                        if (pqb.I == pqb.J) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            pqb.T = 2000;
                            pqb.U = SystemClock.elapsedRealtime();
                            gl.e3(new uh6((byte) 4), 2100L);
                        }
                    }
                    pqb.I = oqbVar;
                    pqb.r1(false, false);
                } catch (Exception e5) {
                    yc4.g(e5, true);
                }
                if (pqb.M == null && !pqb.Q) {
                    ce7.s1(oqbVar.F).I4(oqbVar, oqbVar.i(false), z25, false);
                }
                c1Var.run();
                return;
            case 19:
                ((gac) this.c).w0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.d, (TLRPC.TL_error) this.e, this.b);
                return;
        }
    }

    public tc7(ce7 ce7Var, boolean z, TLRPC.Updates updates, ArrayList arrayList) {
        this.a = (byte) 0;
        this.c = ce7Var;
        this.b = z;
        this.d = updates;
        this.e = arrayList;
    }

    public tc7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public tc7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
