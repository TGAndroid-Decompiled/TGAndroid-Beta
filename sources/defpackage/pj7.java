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
public final class pj7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public pj7(xf8 xf8Var, View view, af9 af9Var, boolean z, boolean z2) {
        this.a = (byte) 11;
        this.c = xf8Var;
        this.d = view;
        this.e = af9Var;
        this.b = z;
    }

    @Override
    public final void run() {
        char c;
        int size;
        boolean z;
        boolean z2;
        sp6 sp6Var;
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
                qj7 qj7Var = (qj7) this.c;
                TLObject tLObject = (TLObject) this.e;
                boolean z5 = this.b;
                int i7 = qj7Var.a;
                ArrayList arrayList2 = qj7Var.e;
                if (((int[]) this.d)[0] == qj7Var.f) {
                    qj7Var.c = false;
                    qj7Var.f = -1;
                    if (tLObject instanceof odd) {
                        odd oddVar = (odd) tLObject;
                        mk7.w1(i7).h4(oddVar.chats, false);
                        if (z5) {
                            arrayList2.clear();
                        }
                        arrayList2.addAll(oddVar.chats);
                        if (oddVar instanceof qdd) {
                            size = oddVar.count;
                        } else {
                            size = oddVar.chats.size();
                        }
                        qj7Var.g = size;
                        if (arrayList2.size() >= qj7Var.g) {
                            z = true;
                        } else {
                            z = false;
                        }
                        qj7Var.d = z;
                        c = 1;
                    } else {
                        c = 1;
                        qj7Var.d = true;
                    }
                    ex7 f = ex7.f(i7);
                    Object[] objArr2 = new Object[2];
                    objArr2[0] = Long.valueOf(qj7Var.b);
                    objArr2[c] = qj7Var;
                    f.k(247, objArr2);
                    return;
                }
                return;
            case 1:
                ((cn7) this.c).t1((List) this.d, (List) this.e, this.b);
                return;
            case 2:
                ((dv7) this.c).l0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 3:
                boolean z6 = this.b;
                ubf ubfVar = (ubf) this.d;
                HashSet hashSet = (HashSet) this.e;
                nm.x1((EditTextBoldCursor) this.c);
                if (z6 && ubfVar != null) {
                    ubfVar.a(hashSet);
                    return;
                }
                return;
            case 4:
                ov7 ov7Var = (ov7) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                ao1 ao1Var = (ao1) this.d;
                boolean z7 = this.b;
                if (tLObject2 instanceof fad) {
                    fad fadVar = (fad) tLObject2;
                    ov7Var.d().o4(fadVar.users, false);
                    ov7Var.d().h4(fadVar.chats, false);
                    long n = gj3.n(fadVar.peer);
                    if (n >= 0) {
                        obj = ov7Var.d().b2(Long.valueOf(n));
                    } else {
                        obj = ov7Var.d().O0(Long.valueOf(-n));
                    }
                } else {
                    ov7Var.getClass();
                }
                ao1Var.a(obj, Boolean.valueOf(z7));
                return;
            case 5:
                dz7 dz7Var = (dz7) this.c;
                sp6 sp6Var2 = (sp6) this.d;
                boolean z8 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = dz7Var.b;
                sp6 sp6Var3 = dz7Var.c;
                sp6 sp6Var4 = dz7Var.f;
                int i8 = dz7Var.M;
                dz7Var.getAccountInstance().d();
                Integer num5 = 0;
                int i9 = 0;
                while (i9 < sp6Var2.m()) {
                    long j = sp6Var2.j(i9);
                    SparseArray sparseArray = (SparseArray) sp6Var3.f(j);
                    if (sparseArray == null) {
                        sp6Var = sp6Var2;
                        z3 = z8;
                        num = num5;
                        i = i9;
                    } else {
                        ArrayList arrayList5 = (ArrayList) sp6Var2.f(j);
                        int i10 = 0;
                        for (int size2 = arrayList5.size(); i10 < size2; size2 = i3) {
                            sp6 sp6Var5 = sp6Var2;
                            int intValue = ((Integer) arrayList5.get(i10)).intValue();
                            boolean z9 = z8;
                            dc7 dc7Var = (dc7) sparseArray.get(intValue);
                            Integer num6 = num5;
                            if (dc7Var == null || dc7Var.J || (z9 && !dc7Var.I)) {
                                i2 = i9;
                                arrayList = arrayList5;
                                i3 = size2;
                            } else {
                                i2 = i9;
                                long E0 = dc7.E0(dc7Var.k);
                                Integer num7 = (Integer) sp6Var4.f(E0);
                                if (num7 == null) {
                                    num2 = num6;
                                } else {
                                    num2 = num7;
                                }
                                int intValue2 = num2.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList5;
                                    dz7Var.e.l(E0);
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
                                    if (!dz7Var.getMessagesController().r2(E0)) {
                                        boolean z22 = dz7Var.getMessagesController().z2(E0);
                                        int i11 = dz7Var.M;
                                        if (z22) {
                                            if (num10.intValue() > 0) {
                                                i4 = 1;
                                            } else {
                                                i4 = 0;
                                            }
                                            int i12 = i11 - i4;
                                            dz7Var.M = i12;
                                            if (num4.intValue() > 0) {
                                                i5 = 1;
                                            } else {
                                                i5 = 0;
                                            }
                                            dz7Var.M = i12 + i5;
                                        } else {
                                            int intValue3 = i11 - num10.intValue();
                                            dz7Var.M = intValue3;
                                            dz7Var.M = num4.intValue() + intValue3;
                                        }
                                    }
                                    sp6Var4.k(E0, num4);
                                }
                                if (num4.intValue() == 0) {
                                    sp6Var4.l(E0);
                                    dz7Var.r.l(E0);
                                }
                                sparseArray.remove(intValue);
                                arrayList4.remove(dc7Var);
                                dz7Var.a.remove(dc7Var);
                                if (dz7.y(dc7Var)) {
                                    dz7Var.N--;
                                }
                                arrayList3.add(dc7Var);
                            }
                            i10++;
                            num5 = num6;
                            i9 = i2;
                            sp6Var2 = sp6Var5;
                            z8 = z9;
                            arrayList5 = arrayList;
                        }
                        sp6Var = sp6Var2;
                        z3 = z8;
                        num = num5;
                        i = i9;
                        if (sparseArray.size() == 0) {
                            sp6Var3.l(j);
                        }
                    }
                    i9 = i + 1;
                    num5 = num;
                    sp6Var2 = sp6Var;
                    z8 = z3;
                }
                if (!arrayList3.isEmpty()) {
                    nm.h3(new ty7(dz7Var, arrayList3, (byte) 1));
                }
                if (i8 != dz7Var.M) {
                    if (!dz7Var.O) {
                        arrayList4.clear();
                        dz7Var.Z(dz7Var.O);
                    } else {
                        if (dz7Var.P > dz7Var.getConnectionsManager().getCurrentTime()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        dz7Var.Q(z2);
                    }
                    nm.h3(new xy7(dz7Var, sp6Var4.m(), (byte) 1));
                }
                dz7Var.O = false;
                if (dz7Var.V) {
                    dz7Var.S(dz7Var.t());
                    return;
                }
                return;
            case 6:
                a88 a88Var = (a88) this.c;
                boolean z10 = this.b;
                a88Var.f.f(new y78(a88Var, (cz) this.d, (byte) 0));
                a88Var.f.f(new y78(a88Var, (cz) this.e, (byte) 0));
                a88Var.E = z10;
                return;
            case 7:
                db8 db8Var = (db8) this.c;
                boolean z11 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                mb8 mb8Var = db8Var.e;
                mb8Var.h1 = ((l6d) this.d).email;
                if (z11) {
                    mb8Var.i1 = mb8Var.T0;
                }
                byte[] bArr5 = mb8Var.g1;
                byte[] bArr6 = mb8Var.i1;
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
                if (mb8.a1(bArr3, Long.valueOf(mb8Var.f1)) && bArr4.length != 0 && mb8Var.f1 != 0) {
                    if (mb8Var.c == 0) {
                        ConnectionsManager.getInstance(mb8.G0(mb8Var)).sendRequest(new TLMethod<>(), new ab8(db8Var, (byte) 1));
                        return;
                    } else {
                        db8Var.a();
                        return;
                    }
                } else if (z11) {
                    t9f.h(mb8.F0(mb8Var)).t();
                    mb8Var.R0 = (byte) 0;
                    mb8Var.d2();
                    return;
                } else {
                    r5d r5dVar = mb8Var.H;
                    if (r5dVar != null) {
                        r5dVar.values.clear();
                        mb8Var.H.errors.clear();
                    }
                    byte[] bArr10 = mb8Var.g1;
                    if (bArr10 != null && bArr10.length != 0) {
                        db8Var.b();
                        return;
                    } else {
                        Utilities.e.b(new s28(db8Var, db8Var.b, db8Var.d, (byte) 6));
                        return;
                    }
                }
            case 8:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z12 = this.b;
                mb8 mb8Var2 = ((db8) this.c).e;
                if (tL_error == null) {
                    j6d j6dVar = (j6d) tLObject3;
                    mb8Var2.N = j6dVar;
                    TwoStepVerificationActivity.n0(j6dVar);
                    mb8Var2.M1(z12);
                    return;
                }
                return;
            case 9:
                db8 db8Var2 = (db8) this.c;
                String str = (String) this.d;
                boolean z13 = this.b;
                l6d l6dVar = (l6d) ((TLObject) this.e);
                wpc wpcVar = l6dVar.secure_settings;
                mb8 mb8Var3 = db8Var2.e;
                if (wpcVar != null) {
                    mb8Var3.g1 = wpcVar.secure_secret;
                    mb8Var3.f1 = wpcVar.secure_secret_id;
                    mpc mpcVar = wpcVar.secure_algo;
                    if (mpcVar instanceof opc) {
                        bArr = ((opc) mpcVar).salt;
                        mb8Var3.i1 = Utilities.t(bArr, nm.k1(str), bArr);
                    } else if (mpcVar instanceof npc) {
                        npc npcVar = (npc) mpcVar;
                        byte[] bArr11 = npcVar.salt;
                        mb8Var3.i1 = Utilities.m(nm.k1(str), npcVar.salt);
                        bArr2 = bArr11;
                        nm.h3(new pj7(db8Var2, l6dVar, z13, bArr2, (byte) 7));
                        return;
                    } else if (mpcVar instanceof ppc) {
                        nm.h3(new kv7(db8Var2, (byte) 19));
                        return;
                    } else {
                        bArr = new byte[0];
                    }
                } else {
                    mpc mpcVar2 = mb8Var3.N.new_secure_algo;
                    if (mpcVar2 instanceof npc) {
                        npc npcVar2 = (npc) mpcVar2;
                        byte[] bArr12 = npcVar2.salt;
                        mb8Var3.i1 = Utilities.m(nm.k1(str), npcVar2.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    mb8Var3.g1 = null;
                    mb8Var3.f1 = 0L;
                }
                bArr2 = bArr;
                nm.h3(new pj7(db8Var2, l6dVar, z13, bArr2, (byte) 7));
                return;
            case 10:
                m mVar = (m) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                boolean z14 = this.b;
                mVar.getClass();
                if (tL_error2 == null) {
                    j6d j6dVar2 = (j6d) tLObject4;
                    mVar.e0 = j6dVar2;
                    TwoStepVerificationActivity.n0(j6dVar2);
                    mVar.O0(z14);
                    return;
                }
                return;
            case 11:
                xf8 xf8Var = (xf8) this.c;
                af9 af9Var = (af9) this.e;
                boolean z15 = this.b;
                tg8 tg8Var = xf8Var.a;
                qk.X(tg8Var.g2, tg8Var.f1, 1, new xw1(xf8Var, z15, af9Var, (View) this.d));
                return;
            case 12:
                e eVar = (e) this.d;
                boolean z16 = this.b;
                cs9 cs9Var = (cs9) this.e;
                String trim = ((EditTextBoldCursor) this.c).getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    ss9.k(eVar, z16, new ve8(cs9Var, trim, (byte) 28));
                    return;
                }
                return;
            case 13:
                iz9 iz9Var = (iz9) this.c;
                cy9 cy9Var = (cy9) this.d;
                boolean z17 = this.b;
                fz9 fz9Var = (fz9) this.e;
                long nanoTime = System.nanoTime();
                try {
                    cy9Var.g();
                    long h = cy9Var.h();
                    iz9Var.o.b("active output finalized: size=" + cy9Var.a.length() + ", durationMs=" + h + ", elapsedMs=" + iz9.i(nanoTime));
                    iz9Var.k();
                    long j2 = (long) iz9Var.t;
                    if (h > j2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z17 && !z4) {
                        iz9Var.d(fz9Var, cy9Var.a, h, true);
                    } else {
                        File file = cy9Var.a;
                        long min = Math.min(j2, h);
                        if (z4) {
                            i6 = 1;
                        } else {
                            i6 = 2;
                        }
                        iz9Var.D(file, cy9Var, 0L, min, z17, i6);
                        g0i.c(file);
                    }
                    return;
                } catch (Exception e) {
                    iz9Var.i.post(new vy9(iz9Var, e, (byte) 2));
                    return;
                }
            case 14:
                lha lhaVar = (lha) this.c;
                nha nhaVar = (nha) this.e;
                boolean z18 = this.b;
                lhaVar.a = oha.B(((j5) this.d).a).z(nhaVar.c, nhaVar.a, nhaVar.x);
                if (z18 && nhaVar.r) {
                    new File(nhaVar.c).delete();
                }
                lhaVar.c.countDown();
                return;
            case 15:
                fka fkaVar = (fka) this.c;
                u13 u13Var = (u13) this.d;
                n84 n84Var = (n84) this.e;
                boolean z19 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                fkaVar.b.e(u13Var, n84Var.a, z19);
                return;
            case 16:
                TLObject tLObject5 = (TLObject) this.e;
                boolean z20 = this.b;
                ze zeVar = (ze) this.d;
                meb mebVar = ((beb) this.c).a;
                if (tLObject5 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject5;
                    zz6.e0(t9f.w0).N1(tL_messages_stickerSet, true);
                    if (z20) {
                        zz6.e0(t9f.w0).j2(null, tLObject5, 0, null, false, false);
                    } else {
                        mebVar.L1 = tL_messages_stickerSet;
                        mebVar.H0();
                        mebVar.P0();
                    }
                }
                zeVar.dismiss();
                return;
            case 17:
                fib fibVar = (fib) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z21 = this.b;
                Runnable runnable = (Runnable) this.e;
                fibVar.getClass();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(fibVar.Z0);
                    if (z21) {
                        compressFormat = Bitmap.CompressFormat.WEBP;
                    } else {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    }
                    bitmap.compress(compressFormat, 90, fileOutputStream);
                } catch (Exception e2) {
                    ug4.g(e2, false);
                    if (z21) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(fibVar.Z0));
                        } catch (Exception e3) {
                            ug4.g(e3, false);
                        }
                    }
                }
                bitmap.recycle();
                nm.h3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                xle xleVar = (xle) this.d;
                boolean z23 = this.b;
                b1 b1Var = (b1) this.e;
                try {
                    yle.d0 = yle.cm.get(yle.a5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        yle.e0 = str2;
                        String absolutePath = qwf.d(str2).getAbsolutePath();
                        try {
                            String str3 = xleVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(xleVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        xleVar.c = absolutePath;
                        Uri parse = Uri.parse(yle.e0);
                        xleVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i13 = 0; i13 < split.length; i13++) {
                                if ("blur".equals(split[i13])) {
                                    xleVar.h = true;
                                } else if ("motion".equals(split[i13])) {
                                    xleVar.n = true;
                                }
                            }
                        }
                        Utilities.A(parse.getQueryParameter("intensity"));
                        xleVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                xleVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && nm.U1(queryParameter2.charAt(6))) {
                                    xleVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && nm.U1(queryParameter2.charAt(13))) {
                                    xleVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && nm.U1(queryParameter2.charAt(20))) {
                                    xleVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                xleVar.y = Utilities.A(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (xleVar.c != null) {
                                new File(xleVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        xleVar.c = null;
                        yle.e0 = null;
                    }
                    if (!z23 && yle.M == null) {
                        yle.K = xleVar;
                        if (yle.I == yle.J) {
                            objArr = 1;
                        } else {
                            objArr = null;
                        }
                        if (objArr != null) {
                            yle.T = 2000;
                            yle.U = SystemClock.elapsedRealtime();
                            nm.i3(new ln6((byte) 7), 2100L);
                        }
                    }
                    yle.I = xleVar;
                    yle.s1(false, false);
                } catch (Exception e4) {
                    ug4.g(e4, true);
                }
                if (yle.M == null && !yle.Q) {
                    mk7.w1(xleVar.I).N4(xleVar, xleVar.i(false), z23, false);
                }
                b1Var.run();
                return;
            case 19:
                ((i6f) this.c).z0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
        }
    }

    public pj7(beb bebVar, TLObject tLObject, boolean z, ze zeVar) {
        this.a = (byte) 16;
        this.c = bebVar;
        this.e = tLObject;
        this.b = z;
        this.d = zeVar;
    }

    public pj7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public pj7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public pj7(Object obj, TLObject tLObject, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.e = tLObject;
        this.d = obj2;
        this.b = z;
    }

    public pj7(EditTextBoldCursor editTextBoldCursor, boolean z, ubf ubfVar, HashSet hashSet) {
        this.a = (byte) 3;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = ubfVar;
        this.e = hashSet;
    }
}
