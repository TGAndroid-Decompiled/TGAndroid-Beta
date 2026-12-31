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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;
public final class jf7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public jf7(bb8 bb8Var, View view, p99 p99Var, boolean z, boolean z2) {
        this.a = (byte) 11;
        this.c = bb8Var;
        this.d = view;
        this.e = p99Var;
        this.b = z;
    }

    @Override
    public final void run() {
        char c;
        int size;
        boolean z;
        boolean z2;
        bm6 bm6Var;
        boolean z3;
        Integer num;
        int i;
        int i2;
        ArrayList arrayList;
        Integer num2;
        boolean z4;
        Integer num3;
        Integer num4;
        int i3;
        int i4;
        byte[] bArr;
        byte[] bArr2;
        boolean z5;
        int i5;
        Bitmap.CompressFormat compressFormat;
        Object[] objArr;
        String[] split;
        Object obj = null;
        r9 = null;
        byte[] bArr3 = null;
        switch (this.a) {
            case 0:
                kf7 kf7Var = (kf7) this.c;
                TLObject tLObject = (TLObject) this.e;
                boolean z6 = this.b;
                int i6 = kf7Var.a;
                ArrayList arrayList2 = kf7Var.e;
                if (((int[]) this.d)[0] == kf7Var.f) {
                    kf7Var.c = false;
                    kf7Var.f = -1;
                    if (tLObject instanceof vld) {
                        vld vldVar = (vld) tLObject;
                        gg7.w1(i6).h4(vldVar.chats, false);
                        if (z6) {
                            arrayList2.clear();
                        }
                        arrayList2.addAll(vldVar.chats);
                        if (vldVar instanceof xld) {
                            size = vldVar.count;
                        } else {
                            size = vldVar.chats.size();
                        }
                        kf7Var.g = size;
                        if (arrayList2.size() >= kf7Var.g) {
                            z = true;
                        } else {
                            z = false;
                        }
                        kf7Var.d = z;
                        c = 1;
                    } else {
                        c = 1;
                        kf7Var.d = true;
                    }
                    ws7 f = ws7.f(i6);
                    Object[] objArr2 = new Object[2];
                    objArr2[0] = Long.valueOf(kf7Var.b);
                    objArr2[c] = kf7Var;
                    f.k(247, objArr2);
                    return;
                }
                return;
            case 1:
                ((wi7) this.c).t1((List) this.d, (List) this.e, this.b);
                return;
            case 2:
                ((wq7) this.c).k0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 3:
                boolean z7 = this.b;
                yjf yjfVar = (yjf) this.d;
                HashSet hashSet = (HashSet) this.e;
                pm.x1((EditTextBoldCursor) this.c);
                if (z7 && yjfVar != null) {
                    yjfVar.a(hashSet);
                    return;
                }
                return;
            case 4:
                sca scaVar = (sca) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                bn1 bn1Var = (bn1) this.d;
                boolean z8 = this.b;
                if (tLObject2 instanceof hid) {
                    hid hidVar = (hid) tLObject2;
                    scaVar.j().o4(hidVar.users, false);
                    scaVar.j().h4(hidVar.chats, false);
                    long n = nth.n(hidVar.peer);
                    if (n >= 0) {
                        obj = scaVar.j().b2(Long.valueOf(n));
                    } else {
                        obj = scaVar.j().O0(Long.valueOf(-n));
                    }
                } else {
                    scaVar.getClass();
                }
                bn1Var.a(obj, Boolean.valueOf(z8));
                return;
            case 5:
                vu7 vu7Var = (vu7) this.c;
                bm6 bm6Var2 = (bm6) this.d;
                boolean z9 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = vu7Var.b;
                bm6 bm6Var3 = vu7Var.c;
                bm6 bm6Var4 = vu7Var.f;
                int i7 = vu7Var.M;
                Integer num5 = 0;
                vu7Var.getAccountInstance().d();
                int i8 = 0;
                boolean z10 = false;
                while (i8 < bm6Var2.m()) {
                    long j = bm6Var2.j(i8);
                    SparseArray sparseArray = (SparseArray) bm6Var3.f(j);
                    if (sparseArray == null) {
                        bm6Var = bm6Var2;
                        z3 = z9;
                        num = num5;
                        i = i8;
                    } else {
                        ArrayList arrayList5 = (ArrayList) bm6Var2.f(j);
                        int size2 = arrayList5.size();
                        bm6Var = bm6Var2;
                        int i9 = 0;
                        while (i9 < size2) {
                            int i10 = i9;
                            int intValue = ((Integer) arrayList5.get(i9)).intValue();
                            boolean z11 = z9;
                            z77 z77Var = (z77) sparseArray.get(intValue);
                            Integer num6 = num5;
                            if (z77Var == null || z77Var.J || (z11 && !z77Var.I)) {
                                i2 = i8;
                                arrayList = arrayList5;
                                z10 = z10;
                            } else {
                                i2 = i8;
                                long E0 = z77.E0(z77Var.k);
                                Integer num7 = (Integer) bm6Var4.f(E0);
                                if (num7 == null) {
                                    num2 = num6;
                                } else {
                                    num2 = num7;
                                }
                                int intValue2 = num2.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    z4 = z10;
                                    vu7Var.e.l(E0);
                                    Integer num8 = num2;
                                    arrayList = arrayList5;
                                    num3 = num8;
                                    num4 = num6;
                                } else {
                                    z4 = z10;
                                    Integer num9 = num2;
                                    arrayList = arrayList5;
                                    num3 = num9;
                                    num4 = valueOf;
                                }
                                if (!num4.equals(num3)) {
                                    Integer num10 = num3;
                                    if (!vu7Var.getMessagesController().r2(E0)) {
                                        boolean z22 = vu7Var.getMessagesController().z2(E0);
                                        int i11 = vu7Var.M;
                                        if (z22) {
                                            if (num10.intValue() > 0) {
                                                i3 = 1;
                                            } else {
                                                i3 = 0;
                                            }
                                            int i12 = i11 - i3;
                                            vu7Var.M = i12;
                                            if (num4.intValue() > 0) {
                                                i4 = 1;
                                            } else {
                                                i4 = 0;
                                            }
                                            vu7Var.M = i12 + i4;
                                        } else {
                                            int intValue3 = i11 - num10.intValue();
                                            vu7Var.M = intValue3;
                                            vu7Var.M = num4.intValue() + intValue3;
                                        }
                                    }
                                    bm6Var4.k(E0, num4);
                                }
                                if (num4.intValue() == 0) {
                                    bm6Var4.l(E0);
                                    vu7Var.r.l(E0);
                                }
                                sparseArray.remove(intValue);
                                arrayList4.remove(z77Var);
                                vu7Var.a.remove(z77Var);
                                z10 = z4 | vu7Var.getMessagesController().z2(E0);
                                if (vu7.B(z77Var)) {
                                    vu7Var.N--;
                                }
                                arrayList3.add(z77Var);
                            }
                            i9 = i10 + 1;
                            num5 = num6;
                            z9 = z11;
                            i8 = i2;
                            arrayList5 = arrayList;
                        }
                        z3 = z9;
                        num = num5;
                        i = i8;
                        boolean z12 = z10;
                        if (sparseArray.size() == 0) {
                            bm6Var3.l(j);
                        }
                        z10 = z12;
                    }
                    i8 = i + 1;
                    bm6Var2 = bm6Var;
                    num5 = num;
                    z9 = z3;
                }
                if (!arrayList3.isEmpty()) {
                    pm.h3(new lu7(vu7Var, arrayList3, (byte) 1));
                }
                if (i7 != vu7Var.M || z10) {
                    if (!vu7Var.O) {
                        arrayList4.clear();
                        vu7Var.c0(vu7Var.O);
                    } else {
                        if (vu7Var.P > vu7Var.getConnectionsManager().getCurrentTime()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        vu7Var.T(z2);
                    }
                    pm.h3(new pu7(vu7Var, bm6Var4.m(), (byte) 1));
                }
                vu7Var.O = false;
                if (vu7Var.V) {
                    vu7Var.V(vu7Var.v());
                    return;
                }
                return;
            case 6:
                q38 q38Var = (q38) this.c;
                boolean z13 = this.b;
                q38Var.f.f(new o38(q38Var, (yy) this.d, (byte) 0));
                q38Var.f.f(new o38(q38Var, (yy) this.e, (byte) 0));
                q38Var.E = z13;
                return;
            case 7:
                o68 o68Var = (o68) this.c;
                boolean z14 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                x68 x68Var = o68Var.e;
                x68Var.h1 = ((ned) this.d).email;
                if (z14) {
                    x68Var.i1 = x68Var.T0;
                }
                byte[] bArr5 = x68Var.g1;
                byte[] bArr6 = x68Var.i1;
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
                if (x68.a1(bArr3, Long.valueOf(x68Var.f1)) && bArr4.length != 0 && x68Var.f1 != 0) {
                    if (x68Var.c == 0) {
                        ConnectionsManager.getInstance(x68.F0(x68Var)).sendRequest(new TLMethod<>(), new l68(o68Var, (byte) 1));
                        return;
                    } else {
                        o68Var.a();
                        return;
                    }
                } else if (z14) {
                    zhf.h(x68.E0(x68Var)).t();
                    x68Var.R0 = (byte) 0;
                    x68Var.d2();
                    return;
                } else {
                    tdd tddVar = x68Var.H;
                    if (tddVar != null) {
                        tddVar.values.clear();
                        x68Var.H.errors.clear();
                    }
                    byte[] bArr10 = x68Var.g1;
                    if (bArr10 != null && bArr10.length != 0) {
                        o68Var.b();
                        return;
                    } else {
                        Utilities.e.b(new ky7(o68Var, o68Var.b, o68Var.d, (byte) 6));
                        return;
                    }
                }
            case 8:
                jxb jxbVar = (jxb) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z15 = this.b;
                x68 x68Var2 = ((o68) this.c).e;
                if (jxbVar == null) {
                    led ledVar = (led) tLObject3;
                    x68Var2.N = ledVar;
                    TwoStepVerificationActivity.m0(ledVar);
                    x68Var2.M1(z15);
                    return;
                }
                return;
            case 9:
                o68 o68Var2 = (o68) this.c;
                String str = (String) this.d;
                boolean z16 = this.b;
                ned nedVar = (ned) ((TLObject) this.e);
                fuc fucVar = nedVar.secure_settings;
                x68 x68Var3 = o68Var2.e;
                if (fucVar != null) {
                    x68Var3.g1 = fucVar.secure_secret;
                    x68Var3.f1 = fucVar.secure_secret_id;
                    vtc vtcVar = fucVar.secure_algo;
                    if (vtcVar instanceof xtc) {
                        bArr = ((xtc) vtcVar).salt;
                        x68Var3.i1 = Utilities.t(bArr, pm.k1(str), bArr);
                    } else if (vtcVar instanceof wtc) {
                        wtc wtcVar = (wtc) vtcVar;
                        byte[] bArr11 = wtcVar.salt;
                        x68Var3.i1 = Utilities.m(pm.k1(str), wtcVar.salt);
                        bArr2 = bArr11;
                        pm.h3(new jf7(o68Var2, nedVar, z16, bArr2, (byte) 7));
                        return;
                    } else if (vtcVar instanceof ytc) {
                        pm.h3(new sr7(o68Var2, (byte) 16));
                        return;
                    } else {
                        bArr = new byte[0];
                    }
                } else {
                    vtc vtcVar2 = x68Var3.N.new_secure_algo;
                    if (vtcVar2 instanceof wtc) {
                        wtc wtcVar2 = (wtc) vtcVar2;
                        byte[] bArr12 = wtcVar2.salt;
                        x68Var3.i1 = Utilities.m(pm.k1(str), wtcVar2.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    x68Var3.g1 = null;
                    x68Var3.f1 = 0L;
                }
                bArr2 = bArr;
                pm.h3(new jf7(o68Var2, nedVar, z16, bArr2, (byte) 7));
                return;
            case 10:
                m mVar = (m) this.c;
                jxb jxbVar2 = (jxb) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                boolean z17 = this.b;
                mVar.getClass();
                if (jxbVar2 == null) {
                    led ledVar2 = (led) tLObject4;
                    mVar.e0 = ledVar2;
                    TwoStepVerificationActivity.m0(ledVar2);
                    mVar.O0(z17);
                    return;
                }
                return;
            case 11:
                bb8 bb8Var = (bb8) this.c;
                p99 p99Var = (p99) this.e;
                boolean z18 = this.b;
                xb8 xb8Var = bb8Var.a;
                sk.X(xb8Var.g2, xb8Var.f1, 1, new vv1(bb8Var, z18, p99Var, (View) this.d));
                return;
            case 12:
                e eVar = (e) this.d;
                boolean z19 = this.b;
                lm9 lm9Var = (lm9) this.e;
                String trim = ((EditTextBoldCursor) this.c).getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    bn9.k(eVar, z19, new ga8(lm9Var, trim, (byte) 27));
                    return;
                }
                return;
            case 13:
                kt9 kt9Var = (kt9) this.c;
                ds9 ds9Var = (ds9) this.d;
                boolean z20 = this.b;
                ht9 ht9Var = (ht9) this.e;
                long nanoTime = System.nanoTime();
                try {
                    ds9Var.g();
                    long h = ds9Var.h();
                    kt9Var.o.b("active output finalized: size=" + ds9Var.a.length() + ", durationMs=" + h + ", elapsedMs=" + kt9.i(nanoTime));
                    kt9Var.k();
                    long j2 = (long) kt9Var.t;
                    if (h > j2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z20 && !z5) {
                        kt9Var.d(ht9Var, ds9Var.a, h, true);
                    } else {
                        File file = ds9Var.a;
                        long min = Math.min(j2, h);
                        if (z5) {
                            i5 = 1;
                        } else {
                            i5 = 2;
                        }
                        kt9Var.D(file, ds9Var, 0L, min, z20, i5);
                        i8i.c(file);
                    }
                    return;
                } catch (Exception e) {
                    kt9Var.i.post(new ws9(kt9Var, e, (byte) 2));
                    return;
                }
            case 14:
                eba ebaVar = (eba) this.c;
                gba gbaVar = (gba) this.e;
                boolean z21 = this.b;
                ebaVar.a = hba.B(((l5) this.d).a).z(gbaVar.c, gbaVar.a, gbaVar.x);
                if (z21 && gbaVar.r) {
                    new File(gbaVar.c).delete();
                }
                ebaVar.c.countDown();
                return;
            case 15:
                xda xdaVar = (xda) this.c;
                f03 f03Var = (f03) this.d;
                m64 m64Var = (m64) this.e;
                boolean z23 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                xdaVar.b.e(f03Var, m64Var.a, z23);
                return;
            case 16:
                TLObject tLObject5 = (TLObject) this.e;
                boolean z24 = this.b;
                bf bfVar = (bf) this.d;
                l7b l7bVar = ((a7b) this.c).a;
                if (tLObject5 instanceof dpd) {
                    dpd dpdVar = (dpd) tLObject5;
                    cw6.e0(zhf.w0).N1(dpdVar, true);
                    if (z24) {
                        cw6.e0(zhf.w0).j2(null, tLObject5, 0, null, false, false);
                    } else {
                        l7bVar.L1 = dpdVar;
                        l7bVar.H0();
                        l7bVar.P0();
                    }
                }
                bfVar.dismiss();
                return;
            case 17:
                bbb bbbVar = (bbb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z25 = this.b;
                Runnable runnable = (Runnable) this.e;
                bbbVar.getClass();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(bbbVar.Z0);
                    if (z25) {
                        compressFormat = Bitmap.CompressFormat.WEBP;
                    } else {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    }
                    bitmap.compress(compressFormat, 90, fileOutputStream);
                } catch (Exception e2) {
                    qe4.g(e2, false);
                    if (z25) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(bbbVar.Z0));
                        } catch (Exception e3) {
                            qe4.g(e3, false);
                        }
                    }
                }
                bitmap.recycle();
                pm.h3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                zue zueVar = (zue) this.d;
                boolean z26 = this.b;
                b1 b1Var = (b1) this.e;
                try {
                    ave.d0 = ave.cm.get(ave.a5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        ave.e0 = str2;
                        String absolutePath = k4g.d(str2).getAbsolutePath();
                        try {
                            String str3 = zueVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(zueVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        zueVar.c = absolutePath;
                        Uri parse = Uri.parse(ave.e0);
                        zueVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i13 = 0; i13 < split.length; i13++) {
                                if ("blur".equals(split[i13])) {
                                    zueVar.h = true;
                                } else if ("motion".equals(split[i13])) {
                                    zueVar.n = true;
                                }
                            }
                        }
                        Utilities.A(parse.getQueryParameter("intensity"));
                        zueVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                zueVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && pm.U1(queryParameter2.charAt(6))) {
                                    zueVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && pm.U1(queryParameter2.charAt(13))) {
                                    zueVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && pm.U1(queryParameter2.charAt(20))) {
                                    zueVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                zueVar.y = Utilities.A(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (zueVar.c != null) {
                                new File(zueVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        zueVar.c = null;
                        ave.e0 = null;
                    }
                    if (!z26 && ave.M == null) {
                        ave.K = zueVar;
                        if (ave.I == ave.J) {
                            objArr = 1;
                        } else {
                            objArr = null;
                        }
                        if (objArr != null) {
                            ave.T = 2000;
                            ave.U = SystemClock.elapsedRealtime();
                            pm.i3(new uj6((byte) 7), 2100L);
                        }
                    }
                    ave.I = zueVar;
                    ave.s1(false, false);
                } catch (Exception e4) {
                    qe4.g(e4, true);
                }
                if (ave.M == null && !ave.Q) {
                    gg7.w1(zueVar.I).N4(zueVar, zueVar.i(false), z26, false);
                }
                b1Var.run();
                return;
            case 19:
                ((nef) this.c).y0((TLObject) this.e, (jxb) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.e, (jxb) this.d, this.b);
                return;
        }
    }

    public jf7(a7b a7bVar, TLObject tLObject, boolean z, bf bfVar) {
        this.a = (byte) 16;
        this.c = a7bVar;
        this.e = tLObject;
        this.b = z;
        this.d = bfVar;
    }

    public jf7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public jf7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public jf7(Object obj, TLObject tLObject, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.e = tLObject;
        this.d = obj2;
        this.b = z;
    }

    public jf7(EditTextBoldCursor editTextBoldCursor, boolean z, yjf yjfVar, HashSet hashSet) {
        this.a = (byte) 3;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = yjfVar;
        this.e = hashSet;
    }
}
