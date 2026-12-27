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
public final class mq4 implements cc3, zp8, of4 {
    public static final lq4 e = new Object();
    public static mq4 f;
    public boolean a;
    public Object b;
    public Object c;
    public Object d;

    public mq4(View view) {
        lm[] lmVarArr = {new lm(), new lm(), new lm()};
        this.b = lmVarArr;
        this.c = new ArrayList();
        AnimatorSet animatorSet = new AnimatorSet();
        this.d = animatorSet;
        animatorSet.playTogether(k(lmVarArr[0], 0, 255, 0, 300), k(lmVarArr[1], 0, 255, 150, 300), k(lmVarArr[2], 0, 255, 300, 300), k(lmVarArr[0], 255, 0, 1000, 400), k(lmVarArr[1], 255, 0, 1000, 400), k(lmVarArr[2], 255, 0, 1000, 400));
        animatorSet.addListener(new k8(this, view));
    }

    public static double I(kq4 kq4Var, kq4 kq4Var2) {
        double d = kq4Var.a - kq4Var2.a;
        double d2 = kq4Var.b - kq4Var2.b;
        return (d2 * d2) + (d * d);
    }

    public static void a(xt7[][][] xt7VarArr, int i, xt7 xt7Var) {
        xt7[] xt7VarArr2 = xt7VarArr[i + xt7Var.d][xt7Var.c];
        hu7 hu7Var = xt7Var.a;
        int ordinal = hu7Var.ordinal();
        char c = 2;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        c = 0;
                    } else {
                        ar4.h(hu7Var, "Illegal mode ");
                        return;
                    }
                } else {
                    c = 3;
                }
            } else {
                c = 1;
            }
        }
        xt7 xt7Var2 = xt7VarArr2[c];
        if (xt7Var2 != null && xt7Var2.f <= xt7Var.f) {
            return;
        }
        xt7VarArr2[c] = xt7Var;
    }

    public static boolean f(hu7 hu7Var, char c) {
        int i;
        int ordinal = hu7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        return ga4.c(String.valueOf(c));
                    }
                    return false;
                }
            } else {
                int[] iArr = ga4.a;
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

    public static boolean h(qe0 qe0Var) {
        if (qe0Var.a == null && qe0Var.b == null) {
            return false;
        }
        return true;
    }

    public static float i(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static boolean o(int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = i + i2 + i3 + i4 + i5;
        if (i6 >= 7) {
            int i7 = i6 * 3;
            if (v(i3, i7, i6 * 9) && v(i, i6, i7) && v(i2, i6, i7) && v(i4, i6, i7) && v(i5, i6, i7)) {
                return true;
            }
        }
        return false;
    }

    public static mq4 p() {
        mq4 mq4Var = f;
        if (mq4Var == null) {
            ?? obj = new Object();
            f = obj;
            return obj;
        }
        return mq4Var;
    }

    public static bje r(int i) {
        int F = g19.F(i);
        if (F != 0) {
            if (F != 1) {
                return bje.c(40);
            }
            return bje.c(26);
        }
        return bje.c(9);
    }

    public static boolean v(int i, int i2, int i3) {
        int i4 = i * 14;
        if (i4 > i2 && i4 < i3) {
            return true;
        }
        return false;
    }

    public final ex4 A() {
        ex4 ex4Var = (ex4) this.d;
        if (ex4Var != null) {
            return ex4Var;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            i2 = j(i3, 8, i2);
        }
        int j = j(8, 7, j(8, 8, j(7, 8, i2)));
        for (int i4 = 5; i4 >= 0; i4--) {
            j = j(8, i4, j);
        }
        int i5 = ((jm0) this.b).b;
        int i6 = i5 - 7;
        for (int i7 = i5 - 1; i7 >= i6; i7--) {
            i = j(8, i7, i);
        }
        for (int i8 = i5 - 8; i8 < i5; i8++) {
            i = j(i8, 8, i);
        }
        ex4 a = ex4.a(j, i);
        if (a == null) {
            a = ex4.a(j ^ 21522, i ^ 21522);
        }
        this.d = a;
        if (a != null) {
            return a;
        }
        throw dx4.a();
    }

    public final bje B() {
        bje bjeVar = (bje) this.c;
        if (bjeVar != null) {
            return bjeVar;
        }
        int i = ((jm0) this.b).b;
        int i2 = (i - 17) / 4;
        if (i2 <= 6) {
            bje c = bje.c(i2);
            this.c = c;
            return c;
        }
        int i3 = i - 11;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 5; i6 >= 0; i6--) {
            for (int i7 = i - 9; i7 >= i3; i7--) {
                i5 = j(i7, i6, i5);
            }
        }
        bje b = bje.b(i5);
        if (b != null && (b.a << 2) + 17 == i) {
            this.c = b;
            return b;
        }
        for (int i8 = 5; i8 >= 0; i8--) {
            for (int i9 = i - 9; i9 >= i3; i9--) {
                i4 = j(i8, i9, i4);
            }
        }
        bje b2 = bje.b(i4);
        if (b2 != null && (b2.a << 2) + 17 == i) {
            this.c = b2;
            return b2;
        }
        throw dx4.a();
    }

    public final void C() {
        if (((ex4) this.d) != null) {
            int i = g19.G(8)[((ex4) this.d).b];
            jm0 jm0Var = (jm0) this.b;
            int i2 = jm0Var.b;
            for (int i3 = 0; i3 < i2; i3++) {
                for (int i4 = 0; i4 < i2; i4++) {
                    if (sw2.a(i, i3, i4)) {
                        jm0Var.a(i4, i3);
                    }
                }
            }
        }
    }

    public final void D(View view) {
        ArrayList arrayList = (ArrayList) this.c;
        arrayList.remove(view);
        if (arrayList.isEmpty()) {
            ((AnimatorSet) this.d).cancel();
        }
    }

    public final void E() {
        if (!this.a) {
            return;
        }
        ((a1c) this.d).f(new f00(this, (byte) 4));
        this.a = false;
    }

    @Override
    public final z5e E0(int i, int i2) {
        SparseArray sparseArray = (SparseArray) this.d;
        of4 of4Var = (of4) this.b;
        if (i2 != 3 && i2 != 5) {
            this.a = true;
        }
        if (i2 != 3) {
            return of4Var.E0(i, i2);
        }
        vyb vybVar = (vyb) sparseArray.get(i);
        if (vybVar != null) {
            return vybVar;
        }
        vyb vybVar2 = new vyb(of4Var.E0(i, i2), (syb) this.c);
        sparseArray.put(i, vybVar2);
        return vybVar2;
    }

    public final boolean F(String str, String str2) {
        synchronized (this) {
            if (!((oa6) ((AtomicMarkableReference) this.b).getReference()).c(str, str2)) {
                return false;
            }
            AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) this.b;
            atomicMarkableReference.set((oa6) atomicMarkableReference.getReference(), true);
            g8e g8eVar = new g8e(this, (byte) 10);
            AtomicReference atomicReference = (AtomicReference) this.c;
            while (!atomicReference.compareAndSet(null, g8eVar)) {
                if (atomicReference.get() != null) {
                    return true;
                }
            }
            ((y43) ((ta7) ((tl4) this.d).c).c).a(g8eVar);
            return true;
        }
    }

    @Override
    public final void F0(aha ahaVar) {
        ((of4) this.b).F0(ahaVar);
    }

    public final void G(boolean z) {
        if (!((boolean[]) this.c)[0]) {
            bue bueVar = (bue) ((rz) this.d).d;
            bueVar.N3 = z;
            bueVar.invalidate();
        }
    }

    public final void H(ViewGroup viewGroup, krd krdVar, qe0 qe0Var, oe0 oe0Var) {
        Objects.requireNonNull(viewGroup);
        Context context = viewGroup.getContext();
        if (((ViewGroup) this.b) != viewGroup) {
            if (this.a) {
                int i = ve0.J;
                ((le0) this.d).b(false);
            }
            this.b = viewGroup;
            this.c = (WindowManager) context.getSystemService(WindowManager.class);
            le0 le0Var = new le0(this, context, krdVar, oe0Var);
            this.d = le0Var;
            l0 l0Var = new l0(this, (byte) 29);
            WeakHashMap weakHashMap = sne.a;
            kne.i(le0Var, l0Var);
        }
        ((le0) this.d).a(qe0Var);
        if (!this.a) {
            if (((le0) this.d).getParent() != null) {
                ((WindowManager) this.c).removeView((le0) this.d);
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 1000, 0, -3);
            layoutParams.softInputMode = 16;
            layoutParams.flags |= -1945959040;
            an.m(layoutParams);
            an.x3((WindowManager) this.c, (le0) this.d, layoutParams);
            ((WindowManager) this.c).addView((le0) this.d, layoutParams);
            viewGroup.requestDisallowInterceptTouchEvent(true);
            this.a = true;
        }
    }

    public final void J(Runnable runnable, Executor executor) {
        synchronized (this.b) {
            if (this.a) {
                ((ArrayDeque) this.c).add(new zrh(runnable, executor));
                return;
            }
            this.a = true;
            M(runnable, executor);
        }
    }

    public final void K(SpannableString spannableString, int i) {
        lm[] lmVarArr = (lm[]) this.b;
        int i2 = i + 1;
        spannableString.setSpan(lmVarArr[0], i, i2, 0);
        int i3 = i + 2;
        spannableString.setSpan(lmVarArr[1], i2, i3, 0);
        spannableString.setSpan(lmVarArr[2], i3, i + 3, 0);
    }

    public final void L() {
        synchronized (this.b) {
            if (((ArrayDeque) this.c).isEmpty()) {
                this.a = false;
                return;
            }
            zrh zrhVar = (zrh) ((ArrayDeque) this.c).remove();
            M(zrhVar.b, zrhVar.a);
        }
    }

    public final void M(Runnable runnable, Executor executor) {
        try {
            executor.execute(new sxf(this, runnable, (byte) 22));
        } catch (RejectedExecutionException unused) {
            L();
        }
    }

    @Override
    public final void S() {
        SparseArray sparseArray = (SparseArray) this.d;
        ((of4) this.b).S();
        if (this.a) {
            for (int i = 0; i < sparseArray.size(); i++) {
                ((vyb) sparseArray.valueAt(i)).i = true;
            }
        }
    }

    @Override
    public final void U(int i, boolean z, boolean z2) {
        String str;
        ArrayList arrayList = (ArrayList) this.c;
        e06 e06Var = (e06) this.d;
        HashMap hashMap = (HashMap) this.b;
        if (!hashMap.isEmpty() && e06Var.b != null && !this.a && !z) {
            this.a = true;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Object obj = hashMap.get(arrayList.get(i2));
                ?? obj2 = new Object();
                arrayList2.add(obj2);
                if (obj instanceof x17) {
                    x17 x17Var = (x17) obj;
                    String str2 = x17Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.l = x17Var;
                    }
                    obj2.k = x17Var.s;
                    obj2.e = x17Var.c;
                    CharSequence charSequence = x17Var.I;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    } else {
                        str = null;
                    }
                    obj2.d = str;
                    obj2.i = x17Var.n;
                    obj2.j = x17Var.r;
                    obj2.h = x17Var.x;
                }
            }
            e06Var.e(arrayList2, false);
        }
    }

    public final void b(defpackage.bje r15, defpackage.xt7[][][] r16, int r17, defpackage.xt7 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq4.b(bje, xt7[][][], int, xt7):void");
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
    public final ec3 createDataSource() {
        bh3 bh3Var = new bh3((String) this.d, 8000, 8000, this.a, (us4) this.b);
        w6e w6eVar = (w6e) this.c;
        if (w6eVar != null) {
            bh3Var.addTransferListener(w6eVar);
        }
        return bh3Var;
    }

    public final void d(a6f a6fVar) {
        ArrayList arrayList = (ArrayList) q();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qf5 qf5Var = (qf5) obj;
            try {
                try {
                    an.h3(new n27(qf5Var.c, (z5f) this.b, qf5Var.a, "websocket error: ".concat(rf5.b(a6fVar)), (byte) 25));
                } catch (Throwable unused) {
                    qf5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void e() {
        ArrayList arrayList = (ArrayList) q();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qf5 qf5Var = (qf5) obj;
            try {
                try {
                    qf5Var.getClass();
                } catch (Throwable unused) {
                    qf5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    @Override
    public final boolean g() {
        return ((e06) this.d).b.g();
    }

    public final int j(int i, int i2, int i3) {
        boolean b;
        boolean z = this.a;
        jm0 jm0Var = (jm0) this.b;
        if (z) {
            b = jm0Var.b(i2, i);
        } else {
            b = jm0Var.b(i, i2);
        }
        int i4 = i3 << 1;
        if (b) {
            return i4 | 1;
        }
        return i4;
    }

    public final ValueAnimator k(lm lmVar, int i, int i2, int i3, int i4) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i, i2);
        ofInt.addUpdateListener(new em(this, lmVar, (byte) 15));
        ofInt.setDuration(i4);
        ofInt.setStartDelay(i3);
        ofInt.setInterpolator(d93.f);
        return ofInt;
    }

    public final t63 l(bje bjeVar, boolean z) {
        int i;
        CharsetEncoder[] charsetEncoderArr = ((nz3) this.c).a;
        String str = (String) this.b;
        int length = str.length();
        if (length == 0) {
            return new t63(this, bjeVar, new xt7(this, hu7.BYTE, 0, 0, 0, null, bjeVar), z);
        }
        xt7[][][] xt7VarArr = (xt7[][][]) Array.newInstance(xt7.class, length + 1, charsetEncoderArr.length, 4);
        b(bjeVar, xt7VarArr, 0, null);
        for (int i2 = 1; i2 <= length; i2++) {
            for (int i3 = 0; i3 < charsetEncoderArr.length; i3++) {
                for (int i4 = 0; i4 < 4; i4++) {
                    xt7 xt7Var = xt7VarArr[i2][i3][i4];
                    if (xt7Var != null && i2 < length) {
                        b(bjeVar, xt7VarArr, i2, xt7Var);
                    }
                }
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        int i7 = -1;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            for (int i9 = 0; i9 < 4; i9++) {
                xt7 xt7Var2 = xt7VarArr[length][i8][i9];
                if (xt7Var2 != null && (i = xt7Var2.f) < i6) {
                    i5 = i8;
                    i7 = i9;
                    i6 = i;
                }
            }
        }
        if (i5 >= 0) {
            return new t63(this, bjeVar, xt7VarArr[length][i5][i7], z);
        }
        throw new Exception(qz6.n("Internal error: failed to encode \"", str, "\""));
    }

    public final u57 m(UUID uuid, zc4 zc4Var) {
        String str;
        String str2 = zc4Var.b;
        if (this.a || TextUtils.isEmpty(str2)) {
            str2 = (String) this.c;
        }
        if (!TextUtils.isEmpty(str2)) {
            HashMap hashMap = new HashMap();
            UUID uuid2 = l81.f;
            if (uuid2.equals(uuid)) {
                str = "text/xml";
            } else if (l81.d.equals(uuid)) {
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
            return org.a(((mq4) this.b).createDataSource(), str2, zc4Var.a, hashMap);
        }
        Map map = Collections.EMPTY_MAP;
        Uri uri = Uri.EMPTY;
        i4h.l(uri, "The uri must be set.");
        throw new v57(new kc3(uri, 1, null, map, 0L, -1L, null, 0), uri, yq9.h, 0L, new IllegalStateException("No license URL"));
    }

    public final u57 n(ad4 ad4Var) {
        boolean z;
        Charset charset = StandardCharsets.UTF_8;
        byte[][] bArr = {"{\"signedRequest\":\"".getBytes(charset), ad4Var.a, "\"}".getBytes(charset)};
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
        i4h.d(j, "the total number of elements (%s) in the arrays must fit in an int", z);
        byte[] bArr2 = new byte[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            byte[] bArr3 = bArr[i4];
            System.arraycopy(bArr3, 0, bArr2, i3, bArr3.length);
            i3 += bArr3.length;
        }
        ec3 createDataSource = ((mq4) this.b).createDataSource();
        String str = ad4Var.b;
        String rd7Var = rd7.i.toString();
        String valueOf = String.valueOf(i2);
        u5g.a("Content-Length", valueOf);
        return org.a(createDataSource, str, bArr2, yq9.j(2, new Object[]{"Content-Type", rd7Var, "Content-Length", valueOf}, null));
    }

    public final List q() {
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
                arrayList.add((qf5) obj);
            }
            this.d = arrayList;
            this.a = false;
            return arrayList;
        }
    }

    public final boolean s(int i, int i2, int[] iArr) {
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
        int i7 = (int) i(iArr, i2);
        int i8 = iArr[2];
        jm0 jm0Var = (jm0) this.b;
        int i9 = jm0Var.b;
        int i10 = jm0Var.a;
        int[] iArr2 = (int[]) this.d;
        Arrays.fill(iArr2, 0);
        int i11 = i;
        while (true) {
            f2 = Float.NaN;
            if (i11 >= 0) {
                if (jm0Var.b(i7, i11)) {
                    iArr2[2] = iArr2[2] + 1;
                    i11--;
                } else {
                    while (i11 >= 0 && !jm0Var.b(i7, i11)) {
                        c = c3;
                        int i12 = iArr2[1];
                        if (i12 > i8) {
                            break;
                        }
                        iArr2[1] = i12 + 1;
                        i11--;
                        c3 = c;
                    }
                    c = c3;
                    if (i11 >= 0 && iArr2[1] <= i8) {
                        while (i11 >= 0 && jm0Var.b(i7, i11)) {
                            int i13 = iArr2[0];
                            if (i13 > i8) {
                                break;
                            }
                            iArr2[0] = i13 + 1;
                            i11--;
                        }
                        if (iArr2[0] <= i8) {
                            int i14 = i + 1;
                            while (i14 < i9 && jm0Var.b(i7, i14)) {
                                iArr2[c] = iArr2[c] + 1;
                                i14++;
                            }
                            if (i14 != i9) {
                                while (i14 < i9 && !jm0Var.b(i7, i14)) {
                                    int i15 = iArr2[3];
                                    if (i15 >= i8) {
                                        break;
                                    }
                                    iArr2[3] = i15 + 1;
                                    i14++;
                                }
                                if (i14 != i9 && iArr2[3] < i8) {
                                    while (i14 < i9 && jm0Var.b(i7, i14)) {
                                        int i16 = iArr2[4];
                                        if (i16 >= i8) {
                                            break;
                                        }
                                        iArr2[4] = i16 + 1;
                                        i14++;
                                    }
                                    int i17 = iArr2[4];
                                    if (i17 < i8 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i17) - i6) * 5 < (i6 << 1) && o(iArr2)) {
                                        f3 = i(iArr2, i14);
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
            int i18 = (int) f3;
            int i19 = iArr[c];
            Arrays.fill(iArr2, 0);
            int i20 = i7;
            while (true) {
                if (i20 < 0) {
                    break;
                } else if (jm0Var.b(i20, i18)) {
                    iArr2[c] = iArr2[c] + 1;
                    i20--;
                } else {
                    while (i20 >= 0 && !jm0Var.b(i20, i18)) {
                        int i21 = iArr2[1];
                        if (i21 > i19) {
                            break;
                        }
                        iArr2[1] = i21 + 1;
                        i20--;
                    }
                    if (i20 >= 0 && iArr2[1] <= i19) {
                        while (i20 >= 0 && jm0Var.b(i20, i18)) {
                            int i22 = iArr2[0];
                            if (i22 > i19) {
                                break;
                            }
                            iArr2[0] = i22 + 1;
                            i20--;
                        }
                        if (iArr2[0] <= i19) {
                            int i23 = i7 + 1;
                            while (i23 < i10 && jm0Var.b(i23, i18)) {
                                iArr2[c] = iArr2[c] + 1;
                                i23++;
                            }
                            if (i23 != i10) {
                                while (i23 < i10 && !jm0Var.b(i23, i18)) {
                                    int i24 = iArr2[3];
                                    if (i24 >= i19) {
                                        break;
                                    }
                                    iArr2[3] = i24 + 1;
                                    i23++;
                                }
                                if (i23 != i10 && iArr2[3] < i19) {
                                    while (i23 < i10 && jm0Var.b(i23, i18)) {
                                        int i25 = iArr2[4];
                                        if (i25 >= i19) {
                                            break;
                                        }
                                        iArr2[4] = i25 + 1;
                                        i23++;
                                    }
                                    int i26 = iArr2[4];
                                    if (i26 < i19 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i26) - i6) * 5 < i6 && o(iArr2)) {
                                        f2 = i(iArr2, i23);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            float f4 = f2;
            if (!Float.isNaN(f4)) {
                int i27 = (int) f4;
                Arrays.fill(iArr2, 0);
                int i28 = 0;
                while (i18 >= i28 && i27 >= i28) {
                    r16 = z;
                    if (!jm0Var.b(i27 - i28, i18 - i28)) {
                        break;
                    }
                    iArr2[c] = iArr2[c] + 1;
                    i28++;
                    z = r16 == true ? 1 : 0;
                }
                r16 = z;
                if (iArr2[c] != 0) {
                    while (i18 >= i28 && i27 >= i28 && !jm0Var.b(i27 - i28, i18 - i28)) {
                        iArr2[1] = iArr2[1] + 1;
                        i28++;
                    }
                    if (iArr2[1] != 0) {
                        while (i18 >= i28 && i27 >= i28 && jm0Var.b(i27 - i28, i18 - i28)) {
                            iArr2[r16] = iArr2[r16] + 1;
                            i28++;
                        }
                        if (iArr2[r16] != 0) {
                            int i29 = jm0Var.b;
                            int i30 = 1;
                            while (true) {
                                int i31 = i18 + i30;
                                c2 = c4;
                                if (i31 >= i29 || (i5 = i27 + i30) >= i10 || !jm0Var.b(i5, i31)) {
                                    break;
                                }
                                iArr2[c] = iArr2[c] + 1;
                                i30++;
                                c4 = c2;
                            }
                            while (true) {
                                int i32 = i18 + i30;
                                if (i32 >= i29 || (i4 = i27 + i30) >= i10 || jm0Var.b(i4, i32)) {
                                    break;
                                }
                                iArr2[c2] = iArr2[c2] + 1;
                                i30++;
                            }
                            if (iArr2[c2] != 0) {
                                while (true) {
                                    int i33 = i18 + i30;
                                    if (i33 >= i29 || (i3 = i27 + i30) >= i10 || !jm0Var.b(i3, i33)) {
                                        break;
                                    }
                                    iArr2[4] = iArr2[4] + 1;
                                    i30++;
                                }
                                if (iArr2[4] != 0) {
                                    int i34 = r16;
                                    int i35 = i34;
                                    while (i34 < 5) {
                                        int i36 = iArr2[i34];
                                        if (i36 != 0) {
                                            i35 += i36;
                                            i34++;
                                        } else {
                                            return r16;
                                        }
                                    }
                                    if (i35 >= 7) {
                                        float f5 = i35 / 7.0f;
                                        float f6 = f5 / 1.333f;
                                        if (Math.abs(f5 - iArr2[r16]) < f6 && Math.abs(f5 - iArr2[1]) < f6 && Math.abs((f5 * 3.0f) - iArr2[c]) < 3.0f * f6 && Math.abs(f5 - iArr2[c2]) < f6 && Math.abs(f5 - iArr2[4]) < f6) {
                                            float f7 = i6 / 7.0f;
                                            for (int i37 = r16; i37 < arrayList.size(); i37++) {
                                                kq4 kq4Var = (kq4) arrayList.get(i37);
                                                float f8 = kq4Var.c;
                                                float f9 = kq4Var.a;
                                                float f10 = kq4Var.b;
                                                if (Math.abs(f3 - f10) <= f7 && Math.abs(f4 - f9) <= f7) {
                                                    float abs = Math.abs(f7 - f8);
                                                    if (abs <= 1.0f || abs <= f8) {
                                                        int i38 = kq4Var.d;
                                                        int i39 = i38 + 1;
                                                        float f11 = i38;
                                                        float f12 = (f9 * f11) + f4;
                                                        float f13 = i39;
                                                        arrayList.set(i37, new kq4(f12 / f13, w50.A(f11, f10, f3, f13), w50.A(f11, kq4Var.c, f7, f13), i39));
                                                        return true;
                                                    }
                                                }
                                            }
                                            arrayList.add(new kq4(f4, f3, f7, 1));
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

    public final boolean t() {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        kq4[] kq4VarArr = new kq4[3];
        int size2 = arrayList.size();
        float f2 = 0.0f;
        int i = 0;
        int i2 = 0;
        float f3 = 0.0f;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            kq4 kq4Var = (kq4) obj;
            if (kq4Var.d >= 2) {
                if (i < 3) {
                    kq4VarArr[i] = kq4Var;
                }
                i++;
                f3 += kq4Var.c;
            }
        }
        if (i >= 3) {
            float f4 = f3 / size;
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList.get(i3);
                i3++;
                f2 += Math.abs(((kq4) obj2).c - f4);
            }
            if (f2 <= f3 * 0.05f) {
                if (i <= 3) {
                    kq4 kq4Var2 = kq4VarArr[0];
                    kq4 kq4Var3 = kq4VarArr[1];
                    kq4 kq4Var4 = kq4VarArr[2];
                    double[] dArr = {I(kq4Var2, kq4Var3), I(kq4Var3, kq4Var4), I(kq4Var2, kq4Var4)};
                    Arrays.sort(dArr);
                    if (Math.abs(dArr[2] - (dArr[0] * 2.0d)) + Math.abs(dArr[2] - (dArr[1] * 2.0d)) > dArr[2] / 2.0d) {
                    }
                }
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
            ((sb4) ((hyb) this.b)).a(new ar4((byte) 6));
        }
        this.a = true;
    }

    public final synchronized boolean y() {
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
        yq4 yq4Var = ((FirebaseMessaging) this.d).a;
        yq4Var.a();
        Context context = yq4Var.a;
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
    public final void Q() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void x(Editable editable) {
    }

    public mq4(of4 of4Var, syb sybVar) {
        this.b = of4Var;
        this.c = sybVar;
        this.d = new SparseArray();
    }

    public mq4(jm0 jm0Var, byte b) {
        switch (b) {
            case 3:
                int i = jm0Var.b;
                if (i >= 21 && i <= 177 && (i & 3) == 1 && jm0Var.a == i) {
                    this.b = jm0Var;
                    return;
                }
                throw dx4.a();
            default:
                this.b = jm0Var;
                this.c = new ArrayList();
                this.d = new int[5];
                return;
        }
    }

    public mq4(byte b) {
        switch (b) {
            case 13:
                this.b = new Object();
                this.c = new ArrayDeque();
                this.d = new AtomicReference();
                return;
            default:
                this.b = new us4((byte) 5);
                return;
        }
    }

    public mq4(tl4 tl4Var, boolean z) {
        this.d = tl4Var;
        this.c = new AtomicReference(null);
        this.a = z;
        this.b = new AtomicMarkableReference(new oa6(z ? 8192 : 1024), false);
    }
}
