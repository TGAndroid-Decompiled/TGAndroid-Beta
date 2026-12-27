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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class np7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public np7(jm8 jm8Var, View view, jm9 jm9Var, boolean z, boolean z2) {
        this.a = (byte) 11;
        this.c = jm8Var;
        this.d = view;
        this.e = jm9Var;
        this.b = z;
    }

    @Override
    public final void run() {
        char c;
        int size;
        boolean z;
        boolean z2;
        fv6 fv6Var;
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
        boolean z4;
        int i6;
        Bitmap.CompressFormat compressFormat;
        Object[] objArr;
        String[] split;
        Object obj = null;
        r8 = null;
        byte[] bArr3 = null;
        switch (this.a) {
            case 0:
                op7 op7Var = (op7) this.c;
                TLObject tLObject = (TLObject) this.e;
                boolean z5 = this.b;
                int i7 = op7Var.a;
                ArrayList arrayList2 = op7Var.e;
                if (((int[]) this.d)[0] == op7Var.f) {
                    op7Var.c = false;
                    op7Var.f = -1;
                    if (tLObject instanceof glc) {
                        glc glcVar = (glc) tLObject;
                        kq7.w1(i7).j4(glcVar.chats, false);
                        if (z5) {
                            arrayList2.clear();
                        }
                        arrayList2.addAll(glcVar.chats);
                        if (glcVar instanceof ilc) {
                            size = glcVar.count;
                        } else {
                            size = glcVar.chats.size();
                        }
                        op7Var.g = size;
                        if (arrayList2.size() >= op7Var.g) {
                            z = true;
                        } else {
                            z = false;
                        }
                        op7Var.d = z;
                        c = 1;
                    } else {
                        c = 1;
                        op7Var.d = true;
                    }
                    e38 f = e38.f(i7);
                    Object[] objArr2 = new Object[2];
                    objArr2[0] = Long.valueOf(op7Var.b);
                    objArr2[c] = op7Var;
                    f.k(247, objArr2);
                    return;
                }
                return;
            case 1:
                ((at7) this.c).s1((List) this.d, (List) this.e, this.b);
                return;
            case 2:
                ((e18) this.c).l0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 3:
                boolean z6 = this.b;
                qhe qheVar = (qhe) this.d;
                HashSet hashSet = (HashSet) this.e;
                an.x1((EditTextBoldCursor) this.c);
                if (z6 && qheVar != null) {
                    qheVar.a(hashSet);
                    return;
                }
                return;
            case 4:
                m18 m18Var = (m18) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                kp1 kp1Var = (kp1) this.d;
                boolean z7 = this.b;
                if (tLObject2 instanceof ijc) {
                    ijc ijcVar = (ijc) tLObject2;
                    m18Var.a().q4(ijcVar.users, false);
                    m18Var.a().j4(ijcVar.chats, false);
                    long n = dm3.n(ijcVar.peer);
                    if (n >= 0) {
                        obj = m18Var.a().b2(Long.valueOf(n));
                    } else {
                        obj = m18Var.a().O0(Long.valueOf(-n));
                    }
                } else {
                    m18Var.getClass();
                }
                kp1Var.a(obj, Boolean.valueOf(z7));
                return;
            case 5:
                c58 c58Var = (c58) this.c;
                fv6 fv6Var2 = (fv6) this.d;
                boolean z8 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = c58Var.b;
                fv6 fv6Var3 = c58Var.c;
                fv6 fv6Var4 = c58Var.f;
                int i8 = c58Var.M;
                c58Var.getAccountInstance().d();
                Integer num5 = 0;
                int i9 = 0;
                while (i9 < fv6Var2.m()) {
                    long j = fv6Var2.j(i9);
                    SparseArray sparseArray = (SparseArray) fv6Var3.f(j);
                    if (sparseArray == null) {
                        fv6Var = fv6Var2;
                        z3 = z8;
                        num = num5;
                        i = i9;
                    } else {
                        ArrayList arrayList5 = (ArrayList) fv6Var2.f(j);
                        int i10 = 0;
                        for (int size2 = arrayList5.size(); i10 < size2; size2 = i3) {
                            fv6 fv6Var5 = fv6Var2;
                            int intValue = ((Integer) arrayList5.get(i10)).intValue();
                            boolean z9 = z8;
                            vh7 vh7Var = (vh7) sparseArray.get(intValue);
                            Integer num6 = num5;
                            if (vh7Var == null || vh7Var.J || (z9 && !vh7Var.I)) {
                                i2 = i9;
                                arrayList = arrayList5;
                                i3 = size2;
                            } else {
                                i2 = i9;
                                long E0 = vh7.E0(vh7Var.k);
                                Integer num7 = (Integer) fv6Var4.f(E0);
                                if (num7 == null) {
                                    num2 = num6;
                                } else {
                                    num2 = num7;
                                }
                                int intValue2 = num2.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList5;
                                    c58Var.e.l(E0);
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
                                    if (!c58Var.getMessagesController().r2(E0)) {
                                        boolean z22 = c58Var.getMessagesController().z2(E0);
                                        int i11 = c58Var.M;
                                        if (z22) {
                                            if (num10.intValue() > 0) {
                                                i4 = 1;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i12 = i11 - i4;
                                            c58Var.M = i12;
                                            if (num4.intValue() > 0) {
                                                i5 = 1;
                                            } else {
                                                i5 = 0;
                                            }
                                            c58Var.M = i12 + i5;
                                        } else {
                                            int intValue3 = i11 - num10.intValue();
                                            c58Var.M = intValue3;
                                            c58Var.M = num4.intValue() + intValue3;
                                        }
                                    }
                                    fv6Var4.k(E0, num4);
                                }
                                if (num4.intValue() == 0) {
                                    fv6Var4.l(E0);
                                    c58Var.r.l(E0);
                                }
                                sparseArray.remove(intValue);
                                arrayList4.remove(vh7Var);
                                c58Var.a.remove(vh7Var);
                                if (c58.y(vh7Var)) {
                                    c58Var.N--;
                                }
                                arrayList3.add(vh7Var);
                            }
                            i10++;
                            num5 = num6;
                            i9 = i2;
                            fv6Var2 = fv6Var5;
                            z8 = z9;
                            arrayList5 = arrayList;
                        }
                        fv6Var = fv6Var2;
                        z3 = z8;
                        num = num5;
                        i = i9;
                        if (sparseArray.size() == 0) {
                            fv6Var3.l(j);
                        }
                    }
                    i9 = i + 1;
                    num5 = num;
                    fv6Var2 = fv6Var;
                    z8 = z3;
                }
                if (!arrayList3.isEmpty()) {
                    an.h3(new s48(c58Var, arrayList3, (byte) 1));
                }
                if (i8 != c58Var.M) {
                    if (!c58Var.O) {
                        arrayList4.clear();
                        c58Var.Z(c58Var.O);
                    } else {
                        if (c58Var.P > c58Var.getConnectionsManager().getCurrentTime()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        c58Var.Q(z2);
                    }
                    an.h3(new w48(c58Var, fv6Var4.m(), (byte) 1));
                }
                c58Var.O = false;
                if (c58Var.V) {
                    c58Var.S(c58Var.t());
                    return;
                }
                return;
            case 6:
                ce8 ce8Var = (ce8) this.c;
                boolean z10 = this.b;
                ce8Var.f.f(new ae8(ce8Var, (rz) this.d, (byte) 0));
                ce8Var.f.f(new ae8(ce8Var, (rz) this.e, (byte) 0));
                ce8Var.E = z10;
                return;
            case 7:
                hh8 hh8Var = (hh8) this.c;
                boolean z11 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                rh8 rh8Var = hh8Var.e;
                rh8Var.h1 = ((TL_account.passwordSettings) this.d).email;
                if (z11) {
                    rh8Var.i1 = rh8Var.T0;
                }
                byte[] bArr5 = rh8Var.g1;
                byte[] bArr6 = rh8Var.i1;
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
                if (rh8.a1(bArr3, Long.valueOf(rh8Var.f1)) && bArr4.length != 0 && rh8Var.f1 != 0) {
                    if (rh8Var.c == 0) {
                        ConnectionsManager.getInstance(rh8.G0(rh8Var)).sendRequest(new TLMethod<>(), new eh8(hh8Var, (byte) 1));
                        return;
                    } else {
                        hh8Var.a();
                        return;
                    }
                } else if (z11) {
                    mfe.h(rh8.F0(rh8Var)).t();
                    rh8Var.R0 = (byte) 0;
                    rh8Var.d2();
                    return;
                } else {
                    TL_account.authorizationForm authorizationform = rh8Var.H;
                    if (authorizationform != null) {
                        authorizationform.values.clear();
                        rh8Var.H.errors.clear();
                    }
                    byte[] bArr10 = rh8Var.g1;
                    if (bArr10 != null && bArr10.length != 0) {
                        hh8Var.b();
                        return;
                    } else {
                        Utilities.e.b(new m98(hh8Var, hh8Var.b, hh8Var.d, (byte) 4));
                        return;
                    }
                }
            case 8:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z12 = this.b;
                rh8 rh8Var2 = ((hh8) this.c).e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    rh8Var2.N = password;
                    TwoStepVerificationActivity.n0(password);
                    rh8Var2.M1(z12);
                    return;
                }
                return;
            case 9:
                hh8 hh8Var2 = (hh8) this.c;
                String str = (String) this.d;
                boolean z13 = this.b;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) ((TLObject) this.e);
                g8c g8cVar = passwordsettings.secure_settings;
                rh8 rh8Var3 = hh8Var2.e;
                if (g8cVar != null) {
                    rh8Var3.g1 = g8cVar.secure_secret;
                    rh8Var3.f1 = g8cVar.secure_secret_id;
                    w7c w7cVar = g8cVar.secure_algo;
                    if (w7cVar instanceof y7c) {
                        bArr = ((y7c) w7cVar).salt;
                        rh8Var3.i1 = Utilities.s(bArr, an.k1(str), bArr);
                    } else if (w7cVar instanceof x7c) {
                        x7c x7cVar = (x7c) w7cVar;
                        byte[] bArr11 = x7cVar.salt;
                        rh8Var3.i1 = Utilities.m(an.k1(str), x7cVar.salt);
                        bArr2 = bArr11;
                        an.h3(new np7(hh8Var2, passwordsettings, z13, bArr2, (byte) 7));
                        return;
                    } else if (w7cVar instanceof z7c) {
                        an.h3(new s28(hh8Var2, (byte) 15));
                        return;
                    } else {
                        bArr = new byte[0];
                    }
                } else {
                    w7c w7cVar2 = rh8Var3.N.new_secure_algo;
                    if (w7cVar2 instanceof x7c) {
                        x7c x7cVar2 = (x7c) w7cVar2;
                        byte[] bArr12 = x7cVar2.salt;
                        rh8Var3.i1 = Utilities.m(an.k1(str), x7cVar2.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    rh8Var3.g1 = null;
                    rh8Var3.f1 = 0L;
                }
                bArr2 = bArr;
                an.h3(new np7(hh8Var2, passwordsettings, z13, bArr2, (byte) 7));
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
                    TwoStepVerificationActivity.n0(password2);
                    pVar.O0(z14);
                    return;
                }
                return;
            case 11:
                jm8 jm8Var = (jm8) this.c;
                jm9 jm9Var = (jm9) this.e;
                boolean z15 = this.b;
                fn8 fn8Var = jm8Var.a;
                dl.X(fn8Var.g2, fn8Var.f1, 1, new ry1(jm8Var, z15, jm9Var, (View) this.d));
                return;
            case 12:
                e eVar = (e) this.d;
                boolean z16 = this.b;
                rz9 rz9Var = (rz9) this.e;
                String trim = ((EditTextBoldCursor) this.c).getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    h0a.k(eVar, z16, new il8(rz9Var, trim, (byte) 27));
                    return;
                }
                return;
            case 13:
                y6a y6aVar = (y6a) this.c;
                q5a q5aVar = (q5a) this.d;
                boolean z17 = this.b;
                u6a u6aVar = (u6a) this.e;
                long nanoTime = System.nanoTime();
                try {
                    q5aVar.g();
                    long h = q5aVar.h();
                    y6aVar.o.b("active output finalized: size=" + q5aVar.a.length() + ", durationMs=" + h + ", elapsedMs=" + y6a.i(nanoTime));
                    y6aVar.k();
                    long j2 = (long) y6aVar.t;
                    if (h > j2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z17 && !z4) {
                        y6aVar.d(u6aVar, q5aVar.a, h, true);
                    } else {
                        File file = q5aVar.a;
                        long min = Math.min(j2, h);
                        if (z4) {
                            i6 = 1;
                        } else {
                            i6 = 2;
                        }
                        y6aVar.D(file, q5aVar, 0L, min, z17, i6);
                        z5h.c(file);
                    }
                    return;
                } catch (Exception e) {
                    y6aVar.i.post(new j6a(y6aVar, e, (byte) 2));
                    return;
                }
            case 14:
                tpa tpaVar = (tpa) this.c;
                vpa vpaVar = (vpa) this.e;
                boolean z18 = this.b;
                tpaVar.a = wpa.B(((k5) this.d).a).z(vpaVar.c, vpaVar.a, vpaVar.x);
                if (z18 && vpaVar.r) {
                    new File(vpaVar.c).delete();
                }
                tpaVar.c.countDown();
                return;
            case 15:
                tsa tsaVar = (tsa) this.c;
                o43 o43Var = (o43) this.d;
                bc4 bc4Var = (bc4) this.e;
                boolean z19 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                tsaVar.b.e(o43Var, bc4Var.a, z19);
                return;
            case 16:
                TLObject tLObject5 = (TLObject) this.e;
                boolean z20 = this.b;
                df dfVar = (df) this.d;
                bob bobVar = ((qnb) this.c).a;
                if (tLObject5 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject5;
                    q57.e0(mfe.w0).N1(tL_messages_stickerSet, true);
                    if (z20) {
                        q57.e0(mfe.w0).j2(null, tLObject5, 0, null, false, false);
                    } else {
                        bobVar.L1 = tL_messages_stickerSet;
                        bobVar.H0();
                        bobVar.P0();
                    }
                }
                dfVar.dismiss();
                return;
            case 17:
                urb urbVar = (urb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z21 = this.b;
                Runnable runnable = (Runnable) this.e;
                urbVar.getClass();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(urbVar.Z0);
                    if (z21) {
                        compressFormat = Bitmap.CompressFormat.WEBP;
                    } else {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    }
                    bitmap.compress(compressFormat, 90, fileOutputStream);
                } catch (Exception e2) {
                    mk4.g(e2, false);
                    if (z21) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(urbVar.Z0));
                        } catch (Exception e3) {
                            mk4.g(e3, false);
                        }
                    }
                }
                bitmap.recycle();
                an.h3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                nrd nrdVar = (nrd) this.d;
                boolean z23 = this.b;
                b1 b1Var = (b1) this.e;
                try {
                    ord.d0 = ord.cm.get(ord.a5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        ord.e0 = str2;
                        String absolutePath = l2f.d(str2).getAbsolutePath();
                        try {
                            String str3 = nrdVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(nrdVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        nrdVar.c = absolutePath;
                        Uri parse = Uri.parse(ord.e0);
                        nrdVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i13 = 0; i13 < split.length; i13++) {
                                if ("blur".equals(split[i13])) {
                                    nrdVar.h = true;
                                } else if ("motion".equals(split[i13])) {
                                    nrdVar.n = true;
                                }
                            }
                        }
                        Utilities.z(parse.getQueryParameter("intensity"));
                        nrdVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                nrdVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && an.U1(queryParameter2.charAt(6))) {
                                    nrdVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && an.U1(queryParameter2.charAt(13))) {
                                    nrdVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && an.U1(queryParameter2.charAt(20))) {
                                    nrdVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                nrdVar.y = Utilities.z(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (nrdVar.c != null) {
                                new File(nrdVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        nrdVar.c = null;
                        ord.e0 = null;
                    }
                    if (!z23 && ord.M == null) {
                        ord.K = nrdVar;
                        if (ord.I == ord.J) {
                            objArr = 1;
                        } else {
                            objArr = null;
                        }
                        if (objArr != null) {
                            ord.T = 2000;
                            ord.U = SystemClock.elapsedRealtime();
                            an.i3(new w07((byte) 2), 2100L);
                        }
                    }
                    ord.I = nrdVar;
                    ord.s1(false, false);
                } catch (Exception e4) {
                    mk4.g(e4, true);
                }
                if (ord.M == null && !ord.Q) {
                    kq7.w1(nrdVar.I).P4(nrdVar, nrdVar.i(false), z23, false);
                }
                b1Var.run();
                return;
            case 19:
                ((ybe) this.c).z0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
        }
    }

    public np7(qnb qnbVar, TLObject tLObject, boolean z, df dfVar) {
        this.a = (byte) 16;
        this.c = qnbVar;
        this.e = tLObject;
        this.b = z;
        this.d = dfVar;
    }

    public np7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public np7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public np7(Object obj, TLObject tLObject, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.e = tLObject;
        this.d = obj2;
        this.b = z;
    }

    public np7(EditTextBoldCursor editTextBoldCursor, boolean z, qhe qheVar, HashSet hashSet) {
        this.a = (byte) 3;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = qheVar;
        this.e = hashSet;
    }
}
