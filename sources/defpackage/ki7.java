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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;
public final class ki7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ki7(fe8 fe8Var, View view, id9 id9Var, boolean z, boolean z2) {
        this.a = (byte) 11;
        this.c = fe8Var;
        this.d = view;
        this.e = id9Var;
        this.b = z;
    }

    @Override
    public final void run() {
        char c;
        int size;
        boolean z;
        boolean z2;
        xo6 xo6Var;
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
        r9 = null;
        byte[] bArr3 = null;
        switch (this.a) {
            case 0:
                li7 li7Var = (li7) this.c;
                TLObject tLObject = (TLObject) this.e;
                boolean z5 = this.b;
                int i7 = li7Var.a;
                ArrayList arrayList2 = li7Var.e;
                if (((int[]) this.d)[0] == li7Var.f) {
                    li7Var.c = false;
                    li7Var.f = -1;
                    if (tLObject instanceof uad) {
                        uad uadVar = (uad) tLObject;
                        gj7.w1(i7).j4(uadVar.chats, false);
                        if (z5) {
                            arrayList2.clear();
                        }
                        arrayList2.addAll(uadVar.chats);
                        if (uadVar instanceof wad) {
                            size = uadVar.count;
                        } else {
                            size = uadVar.chats.size();
                        }
                        li7Var.g = size;
                        if (arrayList2.size() >= li7Var.g) {
                            z = true;
                        } else {
                            z = false;
                        }
                        li7Var.d = z;
                        c = 1;
                    } else {
                        c = 1;
                        li7Var.d = true;
                    }
                    yv7 f = yv7.f(i7);
                    Object[] objArr2 = new Object[2];
                    objArr2[0] = Long.valueOf(li7Var.b);
                    objArr2[c] = li7Var;
                    f.k(247, objArr2);
                    return;
                }
                return;
            case 1:
                ((xl7) this.c).s1((List) this.d, (List) this.e, this.b);
                return;
            case 2:
                ((yt7) this.c).l0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 3:
                boolean z6 = this.b;
                d8f d8fVar = (d8f) this.d;
                HashSet hashSet = (HashSet) this.e;
                nm.x1((EditTextBoldCursor) this.c);
                if (z6 && d8fVar != null) {
                    d8fVar.a(hashSet);
                    return;
                }
                return;
            case 4:
                gu7 gu7Var = (gu7) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                zn1 zn1Var = (zn1) this.d;
                boolean z7 = this.b;
                if (tLObject2 instanceof l7d) {
                    l7d l7dVar = (l7d) tLObject2;
                    gu7Var.a().q4(l7dVar.users, false);
                    gu7Var.a().j4(l7dVar.chats, false);
                    long n = fj3.n(l7dVar.peer);
                    if (n >= 0) {
                        obj = gu7Var.a().b2(Long.valueOf(n));
                    } else {
                        obj = gu7Var.a().O0(Long.valueOf(-n));
                    }
                } else {
                    gu7Var.getClass();
                }
                zn1Var.a(obj, Boolean.valueOf(z7));
                return;
            case 5:
                xx7 xx7Var = (xx7) this.c;
                xo6 xo6Var2 = (xo6) this.d;
                boolean z8 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = xx7Var.b;
                xo6 xo6Var3 = xx7Var.c;
                xo6 xo6Var4 = xx7Var.f;
                int i8 = xx7Var.M;
                xx7Var.getAccountInstance().d();
                Integer num5 = 0;
                int i9 = 0;
                while (i9 < xo6Var2.m()) {
                    long j = xo6Var2.j(i9);
                    SparseArray sparseArray = (SparseArray) xo6Var3.f(j);
                    if (sparseArray == null) {
                        xo6Var = xo6Var2;
                        z3 = z8;
                        num = num5;
                        i = i9;
                    } else {
                        ArrayList arrayList5 = (ArrayList) xo6Var2.f(j);
                        int i10 = 0;
                        for (int size2 = arrayList5.size(); i10 < size2; size2 = i3) {
                            xo6 xo6Var5 = xo6Var2;
                            int intValue = ((Integer) arrayList5.get(i10)).intValue();
                            boolean z9 = z8;
                            xa7 xa7Var = (xa7) sparseArray.get(intValue);
                            Integer num6 = num5;
                            if (xa7Var == null || xa7Var.J || (z9 && !xa7Var.I)) {
                                i2 = i9;
                                arrayList = arrayList5;
                                i3 = size2;
                            } else {
                                i2 = i9;
                                long E0 = xa7.E0(xa7Var.k);
                                Integer num7 = (Integer) xo6Var4.f(E0);
                                if (num7 == null) {
                                    num2 = num6;
                                } else {
                                    num2 = num7;
                                }
                                int intValue2 = num2.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList5;
                                    xx7Var.e.l(E0);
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
                                    if (!xx7Var.getMessagesController().r2(E0)) {
                                        boolean z22 = xx7Var.getMessagesController().z2(E0);
                                        int i11 = xx7Var.M;
                                        if (z22) {
                                            if (num10.intValue() > 0) {
                                                i4 = 1;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i12 = i11 - i4;
                                            xx7Var.M = i12;
                                            if (num4.intValue() > 0) {
                                                i5 = 1;
                                            } else {
                                                i5 = 0;
                                            }
                                            xx7Var.M = i12 + i5;
                                        } else {
                                            int intValue3 = i11 - num10.intValue();
                                            xx7Var.M = intValue3;
                                            xx7Var.M = num4.intValue() + intValue3;
                                        }
                                    }
                                    xo6Var4.k(E0, num4);
                                }
                                if (num4.intValue() == 0) {
                                    xo6Var4.l(E0);
                                    xx7Var.r.l(E0);
                                }
                                sparseArray.remove(intValue);
                                arrayList4.remove(xa7Var);
                                xx7Var.a.remove(xa7Var);
                                if (xx7.y(xa7Var)) {
                                    xx7Var.N--;
                                }
                                arrayList3.add(xa7Var);
                            }
                            i10++;
                            num5 = num6;
                            xo6Var2 = xo6Var5;
                            z8 = z9;
                            i9 = i2;
                            arrayList5 = arrayList;
                        }
                        xo6Var = xo6Var2;
                        z3 = z8;
                        num = num5;
                        i = i9;
                        if (sparseArray.size() == 0) {
                            xo6Var3.l(j);
                        }
                    }
                    i9 = i + 1;
                    num5 = num;
                    xo6Var2 = xo6Var;
                    z8 = z3;
                }
                if (!arrayList3.isEmpty()) {
                    nm.h3(new nx7(xx7Var, arrayList3, (byte) 1));
                }
                if (i8 != xx7Var.M) {
                    if (!xx7Var.O) {
                        arrayList4.clear();
                        xx7Var.Z(xx7Var.O);
                    } else {
                        if (xx7Var.P > xx7Var.getConnectionsManager().getCurrentTime()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        xx7Var.Q(z2);
                    }
                    nm.h3(new rx7(xx7Var, xo6Var4.m(), (byte) 1));
                }
                xx7Var.O = false;
                if (xx7Var.V) {
                    xx7Var.S(xx7Var.t());
                    return;
                }
                return;
            case 6:
                i68 i68Var = (i68) this.c;
                boolean z10 = this.b;
                i68Var.f.f(new g68(i68Var, (cz) this.d, (byte) 0));
                i68Var.f.f(new g68(i68Var, (cz) this.e, (byte) 0));
                i68Var.E = z10;
                return;
            case 7:
                l98 l98Var = (l98) this.c;
                boolean z11 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                u98 u98Var = l98Var.e;
                u98Var.h1 = ((r3d) this.d).email;
                if (z11) {
                    u98Var.i1 = u98Var.T0;
                }
                byte[] bArr5 = u98Var.g1;
                byte[] bArr6 = u98Var.i1;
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
                if (u98.a1(bArr3, Long.valueOf(u98Var.f1)) && bArr4.length != 0 && u98Var.f1 != 0) {
                    if (u98Var.c == 0) {
                        ConnectionsManager.getInstance(u98.G0(u98Var)).sendRequest(new TLMethod<>(), new i98(l98Var, (byte) 1));
                        return;
                    } else {
                        l98Var.a();
                        return;
                    }
                } else if (z11) {
                    b6f.h(u98.F0(u98Var)).t();
                    u98Var.R0 = (byte) 0;
                    u98Var.d2();
                    return;
                } else {
                    x2d x2dVar = u98Var.H;
                    if (x2dVar != null) {
                        x2dVar.values.clear();
                        u98Var.H.errors.clear();
                    }
                    byte[] bArr10 = u98Var.g1;
                    if (bArr10 != null && bArr10.length != 0) {
                        l98Var.b();
                        return;
                    } else {
                        Utilities.e.b(new o28(l98Var, l98Var.b, l98Var.d, (byte) 3));
                        return;
                    }
                }
            case 8:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z12 = this.b;
                u98 u98Var2 = ((l98) this.c).e;
                if (tL_error == null) {
                    p3d p3dVar = (p3d) tLObject3;
                    u98Var2.N = p3dVar;
                    TwoStepVerificationActivity.n0(p3dVar);
                    u98Var2.M1(z12);
                    return;
                }
                return;
            case 9:
                l98 l98Var2 = (l98) this.c;
                String str = (String) this.d;
                boolean z13 = this.b;
                r3d r3dVar = (r3d) ((TLObject) this.e);
                enc encVar = r3dVar.secure_settings;
                u98 u98Var3 = l98Var2.e;
                if (encVar != null) {
                    u98Var3.g1 = encVar.secure_secret;
                    u98Var3.f1 = encVar.secure_secret_id;
                    umc umcVar = encVar.secure_algo;
                    if (umcVar instanceof wmc) {
                        bArr = ((wmc) umcVar).salt;
                        u98Var3.i1 = Utilities.t(bArr, nm.k1(str), bArr);
                    } else if (umcVar instanceof vmc) {
                        vmc vmcVar = (vmc) umcVar;
                        byte[] bArr11 = vmcVar.salt;
                        u98Var3.i1 = Utilities.m(nm.k1(str), vmcVar.salt);
                        bArr2 = bArr11;
                        nm.h3(new ki7(l98Var2, r3dVar, z13, bArr2, (byte) 7));
                        return;
                    } else if (umcVar instanceof xmc) {
                        nm.h3(new su7(l98Var2, (byte) 17));
                        return;
                    } else {
                        bArr = new byte[0];
                    }
                } else {
                    umc umcVar2 = u98Var3.N.new_secure_algo;
                    if (umcVar2 instanceof vmc) {
                        vmc vmcVar2 = (vmc) umcVar2;
                        byte[] bArr12 = vmcVar2.salt;
                        u98Var3.i1 = Utilities.m(nm.k1(str), vmcVar2.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    u98Var3.g1 = null;
                    u98Var3.f1 = 0L;
                }
                bArr2 = bArr;
                nm.h3(new ki7(l98Var2, r3dVar, z13, bArr2, (byte) 7));
                return;
            case 10:
                m mVar = (m) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                boolean z14 = this.b;
                mVar.getClass();
                if (tL_error2 == null) {
                    p3d p3dVar2 = (p3d) tLObject4;
                    mVar.e0 = p3dVar2;
                    TwoStepVerificationActivity.n0(p3dVar2);
                    mVar.O0(z14);
                    return;
                }
                return;
            case 11:
                fe8 fe8Var = (fe8) this.c;
                id9 id9Var = (id9) this.e;
                boolean z15 = this.b;
                bf8 bf8Var = fe8Var.a;
                qk.X(bf8Var.g2, bf8Var.f1, 1, new xw1(fe8Var, z15, id9Var, (View) this.d));
                return;
            case 12:
                e eVar = (e) this.d;
                boolean z16 = this.b;
                jq9 jq9Var = (jq9) this.e;
                String trim = ((EditTextBoldCursor) this.c).getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    zq9.k(eVar, z16, new ed8(jq9Var, trim, (byte) 27));
                    return;
                }
                return;
            case 13:
                ox9 ox9Var = (ox9) this.c;
                iw9 iw9Var = (iw9) this.d;
                boolean z17 = this.b;
                lx9 lx9Var = (lx9) this.e;
                long nanoTime = System.nanoTime();
                try {
                    iw9Var.g();
                    long h = iw9Var.h();
                    ox9Var.o.b("active output finalized: size=" + iw9Var.a.length() + ", durationMs=" + h + ", elapsedMs=" + ox9.i(nanoTime));
                    ox9Var.k();
                    long j2 = (long) ox9Var.t;
                    if (h > j2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z17 && !z4) {
                        ox9Var.d(lx9Var, iw9Var.a, h, true);
                    } else {
                        File file = iw9Var.a;
                        long min = Math.min(j2, h);
                        if (z4) {
                            i6 = 1;
                        } else {
                            i6 = 2;
                        }
                        ox9Var.D(file, iw9Var, 0L, min, z17, i6);
                        owh.c(file);
                    }
                    return;
                } catch (Exception e) {
                    ox9Var.i.post(new bx9(ox9Var, e, (byte) 2));
                    return;
                }
            case 14:
                sfa sfaVar = (sfa) this.c;
                ufa ufaVar = (ufa) this.e;
                boolean z18 = this.b;
                sfaVar.a = vfa.B(((j5) this.d).a).z(ufaVar.c, ufaVar.a, ufaVar.x);
                if (z18 && ufaVar.r) {
                    new File(ufaVar.c).delete();
                }
                sfaVar.c.countDown();
                return;
            case 15:
                lia liaVar = (lia) this.c;
                t13 t13Var = (t13) this.d;
                m84 m84Var = (m84) this.e;
                boolean z19 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                liaVar.b.e(t13Var, m84Var.a, z19);
                return;
            case 16:
                TLObject tLObject5 = (TLObject) this.e;
                boolean z20 = this.b;
                ze zeVar = (ze) this.d;
                tcb tcbVar = ((icb) this.c).a;
                if (tLObject5 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject5;
                    sy6.e0(b6f.w0).N1(tL_messages_stickerSet, true);
                    if (z20) {
                        sy6.e0(b6f.w0).j2(null, tLObject5, 0, null, false, false);
                    } else {
                        tcbVar.L1 = tL_messages_stickerSet;
                        tcbVar.H0();
                        tcbVar.P0();
                    }
                }
                zeVar.dismiss();
                return;
            case 17:
                kgb kgbVar = (kgb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z21 = this.b;
                Runnable runnable = (Runnable) this.e;
                kgbVar.getClass();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(kgbVar.Z0);
                    if (z21) {
                        compressFormat = Bitmap.CompressFormat.WEBP;
                    } else {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    }
                    bitmap.compress(compressFormat, 90, fileOutputStream);
                } catch (Exception e2) {
                    tg4.g(e2, false);
                    if (z21) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(kgbVar.Z0));
                        } catch (Exception e3) {
                            tg4.g(e3, false);
                        }
                    }
                }
                bitmap.recycle();
                nm.h3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                zie zieVar = (zie) this.d;
                boolean z23 = this.b;
                b1 b1Var = (b1) this.e;
                try {
                    aje.d0 = aje.cm.get(aje.a5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        aje.e0 = str2;
                        String absolutePath = wsf.d(str2).getAbsolutePath();
                        try {
                            String str3 = zieVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(zieVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        zieVar.c = absolutePath;
                        Uri parse = Uri.parse(aje.e0);
                        zieVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i13 = 0; i13 < split.length; i13++) {
                                if ("blur".equals(split[i13])) {
                                    zieVar.h = true;
                                } else if ("motion".equals(split[i13])) {
                                    zieVar.n = true;
                                }
                            }
                        }
                        Utilities.A(parse.getQueryParameter("intensity"));
                        zieVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                zieVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && nm.U1(queryParameter2.charAt(6))) {
                                    zieVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && nm.U1(queryParameter2.charAt(13))) {
                                    zieVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && nm.U1(queryParameter2.charAt(20))) {
                                    zieVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                zieVar.y = Utilities.A(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (zieVar.c != null) {
                                new File(zieVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        zieVar.c = null;
                        aje.e0 = null;
                    }
                    if (!z23 && aje.M == null) {
                        aje.K = zieVar;
                        if (aje.I == aje.J) {
                            objArr = 1;
                        } else {
                            objArr = null;
                        }
                        if (objArr != null) {
                            aje.T = 2000;
                            aje.U = SystemClock.elapsedRealtime();
                            nm.i3(new yt6((byte) 3), 2100L);
                        }
                    }
                    aje.I = zieVar;
                    aje.s1(false, false);
                } catch (Exception e4) {
                    tg4.g(e4, true);
                }
                if (aje.M == null && !aje.Q) {
                    gj7.w1(zieVar.I).P4(zieVar, zieVar.i(false), z23, false);
                }
                b1Var.run();
                return;
            case 19:
                ((q2f) this.c).z0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
        }
    }

    public ki7(icb icbVar, TLObject tLObject, boolean z, ze zeVar) {
        this.a = (byte) 16;
        this.c = icbVar;
        this.e = tLObject;
        this.b = z;
        this.d = zeVar;
    }

    public ki7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public ki7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public ki7(Object obj, TLObject tLObject, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.e = tLObject;
        this.d = obj2;
        this.b = z;
    }

    public ki7(EditTextBoldCursor editTextBoldCursor, boolean z, d8f d8fVar, HashSet hashSet) {
        this.a = (byte) 3;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = d8fVar;
        this.e = hashSet;
    }
}
