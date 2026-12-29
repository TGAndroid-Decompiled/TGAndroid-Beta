package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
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
public final class tm4 implements ij8, g93, zb4 {
    public static final sm4 f = new Object();
    public static tm4 h;
    public final byte a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;

    public tm4(View view) {
        this.a = (byte) 7;
        yl[] ylVarArr = {new yl(), new yl(), new yl()};
        this.c = ylVarArr;
        this.d = new ArrayList();
        AnimatorSet animatorSet = new AnimatorSet();
        this.e = animatorSet;
        animatorSet.playTogether(o(ylVarArr[0], 0, 255, 0, 300), o(ylVarArr[1], 0, 255, 150, 300), o(ylVarArr[2], 0, 255, 300, 300), o(ylVarArr[0], 255, 0, 1000, 400), o(ylVarArr[1], 255, 0, 1000, 400), o(ylVarArr[2], 255, 0, 1000, 400));
        animatorSet.addListener(new i8(this, view));
    }

    public static double Q(rm4 rm4Var, rm4 rm4Var2) {
        double d = rm4Var.a - rm4Var2.a;
        double d2 = rm4Var.b - rm4Var2.b;
        return (d2 * d2) + (d * d);
    }

    public static void a(zn7[][][] zn7VarArr, int i, zn7 zn7Var) {
        zn7[] zn7VarArr2 = zn7VarArr[i + zn7Var.d][zn7Var.c];
        jo7 jo7Var = zn7Var.a;
        int ordinal = jo7Var.ordinal();
        char c = 2;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        c = 0;
                    } else {
                        gn4.g(jo7Var, "Illegal mode ");
                        return;
                    }
                } else {
                    c = 3;
                }
            } else {
                c = 1;
            }
        }
        zn7 zn7Var2 = zn7VarArr2[c];
        if (zn7Var2 != null && zn7Var2.f <= zn7Var.f) {
            return;
        }
        zn7VarArr2[c] = zn7Var;
    }

    public static boolean i(jo7 jo7Var, char c) {
        int i;
        int ordinal = jo7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        return r64.c(String.valueOf(c));
                    }
                    return false;
                }
            } else {
                int[] iArr = r64.a;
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

    public static boolean k(zd0 zd0Var) {
        if (zd0Var.a == null && zd0Var.b == null) {
            return false;
        }
        return true;
    }

    public static float l(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static boolean s(int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = i + i2 + i3 + i4 + i5;
        if (i6 >= 7) {
            int i7 = i6 * 3;
            if (y(i3, i7, i6 * 9) && y(i, i6, i7) && y(i2, i6, i7) && y(i4, i6, i7) && y(i5, i6, i7)) {
                return true;
            }
        }
        return false;
    }

    public static tm4 t() {
        tm4 tm4Var = h;
        if (tm4Var == null) {
            tm4 tm4Var2 = new tm4((byte) 2, false);
            h = tm4Var2;
            return tm4Var2;
        }
        return tm4Var;
    }

    public static fdf v(int i) {
        int F = nu8.F(i);
        if (F != 0) {
            if (F != 1) {
                return fdf.c(40);
            }
            return fdf.c(26);
        }
        return fdf.c(9);
    }

    public static boolean y(int i, int i2, int i3) {
        int i4 = i * 14;
        if (i4 > i2 && i4 < i3) {
            return true;
        }
        return false;
    }

    public final synchronized boolean A() {
        boolean h2;
        z();
        Boolean bool = (Boolean) this.d;
        if (bool != null) {
            h2 = bool.booleanValue();
        } else {
            h2 = ((FirebaseMessaging) this.e).a.h();
        }
        return h2;
    }

    public final Boolean F() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        en4 en4Var = ((FirebaseMessaging) this.e).a;
        en4Var.a();
        Context context = en4Var.a;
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

    public final gt4 G() {
        gt4 gt4Var = (gt4) this.e;
        if (gt4Var != null) {
            return gt4Var;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            i2 = m(i3, 8, i2);
        }
        int m = m(8, 7, m(8, 8, m(7, 8, i2)));
        for (int i4 = 5; i4 >= 0; i4--) {
            m = m(8, i4, m);
        }
        int i5 = ((ol0) this.c).b;
        int i6 = i5 - 7;
        for (int i7 = i5 - 1; i7 >= i6; i7--) {
            i = m(8, i7, i);
        }
        for (int i8 = i5 - 8; i8 < i5; i8++) {
            i = m(i8, 8, i);
        }
        gt4 a = gt4.a(m, i);
        if (a == null) {
            a = gt4.a(m ^ 21522, i ^ 21522);
        }
        this.e = a;
        if (a != null) {
            return a;
        }
        throw ft4.a();
    }

    public final fdf H() {
        fdf fdfVar = (fdf) this.d;
        if (fdfVar != null) {
            return fdfVar;
        }
        int i = ((ol0) this.c).b;
        int i2 = (i - 17) / 4;
        if (i2 <= 6) {
            fdf c = fdf.c(i2);
            this.d = c;
            return c;
        }
        int i3 = i - 11;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 5; i6 >= 0; i6--) {
            for (int i7 = i - 9; i7 >= i3; i7--) {
                i5 = m(i7, i6, i5);
            }
        }
        fdf b = fdf.b(i5);
        if (b != null && (b.a << 2) + 17 == i) {
            this.d = b;
            return b;
        }
        for (int i8 = 5; i8 >= 0; i8--) {
            for (int i9 = i - 9; i9 >= i3; i9--) {
                i4 = m(i8, i9, i4);
            }
        }
        fdf b2 = fdf.b(i4);
        if (b2 != null && (b2.a << 2) + 17 == i) {
            this.d = b2;
            return b2;
        }
        throw ft4.a();
    }

    public final void I() {
        if (((gt4) this.e) != null) {
            int i = nu8.G(8)[((gt4) this.e).b];
            ol0 ol0Var = (ol0) this.c;
            int i2 = ol0Var.b;
            for (int i3 = 0; i3 < i2; i3++) {
                for (int i4 = 0; i4 < i2; i4++) {
                    if (eu2.a(i, i3, i4)) {
                        ol0Var.a(i4, i3);
                    }
                }
            }
        }
    }

    public final void J(View view) {
        ArrayList arrayList = (ArrayList) this.d;
        arrayList.remove(view);
        if (arrayList.isEmpty()) {
            ((AnimatorSet) this.e).cancel();
        }
    }

    public final void M() {
        if (!this.b) {
            return;
        }
        ((krb) this.e).f(new qz(this, (byte) 4));
        this.b = false;
    }

    public final boolean N(String str, String str2) {
        synchronized (this) {
            if (!((s46) ((AtomicMarkableReference) this.c).getReference()).c(str, str2)) {
                return false;
            }
            AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) this.c;
            atomicMarkableReference.set((s46) atomicMarkableReference.getReference(), true);
            axe axeVar = new axe(this, (byte) 19);
            AtomicReference atomicReference = (AtomicReference) this.d;
            while (!atomicReference.compareAndSet(null, axeVar)) {
                if (atomicReference.get() != null) {
                    return true;
                }
            }
            ((e23) ((d57) ((bi4) this.e).c).c).a(axeVar);
            return true;
        }
    }

    public final void O(boolean z) {
        if (!((boolean[]) this.d)[0]) {
            iof iofVar = (iof) ((cz) this.e).d;
            iofVar.N3 = z;
            iofVar.invalidate();
        }
    }

    public final void P(ViewGroup viewGroup, ule uleVar, zd0 zd0Var, xd0 xd0Var) {
        Objects.requireNonNull(viewGroup);
        Context context = viewGroup.getContext();
        if (((ViewGroup) this.c) != viewGroup) {
            if (this.b) {
                int i = de0.J;
                ((ud0) this.e).b(false);
            }
            this.c = viewGroup;
            this.d = (WindowManager) context.getSystemService(WindowManager.class);
            ud0 ud0Var = new ud0(this, context, uleVar, xd0Var);
            this.e = ud0Var;
            l0 l0Var = new l0(this, (byte) 29);
            WeakHashMap weakHashMap = cif.a;
            uhf.i(ud0Var, l0Var);
        }
        ((ud0) this.e).a(zd0Var);
        if (!this.b) {
            if (((ud0) this.e).getParent() != null) {
                ((WindowManager) this.d).removeView((ud0) this.e);
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 1000, 0, -3);
            layoutParams.softInputMode = 16;
            layoutParams.flags |= -1945959040;
            nm.m(layoutParams);
            nm.x3((WindowManager) this.d, (ud0) this.e, layoutParams);
            ((WindowManager) this.d).addView((ud0) this.e, layoutParams);
            viewGroup.requestDisallowInterceptTouchEvent(true);
            this.b = true;
        }
    }

    public final void R(Runnable runnable, Executor executor) {
        synchronized (this.c) {
            if (this.b) {
                ((ArrayDeque) this.d).add(new ami(runnable, executor));
                return;
            }
            this.b = true;
            U(runnable, executor);
        }
    }

    public final void S(SpannableString spannableString, int i) {
        yl[] ylVarArr = (yl[]) this.c;
        int i2 = i + 1;
        spannableString.setSpan(ylVarArr[0], i, i2, 0);
        int i3 = i + 2;
        spannableString.setSpan(ylVarArr[1], i2, i3, 0);
        spannableString.setSpan(ylVarArr[2], i3, i + 3, 0);
    }

    public final void T() {
        synchronized (this.c) {
            if (((ArrayDeque) this.d).isEmpty()) {
                this.b = false;
                return;
            }
            ami amiVar = (ami) ((ArrayDeque) this.d).remove();
            U(amiVar.b, amiVar.a);
        }
    }

    public final void U(Runnable runnable, Executor executor) {
        try {
            executor.execute(new trg(this, runnable, (byte) 22));
        } catch (RejectedExecutionException unused) {
            T();
        }
    }

    @Override
    public final e0f Z0(int i, int i2) {
        SparseArray sparseArray = (SparseArray) this.e;
        zb4 zb4Var = (zb4) this.c;
        if (i2 != 3 && i2 != 5) {
            this.b = true;
        }
        if (i2 != 3) {
            return zb4Var.Z0(i, i2);
        }
        gpb gpbVar = (gpb) sparseArray.get(i);
        if (gpbVar != null) {
            return gpbVar;
        }
        gpb gpbVar2 = new gpb(zb4Var.Z0(i, i2), (dpb) this.d);
        sparseArray.put(i, gpbVar2);
        return gpbVar2;
    }

    public final void b(defpackage.fdf r15, defpackage.zn7[][][] r16, int r17, defpackage.zn7 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tm4.b(fdf, zn7[][][], int, zn7):void");
    }

    public final void c(View view) {
        ArrayList arrayList = (ArrayList) this.d;
        if (arrayList.isEmpty()) {
            ((AnimatorSet) this.e).start();
        }
        if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
    }

    @Override
    public final i93 createDataSource() {
        he3 he3Var = new he3((String) this.e, 8000, 8000, this.b, (kf4) this.c);
        b1f b1fVar = (b1f) this.d;
        if (b1fVar != null) {
            he3Var.addTransferListener(b1fVar);
        }
        return he3Var;
    }

    @Override
    public final boolean d() {
        switch (this.a) {
            case 5:
                return true;
            default:
                return ((qu5) this.e).b.d();
        }
    }

    public final void e(f0g f0gVar) {
        ArrayList arrayList = (ArrayList) u();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ob5 ob5Var = (ob5) obj;
            try {
                try {
                    nm.h3(new ww6(ob5Var.c, (e0g) this.c, ob5Var.a, "websocket error: ".concat(pb5.b(f0gVar)), (byte) 25));
                } catch (Throwable unused) {
                    ob5Var.getClass();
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
            ob5 ob5Var = (ob5) obj;
            try {
                try {
                    ob5Var.getClass();
                } catch (Throwable unused) {
                    ob5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    @Override
    public final void g() {
        byte b = this.a;
    }

    @Override
    public final void h(Editable editable) {
        byte b = this.a;
    }

    @Override
    public final void h1(b9a b9aVar) {
        ((zb4) this.c).h1(b9aVar);
    }

    @Override
    public final void j() {
        byte b = this.a;
    }

    public final int m(int i, int i2, int i3) {
        boolean b;
        boolean z = this.b;
        ol0 ol0Var = (ol0) this.c;
        if (z) {
            b = ol0Var.b(i2, i);
        } else {
            b = ol0Var.b(i, i2);
        }
        int i4 = i3 << 1;
        if (b) {
            return i4 | 1;
        }
        return i4;
    }

    @Override
    public final void n(int i, boolean z, boolean z2) {
        String str;
        String str2;
        switch (this.a) {
            case 5:
                ArrayList arrayList = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.c;
                if (!z && !hashMap.isEmpty() && !this.b) {
                    this.b = true;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        Object obj = hashMap.get(arrayList.get(i2));
                        ?? obj2 = new Object();
                        arrayList2.add(obj2);
                        fw6 fw6Var = (fw6) obj;
                        String str3 = fw6Var.h;
                        if (str3 != null) {
                            obj2.c = str3;
                        } else {
                            obj2.l = fw6Var;
                        }
                        obj2.e = fw6Var.c;
                        obj2.k = fw6Var.s;
                        CharSequence charSequence = fw6Var.I;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = fw6Var.n;
                        obj2.j = fw6Var.r;
                        obj2.h = fw6Var.x;
                        ntb ntbVar = fw6Var.N;
                        if (ntbVar != null && fw6Var.H) {
                            obj2.m = ntbVar;
                            obj2.n = fw6Var.O;
                        }
                        System.currentTimeMillis();
                    }
                    ((yv1) ((w22) this.e).n1).C6(i, arrayList2, z2);
                    return;
                }
                return;
            default:
                ArrayList arrayList3 = (ArrayList) this.d;
                qu5 qu5Var = (qu5) this.e;
                HashMap hashMap2 = (HashMap) this.c;
                if (!hashMap2.isEmpty() && qu5Var.b != null && !this.b && !z) {
                    this.b = true;
                    ArrayList arrayList4 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        Object obj3 = hashMap2.get(arrayList3.get(i3));
                        ?? obj4 = new Object();
                        arrayList4.add(obj4);
                        if (obj3 instanceof fw6) {
                            fw6 fw6Var2 = (fw6) obj3;
                            String str4 = fw6Var2.h;
                            if (str4 != null) {
                                obj4.c = str4;
                            } else {
                                obj4.l = fw6Var2;
                            }
                            obj4.k = fw6Var2.s;
                            obj4.e = fw6Var2.c;
                            CharSequence charSequence2 = fw6Var2.I;
                            if (charSequence2 != null) {
                                str2 = charSequence2.toString();
                            } else {
                                str2 = null;
                            }
                            obj4.d = str2;
                            obj4.i = fw6Var2.n;
                            obj4.j = fw6Var2.r;
                            obj4.h = fw6Var2.x;
                        }
                    }
                    qu5Var.e(arrayList4, false);
                    return;
                }
                return;
        }
    }

    public final ValueAnimator o(yl ylVar, int i, int i2, int i3, int i4) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i, i2);
        ofInt.addUpdateListener(new rl(this, ylVar, (byte) 15));
        ofInt.setDuration(i4);
        ofInt.setStartDelay(i3);
        ofInt.setInterpolator(i63.f);
        return ofInt;
    }

    public final cc7 p(fdf fdfVar, boolean z) {
        int i;
        CharsetEncoder[] charsetEncoderArr = ((nw3) this.d).a;
        String str = (String) this.c;
        int length = str.length();
        if (length == 0) {
            return new cc7(this, fdfVar, new zn7(this, jo7.BYTE, 0, 0, 0, null, fdfVar), z);
        }
        zn7[][][] zn7VarArr = (zn7[][][]) Array.newInstance(zn7.class, length + 1, charsetEncoderArr.length, 4);
        b(fdfVar, zn7VarArr, 0, null);
        for (int i2 = 1; i2 <= length; i2++) {
            for (int i3 = 0; i3 < charsetEncoderArr.length; i3++) {
                for (int i4 = 0; i4 < 4; i4++) {
                    zn7 zn7Var = zn7VarArr[i2][i3][i4];
                    if (zn7Var != null && i2 < length) {
                        b(fdfVar, zn7VarArr, i2, zn7Var);
                    }
                }
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        int i7 = -1;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            for (int i9 = 0; i9 < 4; i9++) {
                zn7 zn7Var2 = zn7VarArr[length][i8][i9];
                if (zn7Var2 != null && (i = zn7Var2.f) < i6) {
                    i5 = i8;
                    i7 = i9;
                    i6 = i;
                }
            }
        }
        if (i5 >= 0) {
            return new cc7(this, fdfVar, zn7VarArr[length][i5][i7], z);
        }
        throw new Exception(zt6.o("Internal error: failed to encode \"", str, "\""));
    }

    public final d07 q(UUID uuid, l94 l94Var) {
        String str;
        String str2 = l94Var.b;
        if (this.b || TextUtils.isEmpty(str2)) {
            str2 = (String) this.d;
        }
        if (!TextUtils.isEmpty(str2)) {
            HashMap hashMap = new HashMap();
            UUID uuid2 = i71.f;
            if (uuid2.equals(uuid)) {
                str = "text/xml";
            } else if (i71.d.equals(uuid)) {
                str = "application/json";
            } else {
                str = "application/octet-stream";
            }
            hashMap.put("Content-Type", str);
            if (uuid2.equals(uuid)) {
                hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
            }
            synchronized (((HashMap) this.e)) {
                hashMap.putAll((HashMap) this.e);
            }
            return dmh.a(((tm4) this.c).createDataSource(), str2, l94Var.a, hashMap);
        }
        Map map = Collections.EMPTY_MAP;
        Uri uri = Uri.EMPTY;
        wyh.l(uri, "The uri must be set.");
        throw new e07(new o93(uri, 1, null, map, 0L, -1L, null, 0), uri, lj9.h, 0L, new IllegalStateException("No license URL"));
    }

    public final d07 r(m94 m94Var) {
        boolean z;
        Charset charset = StandardCharsets.UTF_8;
        byte[][] bArr = {"{\"signedRequest\":\"".getBytes(charset), m94Var.a, "\"}".getBytes(charset)};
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
        wyh.d(j, "the total number of elements (%s) in the arrays must fit in an int", z);
        byte[] bArr2 = new byte[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            byte[] bArr3 = bArr[i4];
            System.arraycopy(bArr3, 0, bArr2, i3, bArr3.length);
            i3 += bArr3.length;
        }
        i93 createDataSource = ((tm4) this.c).createDataSource();
        String str = m94Var.b;
        String b87Var = b87.i.toString();
        String valueOf = String.valueOf(i2);
        seh.a("Content-Length", valueOf);
        return dmh.a(createDataSource, str, bArr2, lj9.j(2, new Object[]{"Content-Type", b87Var, "Content-Length", valueOf}, null));
    }

    public final List u() {
        synchronized (((ArrayList) this.d)) {
            if (!this.b) {
                return (ArrayList) this.e;
            }
            ArrayList arrayList = new ArrayList(((ArrayList) this.d).size());
            ArrayList arrayList2 = (ArrayList) this.d;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                arrayList.add((ob5) obj);
            }
            this.e = arrayList;
            this.b = false;
            return arrayList;
        }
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
        ArrayList arrayList = (ArrayList) this.d;
        boolean z = false;
        char c3 = 2;
        char c4 = 3;
        int i6 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int l = (int) l(iArr, i2);
        int i7 = iArr[2];
        ol0 ol0Var = (ol0) this.c;
        int i8 = ol0Var.b;
        int i9 = ol0Var.a;
        int[] iArr2 = (int[]) this.e;
        Arrays.fill(iArr2, 0);
        int i10 = i;
        while (true) {
            f2 = Float.NaN;
            if (i10 >= 0) {
                if (ol0Var.b(l, i10)) {
                    iArr2[2] = iArr2[2] + 1;
                    i10--;
                } else {
                    while (i10 >= 0 && !ol0Var.b(l, i10)) {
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
                        while (i10 >= 0 && ol0Var.b(l, i10)) {
                            int i12 = iArr2[0];
                            if (i12 > i7) {
                                break;
                            }
                            iArr2[0] = i12 + 1;
                            i10--;
                        }
                        if (iArr2[0] <= i7) {
                            int i13 = i + 1;
                            while (i13 < i8 && ol0Var.b(l, i13)) {
                                iArr2[c] = iArr2[c] + 1;
                                i13++;
                            }
                            if (i13 != i8) {
                                while (i13 < i8 && !ol0Var.b(l, i13)) {
                                    int i14 = iArr2[3];
                                    if (i14 >= i7) {
                                        break;
                                    }
                                    iArr2[3] = i14 + 1;
                                    i13++;
                                }
                                if (i13 != i8 && iArr2[3] < i7) {
                                    while (i13 < i8 && ol0Var.b(l, i13)) {
                                        int i15 = iArr2[4];
                                        if (i15 >= i7) {
                                            break;
                                        }
                                        iArr2[4] = i15 + 1;
                                        i13++;
                                    }
                                    int i16 = iArr2[4];
                                    if (i16 < i7 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i16) - i6) * 5 < (i6 << 1) && s(iArr2)) {
                                        f3 = l(iArr2, i13);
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
            int i19 = l;
            while (true) {
                if (i19 < 0) {
                    break;
                } else if (ol0Var.b(i19, i17)) {
                    iArr2[c] = iArr2[c] + 1;
                    i19--;
                } else {
                    while (i19 >= 0 && !ol0Var.b(i19, i17)) {
                        int i20 = iArr2[1];
                        if (i20 > i18) {
                            break;
                        }
                        iArr2[1] = i20 + 1;
                        i19--;
                    }
                    if (i19 >= 0 && iArr2[1] <= i18) {
                        while (i19 >= 0 && ol0Var.b(i19, i17)) {
                            int i21 = iArr2[0];
                            if (i21 > i18) {
                                break;
                            }
                            iArr2[0] = i21 + 1;
                            i19--;
                        }
                        if (iArr2[0] <= i18) {
                            int i22 = l + 1;
                            while (i22 < i9 && ol0Var.b(i22, i17)) {
                                iArr2[c] = iArr2[c] + 1;
                                i22++;
                            }
                            if (i22 != i9) {
                                while (i22 < i9 && !ol0Var.b(i22, i17)) {
                                    int i23 = iArr2[3];
                                    if (i23 >= i18) {
                                        break;
                                    }
                                    iArr2[3] = i23 + 1;
                                    i22++;
                                }
                                if (i22 != i9 && iArr2[3] < i18) {
                                    while (i22 < i9 && ol0Var.b(i22, i17)) {
                                        int i24 = iArr2[4];
                                        if (i24 >= i18) {
                                            break;
                                        }
                                        iArr2[4] = i24 + 1;
                                        i22++;
                                    }
                                    int i25 = iArr2[4];
                                    if (i25 < i18 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i25) - i6) * 5 < i6 && s(iArr2)) {
                                        f2 = l(iArr2, i22);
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
                    if (!ol0Var.b(i26 - i27, i17 - i27)) {
                        break;
                    }
                    iArr2[c] = iArr2[c] + 1;
                    i27++;
                    z = r16 == true ? 1 : 0;
                }
                r16 = z;
                if (iArr2[c] != 0) {
                    while (i17 >= i27 && i26 >= i27 && !ol0Var.b(i26 - i27, i17 - i27)) {
                        iArr2[1] = iArr2[1] + 1;
                        i27++;
                    }
                    if (iArr2[1] != 0) {
                        while (i17 >= i27 && i26 >= i27 && ol0Var.b(i26 - i27, i17 - i27)) {
                            iArr2[r16] = iArr2[r16] + 1;
                            i27++;
                        }
                        if (iArr2[r16] != 0) {
                            int i28 = ol0Var.b;
                            int i29 = 1;
                            while (true) {
                                int i30 = i17 + i29;
                                c2 = c4;
                                if (i30 >= i28 || (i5 = i26 + i29) >= i9 || !ol0Var.b(i5, i30)) {
                                    break;
                                }
                                iArr2[c] = iArr2[c] + 1;
                                i29++;
                                c4 = c2;
                            }
                            while (true) {
                                int i31 = i17 + i29;
                                if (i31 >= i28 || (i4 = i26 + i29) >= i9 || ol0Var.b(i4, i31)) {
                                    break;
                                }
                                iArr2[c2] = iArr2[c2] + 1;
                                i29++;
                            }
                            if (iArr2[c2] != 0) {
                                while (true) {
                                    int i32 = i17 + i29;
                                    if (i32 >= i28 || (i3 = i26 + i29) >= i9 || !ol0Var.b(i3, i32)) {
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
                                                rm4 rm4Var = (rm4) arrayList.get(i36);
                                                float f8 = rm4Var.c;
                                                float f9 = rm4Var.a;
                                                float f10 = rm4Var.b;
                                                if (Math.abs(f3 - f10) <= f7 && Math.abs(f4 - f9) <= f7) {
                                                    float abs = Math.abs(f7 - f8);
                                                    if (abs <= 1.0f || abs <= f8) {
                                                        int i37 = rm4Var.d;
                                                        int i38 = i37 + 1;
                                                        float f11 = i37;
                                                        float f12 = (f9 * f11) + f4;
                                                        float f13 = i38;
                                                        arrayList.set(i36, new rm4(f12 / f13, h50.A(f11, f10, f3, f13), h50.A(f11, rm4Var.c, f7, f13), i38));
                                                        return true;
                                                    }
                                                }
                                            }
                                            arrayList.add(new rm4(f4, f3, f7, 1));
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
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        rm4[] rm4VarArr = new rm4[3];
        int size2 = arrayList.size();
        float f2 = 0.0f;
        int i = 0;
        int i2 = 0;
        float f3 = 0.0f;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            rm4 rm4Var = (rm4) obj;
            if (rm4Var.d >= 2) {
                if (i < 3) {
                    rm4VarArr[i] = rm4Var;
                }
                i++;
                f3 += rm4Var.c;
            }
        }
        if (i >= 3) {
            float f4 = f3 / size;
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList.get(i3);
                i3++;
                f2 += Math.abs(((rm4) obj2).c - f4);
            }
            if (f2 <= f3 * 0.05f) {
                if (i <= 3) {
                    rm4 rm4Var2 = rm4VarArr[0];
                    rm4 rm4Var3 = rm4VarArr[1];
                    rm4 rm4Var4 = rm4VarArr[2];
                    double[] dArr = {Q(rm4Var2, rm4Var3), Q(rm4Var3, rm4Var4), Q(rm4Var2, rm4Var4)};
                    Arrays.sort(dArr);
                    if (Math.abs(dArr[2] - (dArr[0] * 2.0d)) + Math.abs(dArr[2] - (dArr[1] * 2.0d)) > dArr[2] / 2.0d) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final synchronized void z() {
        if (this.b) {
            return;
        }
        Boolean F = F();
        this.d = F;
        if (F == null) {
            ((d84) ((tob) this.c)).a(new gn4((byte) 6));
        }
        this.b = true;
    }

    @Override
    public final void z0() {
        SparseArray sparseArray = (SparseArray) this.e;
        ((zb4) this.c).z0();
        if (this.b) {
            for (int i = 0; i < sparseArray.size(); i++) {
                ((gpb) sparseArray.valueAt(i)).i = true;
            }
        }
    }

    private final void D() {
    }

    private final void E() {
    }

    private final void K() {
    }

    private final void L() {
    }

    private final void B(Editable editable) {
    }

    private final void C(Editable editable) {
    }

    public tm4(ax7 ax7Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = ax7Var;
        this.c = hashMap;
        this.d = arrayList;
    }

    public tm4(byte b, boolean z) {
        this.a = b;
    }

    public tm4(e0g e0gVar) {
        this.a = (byte) 11;
        this.d = new ArrayList();
        this.b = true;
        this.c = e0gVar;
    }

    public tm4(zb4 zb4Var, dpb dpbVar) {
        this.a = (byte) 14;
        this.c = zb4Var;
        this.d = dpbVar;
        this.e = new SparseArray();
    }

    public tm4(ol0 ol0Var, byte b) {
        this.a = b;
        switch (b) {
            case 3:
                int i = ol0Var.b;
                if (i >= 21 && i <= 177 && (i & 3) == 1 && ol0Var.a == i) {
                    this.c = ol0Var;
                    return;
                }
                throw ft4.a();
            default:
                this.c = ol0Var;
                this.d = new ArrayList();
                this.e = new int[5];
                return;
        }
    }

    public tm4(Context context, Looper looper, Looper looper2, z94 z94Var, irb irbVar) {
        this.a = (byte) 1;
        this.c = context.getApplicationContext();
        this.e = irbVar.a(looper, null);
        this.d = new o10(this, irbVar.a(looper2, null), z94Var);
    }

    public tm4(String str, boolean z, tm4 tm4Var) {
        this.a = (byte) 9;
        wyh.f((z && TextUtils.isEmpty(str)) ? false : true);
        this.c = tm4Var;
        this.d = str;
        this.b = z;
        this.e = new HashMap();
    }

    public tm4(byte b) {
        this.a = b;
        switch (b) {
            case 15:
                this.c = new Object();
                this.d = new ArrayDeque();
                this.e = new AtomicReference();
                return;
            default:
                this.c = new kf4((byte) 8);
                return;
        }
    }

    public tm4(String str, Charset charset, boolean z, y74 y74Var) {
        this.a = (byte) 13;
        this.c = str;
        this.b = z;
        this.d = new nw3(str, charset);
        this.e = y74Var;
    }

    public tm4(bi4 bi4Var, boolean z) {
        this.a = (byte) 16;
        this.e = bi4Var;
        this.d = new AtomicReference(null);
        this.b = z;
        this.c = new AtomicMarkableReference(new s46(z ? 8192 : 1024), false);
    }

    public tm4(FirebaseMessaging firebaseMessaging, tob tobVar) {
        this.a = (byte) 8;
        this.e = firebaseMessaging;
        this.c = tobVar;
    }

    public tm4(boolean[] zArr, cz czVar) {
        this.a = (byte) 4;
        this.d = zArr;
        this.e = czVar;
        this.c = new float[4];
    }
}
