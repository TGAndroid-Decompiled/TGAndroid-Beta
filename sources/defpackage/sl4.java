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
public final class sl4 implements v93, pj8, bb4 {
    public static final rl4 e = new Object();
    public static sl4 f;
    public boolean a;
    public Object b;
    public Object c;
    public Object d;

    public sl4(View view) {
        ml[] mlVarArr = {new ml(), new ml(), new ml()};
        this.b = mlVarArr;
        this.c = new ArrayList();
        AnimatorSet animatorSet = new AnimatorSet();
        this.d = animatorSet;
        animatorSet.playTogether(n(mlVarArr[0], 0, 255, 0, 300), n(mlVarArr[1], 0, 255, 150, 300), n(mlVarArr[2], 0, 255, 300, 300), n(mlVarArr[0], 255, 0, 1000, 400), n(mlVarArr[1], 255, 0, 1000, 400), n(mlVarArr[2], 255, 0, 1000, 400));
        animatorSet.addListener(new k8(this, view));
    }

    public static double J(ql4 ql4Var, ql4 ql4Var2) {
        double d = ql4Var.a - ql4Var2.a;
        double d2 = ql4Var.b - ql4Var2.b;
        return (d2 * d2) + (d * d);
    }

    public static void a(ao7[][][] ao7VarArr, int i, ao7 ao7Var) {
        ao7[] ao7VarArr2 = ao7VarArr[i + ao7Var.d][ao7Var.c];
        ko7 ko7Var = ao7Var.a;
        int ordinal = ko7Var.ordinal();
        char c = 2;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        c = 0;
                    } else {
                        nm4.i(ko7Var, "Illegal mode ");
                        return;
                    }
                } else {
                    c = 3;
                }
            } else {
                c = 1;
            }
        }
        ao7 ao7Var2 = ao7VarArr2[c];
        if (ao7Var2 != null && ao7Var2.f <= ao7Var.f) {
            return;
        }
        ao7VarArr2[c] = ao7Var;
    }

    public static boolean g(ko7 ko7Var, char c) {
        int i;
        int ordinal = ko7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        return j64.c(String.valueOf(c));
                    }
                    return false;
                }
            } else {
                int[] iArr = j64.a;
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

    public static boolean i(hd0 hd0Var) {
        if (hd0Var.a == null && hd0Var.b == null) {
            return false;
        }
        return true;
    }

    public static float j(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static boolean s(int[] iArr) {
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

    public static sl4 t() {
        sl4 sl4Var = f;
        if (sl4Var == null) {
            ?? obj = new Object();
            f = obj;
            return obj;
        }
        return sl4Var;
    }

    public static nrc v(int i) {
        int F = vu8.F(i);
        if (F != 0) {
            if (F != 1) {
                return nrc.c(40);
            }
            return nrc.c(26);
        }
        return nrc.c(9);
    }

    public final Boolean A() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        dm4 dm4Var = ((FirebaseMessaging) this.d).a;
        dm4Var.a();
        Context context = dm4Var.a;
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

    public final ks4 B() {
        ks4 ks4Var = (ks4) this.d;
        if (ks4Var != null) {
            return ks4Var;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            i2 = l(i3, 8, i2);
        }
        int l = l(8, 7, l(8, 8, l(7, 8, i2)));
        for (int i4 = 5; i4 >= 0; i4--) {
            l = l(8, i4, l);
        }
        int i5 = ((al0) this.b).b;
        int i6 = i5 - 7;
        for (int i7 = i5 - 1; i7 >= i6; i7--) {
            i = l(8, i7, i);
        }
        for (int i8 = i5 - 8; i8 < i5; i8++) {
            i = l(i8, 8, i);
        }
        ks4 a = ks4.a(l, i);
        if (a == null) {
            a = ks4.a(l ^ 21522, i ^ 21522);
        }
        this.d = a;
        if (a != null) {
            return a;
        }
        throw js4.a();
    }

    public final nrc C() {
        nrc nrcVar = (nrc) this.c;
        if (nrcVar != null) {
            return nrcVar;
        }
        int i = ((al0) this.b).b;
        int i2 = (i - 17) / 4;
        if (i2 <= 6) {
            return nrc.c(i2);
        }
        int i3 = i - 11;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 5; i6 >= 0; i6--) {
            for (int i7 = i - 9; i7 >= i3; i7--) {
                i5 = l(i7, i6, i5);
            }
        }
        nrc b = nrc.b(i5);
        if (b != null && (b.a << 2) + 17 == i) {
            this.c = b;
            return b;
        }
        for (int i8 = 5; i8 >= 0; i8--) {
            for (int i9 = i - 9; i9 >= i3; i9--) {
                i4 = l(i8, i9, i4);
            }
        }
        nrc b2 = nrc.b(i4);
        if (b2 != null && (b2.a << 2) + 17 == i) {
            this.c = b2;
            return b2;
        }
        throw js4.a();
    }

    public final void D() {
        if (((ks4) this.d) != null) {
            int i = vu8.G(8)[((ks4) this.d).b];
            al0 al0Var = (al0) this.b;
            int i2 = al0Var.b;
            for (int i3 = 0; i3 < i2; i3++) {
                for (int i4 = 0; i4 < i2; i4++) {
                    if (xu2.a(i, i3, i4)) {
                        al0Var.a(i4, i3);
                    }
                }
            }
        }
    }

    public final void E(View view) {
        ArrayList arrayList = (ArrayList) this.c;
        arrayList.remove(view);
        if (arrayList.isEmpty()) {
            ((AnimatorSet) this.d).cancel();
        }
    }

    public final void F() {
        if (!this.a) {
            return;
        }
        ((ktb) this.d).e(new vz(this, (byte) 2));
        this.a = false;
    }

    public final boolean G(String str, String str2) {
        synchronized (this) {
            if (!((v46) ((AtomicMarkableReference) this.b).getReference()).c(str, str2)) {
                return false;
            }
            AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) this.b;
            atomicMarkableReference.set((v46) atomicMarkableReference.getReference(), true);
            eyb eybVar = new eyb(this, (byte) 28);
            AtomicReference atomicReference = (AtomicReference) this.c;
            while (!atomicReference.compareAndSet(null, eybVar)) {
                if (atomicReference.get() != null) {
                    return true;
                }
            }
            ((w23) ((b57) ((eh4) this.d).c).c).a(eybVar);
            return true;
        }
    }

    public final void H(boolean z) {
        if (!((boolean[]) this.c)[0]) {
            h1d h1dVar = (h1d) ((oy) this.d).d;
            h1dVar.K3 = z;
            h1dVar.invalidate();
        }
    }

    public final void I(ViewGroup viewGroup, k0c k0cVar, hd0 hd0Var, fd0 fd0Var) {
        Objects.requireNonNull(viewGroup);
        Context context = viewGroup.getContext();
        if (((ViewGroup) this.b) != viewGroup) {
            if (this.a) {
                int i = md0.G;
                ((cd0) this.d).b(false);
            }
            this.b = viewGroup;
            this.c = (WindowManager) context.getSystemService(WindowManager.class);
            cd0 cd0Var = new cd0(this, context, k0cVar, fd0Var);
            this.d = cd0Var;
            m0 m0Var = new m0(this, (byte) 27);
            WeakHashMap weakHashMap = cvc.a;
            uuc.i(cd0Var, m0Var);
        }
        ((cd0) this.d).a(hd0Var);
        if (!this.a) {
            if (((cd0) this.d).getParent() != null) {
                ((WindowManager) this.c).removeView((cd0) this.d);
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 1000, 0, -3);
            layoutParams.softInputMode = 16;
            layoutParams.flags |= -1945959040;
            bm.m(layoutParams);
            bm.w3((WindowManager) this.c, (cd0) this.d, layoutParams);
            ((WindowManager) this.c).addView((cd0) this.d, layoutParams);
            viewGroup.requestDisallowInterceptTouchEvent(true);
            this.a = true;
        }
    }

    public final void K(Runnable runnable, Executor executor) {
        synchronized (this.b) {
            if (this.a) {
                ((ArrayDeque) this.c).add(new izf(runnable, executor));
                return;
            }
            this.a = true;
            N(runnable, executor);
        }
    }

    public final void L(SpannableString spannableString, int i) {
        ml[] mlVarArr = (ml[]) this.b;
        int i2 = i + 1;
        spannableString.setSpan(mlVarArr[0], i, i2, 0);
        int i3 = i + 2;
        spannableString.setSpan(mlVarArr[1], i2, i3, 0);
        spannableString.setSpan(mlVarArr[2], i3, i + 3, 0);
    }

    public final void M() {
        synchronized (this.b) {
            if (((ArrayDeque) this.c).isEmpty()) {
                this.a = false;
                return;
            }
            izf izfVar = (izf) ((ArrayDeque) this.c).remove();
            N(izfVar.b, izfVar.a);
        }
    }

    public final void N(Runnable runnable, Executor executor) {
        try {
            executor.execute(new dx4(this, runnable, (byte) 24));
        } catch (RejectedExecutionException unused) {
            M();
        }
    }

    public final void b(defpackage.nrc r13, defpackage.ao7[][][] r14, int r15, defpackage.ao7 r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sl4.b(nrc, ao7[][][], int, ao7):void");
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
    public final x93 createDataSource() {
        ge3 ge3Var = new ge3((String) this.d, 8000, 8000, this.a, (xq4) this.b);
        ufc ufcVar = (ufc) this.c;
        if (ufcVar != null) {
            ge3Var.addTransferListener(ufcVar);
        }
        return ge3Var;
    }

    @Override
    public final boolean d() {
        return ((vu5) this.d).b.d();
    }

    public final void e(ddd dddVar) {
        ArrayList arrayList = (ArrayList) u();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ha5 ha5Var = (ha5) obj;
            try {
                try {
                    bm.g3(new rw6(ha5Var.c, (cdd) this.b, ha5Var.a, "websocket error: ".concat(ia5.b(dddVar)), (byte) 25));
                } catch (Throwable unused) {
                    ha5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) u();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ha5 ha5Var = (ha5) obj;
            try {
                try {
                    ha5Var.getClass();
                } catch (Throwable unused) {
                    ha5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    @Override
    public final void j0() {
        SparseArray sparseArray = (SparseArray) this.d;
        ((bb4) this.b).j0();
        if (this.a) {
            for (int i = 0; i < sparseArray.size(); i++) {
                ((grb) sparseArray.valueAt(i)).i = true;
            }
        }
    }

    public final int l(int i, int i2, int i3) {
        boolean b;
        boolean z = this.a;
        al0 al0Var = (al0) this.b;
        if (z) {
            b = al0Var.b(i2, i);
        } else {
            b = al0Var.b(i, i2);
        }
        int i4 = i3 << 1;
        if (b) {
            return i4 | 1;
        }
        return i4;
    }

    public final ValueAnimator n(ml mlVar, int i, int i2, int i3, int i4) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i, i2);
        ofInt.addUpdateListener(new fl(this, mlVar, (byte) 15));
        ofInt.setDuration(i4);
        ofInt.setStartDelay(i3);
        ofInt.setInterpolator(a73.f);
        return ofInt;
    }

    public final ue3 o(nrc nrcVar) {
        int i;
        String str = (String) this.b;
        int length = str.length();
        CharsetEncoder[] charsetEncoderArr = ((zv3) this.c).a;
        ao7[][][] ao7VarArr = (ao7[][][]) Array.newInstance(ao7.class, length + 1, charsetEncoderArr.length, 4);
        b(nrcVar, ao7VarArr, 0, null);
        for (int i2 = 1; i2 <= length; i2++) {
            for (int i3 = 0; i3 < charsetEncoderArr.length; i3++) {
                for (int i4 = 0; i4 < 4; i4++) {
                    ao7 ao7Var = ao7VarArr[i2][i3][i4];
                    if (ao7Var != null && i2 < length) {
                        b(nrcVar, ao7VarArr, i2, ao7Var);
                    }
                }
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        int i7 = -1;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            for (int i9 = 0; i9 < 4; i9++) {
                ao7 ao7Var2 = ao7VarArr[length][i8][i9];
                if (ao7Var2 != null && (i = ao7Var2.f) < i6) {
                    i5 = i8;
                    i7 = i9;
                    i6 = i;
                }
            }
        }
        if (i5 >= 0) {
            return new ue3(this, nrcVar, ao7VarArr[length][i5][i7]);
        }
        throw new Exception(ho4.x("Internal error: failed to encode \"", str, "\""));
    }

    public final yz6 p(UUID uuid, x84 x84Var) {
        String str;
        String str2 = x84Var.b;
        if (this.a || TextUtils.isEmpty(str2)) {
            str2 = (String) this.c;
        }
        if (!TextUtils.isEmpty(str2)) {
            HashMap hashMap = new HashMap();
            UUID uuid2 = x61.f;
            if (uuid2.equals(uuid)) {
                str = "text/xml";
            } else if (x61.d.equals(uuid)) {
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
            return yxe.a(((sl4) this.b).createDataSource(), str2, x84Var.a, hashMap);
        }
        Map map = Collections.EMPTY_MAP;
        Uri uri = Uri.EMPTY;
        uaf.l(uri, "The uri must be set.");
        throw new zz6(new da3(uri, 1, null, map, 0L, -1L, null, 0), uri, lk9.h, 0L, new IllegalStateException("No license URL"));
    }

    @Override
    public final void q(int i, boolean z, boolean z2) {
        String str;
        ArrayList arrayList = (ArrayList) this.c;
        vu5 vu5Var = (vu5) this.d;
        HashMap hashMap = (HashMap) this.b;
        if (!hashMap.isEmpty() && vu5Var.b != null && !this.a && !z) {
            this.a = true;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Object obj = hashMap.get(arrayList.get(i2));
                ?? obj2 = new Object();
                arrayList2.add(obj2);
                if (obj instanceof bw6) {
                    bw6 bw6Var = (bw6) obj;
                    String str2 = bw6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.l = bw6Var;
                    }
                    obj2.k = bw6Var.s;
                    obj2.e = bw6Var.c;
                    CharSequence charSequence = bw6Var.I;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    } else {
                        str = null;
                    }
                    obj2.d = str;
                    obj2.i = bw6Var.n;
                    obj2.j = bw6Var.r;
                    obj2.h = bw6Var.x;
                }
            }
            vu5Var.e(arrayList2, false);
        }
    }

    public final yz6 r(y84 y84Var) {
        boolean z;
        Charset charset = StandardCharsets.UTF_8;
        byte[][] bArr = {"{\"signedRequest\":\"".getBytes(charset), y84Var.a, "\"}".getBytes(charset)};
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
        uaf.d(j, "the total number of elements (%s) in the arrays must fit in an int", z);
        byte[] bArr2 = new byte[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            byte[] bArr3 = bArr[i4];
            System.arraycopy(bArr3, 0, bArr2, i3, bArr3.length);
            i3 += bArr3.length;
        }
        x93 createDataSource = ((sl4) this.b).createDataSource();
        String str = y84Var.b;
        String z77Var = z77.i.toString();
        String valueOf = String.valueOf(i2);
        uae.a("Content-Length", valueOf);
        return yxe.a(createDataSource, str, bArr2, lk9.g(2, new Object[]{"Content-Type", z77Var, "Content-Length", valueOf}, null));
    }

    @Override
    public final wec r0(int i, int i2) {
        SparseArray sparseArray = (SparseArray) this.d;
        bb4 bb4Var = (bb4) this.b;
        if (i2 != 3 && i2 != 5) {
            this.a = true;
        }
        if (i2 != 3) {
            return bb4Var.r0(i, i2);
        }
        grb grbVar = (grb) sparseArray.get(i);
        if (grbVar != null) {
            return grbVar;
        }
        grb grbVar2 = new grb(bb4Var.r0(i, i2), (drb) this.c);
        sparseArray.put(i, grbVar2);
        return grbVar2;
    }

    public final List u() {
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
                arrayList.add((ha5) obj);
            }
            this.d = arrayList;
            this.a = false;
            return arrayList;
        }
    }

    @Override
    public final void u0(v9a v9aVar) {
        ((bb4) this.b).u0(v9aVar);
    }

    public final boolean w(int i, int i2, int[] iArr) {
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
        al0 al0Var = (al0) this.b;
        int i8 = al0Var.b;
        int i9 = al0Var.a;
        int[] iArr2 = (int[]) this.d;
        Arrays.fill(iArr2, 0);
        int i10 = i;
        while (true) {
            f2 = Float.NaN;
            if (i10 >= 0) {
                if (al0Var.b(j, i10)) {
                    iArr2[2] = iArr2[2] + 1;
                    i10--;
                } else {
                    while (i10 >= 0 && !al0Var.b(j, i10)) {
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
                        while (i10 >= 0 && al0Var.b(j, i10)) {
                            int i12 = iArr2[0];
                            if (i12 > i7) {
                                break;
                            }
                            iArr2[0] = i12 + 1;
                            i10--;
                        }
                        if (iArr2[0] <= i7) {
                            int i13 = i + 1;
                            while (i13 < i8 && al0Var.b(j, i13)) {
                                iArr2[c] = iArr2[c] + 1;
                                i13++;
                            }
                            if (i13 != i8) {
                                while (i13 < i8 && !al0Var.b(j, i13)) {
                                    int i14 = iArr2[3];
                                    if (i14 >= i7) {
                                        break;
                                    }
                                    iArr2[3] = i14 + 1;
                                    i13++;
                                }
                                if (i13 != i8 && iArr2[3] < i7) {
                                    while (i13 < i8 && al0Var.b(j, i13)) {
                                        int i15 = iArr2[4];
                                        if (i15 >= i7) {
                                            break;
                                        }
                                        iArr2[4] = i15 + 1;
                                        i13++;
                                    }
                                    int i16 = iArr2[4];
                                    if (i16 < i7 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i16) - i6) * 5 < (i6 << 1) && s(iArr2)) {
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
                } else if (al0Var.b(i19, i17)) {
                    iArr2[c] = iArr2[c] + 1;
                    i19--;
                } else {
                    while (i19 >= 0 && !al0Var.b(i19, i17)) {
                        int i20 = iArr2[1];
                        if (i20 > i18) {
                            break;
                        }
                        iArr2[1] = i20 + 1;
                        i19--;
                    }
                    if (i19 >= 0 && iArr2[1] <= i18) {
                        while (i19 >= 0 && al0Var.b(i19, i17)) {
                            int i21 = iArr2[0];
                            if (i21 > i18) {
                                break;
                            }
                            iArr2[0] = i21 + 1;
                            i19--;
                        }
                        if (iArr2[0] <= i18) {
                            int i22 = j + 1;
                            while (i22 < i9 && al0Var.b(i22, i17)) {
                                iArr2[c] = iArr2[c] + 1;
                                i22++;
                            }
                            if (i22 != i9) {
                                while (i22 < i9 && !al0Var.b(i22, i17)) {
                                    int i23 = iArr2[3];
                                    if (i23 >= i18) {
                                        break;
                                    }
                                    iArr2[3] = i23 + 1;
                                    i22++;
                                }
                                if (i22 != i9 && iArr2[3] < i18) {
                                    while (i22 < i9 && al0Var.b(i22, i17)) {
                                        int i24 = iArr2[4];
                                        if (i24 >= i18) {
                                            break;
                                        }
                                        iArr2[4] = i24 + 1;
                                        i22++;
                                    }
                                    int i25 = iArr2[4];
                                    if (i25 < i18 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i25) - i6) * 5 < i6 && s(iArr2)) {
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
                    if (!al0Var.b(i26 - i27, i17 - i27)) {
                        break;
                    }
                    iArr2[c] = iArr2[c] + 1;
                    i27++;
                    z = r16 == true ? 1 : 0;
                }
                r16 = z;
                if (iArr2[c] != 0) {
                    while (i17 >= i27 && i26 >= i27 && !al0Var.b(i26 - i27, i17 - i27)) {
                        iArr2[1] = iArr2[1] + 1;
                        i27++;
                    }
                    if (iArr2[1] != 0) {
                        while (i17 >= i27 && i26 >= i27 && al0Var.b(i26 - i27, i17 - i27)) {
                            iArr2[r16] = iArr2[r16] + 1;
                            i27++;
                        }
                        if (iArr2[r16] != 0) {
                            int i28 = al0Var.b;
                            int i29 = 1;
                            while (true) {
                                int i30 = i17 + i29;
                                c2 = c4;
                                if (i30 >= i28 || (i5 = i26 + i29) >= i9 || !al0Var.b(i5, i30)) {
                                    break;
                                }
                                iArr2[c] = iArr2[c] + 1;
                                i29++;
                                c4 = c2;
                            }
                            while (true) {
                                int i31 = i17 + i29;
                                if (i31 >= i28 || (i4 = i26 + i29) >= i9 || al0Var.b(i4, i31)) {
                                    break;
                                }
                                iArr2[c2] = iArr2[c2] + 1;
                                i29++;
                            }
                            if (iArr2[c2] != 0) {
                                while (true) {
                                    int i32 = i17 + i29;
                                    if (i32 >= i28 || (i3 = i26 + i29) >= i9 || !al0Var.b(i3, i32)) {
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
                                                ql4 ql4Var = (ql4) arrayList.get(i36);
                                                float f8 = ql4Var.c;
                                                float f9 = ql4Var.a;
                                                float f10 = ql4Var.b;
                                                if (Math.abs(f3 - f10) <= f7 && Math.abs(f4 - f9) <= f7) {
                                                    float abs = Math.abs(f7 - f8);
                                                    if (abs <= 1.0f || abs <= f8) {
                                                        int i37 = ql4Var.d;
                                                        int i38 = i37 + 1;
                                                        float f11 = i37;
                                                        float f12 = (f9 * f11) + f4;
                                                        float f13 = i38;
                                                        arrayList.set(i36, new ql4(f12 / f13, o40.A(f11, f10, f3, f13), o40.A(f11, ql4Var.c, f7, f13), i38));
                                                        return true;
                                                    }
                                                }
                                            }
                                            arrayList.add(new ql4(f4, f3, f7, 1));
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

    public final boolean x() {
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
            ql4 ql4Var = (ql4) obj;
            if (ql4Var.d >= 2) {
                i++;
                f3 += ql4Var.c;
            }
        }
        if (i >= 3) {
            float f4 = f3 / size;
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList.get(i3);
                i3++;
                f2 += Math.abs(((ql4) obj2).c - f4);
            }
            if (f2 <= f3 * 0.05f) {
                return true;
            }
        }
        return false;
    }

    public final synchronized void y() {
        if (this.a) {
            return;
        }
        Boolean A = A();
        this.c = A;
        if (A == null) {
            ((t74) ((tqb) this.b)).a(new nm4((byte) 1));
        }
        this.a = true;
    }

    public final synchronized boolean z() {
        boolean h;
        y();
        Boolean bool = (Boolean) this.c;
        if (bool != null) {
            h = bool.booleanValue();
        } else {
            h = ((FirebaseMessaging) this.d).a.h();
        }
        return h;
    }

    @Override
    public final void h() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void k(Editable editable) {
    }

    public sl4(bb4 bb4Var, drb drbVar) {
        this.b = bb4Var;
        this.c = drbVar;
        this.d = new SparseArray();
    }

    public sl4(al0 al0Var, byte b) {
        switch (b) {
            case 3:
                int i = al0Var.b;
                if (i >= 21 && (i & 3) == 1) {
                    this.b = al0Var;
                    return;
                }
                throw js4.a();
            default:
                this.b = al0Var;
                this.c = new ArrayList();
                this.d = new int[5];
                return;
        }
    }

    public sl4(byte b) {
        switch (b) {
            case 13:
                this.b = new Object();
                this.c = new ArrayDeque();
                this.d = new AtomicReference();
                return;
            default:
                this.b = new xq4();
                return;
        }
    }

    public sl4(eh4 eh4Var, boolean z) {
        this.d = eh4Var;
        this.c = new AtomicReference(null);
        this.a = z;
        this.b = new AtomicMarkableReference(new v46(z ? 8192 : 1024), false);
    }
}
