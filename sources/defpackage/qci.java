package defpackage;

import android.graphics.RectF;
import android.net.Uri;
import android.text.style.CharacterStyle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.ShortBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
public final class qci implements tx2, Continuation, q9f, ocg, u61, l48, yk5, oqf, ac2, f50, l23, ofa {
    public static qci b;
    public final byte a;
    public static final qci c = new qci((byte) 1);
    public static final qci d = new qci((byte) 2);
    public static final qci e = new qci((byte) 3);
    public static final qci f = new qci((byte) 4);
    public static final qci h = new qci((byte) 5);
    public static final qci n = new qci((byte) 6);
    public static final qci r = new qci((byte) 7);
    public static final qci s = new qci((byte) 8);
    public static final qci w = new qci((byte) 9);
    public static final qci x = new qci((byte) 10);
    public static final qci y = new qci((byte) 11);
    public static final qci H = new qci((byte) 12);
    public static final qci I = new qci((byte) 13);

    public qci(byte b2) {
        this.a = b2;
    }

    public static synchronized void l() {
        synchronized (qci.class) {
            if (b == null) {
                b = new qci((byte) 0);
            }
        }
    }

    @Override
    public final boolean B0(long j) {
        return false;
    }

    @Override
    public final boolean F1(pn pnVar) {
        return false;
    }

    @Override
    public final void G0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        switch (this.a) {
            case 24:
                shortBuffer2.put(shortBuffer);
                return;
            default:
                if (i2 != 1 && i2 != 2) {
                    qf6.j("Output must be 2 or 1 channels");
                    return;
                }
                int min = Math.min(shortBuffer.remaining() / i, shortBuffer2.remaining() / i2);
                for (int i3 = 0; i3 < min; i3++) {
                    short s2 = shortBuffer.get();
                    short s3 = shortBuffer.get();
                    shortBuffer.position(shortBuffer.position() + 4);
                    if (i2 == 2) {
                        shortBuffer2.put(s2);
                        shortBuffer2.put(s3);
                    } else if (i2 == 1) {
                        shortBuffer2.put(rfi.h(s2, s3));
                    }
                }
                return;
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final boolean H1(hc2 hc2Var, s8d s8dVar) {
        return false;
    }

    @Override
    public final kqf I(ti2 ti2Var, m23 m23Var) {
        return loa.a(this, ti2Var, m23Var);
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final mj8 L1() {
        return null;
    }

    @Override
    public final int M() {
        return 0;
    }

    @Override
    public final boolean N1(long j) {
        return false;
    }

    @Override
    public final int O(hc2 hc2Var) {
        return 0;
    }

    @Override
    public final boolean Q0(hc2 hc2Var, p1d p1dVar) {
        return false;
    }

    @Override
    public final fv1 R() {
        return null;
    }

    @Override
    public final boolean R1(z77 z77Var) {
        return true;
    }

    @Override
    public final String S0(hc2 hc2Var) {
        return null;
    }

    @Override
    public final boolean U(hc2 hc2Var, toc tocVar) {
        return false;
    }

    @Override
    public final boolean U1(hc2 hc2Var) {
        return false;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final CharacterStyle Y(hc2 hc2Var) {
        return null;
    }

    @Override
    public final l48 a(uk5 uk5Var, qk5 qk5Var) {
        return new xk5(uk5Var, qk5Var);
    }

    @Override
    public final Object apply(Object obj) {
        switch (this.a) {
            case 11:
                return (byte[]) obj;
            default:
                return (byte[]) obj;
        }
    }

    @Override
    public final byte[] b(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final xea d(hsi hsiVar, JSONObject jSONObject) {
        d50 d50Var;
        long currentTimeMillis;
        jSONObject.optInt("settings_version", 0);
        int optInt = jSONObject.optInt("cache_duration", 3600);
        double optDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double optDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int optInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        if (jSONObject.has("session")) {
            d50Var = new d50(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8));
        } else {
            d50Var = new d50(new JSONObject().optInt("max_custom_exception_events", 8));
        }
        d50 d50Var2 = d50Var;
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        g20 g20Var = new g20(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false));
        long j = optInt;
        if (jSONObject.has("expires_at")) {
            currentTimeMillis = jSONObject.optLong("expires_at");
        } else {
            currentTimeMillis = (j * 1000) + System.currentTimeMillis();
        }
        return new xea(currentTimeMillis, d50Var2, g20Var, optDouble, optDouble2, optInt2);
    }

    @Override
    public final boolean d2(int i) {
        return false;
    }

    public final boolean e(int i) {
        if (4 > i && !Log.isLoggable("FirebaseCrashlytics", i)) {
            return false;
        }
        return true;
    }

    @Override
    public final l48 f() {
        return new xk5(uk5.o, null);
    }

    public final void g(String str) {
        if (e(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override
    public final boolean g1(hc2 hc2Var, p1d p1dVar, boolean z) {
        return false;
    }

    @Override
    public final boolean g2(hc2 hc2Var, z77 z77Var) {
        return false;
    }

    public final void h(String str) {
        if (e(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    @Override
    public final boolean h1() {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final boolean i1(z77 z77Var) {
        return vp1.a(z77Var);
    }

    public final void j(String str, Exception exc) {
        if (e(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    @Override
    public final boolean j0(hc2 hc2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j1(hc2 hc2Var, int i) {
        return false;
    }

    @Override
    public final bte j2() {
        return null;
    }

    @Override
    public final Object k(Uri uri, x73 x73Var) {
        return Long.valueOf(pjf.a0(new BufferedReader(new InputStreamReader(x73Var)).readLine()));
    }

    @Override
    public final boolean q0(hc2 hc2Var, wjc wjcVar) {
        return false;
    }

    @Override
    public final void s1(hc2 hc2Var, tcd tcdVar, String str, boolean z) {
        j4h.u(hc2Var.getContext(), str);
    }

    @Override
    public final boolean t1(hc2 hc2Var, iqb iqbVar) {
        return false;
    }

    @Override
    public final Object then(Task task) {
        op opVar = fd4.r;
        return null;
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final int v1(int i, int i2, int i3) {
        switch (this.a) {
            case 24:
                return i;
            default:
                return (i / i2) * i3;
        }
    }

    @Override
    public final boolean w0(hc2 hc2Var) {
        return false;
    }

    @Override
    public final il0 x(String str, ug0 ug0Var, EnumMap enumMap) {
        Charset charset;
        int i;
        int i2;
        Charset charset2;
        int i3;
        boolean z;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        hl0 hl0Var;
        boolean z2;
        int i9;
        hl0 b2;
        int i10;
        int i11;
        int i12;
        int i13;
        byte b3;
        int i14;
        boolean z3;
        int length;
        lpa lpaVar;
        q44 q44Var = q44.b;
        il0 il0Var = null;
        if (enumMap.containsKey(q44Var)) {
            charset = Charset.forName(enumMap.get(q44Var).toString());
        } else {
            charset = null;
        }
        q44 q44Var2 = q44.a;
        if (enumMap.containsKey(q44Var2)) {
            i = Integer.parseInt(enumMap.get(q44Var2).toString());
        } else {
            i = 33;
        }
        q44 q44Var3 = q44.n;
        byte b4 = 0;
        if (enumMap.containsKey(q44Var3)) {
            i2 = Integer.parseInt(enumMap.get(q44Var3).toString());
        } else {
            i2 = 0;
        }
        if (ug0Var == ug0.a) {
            if (charset != null) {
                charset2 = charset;
            } else {
                charset2 = StandardCharsets.ISO_8859_1;
            }
            byte[] bytes = str.getBytes(charset2);
            h3b h3bVar = h3b.f;
            int i15 = 4;
            int i16 = 2;
            byte b5 = 46;
            int i17 = 3;
            if (charset != null) {
                gl1 a = gl1.a(charset);
                if (a != null) {
                    int i18 = a.a[0];
                    y0f y0fVar = h3bVar.e(4, 0).b;
                    if (i18 < 0) {
                        y0fVar.getClass();
                        lpaVar = new lpa(y0fVar, 0, 3);
                        length = 3;
                    } else if (i18 <= 999999) {
                        byte[] bytes2 = Integer.toString(i18).getBytes(StandardCharsets.ISO_8859_1);
                        int length2 = bytes2.length;
                        y0fVar.getClass();
                        lpa lpaVar2 = new lpa(y0fVar, length2, 3);
                        int length3 = bytes2.length;
                        int i19 = 0;
                        while (i19 < length3) {
                            i19++;
                            lpaVar2 = new lpa(lpaVar2, bytes2[i19] - 46, 4);
                        }
                        length = (bytes2.length << 2) + 3;
                        lpaVar = lpaVar2;
                    } else {
                        qf6.j("ECI code must be between 0 and 999999");
                        return null;
                    }
                    h3bVar = new h3b(lpaVar, h3bVar.a, 0, h3bVar.d + length);
                } else {
                    qf6.i(charset, "No ECI code for character set ");
                    return null;
                }
            }
            List<h3b> singletonList = Collections.singletonList(h3bVar);
            int i20 = 0;
            while (true) {
                boolean z4 = true;
                i3 = 32;
                if (i20 >= bytes.length) {
                    break;
                }
                int i21 = i20 + 1;
                il0 il0Var2 = il0Var;
                if (i21 < bytes.length) {
                    b3 = bytes[i21];
                } else {
                    b3 = b4;
                }
                byte b6 = bytes[i20];
                if (b6 != 13) {
                    if (b6 != 44) {
                        if (b6 != b5) {
                            if (b6 == 58 && b3 == 32) {
                                i14 = 5;
                            }
                            i14 = 0;
                        } else {
                            if (b3 == 32) {
                                i14 = 3;
                            }
                            i14 = 0;
                        }
                    } else {
                        if (b3 == 32) {
                            i14 = i15;
                        }
                        i14 = 0;
                    }
                } else {
                    if (b3 == 10) {
                        i14 = i16;
                    }
                    i14 = 0;
                }
                if (i14 > 0) {
                    LinkedList linkedList = new LinkedList();
                    for (h3b h3bVar2 : singletonList) {
                        h3b b7 = h3bVar2.b(i20);
                        linkedList.add(b7.d(i15, i14));
                        if (h3bVar2.a != i15) {
                            linkedList.add(b7.e(i15, i14));
                        }
                        if (i14 == 3 || i14 == i15) {
                            linkedList.add(b7.d(i16, 16 - i14).d(i16, 1));
                        }
                        if (h3bVar2.c > 0) {
                            linkedList.add(h3bVar2.a(i20).a(i21));
                        }
                    }
                    singletonList = mj5.a(linkedList);
                    i20 = i21;
                } else {
                    LinkedList linkedList2 = new LinkedList();
                    for (h3b h3bVar3 : singletonList) {
                        char c2 = (char) (bytes[i20] & 255);
                        int[][] iArr = mj5.c;
                        int i22 = h3bVar3.a;
                        if (iArr[i22][c2] > 0) {
                            z3 = z4;
                        } else {
                            z3 = false;
                        }
                        il0 il0Var3 = il0Var2;
                        int i23 = 0;
                        while (i23 <= i15) {
                            boolean z5 = z4;
                            int i24 = iArr[i23][c2];
                            h3b h3bVar4 = il0Var3;
                            if (i24 > 0) {
                                if (il0Var3 == null) {
                                    h3bVar4 = h3bVar3.b(i20);
                                }
                                h3b h3bVar5 = h3bVar4;
                                if (!z3 || i23 == i22 || i23 == i16) {
                                    linkedList2.add(h3bVar5.d(i23, i24));
                                }
                                if (!z3 && mj5.d[i22][i23] >= 0) {
                                    linkedList2.add(h3bVar5.e(i23, i24));
                                }
                                il0Var3 = h3bVar5;
                            }
                            i23++;
                            z4 = z5;
                            i15 = 4;
                            i16 = 2;
                            il0Var3 = il0Var3;
                        }
                        boolean z6 = z4;
                        if (h3bVar3.c > 0 || iArr[i22][c2] == 0) {
                            linkedList2.add(h3bVar3.a(i20));
                        }
                        z4 = z6;
                        i15 = 4;
                        i16 = 2;
                    }
                    singletonList = mj5.a(linkedList2);
                }
                i20++;
                i15 = 4;
                b4 = 0;
                i16 = 2;
                b5 = 46;
                il0Var = il0Var2;
            }
            il0 il0Var4 = il0Var;
            h3b h3bVar6 = (h3b) Collections.min(singletonList, new ey6((byte) 9));
            h3bVar6.getClass();
            ArrayList arrayList = new ArrayList();
            for (y0f y0fVar2 = h3bVar6.b(bytes.length).b; y0fVar2 != null; y0fVar2 = y0fVar2.a) {
                arrayList.add(y0fVar2);
            }
            hl0 hl0Var2 = new hl0();
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((y0f) arrayList.get(size)).a(hl0Var2, bytes);
            }
            int i25 = hl0Var2.b;
            int i26 = 11;
            int f2 = dd8.f(i25, i, 100, 11);
            int i27 = i25 + f2;
            int[] iArr2 = omg.a;
            if (i2 != 0) {
                if (i2 < 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i9 = Math.abs(i2);
                if (z2) {
                    i3 = 4;
                }
                if (i9 <= i3) {
                    if (z2) {
                        i13 = 88;
                    } else {
                        i13 = 112;
                    }
                    i6 = (i13 + (i9 << 4)) * i9;
                    i8 = iArr2[i9];
                    int i28 = i6 - (i6 % i8);
                    hl0Var = omg.c(hl0Var2, i8);
                    int i29 = hl0Var.b;
                    if (f2 + i29 <= i28) {
                        if (z2 && i29 > (i8 << 6)) {
                            qf6.j("Data to large for user specified layer");
                            return il0Var4;
                        }
                    } else {
                        qf6.j("Data to large for user specified layer");
                        return il0Var4;
                    }
                } else {
                    qf6.j(of4.q(i2, "Illegal value ", " for layers"));
                    return il0Var4;
                }
            } else {
                hl0 hl0Var3 = il0Var4;
                int i30 = 0;
                int i31 = 0;
                while (i30 <= 32) {
                    if (i30 <= i17) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i4 = i30 + 1;
                        i5 = 88;
                    } else {
                        i4 = i30;
                        i5 = 112;
                    }
                    i6 = (i5 + (i4 << 4)) * i4;
                    if (i27 > i6) {
                        i7 = i31;
                    } else {
                        if (hl0Var3 != 0 && i31 == iArr2[i4]) {
                            i7 = i31;
                            hl0Var3 = hl0Var3;
                        } else {
                            i7 = iArr2[i4];
                            hl0Var3 = omg.c(hl0Var2, i7);
                        }
                        int i32 = i6 - (i6 % i7);
                        if ((!z || hl0Var3.b <= (i7 << 6)) && hl0Var3.b + f2 <= i32) {
                            i8 = i7;
                            hl0Var = hl0Var3;
                            z2 = z;
                            i9 = i4;
                        }
                    }
                    i30++;
                    i31 = i7;
                    i17 = 3;
                    hl0Var3 = hl0Var3;
                }
                qf6.j("Data too large for an Aztec code");
                return il0Var4;
            }
            hl0 b8 = omg.b(hl0Var, i6, i8);
            int i33 = hl0Var.b / i8;
            hl0 hl0Var4 = new hl0();
            if (z2) {
                hl0Var4.b(i9 - 1, 2);
                hl0Var4.b(i33 - 1, 6);
                b2 = omg.b(hl0Var4, 28, 4);
            } else {
                hl0Var4.b(i9 - 1, 5);
                hl0Var4.b(i33 - 1, 11);
                b2 = omg.b(hl0Var4, 40, 4);
                i26 = 14;
            }
            int i34 = i26 + (i9 << 2);
            int[] iArr3 = new int[i34];
            if (z2) {
                for (int i35 = 0; i35 < i34; i35++) {
                    iArr3[i35] = i35;
                }
                i10 = i34;
            } else {
                int i36 = i34 / 2;
                i10 = i34 + 1 + (((i36 - 1) / 15) << 1);
                int i37 = i10 / 2;
                for (int i38 = 0; i38 < i36; i38++) {
                    iArr3[(i36 - i38) - 1] = (i37 - i11) - 1;
                    iArr3[i36 + i38] = (i38 / 15) + i38 + i37 + 1;
                }
            }
            il0 il0Var5 = new il0(i10, i10);
            int i39 = 0;
            for (int i40 = 0; i40 < i9; i40++) {
                int i41 = 2;
                int i42 = (i9 - i40) << 2;
                if (z2) {
                    i12 = 9;
                } else {
                    i12 = 12;
                }
                int i43 = i42 + i12;
                int i44 = 0;
                while (i44 < i43) {
                    int i45 = i44 << 1;
                    int i46 = 0;
                    while (i46 < i41) {
                        if (b8.d(i39 + i45 + i46)) {
                            int i47 = i40 << 1;
                            il0Var5.d(iArr3[i47 + i46], iArr3[i47 + i44]);
                        }
                        if (b8.d((i43 << 1) + i39 + i45 + i46)) {
                            int i48 = i40 << 1;
                            il0Var5.d(iArr3[i48 + i44], iArr3[((i34 - 1) - i48) - i46]);
                        }
                        if (b8.d((i43 << 2) + i39 + i45 + i46)) {
                            int i49 = (i34 - 1) - (i40 << 1);
                            il0Var5.d(iArr3[i49 - i46], iArr3[i49 - i44]);
                        }
                        if (b8.d((i43 * 6) + i39 + i45 + i46)) {
                            int i50 = i40 << 1;
                            il0Var5.d(iArr3[((i34 - 1) - i50) - i44], iArr3[i50 + i46]);
                        }
                        i46++;
                        i41 = 2;
                    }
                    i44++;
                    i41 = 2;
                }
                i39 += i43 << 3;
            }
            int i51 = i10 / 2;
            int i52 = 0;
            if (z2) {
                while (i52 < 7) {
                    int i53 = (i51 - 3) + i52;
                    if (b2.d(i52)) {
                        il0Var5.d(i53, i51 - 5);
                    }
                    if (b2.d(i52 + 7)) {
                        il0Var5.d(i51 + 5, i53);
                    }
                    if (b2.d(20 - i52)) {
                        il0Var5.d(i53, i51 + 5);
                    }
                    if (b2.d(27 - i52)) {
                        il0Var5.d(i51 - 5, i53);
                    }
                    i52++;
                }
            } else {
                while (i52 < 10) {
                    int i54 = (i52 / 5) + (i51 - 5) + i52;
                    if (b2.d(i52)) {
                        il0Var5.d(i54, i51 - 7);
                    }
                    if (b2.d(i52 + 10)) {
                        il0Var5.d(i51 + 7, i54);
                    }
                    if (b2.d(29 - i52)) {
                        il0Var5.d(i54, i51 + 7);
                    }
                    if (b2.d(39 - i52)) {
                        il0Var5.d(i51 - 7, i54);
                    }
                    i52++;
                }
            }
            if (z2) {
                omg.a(il0Var5, i51, 5);
            } else {
                omg.a(il0Var5, i51, 7);
                int i55 = 0;
                int i56 = 0;
                while (i55 < i34 / 2) {
                    for (int i57 = i51 & 1; i57 < i10; i57 += 2) {
                        int i58 = i51 - i56;
                        il0Var5.d(i58, i57);
                        int i59 = i51 + i56;
                        il0Var5.d(i59, i57);
                        il0Var5.d(i57, i58);
                        il0Var5.d(i57, i59);
                    }
                    i55 += 15;
                    i56 += 16;
                }
            }
            int i60 = il0Var5.a;
            int i61 = il0Var5.b;
            int max = Math.max(0, i60);
            int max2 = Math.max(0, i61);
            int min = Math.min(max / i60, max2 / i61);
            int i62 = (max - (i60 * min)) / 2;
            int i63 = (max2 - (i61 * min)) / 2;
            il0 il0Var6 = new il0(max, max2);
            int i64 = 0;
            while (i64 < i61) {
                int i65 = i62;
                int i66 = 0;
                while (i66 < i60) {
                    if (il0Var5.b(i66, i64)) {
                        il0Var6.e(i65, i63, min, min);
                    }
                    i66++;
                    i65 += min;
                }
                i64++;
                i63 += min;
            }
            return il0Var6;
        }
        qf6.i(ug0Var, "Can only encode AZTEC, but got ");
        return null;
    }

    @Override
    public final int x0() {
        return 0;
    }

    @Override
    public final kqf y(Class cls, m23 m23Var) {
        m23Var.getClass();
        return new ee6();
    }

    @Override
    public final boolean y1() {
        return false;
    }

    @Override
    public final void E1() {
    }

    @Override
    public final void W0() {
    }

    @Override
    public final void Z1() {
    }

    @Override
    public final void i2() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void A(hc2 hc2Var) {
    }

    @Override
    public final void D(hc2 hc2Var) {
    }

    @Override
    public final void F0(hc2 hc2Var) {
    }

    @Override
    public final void J1(hc2 hc2Var) {
    }

    @Override
    public final void K1(hc2 hc2Var) {
    }

    @Override
    public final void N(hc2 hc2Var) {
    }

    @Override
    public final void N0(hc2 hc2Var) {
    }

    @Override
    public final void P(hc2 hc2Var) {
    }

    @Override
    public final void P1(hc2 hc2Var) {
    }

    @Override
    public final void S(z77 z77Var) {
    }

    @Override
    public final void U0(hc2 hc2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void X0(hc2 hc2Var) {
    }

    @Override
    public final void Y0(hc2 hc2Var) {
    }

    @Override
    public final void Z0(hc2 hc2Var) {
    }

    @Override
    public final void a2(hc2 hc2Var) {
    }

    @Override
    public final void d0(z77 z77Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void e1(hc2 hc2Var) {
    }

    @Override
    public final void i0(hc2 hc2Var) {
    }

    @Override
    public final void k2(hc2 hc2Var) {
    }

    @Override
    public final void n1(w77 w77Var) {
    }

    @Override
    public final void q(hc2 hc2Var) {
    }

    @Override
    public final void w1(hc2 hc2Var) {
    }

    @Override
    public final void A1(hc2 hc2Var, wr0 wr0Var) {
    }

    @Override
    public final void E0(hc2 hc2Var, boolean z) {
    }

    @Override
    public final void L0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void M1(String str, String str2) {
    }

    @Override
    public final void T1(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void f0(hc2 hc2Var, int i) {
    }

    @Override
    public final void k0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void m1(hc2 hc2Var, boolean z) {
    }

    @Override
    public final void q1(hc2 hc2Var, int i) {
    }

    @Override
    public final void t(hc2 hc2Var, gfc gfcVar) {
    }

    @Override
    public final void u0(hc2 hc2Var, xw7 xw7Var) {
    }

    @Override
    public final void v0(hc2 hc2Var, long j) {
    }

    @Override
    public final void B(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void I1(hc2 hc2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void J(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void P0(hc2 hc2Var, float f2, float f3) {
    }

    @Override
    public final void X1(hc2 hc2Var, float f2, float f3) {
    }

    @Override
    public final void c2(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void d1(hc2 hc2Var, float f2, float f3) {
    }

    @Override
    public final void m0(hc2 hc2Var, int i, int i2) {
    }

    @Override
    public final void r1(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w(hc2 hc2Var, float f2, float f3) {
    }

    @Override
    public final void M0(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
    }

    @Override
    public final void Q1(hc2 hc2Var, s8d s8dVar, float f2, float f3) {
    }

    @Override
    public final void R0(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void r0(hc2 hc2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void G(hc2 hc2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void a1(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void o(hc2 hc2Var, rqc rqcVar, boolean z, float f2, float f3) {
    }

    @Override
    public final void c0(hc2 hc2Var, iqb iqbVar, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void u1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
