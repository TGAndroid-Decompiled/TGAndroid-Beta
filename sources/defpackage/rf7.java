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
public final class rf7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public rf7(qa8 qa8Var, View view, ga9 ga9Var, boolean z, boolean z2) {
        this.a = (byte) 10;
        this.c = qa8Var;
        this.d = view;
        this.e = ga9Var;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        char c;
        int size;
        boolean z;
        boolean z2;
        bm6 bm6Var;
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
                ah7 ah7Var = (ah7) this.c;
                boolean z7 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                if (z7) {
                    i = 0;
                    ah7Var.getNotificationCenter().k(2, 64);
                } else {
                    i = 0;
                }
                ah7Var.A5(i, -updates.chat_id, arrayList2);
                ah7Var.getNotificationCenter().k(3, new Object[i]);
                return;
            case 1:
                eg7 eg7Var = (eg7) this.c;
                TLObject tLObject = (TLObject) this.e;
                boolean z8 = this.b;
                int i9 = eg7Var.a;
                ArrayList arrayList3 = eg7Var.e;
                if (((int[]) this.d)[0] == eg7Var.f) {
                    eg7Var.c = false;
                    eg7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        ah7.s1(i9).d4(messages_chats.chats, false);
                        if (z8) {
                            arrayList3.clear();
                        }
                        arrayList3.addAll(messages_chats.chats);
                        if (messages_chats instanceof TLRPC.TL_messages_chatsSlice) {
                            size = messages_chats.count;
                        } else {
                            size = messages_chats.chats.size();
                        }
                        eg7Var.g = size;
                        if (arrayList3.size() >= eg7Var.g) {
                            z = true;
                        } else {
                            z = false;
                        }
                        eg7Var.d = z;
                        c = 1;
                    } else {
                        c = 1;
                        eg7Var.d = true;
                    }
                    es7 f = es7.f(i9);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(eg7Var.b);
                    objArr[c] = eg7Var;
                    f.k(242, objArr);
                    return;
                }
                return;
            case 2:
                ((pj7) this.c).p1((List) this.d, (List) this.e, this.b);
                return;
            case 3:
                gr7 gr7Var = (gr7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                rn1 rn1Var = (rn1) this.e;
                boolean z9 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    gr7Var.a().k4(tL_contacts_resolvedPeer.users, false);
                    gr7Var.a().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = vh3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        obj = gr7Var.a().X1(Long.valueOf(n));
                    } else {
                        obj = gr7Var.a().M0(Long.valueOf(-n));
                    }
                } else {
                    gr7Var.getClass();
                }
                rn1Var.a(obj, Boolean.valueOf(z9));
                return;
            case 4:
                fu7 fu7Var = (fu7) this.c;
                bm6 bm6Var2 = (bm6) this.d;
                boolean z10 = this.b;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = fu7Var.b;
                bm6 bm6Var3 = fu7Var.c;
                bm6 bm6Var4 = fu7Var.f;
                int i10 = fu7Var.J;
                fu7Var.getAccountInstance().d();
                Integer num5 = 0;
                int i11 = 0;
                while (i11 < bm6Var2.m()) {
                    long j = bm6Var2.j(i11);
                    SparseArray sparseArray = (SparseArray) bm6Var3.f(j);
                    if (sparseArray == null) {
                        bm6Var = bm6Var2;
                        z3 = z10;
                        num = num5;
                        i2 = i11;
                    } else {
                        ArrayList arrayList6 = (ArrayList) bm6Var2.f(j);
                        int i12 = 0;
                        for (int size2 = arrayList6.size(); i12 < size2; size2 = i4) {
                            bm6 bm6Var5 = bm6Var2;
                            int intValue = ((Integer) arrayList6.get(i12)).intValue();
                            boolean z11 = z10;
                            u87 u87Var = (u87) sparseArray.get(intValue);
                            Integer num6 = num5;
                            if (u87Var == null || u87Var.J || (z11 && !u87Var.I)) {
                                i3 = i11;
                                arrayList = arrayList6;
                                i4 = size2;
                            } else {
                                i3 = i11;
                                long B0 = u87.B0(u87Var.k);
                                Integer num7 = (Integer) bm6Var4.f(B0);
                                if (num7 == null) {
                                    num2 = num6;
                                } else {
                                    num2 = num7;
                                }
                                int intValue2 = num2.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList6;
                                    fu7Var.e.l(B0);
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
                                    if (!fu7Var.getMessagesController().n2(B0)) {
                                        boolean v2 = fu7Var.getMessagesController().v2(B0);
                                        int i13 = fu7Var.J;
                                        if (v2) {
                                            if (num10.intValue() > 0) {
                                                i5 = 1;
                                            } else {
                                                i5 = 0;
                                            }
                                            int i14 = i13 - i5;
                                            fu7Var.J = i14;
                                            if (num4.intValue() > 0) {
                                                i6 = 1;
                                            } else {
                                                i6 = 0;
                                            }
                                            fu7Var.J = i14 + i6;
                                        } else {
                                            int intValue3 = i13 - num10.intValue();
                                            fu7Var.J = intValue3;
                                            fu7Var.J = num4.intValue() + intValue3;
                                        }
                                    }
                                    bm6Var4.k(B0, num4);
                                }
                                if (num4.intValue() == 0) {
                                    bm6Var4.l(B0);
                                    fu7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList5.remove(u87Var);
                                fu7Var.a.remove(u87Var);
                                if (fu7.y(u87Var)) {
                                    fu7Var.K--;
                                }
                                arrayList4.add(u87Var);
                            }
                            i12++;
                            num5 = num6;
                            i11 = i3;
                            bm6Var2 = bm6Var5;
                            z10 = z11;
                            arrayList6 = arrayList;
                        }
                        bm6Var = bm6Var2;
                        z3 = z10;
                        num = num5;
                        i2 = i11;
                        if (sparseArray.size() == 0) {
                            bm6Var3.l(j);
                        }
                    }
                    i11 = i2 + 1;
                    num5 = num;
                    bm6Var2 = bm6Var;
                    z10 = z3;
                }
                if (!arrayList4.isEmpty()) {
                    pl.e3(new ut7(fu7Var, arrayList4, (byte) 1));
                }
                if (i10 != fu7Var.J) {
                    if (!fu7Var.L) {
                        arrayList5.clear();
                        fu7Var.Z(fu7Var.L);
                    } else {
                        if (fu7Var.M > fu7Var.getConnectionsManager().getCurrentTime()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        fu7Var.Q(z2);
                    }
                    pl.e3(new yt7(fu7Var, bm6Var4.m(), (byte) 1));
                }
                fu7Var.L = false;
                if (fu7Var.S) {
                    fu7Var.S(fu7Var.t());
                    return;
                }
                return;
            case 5:
                m28 m28Var = (m28) this.c;
                boolean z12 = this.b;
                m28Var.f.f(new k28(m28Var, (ey) this.d, (byte) 0));
                m28Var.f.f(new k28(m28Var, (ey) this.e, (byte) 0));
                m28Var.E = z12;
                return;
            case 6:
                q58 q58Var = (q58) this.c;
                boolean z13 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                b68 b68Var = q58Var.e;
                b68Var.e1 = ((TL_account.passwordSettings) this.d).email;
                if (z13) {
                    b68Var.f1 = b68Var.Q0;
                }
                byte[] bArr5 = b68Var.d1;
                byte[] bArr6 = b68Var.f1;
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
                if (b68.S0(bArr3, Long.valueOf(b68Var.c1)) && bArr4.length != 0 && b68Var.c1 != 0) {
                    if (b68Var.c == 0) {
                        ConnectionsManager.getInstance(b68.y0(b68Var)).sendRequest(new TL_account.getAllSecureValues(), new n58(q58Var, (byte) 1));
                        return;
                    } else {
                        q58Var.a();
                        return;
                    }
                } else if (z13) {
                    ygc.h(b68.x0(b68Var)).t();
                    b68Var.O0 = (byte) 0;
                    b68Var.V1();
                    return;
                } else {
                    TL_account.authorizationForm authorizationform = b68Var.E;
                    if (authorizationform != null) {
                        authorizationform.values.clear();
                        b68Var.E.errors.clear();
                    }
                    byte[] bArr10 = b68Var.d1;
                    if (bArr10 != null && bArr10.length != 0) {
                        q58Var.b();
                        return;
                    } else {
                        Utilities.e.b(new vh7(q58Var, q58Var.b, q58Var.d, (byte) 24));
                        return;
                    }
                }
            case 7:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z14 = this.b;
                b68 b68Var2 = ((q58) this.c).e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    b68Var2.K = password;
                    TwoStepVerificationActivity.f0(password);
                    b68Var2.E1(z14);
                    return;
                }
                return;
            case 8:
                q58 q58Var2 = (q58) this.c;
                String str = (String) this.e;
                boolean z15 = this.b;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) ((TLObject) this.d);
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings.secure_settings;
                b68 b68Var3 = q58Var2.e;
                if (tL_secureSecretSettings != null) {
                    b68Var3.d1 = tL_secureSecretSettings.secure_secret;
                    b68Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        b68Var3.f1 = Utilities.s(bArr, pl.i1(str), bArr);
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                        byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                        b68Var3.f1 = Utilities.m(pl.i1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                        bArr2 = bArr11;
                        pl.e3(new rf7(q58Var2, passwordsettings, z15, bArr2, (byte) 6));
                        return;
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                        pl.e3(new pf7(q58Var2, (byte) 28));
                        return;
                    } else {
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = b68Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        b68Var3.f1 = Utilities.m(pl.i1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    b68Var3.d1 = null;
                    b68Var3.c1 = 0L;
                }
                bArr2 = bArr;
                pl.e3(new rf7(q58Var2, passwordsettings, z15, bArr2, (byte) 6));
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
                qa8 qa8Var = (qa8) this.c;
                ga9 ga9Var = (ga9) this.e;
                boolean z17 = this.b;
                ob8 ob8Var = qa8Var.a;
                rj.X(ob8Var.w2, ob8Var.v1, 1, new zw1(qa8Var, z17, ga9Var, (View) this.d));
                return;
            case 11:
                e eVar = (e) this.d;
                boolean z18 = this.b;
                un9 un9Var = (un9) this.e;
                String trim = ((EditTextBoldCursor) this.c).getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    ko9.k(eVar, z18, new md8(un9Var, trim, (byte) 23));
                    return;
                }
                return;
            case 12:
                tu9 tu9Var = (tu9) this.c;
                nt9 nt9Var = (nt9) this.d;
                boolean z19 = this.b;
                pu9 pu9Var = (pu9) this.e;
                long j2 = tu9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    nt9Var.g();
                    long h = nt9Var.h();
                    et9 et9Var = tu9Var.m;
                    r12 = new StringBuilder("active output finalized: size=");
                    r12.append(nt9Var.a.length());
                    r12.append(", durationMs=");
                    r12.append(h);
                    r12.append(", elapsedMs=");
                    r12.append(tu9.f(nanoTime));
                    et9Var.b(r12.toString());
                    tu9Var.g();
                    if (h > j2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    try {
                        if (z19 && !z4) {
                            File file = nt9Var.a;
                            ?? r0 = tu9Var.k;
                            ?? iu9Var = new iu9(tu9Var, pu9Var, file, h, true);
                            r0.execute(iu9Var);
                            tu9Var = iu9Var;
                        } else {
                            File file2 = nt9Var.a;
                            try {
                                synchronized (nt9Var) {
                                    try {
                                        i7 = nt9Var.t;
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
                                tu9Var.u(file2, i7, 0L, min, z19, i8);
                                r4f.c(file2);
                                tu9Var = tu9Var;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        r12.i.post(new gu9(r12, e, (byte) 2));
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    r12 = tu9Var;
                }
            case 13:
                ada adaVar = (ada) this.c;
                cda cdaVar = (cda) this.e;
                boolean z20 = this.b;
                adaVar.a = dda.B(((k5) this.d).a).z(cdaVar.c, cdaVar.a, cdaVar.x);
                if (z20 && cdaVar.r) {
                    new File(cdaVar.c).delete();
                }
                adaVar.c.countDown();
                return;
            case 14:
                sfa sfaVar = (sfa) this.c;
                v13 v13Var = (v13) this.d;
                i74 i74Var = (i74) this.e;
                boolean z21 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                sfaVar.b.e(v13Var, i74Var.a, z21);
                return;
            case 15:
                t2b t2bVar = (t2b) this.c;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z22 = this.b;
                ArrayList arrayList7 = t2bVar.l;
                int i15 = t2bVar.a;
                if (((int[]) this.d)[0] == t2bVar.m) {
                    t2bVar.i = false;
                    t2bVar.m = -1;
                    if (tLObject5 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject5;
                        ah7.s1(i15).k4(tL_payments_savedStarGifts.users, false);
                        ah7.s1(i15).d4(tL_payments_savedStarGifts.chats, false);
                        if (z22) {
                            arrayList7.clear();
                        }
                        arrayList7.addAll(tL_payments_savedStarGifts.gifts);
                        t2bVar.k = tL_payments_savedStarGifts.next_offset;
                        t2bVar.n = tL_payments_savedStarGifts.count;
                        if ((tL_payments_savedStarGifts.flags & 2) != 0) {
                            bool = Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled);
                        }
                        t2bVar.h = bool;
                        if (arrayList7.size() <= t2bVar.n && t2bVar.k != null) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        t2bVar.j = z5;
                    } else {
                        t2bVar.j = true;
                    }
                    es7.f(i15).k(232, Long.valueOf(t2bVar.b), t2bVar);
                    return;
                }
                return;
            case 16:
                TLObject tLObject6 = (TLObject) this.d;
                boolean z23 = this.b;
                qd qdVar = (qd) this.e;
                nab nabVar = ((cab) this.c).a;
                if (tLObject6 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    iw6.d0(ygc.t0).M1(tL_messages_stickerSet, true);
                    if (z23) {
                        iw6.d0(ygc.t0).i2(null, tLObject6, 0, null, false, false);
                    } else {
                        nabVar.I1 = tL_messages_stickerSet;
                        nabVar.G0();
                        nabVar.O0();
                    }
                }
                qdVar.dismiss();
                return;
            case 17:
                wdb wdbVar = (wdb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z24 = this.b;
                Runnable runnable = (Runnable) this.e;
                wdbVar.getClass();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(wdbVar.Z0);
                    if (z24) {
                        compressFormat = Bitmap.CompressFormat.WEBP;
                    } else {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    }
                    bitmap.compress(compressFormat, 90, fileOutputStream);
                } catch (Exception e3) {
                    ve4.g(e3, false);
                    if (z24) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(wdbVar.Z0));
                        } catch (Exception e4) {
                            ve4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                pl.e3(runnable);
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
                        String absolutePath = s1d.d(str2).getAbsolutePath();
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
                                if (queryParameter2.length() >= 13 && pl.S1(queryParameter2.charAt(6))) {
                                    vtbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && pl.S1(queryParameter2.charAt(13))) {
                                    vtbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && pl.S1(queryParameter2.charAt(20))) {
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
                            pl.f3(new sk6((byte) 4), 2100L);
                        }
                    }
                    wtb.I = vtbVar;
                    wtb.r1(false, false);
                } catch (Exception e5) {
                    ve4.g(e5, true);
                }
                if (wtb.M == null && !wtb.Q) {
                    ah7.s1(vtbVar.F).J4(vtbVar, vtbVar.i(false), z25, false);
                }
                c1Var.run();
                return;
            case 19:
                ((pdc) this.c).x0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.d, (TLRPC.TL_error) this.e, this.b);
                return;
        }
    }

    public rf7(ah7 ah7Var, boolean z, TLRPC.Updates updates, ArrayList arrayList) {
        this.a = (byte) 0;
        this.c = ah7Var;
        this.b = z;
        this.d = updates;
        this.e = arrayList;
    }

    public rf7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public rf7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
