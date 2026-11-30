package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.google.firebase.messaging.FirebaseMessaging;
import j$.util.Objects;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
public final class si4 implements o73, hb8, p84 {
    public static final ri4 e = new Object();
    public static si4 f;
    public boolean a;
    public Object b;
    public Object c;
    public Object d;

    public si4(View view) {
        rk[] rkVarArr = {new rk(), new rk(), new rk()};
        this.b = rkVarArr;
        this.c = new ArrayList();
        AnimatorSet animatorSet = new AnimatorSet();
        this.d = animatorSet;
        animatorSet.playTogether(m(rkVarArr[0], 0, 255, 0, 300), m(rkVarArr[1], 0, 255, 150, 300), m(rkVarArr[2], 0, 255, 300, 300), m(rkVarArr[0], 255, 0, 1000, 400), m(rkVarArr[1], 255, 0, 1000, 400), m(rkVarArr[2], 255, 0, 1000, 400));
        animatorSet.addListener(new i8(this, view));
    }

    public static double K(qi4 qi4Var, qi4 qi4Var2) {
        double d = qi4Var.a - qi4Var2.a;
        double d2 = qi4Var.b - qi4Var2.b;
        return (d2 * d2) + (d * d);
    }

    public static void a(nh7[][][] nh7VarArr, int i, nh7 nh7Var) {
        nh7[] nh7VarArr2 = nh7VarArr[i + nh7Var.d][nh7Var.c];
        xh7 xh7Var = nh7Var.a;
        int ordinal = xh7Var.ordinal();
        char c = 2;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        c = 0;
                    } else {
                        uj4.k(xh7Var, "Illegal mode ");
                        return;
                    }
                } else {
                    c = 3;
                }
            } else {
                c = 1;
            }
        }
        nh7 nh7Var2 = nh7VarArr2[c];
        if (nh7Var2 != null && nh7Var2.f <= nh7Var.f) {
            return;
        }
        nh7VarArr2[c] = nh7Var;
    }

    public static boolean g(xh7 xh7Var, char c) {
        int i;
        int ordinal = xh7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        return t34.c(String.valueOf(c));
                    }
                    return false;
                }
            } else {
                int[] iArr = t34.a;
                if (c < '`') {
                    i = iArr[c];
                } else {
                    i = -1;
                }
                if (i == -1) {
                    return false;
                }
            }
        } else if (c < '0' || c > '9') {
            return false;
        }
        return true;
    }

    public static boolean i(yb0 yb0Var) {
        if (yb0Var.a == null && yb0Var.b == null) {
            return false;
        }
        return true;
    }

    public static float j(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static boolean q(int[] iArr) {
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i < 5) {
                int i3 = iArr[i];
                if (i3 == 0) {
                    break;
                }
                i2 += i3;
                i++;
            } else if (i2 >= 7) {
                float f2 = i2 / 7.0f;
                float f3 = f2 / 2.0f;
                if (Math.abs(f2 - iArr[0]) >= f3 || Math.abs(f2 - iArr[1]) >= f3 || Math.abs((f2 * 3.0f) - iArr[2]) >= 3.0f * f3 || Math.abs(f2 - iArr[3]) >= f3 || Math.abs(f2 - iArr[4]) >= f3) {
                    break;
                }
                return true;
            }
        }
        return false;
    }

    public static si4 r() {
        si4 si4Var = f;
        if (si4Var == null) {
            ?? obj = new Object();
            f = obj;
            return obj;
        }
        return si4Var;
    }

    public static ogc t(int i) {
        int F = km8.F(i);
        if (F != 0) {
            if (F != 1) {
                return ogc.c(40);
            }
            return ogc.c(26);
        }
        return ogc.c(9);
    }

    public final kp4 A() {
        kp4 kp4Var = (kp4) this.d;
        if (kp4Var != null) {
            return kp4Var;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            i2 = k(i3, 8, i2);
        }
        int k = k(8, 7, k(8, 8, k(7, 8, i2)));
        for (int i4 = 5; i4 >= 0; i4--) {
            k = k(8, i4, k);
        }
        int i5 = ((rj0) this.b).b;
        int i6 = i5 - 7;
        for (int i7 = i5 - 1; i7 >= i6; i7--) {
            i = k(8, i7, i);
        }
        for (int i8 = i5 - 8; i8 < i5; i8++) {
            i = k(i8, 8, i);
        }
        kp4 a = kp4.a(k, i);
        if (a == null) {
            a = kp4.a(k ^ 21522, i ^ 21522);
        }
        this.d = a;
        if (a != null) {
            return a;
        }
        throw jp4.a();
    }

    public final ogc B() {
        ogc ogcVar = (ogc) this.c;
        if (ogcVar != null) {
            return ogcVar;
        }
        int i = ((rj0) this.b).b;
        int i2 = (i - 17) / 4;
        if (i2 <= 6) {
            return ogc.c(i2);
        }
        int i3 = i - 11;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 5; i6 >= 0; i6--) {
            for (int i7 = i - 9; i7 >= i3; i7--) {
                i5 = k(i7, i6, i5);
            }
        }
        ogc b = ogc.b(i5);
        if (b != null && (b.a << 2) + 17 == i) {
            this.c = b;
            return b;
        }
        for (int i8 = 5; i8 >= 0; i8--) {
            for (int i9 = i - 9; i9 >= i3; i9--) {
                i4 = k(i8, i9, i4);
            }
        }
        ogc b2 = ogc.b(i4);
        if (b2 != null && (b2.a << 2) + 17 == i) {
            this.c = b2;
            return b2;
        }
        throw jp4.a();
    }

    @Override
    public final void C(int i, boolean z, boolean z2) {
        String str;
        ArrayList arrayList = (ArrayList) this.c;
        yo5 yo5Var = (yo5) this.d;
        HashMap hashMap = (HashMap) this.b;
        if (!hashMap.isEmpty() && yo5Var.b != null && !this.a && !z) {
            this.a = true;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Object obj = hashMap.get(arrayList.get(i2));
                ?? obj2 = new Object();
                arrayList2.add(obj2);
                if (obj instanceof vp6) {
                    vp6 vp6Var = (vp6) obj;
                    String str2 = vp6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.l = vp6Var;
                    }
                    obj2.k = vp6Var.s;
                    obj2.e = vp6Var.c;
                    CharSequence charSequence = vp6Var.I;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    } else {
                        str = null;
                    }
                    obj2.d = str;
                    obj2.i = vp6Var.n;
                    obj2.j = vp6Var.r;
                    obj2.h = vp6Var.x;
                }
            }
            yo5Var.e(arrayList2, false);
        }
    }

    @Override
    public final void D() {
        SparseArray sparseArray = (SparseArray) this.d;
        ((p84) this.b).D();
        if (this.a) {
            for (int i = 0; i < sparseArray.size(); i++) {
                ((jhb) sparseArray.valueAt(i)).i = true;
            }
        }
    }

    public final void E() {
        if (((kp4) this.d) != null) {
            int i = km8.G(8)[((kp4) this.d).b];
            rj0 rj0Var = (rj0) this.b;
            int i2 = rj0Var.b;
            for (int i3 = 0; i3 < i2; i3++) {
                for (int i4 = 0; i4 < i2; i4++) {
                    if (ks2.a(i, i3, i4)) {
                        rj0Var.a(i4, i3);
                    }
                }
            }
        }
    }

    public final void F(View view) {
        ArrayList arrayList = (ArrayList) this.c;
        arrayList.remove(view);
        if (arrayList.isEmpty()) {
            ((AnimatorSet) this.d).cancel();
        }
    }

    public final void G() {
        if (!this.a) {
            return;
        }
        ((njb) this.d).e(new c1(this, (byte) 29));
        this.a = false;
    }

    public final boolean H(String str, String str2) {
        synchronized (this) {
            if (!((wy5) ((AtomicMarkableReference) this.b).getReference()).c(str, str2)) {
                return false;
            }
            AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) this.b;
            atomicMarkableReference.set((wy5) atomicMarkableReference.getReference(), true);
            l1c l1cVar = new l1c(this, (byte) 12);
            AtomicReference atomicReference = (AtomicReference) this.c;
            while (!atomicReference.compareAndSet(null, l1cVar)) {
                if (atomicReference.get() != null) {
                    return true;
                }
            }
            ((r03) ((vy6) ((ce4) this.d).c).c).a(l1cVar);
            return true;
        }
    }

    public final void I(boolean z) {
        if (!((boolean[]) this.c)[0]) {
            eqc eqcVar = (eqc) ((qx) this.d).d;
            eqcVar.G3 = z;
            eqcVar.invalidate();
        }
    }

    public final void J(ViewGroup viewGroup, kqb kqbVar, yb0 yb0Var, wb0 wb0Var) {
        Objects.requireNonNull(viewGroup);
        Context context = viewGroup.getContext();
        if (((ViewGroup) this.b) != viewGroup) {
            if (this.a) {
                int i = dc0.G;
                ((tb0) this.d).b(false);
            }
            this.b = viewGroup;
            this.c = (WindowManager) context.getSystemService(WindowManager.class);
            tb0 tb0Var = new tb0(this, context, kqbVar, wb0Var);
            this.d = tb0Var;
            m0 m0Var = new m0(this, (byte) 26);
            WeakHashMap weakHashMap = zjc.a;
            rjc.i(tb0Var, m0Var);
        }
        ((tb0) this.d).a(yb0Var);
        if (!this.a) {
            if (((tb0) this.d).getParent() != null) {
                ((WindowManager) this.c).removeView((tb0) this.d);
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 1000, 0, -3);
            layoutParams.softInputMode = 16;
            layoutParams.flags |= -1945959040;
            gl.m(layoutParams);
            gl.t3((WindowManager) this.c, (tb0) this.d, layoutParams);
            ((WindowManager) this.c).addView((tb0) this.d, layoutParams);
            viewGroup.requestDisallowInterceptTouchEvent(true);
            this.a = true;
        }
    }

    public final void L(Runnable runnable, Executor executor) {
        synchronized (this.b) {
            if (this.a) {
                ((ArrayDeque) this.c).add(new tnf(runnable, executor));
                return;
            }
            this.a = true;
            O(runnable, executor);
        }
    }

    public final void M(SpannableString spannableString, int i) {
        rk[] rkVarArr = (rk[]) this.b;
        int i2 = i + 1;
        spannableString.setSpan(rkVarArr[0], i, i2, 0);
        int i3 = i + 2;
        spannableString.setSpan(rkVarArr[1], i2, i3, 0);
        spannableString.setSpan(rkVarArr[2], i3, i + 3, 0);
    }

    public final void N() {
        synchronized (this.b) {
            if (((ArrayDeque) this.c).isEmpty()) {
                this.a = false;
                return;
            }
            tnf tnfVar = (tnf) ((ArrayDeque) this.c).remove();
            O(tnfVar.b, tnfVar.a);
        }
    }

    public final void O(Runnable runnable, Executor executor) {
        try {
            executor.execute(new ut4(this, runnable, (byte) 24));
        } catch (RejectedExecutionException unused) {
            N();
        }
    }

    public final void b(defpackage.ogc r13, defpackage.nh7[][][] r14, int r15, defpackage.nh7 r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.si4.b(ogc, nh7[][][], int, nh7):void");
    }

    public final void c(View view) {
        ArrayList arrayList = (ArrayList) this.c;
        if (arrayList.isEmpty()) {
            ((AnimatorSet) this.d).start();
        }
        if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
    }

    @Override
    public final q73 createDataSource() {
        yb3 yb3Var = new yb3((String) this.d, 8000, 8000, this.a, (rn4) this.b);
        m5c m5cVar = (m5c) this.c;
        if (m5cVar != null) {
            yb3Var.addTransferListener(m5cVar);
        }
        return yb3Var;
    }

    public final void d(p1d p1dVar) {
        ArrayList arrayList = (ArrayList) s();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            p45 p45Var = (p45) obj;
            try {
                try {
                    gl.d3(new kq6(p45Var.c, (o1d) this.b, p45Var.a, "websocket error: ".concat(q45.b(p1dVar)), (byte) 25));
                } catch (Throwable unused) {
                    p45Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void e() {
        ArrayList arrayList = (ArrayList) s();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            p45 p45Var = (p45) obj;
            try {
                try {
                    p45Var.getClass();
                } catch (Throwable unused) {
                    p45Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    @Override
    public final o4c e0(int i, int i2) {
        SparseArray sparseArray = (SparseArray) this.d;
        p84 p84Var = (p84) this.b;
        if (i2 != 3 && i2 != 5) {
            this.a = true;
        }
        if (i2 != 3) {
            return p84Var.e0(i, i2);
        }
        jhb jhbVar = (jhb) sparseArray.get(i);
        if (jhbVar != null) {
            return jhbVar;
        }
        jhb jhbVar2 = new jhb(p84Var.e0(i, i2), (ghb) this.c);
        sparseArray.put(i, jhbVar2);
        return jhbVar2;
    }

    @Override
    public final boolean f() {
        return ((yo5) this.d).b.f();
    }

    public final int k(int i, int i2, int i3) {
        boolean b;
        boolean z = this.a;
        rj0 rj0Var = (rj0) this.b;
        if (z) {
            b = rj0Var.b(i2, i);
        } else {
            b = rj0Var.b(i, i2);
        }
        int i4 = i3 << 1;
        if (b) {
            return i4 | 1;
        }
        return i4;
    }

    public final ValueAnimator m(rk rkVar, int i, int i2, int i3, int i4) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i, i2);
        ofInt.addUpdateListener(new kk(this, rkVar, (byte) 14));
        ofInt.setDuration(i4);
        ofInt.setStartDelay(i3);
        ofInt.setInterpolator(t43.f);
        return ofInt;
    }

    @Override
    public final void m0(k1a k1aVar) {
        ((p84) this.b).m0(k1aVar);
    }

    public final zm3 n(ogc ogcVar) {
        int i;
        String str = (String) this.b;
        int length = str.length();
        CharsetEncoder[] charsetEncoderArr = ((ht3) this.c).a;
        nh7[][][] nh7VarArr = (nh7[][][]) Array.newInstance(nh7.class, length + 1, charsetEncoderArr.length, 4);
        b(ogcVar, nh7VarArr, 0, null);
        for (int i2 = 1; i2 <= length; i2++) {
            for (int i3 = 0; i3 < charsetEncoderArr.length; i3++) {
                for (int i4 = 0; i4 < 4; i4++) {
                    nh7 nh7Var = nh7VarArr[i2][i3][i4];
                    if (nh7Var != null && i2 < length) {
                        b(ogcVar, nh7VarArr, i2, nh7Var);
                    }
                }
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        int i7 = -1;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            for (int i9 = 0; i9 < 4; i9++) {
                nh7 nh7Var2 = nh7VarArr[length][i8][i9];
                if (nh7Var2 != null && (i = nh7Var2.f) < i6) {
                    i5 = i8;
                    i7 = i9;
                    i6 = i;
                }
            }
        }
        if (i5 >= 0) {
            return new zm3(this, ogcVar, nh7VarArr[length][i5][i7]);
        }
        throw new Exception(me4.y("Internal error: failed to encode \"", str, "\""));
    }

    public final st6 o(UUID uuid, k64 k64Var) {
        String str;
        String str2 = k64Var.b;
        if (this.a || TextUtils.isEmpty(str2)) {
            str2 = (String) this.c;
        }
        if (!TextUtils.isEmpty(str2)) {
            HashMap hashMap = new HashMap();
            UUID uuid2 = p51.f;
            if (uuid2.equals(uuid)) {
                str = "text/xml";
            } else if (p51.d.equals(uuid)) {
                str = "application/json";
            } else {
                str = "application/octet-stream";
            }
            hashMap.put("Content-Type", str);
            if (uuid2.equals(uuid)) {
                hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
            }
            synchronized (((HashMap) this.d)) {
                hashMap.putAll((HashMap) this.d);
            }
            return fme.a(((si4) this.b).createDataSource(), str2, k64Var.a, hashMap);
        }
        Map map = Collections.EMPTY_MAP;
        Uri uri = Uri.EMPTY;
        yye.l(uri, "The uri must be set.");
        throw new tt6(new w73(uri, 1, null, map, 0L, -1L, null, 0), uri, wb9.h, 0L, new IllegalStateException("No license URL"));
    }

    public final st6 p(l64 l64Var) {
        boolean z;
        Charset charset = StandardCharsets.UTF_8;
        byte[][] bArr = {"{\"signedRequest\":\"".getBytes(charset), l64Var.a, "\"}".getBytes(charset)};
        long j = 0;
        for (int i = 0; i < 3; i++) {
            j += bArr[i].length;
        }
        int i2 = (int) j;
        if (j == i2) {
            z = true;
        } else {
            z = false;
        }
        yye.d(j, "the total number of elements (%s) in the arrays must fit in an int", z);
        byte[] bArr2 = new byte[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            byte[] bArr3 = bArr[i4];
            System.arraycopy(bArr3, 0, bArr2, i3, bArr3.length);
            i3 += bArr3.length;
        }
        q73 createDataSource = ((si4) this.b).createDataSource();
        String str = l64Var.b;
        String s17Var = s17.i.toString();
        String valueOf = String.valueOf(i2);
        xyd.a("Content-Length", valueOf);
        return fme.a(createDataSource, str, bArr2, wb9.g(2, new Object[]{"Content-Type", s17Var, "Content-Length", valueOf}, null));
    }

    public final List s() {
        synchronized (((ArrayList) this.c)) {
            if (!this.a) {
                return (ArrayList) this.d;
            }
            ArrayList arrayList = new ArrayList(((ArrayList) this.c).size());
            ArrayList arrayList2 = (ArrayList) this.c;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                arrayList.add((p45) obj);
            }
            this.d = arrayList;
            this.a = false;
            return arrayList;
        }
    }

    public final boolean u(int i, int i2, int[] iArr) {
        float f2;
        char c;
        float f3;
        ?? r16;
        char c2;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList = (ArrayList) this.c;
        boolean z = false;
        char c3 = 2;
        char c4 = 3;
        int i6 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int j = (int) j(iArr, i2);
        int i7 = iArr[2];
        rj0 rj0Var = (rj0) this.b;
        int i8 = rj0Var.b;
        int i9 = rj0Var.a;
        int[] iArr2 = (int[]) this.d;
        Arrays.fill(iArr2, 0);
        int i10 = i;
        while (true) {
            f2 = Float.NaN;
            if (i10 >= 0) {
                if (rj0Var.b(j, i10)) {
                    iArr2[2] = iArr2[2] + 1;
                    i10--;
                } else {
                    while (i10 >= 0 && !rj0Var.b(j, i10)) {
                        c = c3;
                        int i11 = iArr2[1];
                        if (i11 > i7) {
                            break;
                        }
                        iArr2[1] = i11 + 1;
                        i10--;
                        c3 = c;
                    }
                    c = c3;
                    if (i10 >= 0 && iArr2[1] <= i7) {
                        while (i10 >= 0 && rj0Var.b(j, i10)) {
                            int i12 = iArr2[0];
                            if (i12 > i7) {
                                break;
                            }
                            iArr2[0] = i12 + 1;
                            i10--;
                        }
                        if (iArr2[0] <= i7) {
                            int i13 = i + 1;
                            while (i13 < i8 && rj0Var.b(j, i13)) {
                                iArr2[c] = iArr2[c] + 1;
                                i13++;
                            }
                            if (i13 != i8) {
                                while (i13 < i8 && !rj0Var.b(j, i13)) {
                                    int i14 = iArr2[3];
                                    if (i14 >= i7) {
                                        break;
                                    }
                                    iArr2[3] = i14 + 1;
                                    i13++;
                                }
                                if (i13 != i8 && iArr2[3] < i7) {
                                    while (i13 < i8 && rj0Var.b(j, i13)) {
                                        int i15 = iArr2[4];
                                        if (i15 >= i7) {
                                            break;
                                        }
                                        iArr2[4] = i15 + 1;
                                        i13++;
                                    }
                                    int i16 = iArr2[4];
                                    if (i16 < i7 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i16) - i6) * 5 < (i6 << 1) && q(iArr2)) {
                                        f3 = j(iArr2, i13);
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                c = 2;
                break;
            }
        }
        f3 = Float.NaN;
        if (!Float.isNaN(f3)) {
            int i17 = (int) f3;
            int i18 = iArr[c];
            Arrays.fill(iArr2, 0);
            int i19 = j;
            while (true) {
                if (i19 < 0) {
                    break;
                } else if (rj0Var.b(i19, i17)) {
                    iArr2[c] = iArr2[c] + 1;
                    i19--;
                } else {
                    while (i19 >= 0 && !rj0Var.b(i19, i17)) {
                        int i20 = iArr2[1];
                        if (i20 > i18) {
                            break;
                        }
                        iArr2[1] = i20 + 1;
                        i19--;
                    }
                    if (i19 >= 0 && iArr2[1] <= i18) {
                        while (i19 >= 0 && rj0Var.b(i19, i17)) {
                            int i21 = iArr2[0];
                            if (i21 > i18) {
                                break;
                            }
                            iArr2[0] = i21 + 1;
                            i19--;
                        }
                        if (iArr2[0] <= i18) {
                            int i22 = j + 1;
                            while (i22 < i9 && rj0Var.b(i22, i17)) {
                                iArr2[c] = iArr2[c] + 1;
                                i22++;
                            }
                            if (i22 != i9) {
                                while (i22 < i9 && !rj0Var.b(i22, i17)) {
                                    int i23 = iArr2[3];
                                    if (i23 >= i18) {
                                        break;
                                    }
                                    iArr2[3] = i23 + 1;
                                    i22++;
                                }
                                if (i22 != i9 && iArr2[3] < i18) {
                                    while (i22 < i9 && rj0Var.b(i22, i17)) {
                                        int i24 = iArr2[4];
                                        if (i24 >= i18) {
                                            break;
                                        }
                                        iArr2[4] = i24 + 1;
                                        i22++;
                                    }
                                    int i25 = iArr2[4];
                                    if (i25 < i18 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i25) - i6) * 5 < i6 && q(iArr2)) {
                                        f2 = j(iArr2, i22);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            float f4 = f2;
            if (!Float.isNaN(f4)) {
                int i26 = (int) f4;
                Arrays.fill(iArr2, 0);
                int i27 = 0;
                while (i17 >= i27 && i26 >= i27) {
                    r16 = z;
                    if (!rj0Var.b(i26 - i27, i17 - i27)) {
                        break;
                    }
                    iArr2[c] = iArr2[c] + 1;
                    i27++;
                    z = r16 == true ? 1 : 0;
                }
                r16 = z;
                if (iArr2[c] != 0) {
                    while (i17 >= i27 && i26 >= i27 && !rj0Var.b(i26 - i27, i17 - i27)) {
                        iArr2[1] = iArr2[1] + 1;
                        i27++;
                    }
                    if (iArr2[1] != 0) {
                        while (i17 >= i27 && i26 >= i27 && rj0Var.b(i26 - i27, i17 - i27)) {
                            iArr2[r16] = iArr2[r16] + 1;
                            i27++;
                        }
                        if (iArr2[r16] != 0) {
                            int i28 = rj0Var.b;
                            int i29 = 1;
                            while (true) {
                                int i30 = i17 + i29;
                                c2 = c4;
                                if (i30 >= i28 || (i5 = i26 + i29) >= i9 || !rj0Var.b(i5, i30)) {
                                    break;
                                }
                                iArr2[c] = iArr2[c] + 1;
                                i29++;
                                c4 = c2;
                            }
                            while (true) {
                                int i31 = i17 + i29;
                                if (i31 >= i28 || (i4 = i26 + i29) >= i9 || rj0Var.b(i4, i31)) {
                                    break;
                                }
                                iArr2[c2] = iArr2[c2] + 1;
                                i29++;
                            }
                            if (iArr2[c2] != 0) {
                                while (true) {
                                    int i32 = i17 + i29;
                                    if (i32 >= i28 || (i3 = i26 + i29) >= i9 || !rj0Var.b(i3, i32)) {
                                        break;
                                    }
                                    iArr2[4] = iArr2[4] + 1;
                                    i29++;
                                }
                                if (iArr2[4] != 0) {
                                    int i33 = r16;
                                    int i34 = i33;
                                    while (i33 < 5) {
                                        int i35 = iArr2[i33];
                                        if (i35 != 0) {
                                            i34 += i35;
                                            i33++;
                                        } else {
                                            return r16;
                                        }
                                    }
                                    if (i34 >= 7) {
                                        float f5 = i34 / 7.0f;
                                        float f6 = f5 / 1.333f;
                                        if (Math.abs(f5 - iArr2[r16]) < f6 && Math.abs(f5 - iArr2[1]) < f6 && Math.abs((f5 * 3.0f) - iArr2[c]) < 3.0f * f6 && Math.abs(f5 - iArr2[c2]) < f6 && Math.abs(f5 - iArr2[4]) < f6) {
                                            float f7 = i6 / 7.0f;
                                            for (int i36 = r16; i36 < arrayList.size(); i36++) {
                                                qi4 qi4Var = (qi4) arrayList.get(i36);
                                                float f8 = qi4Var.c;
                                                float f9 = qi4Var.a;
                                                float f10 = qi4Var.b;
                                                if (Math.abs(f3 - f10) <= f7 && Math.abs(f4 - f9) <= f7) {
                                                    float abs = Math.abs(f7 - f8);
                                                    if (abs <= 1.0f || abs <= f8) {
                                                        int i37 = qi4Var.d;
                                                        int i38 = i37 + 1;
                                                        float f11 = i37;
                                                        float f12 = (f9 * f11) + f4;
                                                        float f13 = i38;
                                                        arrayList.set(i36, new qi4(f12 / f13, b00.z(f11, f10, f3, f13), b00.z(f11, qi4Var.c, f7, f13), i38));
                                                        return true;
                                                    }
                                                }
                                            }
                                            arrayList.add(new qi4(f4, f3, f7, 1));
                                            return true;
                                        }
                                        return r16;
                                    }
                                    return r16;
                                }
                                return r16;
                            }
                            return r16;
                        }
                        return r16;
                    }
                    return r16;
                }
                return r16;
            }
        }
        return false;
    }

    public final boolean v() {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        int size2 = arrayList.size();
        float f2 = 0.0f;
        int i = 0;
        int i2 = 0;
        float f3 = 0.0f;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            qi4 qi4Var = (qi4) obj;
            if (qi4Var.d >= 2) {
                i++;
                f3 += qi4Var.c;
            }
        }
        if (i >= 3) {
            float f4 = f3 / size;
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList.get(i3);
                i3++;
                f2 += Math.abs(((qi4) obj2).c - f4);
            }
            if (f2 <= f3 * 0.05f) {
                return true;
            }
        }
        return false;
    }

    public final synchronized void w() {
        if (this.a) {
            return;
        }
        Boolean z = z();
        this.c = z;
        if (z == null) {
            ((f54) ((wgb) this.b)).a(new uj4((byte) 0));
        }
        this.a = true;
    }

    public final synchronized boolean x() {
        boolean h;
        w();
        Boolean bool = (Boolean) this.c;
        if (bool != null) {
            h = bool.booleanValue();
        } else {
            h = ((FirebaseMessaging) this.d).a.h();
        }
        return h;
    }

    public final Boolean z() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        gj4 gj4Var = ((FirebaseMessaging) this.d).a;
        gj4Var.a();
        Context context = gj4Var.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
        if (sharedPreferences.contains("auto_init")) {
            return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    @Override
    public final void h() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void l(Editable editable) {
    }

    public si4(p84 p84Var, ghb ghbVar) {
        this.b = p84Var;
        this.c = ghbVar;
        this.d = new SparseArray();
    }

    public si4(rj0 rj0Var, byte b) {
        switch (b) {
            case 3:
                int i = rj0Var.b;
                if (i >= 21 && (i & 3) == 1) {
                    this.b = rj0Var;
                    return;
                }
                throw jp4.a();
            default:
                this.b = rj0Var;
                this.c = new ArrayList();
                this.d = new int[5];
                return;
        }
    }

    public si4(byte b) {
        switch (b) {
            case 13:
                this.b = new Object();
                this.c = new ArrayDeque();
                this.d = new AtomicReference();
                return;
            default:
                this.b = new rn4();
                return;
        }
    }

    public si4(ce4 ce4Var, boolean z) {
        this.d = ce4Var;
        this.c = new AtomicReference(null);
        this.a = z;
        this.b = new AtomicMarkableReference(new wy5(z ? 8192 : 1024), false);
    }
}
