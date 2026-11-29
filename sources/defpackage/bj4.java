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
public final class bj4 implements n83, qb8, j94 {
    public static final aj4 e = new Object();
    public static bj4 f;
    public boolean a;
    public Object b;
    public Object c;
    public Object d;

    public bj4(View view) {
        sl[] slVarArr = {new sl(), new sl(), new sl()};
        this.b = slVarArr;
        this.c = new ArrayList();
        AnimatorSet animatorSet = new AnimatorSet();
        this.d = animatorSet;
        animatorSet.playTogether(m(slVarArr[0], 0, 255, 0, 300), m(slVarArr[1], 0, 255, 150, 300), m(slVarArr[2], 0, 255, 300, 300), m(slVarArr[0], 255, 0, 1000, 400), m(slVarArr[1], 255, 0, 1000, 400), m(slVarArr[2], 255, 0, 1000, 400));
        animatorSet.addListener(new i8(this, view));
    }

    public static double K(zi4 zi4Var, zi4 zi4Var2) {
        double d = zi4Var.a - zi4Var2.a;
        double d2 = zi4Var.b - zi4Var2.b;
        return (d2 * d2) + (d * d);
    }

    public static void a(ji7[][][] ji7VarArr, int i, ji7 ji7Var) {
        ji7[] ji7VarArr2 = ji7VarArr[i + ji7Var.d][ji7Var.c];
        ti7 ti7Var = ji7Var.a;
        int ordinal = ti7Var.ordinal();
        char c = 2;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        c = 0;
                    } else {
                        qj4.i(ti7Var, "Illegal mode ");
                        return;
                    }
                } else {
                    c = 3;
                }
            } else {
                c = 1;
            }
        }
        ji7 ji7Var2 = ji7VarArr2[c];
        if (ji7Var2 != null && ji7Var2.f <= ji7Var.f) {
            return;
        }
        ji7VarArr2[c] = ji7Var;
    }

    public static boolean g(ti7 ti7Var, char c) {
        int i;
        int ordinal = ti7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        return p44.c(String.valueOf(c));
                    }
                    return false;
                }
            } else {
                int[] iArr = p44.a;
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

    public static boolean h(yc0 yc0Var) {
        if (yc0Var.a == null && yc0Var.b == null) {
            return false;
        }
        return true;
    }

    public static float i(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static boolean r(int[] iArr) {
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

    public static bj4 t() {
        bj4 bj4Var = f;
        if (bj4Var == null) {
            ?? obj = new Object();
            f = obj;
            return obj;
        }
        return bj4Var;
    }

    public static zgc v(int i) {
        int F = um8.F(i);
        if (F != 0) {
            if (F != 1) {
                return zgc.c(40);
            }
            return zgc.c(26);
        }
        return zgc.c(9);
    }

    public final Boolean A() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        oj4 oj4Var = ((FirebaseMessaging) this.d).a;
        oj4Var.a();
        Context context = oj4Var.a;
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
    public final void B() {
        SparseArray sparseArray = (SparseArray) this.d;
        ((j94) this.b).B();
        if (this.a) {
            for (int i = 0; i < sparseArray.size(); i++) {
                ((thb) sparseArray.valueAt(i)).i = true;
            }
        }
    }

    public final pp4 C() {
        pp4 pp4Var = (pp4) this.d;
        if (pp4Var != null) {
            return pp4Var;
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
        int i5 = ((rk0) this.b).b;
        int i6 = i5 - 7;
        for (int i7 = i5 - 1; i7 >= i6; i7--) {
            i = j(8, i7, i);
        }
        for (int i8 = i5 - 8; i8 < i5; i8++) {
            i = j(i8, 8, i);
        }
        pp4 a = pp4.a(j, i);
        if (a == null) {
            a = pp4.a(j ^ 21522, i ^ 21522);
        }
        this.d = a;
        if (a != null) {
            return a;
        }
        throw op4.a();
    }

    public final zgc D() {
        zgc zgcVar = (zgc) this.c;
        if (zgcVar != null) {
            return zgcVar;
        }
        int i = ((rk0) this.b).b;
        int i2 = (i - 17) / 4;
        if (i2 <= 6) {
            return zgc.c(i2);
        }
        int i3 = i - 11;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 5; i6 >= 0; i6--) {
            for (int i7 = i - 9; i7 >= i3; i7--) {
                i5 = j(i7, i6, i5);
            }
        }
        zgc b = zgc.b(i5);
        if (b != null && (b.a << 2) + 17 == i) {
            this.c = b;
            return b;
        }
        for (int i8 = 5; i8 >= 0; i8--) {
            for (int i9 = i - 9; i9 >= i3; i9--) {
                i4 = j(i8, i9, i4);
            }
        }
        zgc b2 = zgc.b(i4);
        if (b2 != null && (b2.a << 2) + 17 == i) {
            this.c = b2;
            return b2;
        }
        throw op4.a();
    }

    public final void E() {
        if (((pp4) this.d) != null) {
            int i = um8.G(8)[((pp4) this.d).b];
            rk0 rk0Var = (rk0) this.b;
            int i2 = rk0Var.b;
            for (int i3 = 0; i3 < i2; i3++) {
                for (int i4 = 0; i4 < i2; i4++) {
                    if (ht2.a(i, i3, i4)) {
                        rk0Var.a(i4, i3);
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
        ((xjb) this.d).e(new f00(this, (byte) 1));
        this.a = false;
    }

    public final boolean H(String str, String str2) {
        synchronized (this) {
            if (!((rz5) ((AtomicMarkableReference) this.b).getReference()).c(str, str2)) {
                return false;
            }
            AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) this.b;
            atomicMarkableReference.set((rz5) atomicMarkableReference.getReference(), true);
            l0c l0cVar = new l0c(this, (byte) 14);
            AtomicReference atomicReference = (AtomicReference) this.c;
            while (!atomicReference.compareAndSet(null, l0cVar)) {
                if (atomicReference.get() != null) {
                    return true;
                }
            }
            ((n13) ((oz6) ((je4) this.d).c).c).a(l0cVar);
            return true;
        }
    }

    public final void I(boolean z) {
        if (!((boolean[]) this.c)[0]) {
            oqc oqcVar = (oqc) ((ry) this.d).d;
            oqcVar.G3 = z;
            oqcVar.invalidate();
        }
    }

    public final void J(ViewGroup viewGroup, wqb wqbVar, yc0 yc0Var, wc0 wc0Var) {
        Objects.requireNonNull(viewGroup);
        Context context = viewGroup.getContext();
        if (((ViewGroup) this.b) != viewGroup) {
            if (this.a) {
                int i = dd0.G;
                ((tc0) this.d).b(false);
            }
            this.b = viewGroup;
            this.c = (WindowManager) context.getSystemService(WindowManager.class);
            tc0 tc0Var = new tc0(this, context, wqbVar, wc0Var);
            this.d = tc0Var;
            m0 m0Var = new m0(this, (byte) 28);
            WeakHashMap weakHashMap = lkc.a;
            dkc.i(tc0Var, m0Var);
        }
        ((tc0) this.d).a(yc0Var);
        if (!this.a) {
            if (((tc0) this.d).getParent() != null) {
                ((WindowManager) this.c).removeView((tc0) this.d);
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 1000, 0, -3);
            layoutParams.softInputMode = 16;
            layoutParams.flags |= -1945959040;
            hm.m(layoutParams);
            hm.s3((WindowManager) this.c, (tc0) this.d, layoutParams);
            ((WindowManager) this.c).addView((tc0) this.d, layoutParams);
            viewGroup.requestDisallowInterceptTouchEvent(true);
            this.a = true;
        }
    }

    public final void L(Runnable runnable, Executor executor) {
        synchronized (this.b) {
            if (this.a) {
                ((ArrayDeque) this.c).add(new fof(runnable, executor));
                return;
            }
            this.a = true;
            O(runnable, executor);
        }
    }

    public final void M(SpannableString spannableString, int i) {
        sl[] slVarArr = (sl[]) this.b;
        int i2 = i + 1;
        spannableString.setSpan(slVarArr[0], i, i2, 0);
        int i3 = i + 2;
        spannableString.setSpan(slVarArr[1], i2, i3, 0);
        spannableString.setSpan(slVarArr[2], i3, i + 3, 0);
    }

    public final void N() {
        synchronized (this.b) {
            if (((ArrayDeque) this.c).isEmpty()) {
                this.a = false;
                return;
            }
            fof fofVar = (fof) ((ArrayDeque) this.c).remove();
            O(fofVar.b, fofVar.a);
        }
    }

    public final void O(Runnable runnable, Executor executor) {
        try {
            executor.execute(new zt4(this, runnable, (byte) 24));
        } catch (RejectedExecutionException unused) {
            N();
        }
    }

    public final void b(defpackage.zgc r13, defpackage.ji7[][][] r14, int r15, defpackage.ji7 r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bj4.b(zgc, ji7[][][], int, ji7):void");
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
    public final p83 createDataSource() {
        xc3 xc3Var = new xc3((String) this.d, 8000, 8000, this.a, (do4) this.b);
        w5c w5cVar = (w5c) this.c;
        if (w5cVar != null) {
            xc3Var.addTransferListener(w5cVar);
        }
        return xc3Var;
    }

    public final void d(z1d z1dVar) {
        ArrayList arrayList = (ArrayList) u();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l55 l55Var = (l55) obj;
            try {
                try {
                    hm.c3(new er6(l55Var.c, (y1d) this.b, l55Var.a, "websocket error: ".concat(m55.b(z1dVar)), (byte) 25));
                } catch (Throwable unused) {
                    l55Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void e() {
        ArrayList arrayList = (ArrayList) u();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l55 l55Var = (l55) obj;
            try {
                try {
                    l55Var.getClass();
                } catch (Throwable unused) {
                    l55Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    @Override
    public final y4c e0(int i, int i2) {
        SparseArray sparseArray = (SparseArray) this.d;
        j94 j94Var = (j94) this.b;
        if (i2 != 3 && i2 != 5) {
            this.a = true;
        }
        if (i2 != 3) {
            return j94Var.e0(i, i2);
        }
        thb thbVar = (thb) sparseArray.get(i);
        if (thbVar != null) {
            return thbVar;
        }
        thb thbVar2 = new thb(j94Var.e0(i, i2), (qhb) this.c);
        sparseArray.put(i, thbVar2);
        return thbVar2;
    }

    @Override
    public final boolean f() {
        return ((up5) this.d).b.f();
    }

    public final int j(int i, int i2, int i3) {
        boolean b;
        boolean z = this.a;
        rk0 rk0Var = (rk0) this.b;
        if (z) {
            b = rk0Var.b(i2, i);
        } else {
            b = rk0Var.b(i, i2);
        }
        int i4 = i3 << 1;
        if (b) {
            return i4 | 1;
        }
        return i4;
    }

    public final ValueAnimator m(sl slVar, int i, int i2, int i3, int i4) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i, i2);
        ofInt.addUpdateListener(new ll(this, slVar, (byte) 14));
        ofInt.setDuration(i4);
        ofInt.setStartDelay(i3);
        ofInt.setInterpolator(r53.f);
        return ofInt;
    }

    @Override
    public final void m0(s1a s1aVar) {
        ((j94) this.b).m0(s1aVar);
    }

    public final wn3 n(zgc zgcVar) {
        int i;
        String str = (String) this.b;
        int length = str.length();
        CharsetEncoder[] charsetEncoderArr = ((gu3) this.c).a;
        ji7[][][] ji7VarArr = (ji7[][][]) Array.newInstance(ji7.class, length + 1, charsetEncoderArr.length, 4);
        b(zgcVar, ji7VarArr, 0, null);
        for (int i2 = 1; i2 <= length; i2++) {
            for (int i3 = 0; i3 < charsetEncoderArr.length; i3++) {
                for (int i4 = 0; i4 < 4; i4++) {
                    ji7 ji7Var = ji7VarArr[i2][i3][i4];
                    if (ji7Var != null && i2 < length) {
                        b(zgcVar, ji7VarArr, i2, ji7Var);
                    }
                }
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        int i7 = -1;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            for (int i9 = 0; i9 < 4; i9++) {
                ji7 ji7Var2 = ji7VarArr[length][i8][i9];
                if (ji7Var2 != null && (i = ji7Var2.f) < i6) {
                    i5 = i8;
                    i7 = i9;
                    i6 = i;
                }
            }
        }
        if (i5 >= 0) {
            return new wn3(this, zgcVar, ji7VarArr[length][i5][i7]);
        }
        throw new Exception(te4.y("Internal error: failed to encode \"", str, "\""));
    }

    public final mu6 o(UUID uuid, f74 f74Var) {
        String str;
        String str2 = f74Var.b;
        if (this.a || TextUtils.isEmpty(str2)) {
            str2 = (String) this.c;
        }
        if (!TextUtils.isEmpty(str2)) {
            HashMap hashMap = new HashMap();
            UUID uuid2 = o61.f;
            if (uuid2.equals(uuid)) {
                str = "text/xml";
            } else if (o61.d.equals(uuid)) {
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
            return vme.a(((bj4) this.b).createDataSource(), str2, f74Var.a, hashMap);
        }
        Map map = Collections.EMPTY_MAP;
        Uri uri = Uri.EMPTY;
        kze.l(uri, "The uri must be set.");
        throw new nu6(new v83(uri, 1, null, map, 0L, -1L, null, 0), uri, gc9.h, 0L, new IllegalStateException("No license URL"));
    }

    public final mu6 q(g74 g74Var) {
        boolean z;
        Charset charset = StandardCharsets.UTF_8;
        byte[][] bArr = {"{\"signedRequest\":\"".getBytes(charset), g74Var.a, "\"}".getBytes(charset)};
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
        kze.d(j, "the total number of elements (%s) in the arrays must fit in an int", z);
        byte[] bArr2 = new byte[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            byte[] bArr3 = bArr[i4];
            System.arraycopy(bArr3, 0, bArr2, i3, bArr3.length);
            i3 += bArr3.length;
        }
        p83 createDataSource = ((bj4) this.b).createDataSource();
        String str = g74Var.b;
        String m27Var = m27.i.toString();
        String valueOf = String.valueOf(i2);
        qzd.a("Content-Length", valueOf);
        return vme.a(createDataSource, str, bArr2, gc9.g(2, new Object[]{"Content-Type", m27Var, "Content-Length", valueOf}, null));
    }

    @Override
    public final void s(int i, boolean z, boolean z2) {
        String str;
        ArrayList arrayList = (ArrayList) this.c;
        up5 up5Var = (up5) this.d;
        HashMap hashMap = (HashMap) this.b;
        if (!hashMap.isEmpty() && up5Var.b != null && !this.a && !z) {
            this.a = true;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Object obj = hashMap.get(arrayList.get(i2));
                ?? obj2 = new Object();
                arrayList2.add(obj2);
                if (obj instanceof pq6) {
                    pq6 pq6Var = (pq6) obj;
                    String str2 = pq6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.l = pq6Var;
                    }
                    obj2.k = pq6Var.s;
                    obj2.e = pq6Var.c;
                    CharSequence charSequence = pq6Var.I;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    } else {
                        str = null;
                    }
                    obj2.d = str;
                    obj2.i = pq6Var.n;
                    obj2.j = pq6Var.r;
                    obj2.h = pq6Var.x;
                }
            }
            up5Var.e(arrayList2, false);
        }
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
                arrayList.add((l55) obj);
            }
            this.d = arrayList;
            this.a = false;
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
        ArrayList arrayList = (ArrayList) this.c;
        boolean z = false;
        char c3 = 2;
        char c4 = 3;
        int i6 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int i7 = (int) i(iArr, i2);
        int i8 = iArr[2];
        rk0 rk0Var = (rk0) this.b;
        int i9 = rk0Var.b;
        int i10 = rk0Var.a;
        int[] iArr2 = (int[]) this.d;
        Arrays.fill(iArr2, 0);
        int i11 = i;
        while (true) {
            f2 = Float.NaN;
            if (i11 >= 0) {
                if (rk0Var.b(i7, i11)) {
                    iArr2[2] = iArr2[2] + 1;
                    i11--;
                } else {
                    while (i11 >= 0 && !rk0Var.b(i7, i11)) {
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
                        while (i11 >= 0 && rk0Var.b(i7, i11)) {
                            int i13 = iArr2[0];
                            if (i13 > i8) {
                                break;
                            }
                            iArr2[0] = i13 + 1;
                            i11--;
                        }
                        if (iArr2[0] <= i8) {
                            int i14 = i + 1;
                            while (i14 < i9 && rk0Var.b(i7, i14)) {
                                iArr2[c] = iArr2[c] + 1;
                                i14++;
                            }
                            if (i14 != i9) {
                                while (i14 < i9 && !rk0Var.b(i7, i14)) {
                                    int i15 = iArr2[3];
                                    if (i15 >= i8) {
                                        break;
                                    }
                                    iArr2[3] = i15 + 1;
                                    i14++;
                                }
                                if (i14 != i9 && iArr2[3] < i8) {
                                    while (i14 < i9 && rk0Var.b(i7, i14)) {
                                        int i16 = iArr2[4];
                                        if (i16 >= i8) {
                                            break;
                                        }
                                        iArr2[4] = i16 + 1;
                                        i14++;
                                    }
                                    int i17 = iArr2[4];
                                    if (i17 < i8 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i17) - i6) * 5 < (i6 << 1) && r(iArr2)) {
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
                } else if (rk0Var.b(i20, i18)) {
                    iArr2[c] = iArr2[c] + 1;
                    i20--;
                } else {
                    while (i20 >= 0 && !rk0Var.b(i20, i18)) {
                        int i21 = iArr2[1];
                        if (i21 > i19) {
                            break;
                        }
                        iArr2[1] = i21 + 1;
                        i20--;
                    }
                    if (i20 >= 0 && iArr2[1] <= i19) {
                        while (i20 >= 0 && rk0Var.b(i20, i18)) {
                            int i22 = iArr2[0];
                            if (i22 > i19) {
                                break;
                            }
                            iArr2[0] = i22 + 1;
                            i20--;
                        }
                        if (iArr2[0] <= i19) {
                            int i23 = i7 + 1;
                            while (i23 < i10 && rk0Var.b(i23, i18)) {
                                iArr2[c] = iArr2[c] + 1;
                                i23++;
                            }
                            if (i23 != i10) {
                                while (i23 < i10 && !rk0Var.b(i23, i18)) {
                                    int i24 = iArr2[3];
                                    if (i24 >= i19) {
                                        break;
                                    }
                                    iArr2[3] = i24 + 1;
                                    i23++;
                                }
                                if (i23 != i10 && iArr2[3] < i19) {
                                    while (i23 < i10 && rk0Var.b(i23, i18)) {
                                        int i25 = iArr2[4];
                                        if (i25 >= i19) {
                                            break;
                                        }
                                        iArr2[4] = i25 + 1;
                                        i23++;
                                    }
                                    int i26 = iArr2[4];
                                    if (i26 < i19 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i26) - i6) * 5 < i6 && r(iArr2)) {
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
                    if (!rk0Var.b(i27 - i28, i18 - i28)) {
                        break;
                    }
                    iArr2[c] = iArr2[c] + 1;
                    i28++;
                    z = r16 == true ? 1 : 0;
                }
                r16 = z;
                if (iArr2[c] != 0) {
                    while (i18 >= i28 && i27 >= i28 && !rk0Var.b(i27 - i28, i18 - i28)) {
                        iArr2[1] = iArr2[1] + 1;
                        i28++;
                    }
                    if (iArr2[1] != 0) {
                        while (i18 >= i28 && i27 >= i28 && rk0Var.b(i27 - i28, i18 - i28)) {
                            iArr2[r16] = iArr2[r16] + 1;
                            i28++;
                        }
                        if (iArr2[r16] != 0) {
                            int i29 = rk0Var.b;
                            int i30 = 1;
                            while (true) {
                                int i31 = i18 + i30;
                                c2 = c4;
                                if (i31 >= i29 || (i5 = i27 + i30) >= i10 || !rk0Var.b(i5, i31)) {
                                    break;
                                }
                                iArr2[c] = iArr2[c] + 1;
                                i30++;
                                c4 = c2;
                            }
                            while (true) {
                                int i32 = i18 + i30;
                                if (i32 >= i29 || (i4 = i27 + i30) >= i10 || rk0Var.b(i4, i32)) {
                                    break;
                                }
                                iArr2[c2] = iArr2[c2] + 1;
                                i30++;
                            }
                            if (iArr2[c2] != 0) {
                                while (true) {
                                    int i33 = i18 + i30;
                                    if (i33 >= i29 || (i3 = i27 + i30) >= i10 || !rk0Var.b(i3, i33)) {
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
                                                zi4 zi4Var = (zi4) arrayList.get(i37);
                                                float f8 = zi4Var.c;
                                                float f9 = zi4Var.a;
                                                float f10 = zi4Var.b;
                                                if (Math.abs(f3 - f10) <= f7 && Math.abs(f4 - f9) <= f7) {
                                                    float abs = Math.abs(f7 - f8);
                                                    if (abs <= 1.0f || abs <= f8) {
                                                        int i38 = zi4Var.d;
                                                        int i39 = i38 + 1;
                                                        float f11 = i38;
                                                        float f12 = (f9 * f11) + f4;
                                                        float f13 = i39;
                                                        arrayList.set(i37, new zi4(f12 / f13, b10.z(f11, f10, f3, f13), b10.z(f11, zi4Var.c, f7, f13), i39));
                                                        return true;
                                                    }
                                                }
                                            }
                                            arrayList.add(new zi4(f4, f3, f7, 1));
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
            zi4 zi4Var = (zi4) obj;
            if (zi4Var.d >= 2) {
                i++;
                f3 += zi4Var.c;
            }
        }
        if (i >= 3) {
            float f4 = f3 / size;
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList.get(i3);
                i3++;
                f2 += Math.abs(((zi4) obj2).c - f4);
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
            ((b64) ((ghb) this.b)).a(new qj4((byte) 2));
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
    public final void k() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void l(Editable editable) {
    }

    public bj4(j94 j94Var, qhb qhbVar) {
        this.b = j94Var;
        this.c = qhbVar;
        this.d = new SparseArray();
    }

    public bj4(rk0 rk0Var, byte b) {
        switch (b) {
            case 3:
                int i = rk0Var.b;
                if (i >= 21 && (i & 3) == 1) {
                    this.b = rk0Var;
                    return;
                }
                throw op4.a();
            default:
                this.b = rk0Var;
                this.c = new ArrayList();
                this.d = new int[5];
                return;
        }
    }

    public bj4(byte b) {
        switch (b) {
            case 13:
                this.b = new Object();
                this.c = new ArrayDeque();
                this.d = new AtomicReference();
                return;
            default:
                this.b = new do4();
                return;
        }
    }

    public bj4(je4 je4Var, boolean z) {
        this.d = je4Var;
        this.c = new AtomicReference(null);
        this.a = z;
        this.b = new AtomicMarkableReference(new rz5(z ? 8192 : 1024), false);
    }
}
