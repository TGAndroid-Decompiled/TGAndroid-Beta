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
public final class vd7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public vd7(w88 w88Var, View view, k89 k89Var, boolean z, boolean z2) {
        this.a = (byte) 10;
        this.c = w88Var;
        this.d = view;
        this.e = k89Var;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        char c;
        int size;
        boolean z;
        boolean z2;
        ik6 ik6Var;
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
                ef7 ef7Var = (ef7) this.c;
                boolean z7 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                if (z7) {
                    i = 0;
                    ef7Var.getNotificationCenter().k(2, 64);
                } else {
                    i = 0;
                }
                ef7Var.z5(i, -updates.chat_id, arrayList2);
                ef7Var.getNotificationCenter().k(3, new Object[i]);
                return;
            case 1:
                ie7 ie7Var = (ie7) this.c;
                TLObject tLObject = (TLObject) this.e;
                boolean z8 = this.b;
                int i9 = ie7Var.a;
                ArrayList arrayList3 = ie7Var.e;
                if (((int[]) this.d)[0] == ie7Var.f) {
                    ie7Var.c = false;
                    ie7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        ef7.s1(i9).c4(messages_chats.chats, false);
                        if (z8) {
                            arrayList3.clear();
                        }
                        arrayList3.addAll(messages_chats.chats);
                        if (messages_chats instanceof TLRPC.TL_messages_chatsSlice) {
                            size = messages_chats.count;
                        } else {
                            size = messages_chats.chats.size();
                        }
                        ie7Var.g = size;
                        if (arrayList3.size() >= ie7Var.g) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ie7Var.d = z;
                        c = 1;
                    } else {
                        c = 1;
                        ie7Var.d = true;
                    }
                    lq7 f = lq7.f(i9);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(ie7Var.b);
                    objArr[c] = ie7Var;
                    f.k(242, objArr);
                    return;
                }
                return;
            case 2:
                ((uh7) this.c).o1((List) this.d, (List) this.e, this.b);
                return;
            case 3:
                np7 np7Var = (np7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                rm1 rm1Var = (rm1) this.e;
                boolean z9 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    np7Var.a().j4(tL_contacts_resolvedPeer.users, false);
                    np7Var.a().c4(tL_contacts_resolvedPeer.chats, false);
                    long n = ig3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        obj = np7Var.a().X1(Long.valueOf(n));
                    } else {
                        obj = np7Var.a().M0(Long.valueOf(-n));
                    }
                } else {
                    np7Var.getClass();
                }
                rm1Var.a(obj, Boolean.valueOf(z9));
                return;
            case 4:
                ls7 ls7Var = (ls7) this.c;
                ik6 ik6Var2 = (ik6) this.d;
                boolean z10 = this.b;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = ls7Var.b;
                ik6 ik6Var3 = ls7Var.c;
                ik6 ik6Var4 = ls7Var.f;
                int i10 = ls7Var.J;
                ls7Var.getAccountInstance().d();
                Integer num5 = 0;
                int i11 = 0;
                while (i11 < ik6Var2.m()) {
                    long j = ik6Var2.j(i11);
                    SparseArray sparseArray = (SparseArray) ik6Var3.f(j);
                    if (sparseArray == null) {
                        ik6Var = ik6Var2;
                        z3 = z10;
                        num = num5;
                        i2 = i11;
                    } else {
                        ArrayList arrayList6 = (ArrayList) ik6Var2.f(j);
                        int i12 = 0;
                        for (int size2 = arrayList6.size(); i12 < size2; size2 = i4) {
                            ik6 ik6Var5 = ik6Var2;
                            int intValue = ((Integer) arrayList6.get(i12)).intValue();
                            boolean z11 = z10;
                            a77 a77Var = (a77) sparseArray.get(intValue);
                            Integer num6 = num5;
                            if (a77Var == null || a77Var.J || (z11 && !a77Var.I)) {
                                i3 = i11;
                                arrayList = arrayList6;
                                i4 = size2;
                            } else {
                                i3 = i11;
                                long B0 = a77.B0(a77Var.k);
                                Integer num7 = (Integer) ik6Var4.f(B0);
                                if (num7 == null) {
                                    num2 = num6;
                                } else {
                                    num2 = num7;
                                }
                                int intValue2 = num2.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList6;
                                    ls7Var.e.l(B0);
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
                                    if (!ls7Var.getMessagesController().n2(B0)) {
                                        boolean v2 = ls7Var.getMessagesController().v2(B0);
                                        int i13 = ls7Var.J;
                                        if (v2) {
                                            if (num10.intValue() > 0) {
                                                i5 = 1;
                                            } else {
                                                i5 = 0;
                                            }
                                            int i14 = i13 - i5;
                                            ls7Var.J = i14;
                                            if (num4.intValue() > 0) {
                                                i6 = 1;
                                            } else {
                                                i6 = 0;
                                            }
                                            ls7Var.J = i14 + i6;
                                        } else {
                                            int intValue3 = i13 - num10.intValue();
                                            ls7Var.J = intValue3;
                                            ls7Var.J = num4.intValue() + intValue3;
                                        }
                                    }
                                    ik6Var4.k(B0, num4);
                                }
                                if (num4.intValue() == 0) {
                                    ik6Var4.l(B0);
                                    ls7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList5.remove(a77Var);
                                ls7Var.a.remove(a77Var);
                                if (ls7.y(a77Var)) {
                                    ls7Var.K--;
                                }
                                arrayList4.add(a77Var);
                            }
                            i12++;
                            num5 = num6;
                            i11 = i3;
                            ik6Var2 = ik6Var5;
                            z10 = z11;
                            arrayList6 = arrayList;
                        }
                        ik6Var = ik6Var2;
                        z3 = z10;
                        num = num5;
                        i2 = i11;
                        if (sparseArray.size() == 0) {
                            ik6Var3.l(j);
                        }
                    }
                    i11 = i2 + 1;
                    num5 = num;
                    ik6Var2 = ik6Var;
                    z10 = z3;
                }
                if (!arrayList4.isEmpty()) {
                    hl.d3(new as7(ls7Var, arrayList4, (byte) 1));
                }
                if (i10 != ls7Var.J) {
                    if (!ls7Var.L) {
                        arrayList5.clear();
                        ls7Var.Z(ls7Var.L);
                    } else {
                        if (ls7Var.M > ls7Var.getConnectionsManager().getCurrentTime()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ls7Var.Q(z2);
                    }
                    hl.d3(new es7(ls7Var, ik6Var4.m(), (byte) 1));
                }
                ls7Var.L = false;
                if (ls7Var.S) {
                    ls7Var.S(ls7Var.t());
                    return;
                }
                return;
            case 5:
                r08 r08Var = (r08) this.c;
                boolean z12 = this.b;
                r08Var.f.f(new p08(r08Var, (qx) this.d, (byte) 0));
                r08Var.f.f(new p08(r08Var, (qx) this.e, (byte) 0));
                r08Var.E = z12;
                return;
            case 6:
                w38 w38Var = (w38) this.c;
                boolean z13 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                g48 g48Var = w38Var.e;
                g48Var.e1 = ((TL_account.passwordSettings) this.d).email;
                if (z13) {
                    g48Var.f1 = g48Var.Q0;
                }
                byte[] bArr5 = g48Var.d1;
                byte[] bArr6 = g48Var.f1;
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
                if (g48.R0(bArr3, Long.valueOf(g48Var.c1)) && bArr4.length != 0 && g48Var.c1 != 0) {
                    if (g48Var.c == 0) {
                        ConnectionsManager.getInstance(g48.x0(g48Var)).sendRequest(new TL_account.getAllSecureValues(), new t38(w38Var, (byte) 1));
                        return;
                    } else {
                        w38Var.a();
                        return;
                    }
                } else if (z13) {
                    wec.h(g48.w0(g48Var)).t();
                    g48Var.O0 = (byte) 0;
                    g48Var.U1();
                    return;
                } else {
                    TL_account.authorizationForm authorizationform = g48Var.E;
                    if (authorizationform != null) {
                        authorizationform.values.clear();
                        g48Var.E.errors.clear();
                    }
                    byte[] bArr10 = g48Var.d1;
                    if (bArr10 != null && bArr10.length != 0) {
                        w38Var.b();
                        return;
                    } else {
                        Utilities.e.c(new qf7(w38Var, w38Var.b, w38Var.d, (byte) 24));
                        return;
                    }
                }
            case 7:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z14 = this.b;
                g48 g48Var2 = ((w38) this.c).e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    g48Var2.K = password;
                    TwoStepVerificationActivity.e0(password);
                    g48Var2.D1(z14);
                    return;
                }
                return;
            case 8:
                w38 w38Var2 = (w38) this.c;
                String str = (String) this.e;
                boolean z15 = this.b;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) ((TLObject) this.d);
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings.secure_settings;
                g48 g48Var3 = w38Var2.e;
                if (tL_secureSecretSettings != null) {
                    g48Var3.d1 = tL_secureSecretSettings.secure_secret;
                    g48Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        g48Var3.f1 = Utilities.s(bArr, hl.h1(str), bArr);
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                        byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                        g48Var3.f1 = Utilities.m(hl.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                        bArr2 = bArr11;
                        hl.d3(new vd7(w38Var2, passwordsettings, z15, bArr2, (byte) 6));
                        return;
                    } else if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                        hl.d3(new qg7(w38Var2, (byte) 25));
                        return;
                    } else {
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = g48Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        g48Var3.f1 = Utilities.m(hl.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    g48Var3.d1 = null;
                    g48Var3.c1 = 0L;
                }
                bArr2 = bArr;
                hl.d3(new vd7(w38Var2, passwordsettings, z15, bArr2, (byte) 6));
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
                    TwoStepVerificationActivity.e0(password2);
                    pVar.F0(z16);
                    return;
                }
                return;
            case 10:
                w88 w88Var = (w88) this.c;
                k89 k89Var = (k89) this.e;
                boolean z17 = this.b;
                t98 t98Var = w88Var.a;
                jj.X(t98Var.s2, t98Var.r1, 1, new zv1(w88Var, z17, k89Var, (View) this.d));
                return;
            case 11:
                e eVar = (e) this.d;
                boolean z18 = this.b;
                bm9 bm9Var = (bm9) this.e;
                String trim = ((EditTextBoldCursor) this.c).getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    rm9.k(eVar, z18, new rb8(bm9Var, trim, (byte) 23));
                    return;
                }
                return;
            case 12:
                at9 at9Var = (at9) this.c;
                tr9 tr9Var = (tr9) this.d;
                boolean z19 = this.b;
                ws9 ws9Var = (ws9) this.e;
                long j2 = at9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    tr9Var.g();
                    long h = tr9Var.h();
                    kr9 kr9Var = at9Var.m;
                    r12 = new StringBuilder("active output finalized: size=");
                    r12.append(tr9Var.a.length());
                    r12.append(", durationMs=");
                    r12.append(h);
                    r12.append(", elapsedMs=");
                    r12.append(at9.f(nanoTime));
                    kr9Var.b(r12.toString());
                    at9Var.g();
                    if (h > j2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    try {
                        if (z19 && !z4) {
                            File file = tr9Var.a;
                            ?? r0 = at9Var.k;
                            ?? ps9Var = new ps9(at9Var, ws9Var, file, h, true);
                            r0.execute(ps9Var);
                            at9Var = ps9Var;
                        } else {
                            File file2 = tr9Var.a;
                            try {
                                synchronized (tr9Var) {
                                    try {
                                        i7 = tr9Var.t;
                                    } finally {
                                        th = th;
                                        File file3 = file2;
                                        while (true) {
                                            try {
                                                try {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    q2f.c(file3);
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
                                at9Var.u(file2, i7, 0L, min, z19, i8);
                                q2f.c(file2);
                                at9Var = at9Var;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        r12.i.post(new ns9(r12, e, (byte) 2));
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    r12 = at9Var;
                }
            case 13:
                hba hbaVar = (hba) this.c;
                jba jbaVar = (jba) this.e;
                boolean z20 = this.b;
                hbaVar.a = kba.B(((k5) this.d).a).z(jbaVar.c, jbaVar.a, jbaVar.x);
                if (z20 && jbaVar.r) {
                    new File(jbaVar.c).delete();
                }
                hbaVar.c.countDown();
                return;
            case 14:
                yda ydaVar = (yda) this.c;
                i03 i03Var = (i03) this.d;
                r54 r54Var = (r54) this.e;
                boolean z21 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                ydaVar.b.e(i03Var, r54Var.a, z21);
                return;
            case 15:
                v0b v0bVar = (v0b) this.c;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z22 = this.b;
                ArrayList arrayList7 = v0bVar.l;
                int i15 = v0bVar.a;
                if (((int[]) this.d)[0] == v0bVar.m) {
                    v0bVar.i = false;
                    v0bVar.m = -1;
                    if (tLObject5 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject5;
                        ef7.s1(i15).j4(tL_payments_savedStarGifts.users, false);
                        ef7.s1(i15).c4(tL_payments_savedStarGifts.chats, false);
                        if (z22) {
                            arrayList7.clear();
                        }
                        arrayList7.addAll(tL_payments_savedStarGifts.gifts);
                        v0bVar.k = tL_payments_savedStarGifts.next_offset;
                        v0bVar.n = tL_payments_savedStarGifts.count;
                        if ((tL_payments_savedStarGifts.flags & 2) != 0) {
                            bool = Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled);
                        }
                        v0bVar.h = bool;
                        if (arrayList7.size() <= v0bVar.n && v0bVar.k != null) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        v0bVar.j = z5;
                    } else {
                        v0bVar.j = true;
                    }
                    lq7.f(i15).k(232, Long.valueOf(v0bVar.b), v0bVar);
                    return;
                }
                return;
            case 16:
                TLObject tLObject6 = (TLObject) this.d;
                boolean z23 = this.b;
                id idVar = (id) this.e;
                p8b p8bVar = ((e8b) this.c).a;
                if (tLObject6 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    qu6.d0(wec.t0).M1(tL_messages_stickerSet, true);
                    if (z23) {
                        qu6.d0(wec.t0).i2(null, tLObject6, 0, null, false, false);
                    } else {
                        p8bVar.M1 = tL_messages_stickerSet;
                        p8bVar.M0();
                        p8bVar.U0();
                    }
                }
                idVar.dismiss();
                return;
            case 17:
                zbb zbbVar = (zbb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z24 = this.b;
                Runnable runnable = (Runnable) this.e;
                zbbVar.getClass();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(zbbVar.Z0);
                    if (z24) {
                        compressFormat = Bitmap.CompressFormat.WEBP;
                    } else {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    }
                    bitmap.compress(compressFormat, 90, fileOutputStream);
                } catch (Exception e3) {
                    ed4.g(e3, false);
                    if (z24) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(zbbVar.Z0));
                        } catch (Exception e4) {
                            ed4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                hl.d3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                wrb wrbVar = (wrb) this.d;
                boolean z25 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    xrb.f0 = xrb.km.get(xrb.g5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        xrb.g0 = str2;
                        String absolutePath = tzc.d(str2).getAbsolutePath();
                        try {
                            String str3 = wrbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(wrbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        wrbVar.c = absolutePath;
                        Uri parse = Uri.parse(xrb.g0);
                        wrbVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i16 = 0; i16 < split.length; i16++) {
                                if ("blur".equals(split[i16])) {
                                    wrbVar.h = true;
                                } else if ("motion".equals(split[i16])) {
                                    wrbVar.n = true;
                                }
                            }
                        }
                        Utilities.z(parse.getQueryParameter("intensity"));
                        wrbVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                wrbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && hl.R1(queryParameter2.charAt(6))) {
                                    wrbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && hl.R1(queryParameter2.charAt(13))) {
                                    wrbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && hl.R1(queryParameter2.charAt(20))) {
                                    wrbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                wrbVar.y = Utilities.z(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (wrbVar.c != null) {
                                new File(wrbVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        wrbVar.c = null;
                        xrb.g0 = null;
                    }
                    if (!z25 && xrb.M == null) {
                        xrb.K = wrbVar;
                        if (xrb.I == xrb.J) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            xrb.T = 2000;
                            xrb.U = SystemClock.elapsedRealtime();
                            hl.e3(new zi6((byte) 4), 2100L);
                        }
                    }
                    xrb.I = wrbVar;
                    xrb.r1(false, false);
                } catch (Exception e5) {
                    ed4.g(e5, true);
                }
                if (xrb.M == null && !xrb.Q) {
                    ef7.s1(wrbVar.F).I4(wrbVar, wrbVar.i(false), z25, false);
                }
                c1Var.run();
                return;
            case 19:
                ((nbc) this.c).w0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.d, (TLRPC.TL_error) this.e, this.b);
                return;
        }
    }

    public vd7(ef7 ef7Var, boolean z, TLRPC.Updates updates, ArrayList arrayList) {
        this.a = (byte) 0;
        this.c = ef7Var;
        this.b = z;
        this.d = updates;
        this.e = arrayList;
    }

    public vd7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public vd7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
