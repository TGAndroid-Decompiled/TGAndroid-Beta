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
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashSet;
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
public final class ag7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ag7(zb8 zb8Var, View view, nb9 nb9Var, boolean z, boolean z2) {
        this.a = (byte) 12;
        this.c = zb8Var;
        this.d = view;
        this.e = nb9Var;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        char c;
        int size;
        boolean z;
        boolean z2;
        lm6 lm6Var;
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
        r7 = null;
        byte[] bArr3 = null;
        switch (this.a) {
            case 0:
                kh7 kh7Var = (kh7) this.c;
                boolean z7 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                if (z7) {
                    i = 0;
                    kh7Var.getNotificationCenter().k(2, 64);
                } else {
                    i = 0;
                }
                kh7Var.A5(i, -updates.chat_id, arrayList2);
                kh7Var.getNotificationCenter().k(3, new Object[i]);
                return;
            case 1:
                og7 og7Var = (og7) this.c;
                TLObject tLObject = (TLObject) this.e;
                boolean z8 = this.b;
                int i9 = og7Var.a;
                ArrayList arrayList3 = og7Var.e;
                if (((int[]) this.d)[0] == og7Var.f) {
                    og7Var.c = false;
                    og7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        kh7.s1(i9).d4(messages_chats.chats, false);
                        if (z8) {
                            arrayList3.clear();
                        }
                        arrayList3.addAll(messages_chats.chats);
                        if (messages_chats instanceof TLRPC.TL_messages_chatsSlice) {
                            size = messages_chats.count;
                        } else {
                            size = messages_chats.chats.size();
                        }
                        og7Var.g = size;
                        if (arrayList3.size() >= og7Var.g) {
                            z = true;
                        } else {
                            z = false;
                        }
                        og7Var.d = z;
                        c = 1;
                    } else {
                        c = 1;
                        og7Var.d = true;
                    }
                    rt7 f = rt7.f(i9);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(og7Var.b);
                    objArr[c] = og7Var;
                    f.k(244, objArr);
                    return;
                }
                return;
            case 2:
                ((ak7) this.c).p1((List) this.d, (List) this.e, this.b);
                return;
            case 3:
                ((sr7) this.c).d0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 4:
                boolean z9 = this.b;
                fkc fkcVar = (fkc) this.d;
                HashSet hashSet = (HashSet) this.e;
                pl.v1((EditTextBoldCursor) this.c);
                if (z9 && fkcVar != null) {
                    fkcVar.a(hashSet);
                    return;
                }
                return;
            case 5:
                bs7 bs7Var = (bs7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                qn1 qn1Var = (qn1) this.e;
                boolean z10 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    bs7Var.a().k4(tL_contacts_resolvedPeer.users, false);
                    bs7Var.a().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = uh3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        obj = bs7Var.a().X1(Long.valueOf(n));
                    } else {
                        obj = bs7Var.a().M0(Long.valueOf(-n));
                    }
                } else {
                    bs7Var.getClass();
                }
                qn1Var.a(obj, Boolean.valueOf(z10));
                return;
            case 6:
                qv7 qv7Var = (qv7) this.c;
                lm6 lm6Var2 = (lm6) this.d;
                boolean z11 = this.b;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = qv7Var.b;
                lm6 lm6Var3 = qv7Var.c;
                lm6 lm6Var4 = qv7Var.f;
                int i10 = qv7Var.J;
                qv7Var.getAccountInstance().d();
                Integer num5 = 0;
                int i11 = 0;
                while (i11 < lm6Var2.m()) {
                    long j = lm6Var2.j(i11);
                    SparseArray sparseArray = (SparseArray) lm6Var3.f(j);
                    if (sparseArray == null) {
                        lm6Var = lm6Var2;
                        z3 = z11;
                        num = num5;
                        i2 = i11;
                    } else {
                        ArrayList arrayList6 = (ArrayList) lm6Var2.f(j);
                        int i12 = 0;
                        for (int size2 = arrayList6.size(); i12 < size2; size2 = i4) {
                            lm6 lm6Var5 = lm6Var2;
                            int intValue = ((Integer) arrayList6.get(i12)).intValue();
                            boolean z12 = z11;
                            e97 e97Var = (e97) sparseArray.get(intValue);
                            Integer num6 = num5;
                            if (e97Var == null || e97Var.J || (z12 && !e97Var.I)) {
                                i3 = i11;
                                arrayList = arrayList6;
                                i4 = size2;
                            } else {
                                i3 = i11;
                                long B0 = e97.B0(e97Var.k);
                                Integer num7 = (Integer) lm6Var4.f(B0);
                                if (num7 == null) {
                                    num2 = num6;
                                } else {
                                    num2 = num7;
                                }
                                int intValue2 = num2.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList6;
                                    qv7Var.e.l(B0);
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
                                    if (!qv7Var.getMessagesController().n2(B0)) {
                                        boolean v2 = qv7Var.getMessagesController().v2(B0);
                                        int i13 = qv7Var.J;
                                        if (v2) {
                                            if (num10.intValue() > 0) {
                                                i5 = 1;
                                            } else {
                                                i5 = 0;
                                            }
                                            int i14 = i13 - i5;
                                            qv7Var.J = i14;
                                            if (num4.intValue() > 0) {
                                                i6 = 1;
                                            } else {
                                                i6 = 0;
                                            }
                                            qv7Var.J = i14 + i6;
                                        } else {
                                            int intValue3 = i13 - num10.intValue();
                                            qv7Var.J = intValue3;
                                            qv7Var.J = num4.intValue() + intValue3;
                                        }
                                    }
                                    lm6Var4.k(B0, num4);
                                }
                                if (num4.intValue() == 0) {
                                    lm6Var4.l(B0);
                                    qv7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList5.remove(e97Var);
                                qv7Var.a.remove(e97Var);
                                if (qv7.y(e97Var)) {
                                    qv7Var.K--;
                                }
                                arrayList4.add(e97Var);
                            }
                            i12++;
                            num5 = num6;
                            i11 = i3;
                            lm6Var2 = lm6Var5;
                            z11 = z12;
                            arrayList6 = arrayList;
                        }
                        lm6Var = lm6Var2;
                        z3 = z11;
                        num = num5;
                        i2 = i11;
                        if (sparseArray.size() == 0) {
                            lm6Var3.l(j);
                        }
                    }
                    i11 = i2 + 1;
                    num5 = num;
                    lm6Var2 = lm6Var;
                    z11 = z3;
                }
                if (!arrayList4.isEmpty()) {
                    pl.e3(new fv7(qv7Var, arrayList4, (byte) 1));
                }
                if (i10 != qv7Var.J) {
                    if (!qv7Var.L) {
                        arrayList5.clear();
                        qv7Var.Z(qv7Var.L);
                    } else {
                        if (qv7Var.M > qv7Var.getConnectionsManager().getCurrentTime()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        qv7Var.Q(z2);
                    }
                    pl.e3(new jv7(qv7Var, lm6Var4.m(), (byte) 1));
                }
                qv7Var.L = false;
                if (qv7Var.S) {
                    qv7Var.S(qv7Var.t());
                    return;
                }
                return;
            case 7:
                u38 u38Var = (u38) this.c;
                boolean z13 = this.b;
                u38Var.f.f(new r38(u38Var, (ey) this.d, (byte) 0));
                u38Var.f.f(new r38(u38Var, (ey) this.e, (byte) 0));
                u38Var.E = z13;
                return;
            case 8:
                a78 a78Var = (a78) this.c;
                boolean z14 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                k78 k78Var = a78Var.e;
                k78Var.e1 = ((TL_account.passwordSettings) this.d).email;
                if (z14) {
                    k78Var.f1 = k78Var.Q0;
                }
                byte[] bArr5 = k78Var.d1;
                byte[] bArr6 = k78Var.f1;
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
                if (k78.S0(bArr3, Long.valueOf(k78Var.c1)) && bArr4.length != 0 && k78Var.c1 != 0) {
                    if (k78Var.c == 0) {
                        ConnectionsManager.getInstance(k78.y0(k78Var)).sendRequest(new TL_account.getAllSecureValues(), new x68(a78Var, (byte) 1));
                        return;
                    } else {
                        a78Var.a();
                        return;
                    }
                } else if (z14) {
                    nic.h(k78.x0(k78Var)).t();
                    k78Var.O0 = (byte) 0;
                    k78Var.V1();
                    return;
                } else {
                    TL_account.authorizationForm authorizationform = k78Var.E;
                    if (authorizationform != null) {
                        authorizationform.values.clear();
                        k78Var.E.errors.clear();
                    }
                    byte[] bArr10 = k78Var.d1;
                    if (bArr10 != null && bArr10.length != 0) {
                        a78Var.b();
                        return;
                    } else {
                        Utilities.e.b(new wh7(a78Var, a78Var.b, a78Var.d, (byte) 25));
                        return;
                    }
                }
            case 9:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z15 = this.b;
                k78 k78Var2 = ((a78) this.c).e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    k78Var2.K = password;
                    TwoStepVerificationActivity.f0(password);
                    k78Var2.E1(z15);
                    return;
                }
                return;
            case 10:
                a78 a78Var2 = (a78) this.c;
                String str = (String) this.e;
                boolean z16 = this.b;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) ((TLObject) this.d);
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings.secure_settings;
                k78 k78Var3 = a78Var2.e;
                if (tL_secureSecretSettings != null) {
                    k78Var3.d1 = tL_secureSecretSettings.secure_secret;
                    k78Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        k78Var3.f1 = Utilities.s(bArr, pl.i1(str), bArr);
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                        byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                        k78Var3.f1 = Utilities.m(pl.i1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                        bArr2 = bArr11;
                        pl.e3(new ag7(a78Var2, passwordsettings, z16, bArr2, (byte) 8));
                        return;
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                        pl.e3(new s58(a78Var2, (byte) 2));
                        return;
                    } else {
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = k78Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        k78Var3.f1 = Utilities.m(pl.i1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    k78Var3.d1 = null;
                    k78Var3.c1 = 0L;
                }
                bArr2 = bArr;
                pl.e3(new ag7(a78Var2, passwordsettings, z16, bArr2, (byte) 8));
                return;
            case 11:
                p pVar = (p) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                boolean z17 = this.b;
                pVar.getClass();
                if (tL_error2 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject4;
                    pVar.b0 = password2;
                    TwoStepVerificationActivity.f0(password2);
                    pVar.G0(z17);
                    return;
                }
                return;
            case 12:
                zb8 zb8Var = (zb8) this.c;
                nb9 nb9Var = (nb9) this.e;
                boolean z18 = this.b;
                wc8 wc8Var = zb8Var.a;
                rj.X(wc8Var.w2, wc8Var.v1, 1, new yw1(zb8Var, z18, nb9Var, (View) this.d));
                return;
            case 13:
                e eVar = (e) this.d;
                boolean z19 = this.b;
                ap9 ap9Var = (ap9) this.e;
                String trim = ((EditTextBoldCursor) this.c).getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    qp9.k(eVar, z19, new ue8(ap9Var, trim, (byte) 23));
                    return;
                }
                return;
            case 14:
                yv9 yv9Var = (yv9) this.c;
                su9 su9Var = (su9) this.d;
                boolean z20 = this.b;
                uv9 uv9Var = (uv9) this.e;
                long j2 = yv9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    su9Var.g();
                    long h = su9Var.h();
                    ju9 ju9Var = yv9Var.m;
                    r12 = new StringBuilder("active output finalized: size=");
                    r12.append(su9Var.a.length());
                    r12.append(", durationMs=");
                    r12.append(h);
                    r12.append(", elapsedMs=");
                    r12.append(yv9.f(nanoTime));
                    ju9Var.b(r12.toString());
                    yv9Var.g();
                    if (h > j2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    try {
                        if (z20 && !z4) {
                            File file = su9Var.a;
                            ?? r0 = yv9Var.k;
                            ?? nv9Var = new nv9(yv9Var, uv9Var, file, h, true);
                            r0.execute(nv9Var);
                            yv9Var = nv9Var;
                        } else {
                            File file2 = su9Var.a;
                            try {
                                synchronized (su9Var) {
                                    try {
                                        i7 = su9Var.t;
                                    } finally {
                                        th = th;
                                        File file3 = file2;
                                        while (true) {
                                            try {
                                                try {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    l6f.c(file3);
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
                                yv9Var.u(file2, i7, 0L, min, z20, i8);
                                l6f.c(file2);
                                yv9Var = yv9Var;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        r12.i.post(new lv9(r12, e, (byte) 2));
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    r12 = yv9Var;
                }
            case 15:
                hea heaVar = (hea) this.c;
                jea jeaVar = (jea) this.e;
                boolean z21 = this.b;
                heaVar.a = kea.B(((k5) this.d).a).z(jeaVar.c, jeaVar.a, jeaVar.x);
                if (z21 && jeaVar.r) {
                    new File(jeaVar.c).delete();
                }
                heaVar.c.countDown();
                return;
            case 16:
                zga zgaVar = (zga) this.c;
                u13 u13Var = (u13) this.d;
                h74 h74Var = (h74) this.e;
                boolean z22 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                zgaVar.b.e(u13Var, h74Var.a, z22);
                return;
            case 17:
                f4b f4bVar = (f4b) this.c;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z23 = this.b;
                ArrayList arrayList7 = f4bVar.l;
                int i15 = f4bVar.a;
                if (((int[]) this.d)[0] == f4bVar.m) {
                    f4bVar.i = false;
                    f4bVar.m = -1;
                    if (tLObject5 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject5;
                        kh7.s1(i15).k4(tL_payments_savedStarGifts.users, false);
                        kh7.s1(i15).d4(tL_payments_savedStarGifts.chats, false);
                        if (z23) {
                            arrayList7.clear();
                        }
                        arrayList7.addAll(tL_payments_savedStarGifts.gifts);
                        f4bVar.k = tL_payments_savedStarGifts.next_offset;
                        f4bVar.n = tL_payments_savedStarGifts.count;
                        if ((tL_payments_savedStarGifts.flags & 2) != 0) {
                            bool = Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled);
                        }
                        f4bVar.h = bool;
                        if (arrayList7.size() <= f4bVar.n && f4bVar.k != null) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        f4bVar.j = z5;
                    } else {
                        f4bVar.j = true;
                    }
                    rt7.f(i15).k(234, Long.valueOf(f4bVar.b), f4bVar);
                    return;
                }
                return;
            case 18:
                TLObject tLObject6 = (TLObject) this.d;
                boolean z24 = this.b;
                qd qdVar = (qd) this.e;
                zbb zbbVar = ((obb) this.c).a;
                if (tLObject6 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    sw6.d0(nic.t0).M1(tL_messages_stickerSet, true);
                    if (z24) {
                        sw6.d0(nic.t0).i2(null, tLObject6, 0, null, false, false);
                    } else {
                        zbbVar.I1 = tL_messages_stickerSet;
                        zbbVar.G0();
                        zbbVar.O0();
                    }
                }
                qdVar.dismiss();
                return;
            case 19:
                lfb lfbVar = (lfb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z25 = this.b;
                Runnable runnable = (Runnable) this.e;
                lfbVar.getClass();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(lfbVar.Z0);
                    if (z25) {
                        compressFormat = Bitmap.CompressFormat.WEBP;
                    } else {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    }
                    bitmap.compress(compressFormat, 90, fileOutputStream);
                } catch (Exception e3) {
                    ef4.g(e3, false);
                    if (z25) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(lfbVar.Z0));
                        } catch (Exception e4) {
                            ef4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                pl.e3(runnable);
                return;
            case 20:
                String[] strArr = (String[]) this.c;
                kvb kvbVar = (kvb) this.d;
                boolean z26 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    lvb.f0 = lvb.km.get(lvb.g5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        lvb.g0 = str2;
                        String absolutePath = i3d.d(str2).getAbsolutePath();
                        try {
                            String str3 = kvbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(kvbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        kvbVar.c = absolutePath;
                        Uri parse = Uri.parse(lvb.g0);
                        kvbVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i16 = 0; i16 < split.length; i16++) {
                                if ("blur".equals(split[i16])) {
                                    kvbVar.h = true;
                                } else if ("motion".equals(split[i16])) {
                                    kvbVar.n = true;
                                }
                            }
                        }
                        Utilities.z(parse.getQueryParameter("intensity"));
                        kvbVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                kvbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && pl.S1(queryParameter2.charAt(6))) {
                                    kvbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && pl.S1(queryParameter2.charAt(13))) {
                                    kvbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && pl.S1(queryParameter2.charAt(20))) {
                                    kvbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                kvbVar.y = Utilities.z(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (kvbVar.c != null) {
                                new File(kvbVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        kvbVar.c = null;
                        lvb.g0 = null;
                    }
                    if (!z26 && lvb.M == null) {
                        lvb.K = kvbVar;
                        if (lvb.I == lvb.J) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            lvb.T = 2000;
                            lvb.U = SystemClock.elapsedRealtime();
                            pl.f3(new cl6((byte) 4), 2100L);
                        }
                    }
                    lvb.I = kvbVar;
                    lvb.r1(false, false);
                } catch (Exception e5) {
                    ef4.g(e5, true);
                }
                if (lvb.M == null && !lvb.Q) {
                    kh7.s1(kvbVar.F).J4(kvbVar, kvbVar.i(false), z26, false);
                }
                c1Var.run();
                return;
            case 21:
                ((efc) this.c).x0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.d, (TLRPC.TL_error) this.e, this.b);
                return;
        }
    }

    public ag7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public ag7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public ag7(Object obj, boolean z, Object obj2, AbstractCollection abstractCollection, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = abstractCollection;
    }
}
