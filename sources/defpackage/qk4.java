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
public final class qk4 implements f93, ie8, ha4 {
    public static final pk4 e = new Object();
    public static qk4 f;
    public boolean a;
    public Object b;
    public Object c;
    public Object d;

    public qk4(View view) {
        al[] alVarArr = {new al(), new al(), new al()};
        this.b = alVarArr;
        this.c = new ArrayList();
        AnimatorSet animatorSet = new AnimatorSet();
        this.d = animatorSet;
        animatorSet.playTogether(m(alVarArr[0], 0, 255, 0, 300), m(alVarArr[1], 0, 255, 150, 300), m(alVarArr[2], 0, 255, 300, 300), m(alVarArr[0], 255, 0, 1000, 400), m(alVarArr[1], 255, 0, 1000, 400), m(alVarArr[2], 255, 0, 1000, 400));
        animatorSet.addListener(new i8(this, view));
    }

    public static double K(ok4 ok4Var, ok4 ok4Var2) {
        double d = ok4Var.a - ok4Var2.a;
        double d2 = ok4Var.b - ok4Var2.b;
        return (d2 * d2) + (d * d);
    }

    public static void a(lk7[][][] lk7VarArr, int i, lk7 lk7Var) {
        lk7[] lk7VarArr2 = lk7VarArr[i + lk7Var.d][lk7Var.c];
        vk7 vk7Var = lk7Var.a;
        int ordinal = vk7Var.ordinal();
        char c = 2;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        c = 0;
                    } else {
                        el4.h(vk7Var, "Illegal mode ");
                        return;
                    }
                } else {
                    c = 3;
                }
            } else {
                c = 1;
            }
        }
        lk7 lk7Var2 = lk7VarArr2[c];
        if (lk7Var2 != null && lk7Var2.f <= lk7Var.f) {
            return;
        }
        lk7VarArr2[c] = lk7Var;
    }

    public static boolean h(vk7 vk7Var, char c) {
        int i;
        int ordinal = vk7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        return o54.c(String.valueOf(c));
                    }
                    return false;
                }
            } else {
                int[] iArr = o54.a;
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

    public static boolean i(wc0 wc0Var) {
        if (wc0Var.a == null && wc0Var.b == null) {
            return false;
        }
        return true;
    }

    public static float k(int[] iArr, int i) {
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

    public static qk4 t() {
        qk4 qk4Var = f;
        if (qk4Var == null) {
            ?? obj = new Object();
            f = obj;
            return obj;
        }
        return qk4Var;
    }

    public static yjc v(int i) {
        int F = op8.F(i);
        if (F != 0) {
            if (F != 1) {
                return yjc.c(40);
            }
            return yjc.c(26);
        }
        return yjc.c(9);
    }

    public final Boolean A() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        cl4 cl4Var = ((FirebaseMessaging) this.d).a;
        cl4Var.a();
        Context context = cl4Var.a;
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
        ((ha4) this.b).B();
        if (this.a) {
            for (int i = 0; i < sparseArray.size(); i++) {
                ((pkb) sparseArray.valueAt(i)).i = true;
            }
        }
    }

    public final gr4 C() {
        gr4 gr4Var = (gr4) this.d;
        if (gr4Var != null) {
            return gr4Var;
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
        int i5 = ((qk0) this.b).b;
        int i6 = i5 - 7;
        for (int i7 = i5 - 1; i7 >= i6; i7--) {
            i = l(8, i7, i);
        }
        for (int i8 = i5 - 8; i8 < i5; i8++) {
            i = l(i8, 8, i);
        }
        gr4 a = gr4.a(l, i);
        if (a == null) {
            a = gr4.a(l ^ 21522, i ^ 21522);
        }
        this.d = a;
        if (a != null) {
            return a;
        }
        throw fr4.a();
    }

    public final yjc D() {
        yjc yjcVar = (yjc) this.c;
        if (yjcVar != null) {
            return yjcVar;
        }
        int i = ((qk0) this.b).b;
        int i2 = (i - 17) / 4;
        if (i2 <= 6) {
            return yjc.c(i2);
        }
        int i3 = i - 11;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 5; i6 >= 0; i6--) {
            for (int i7 = i - 9; i7 >= i3; i7--) {
                i5 = l(i7, i6, i5);
            }
        }
        yjc b = yjc.b(i5);
        if (b != null && (b.a << 2) + 17 == i) {
            this.c = b;
            return b;
        }
        for (int i8 = 5; i8 >= 0; i8--) {
            for (int i9 = i - 9; i9 >= i3; i9--) {
                i4 = l(i8, i9, i4);
            }
        }
        yjc b2 = yjc.b(i4);
        if (b2 != null && (b2.a << 2) + 17 == i) {
            this.c = b2;
            return b2;
        }
        throw fr4.a();
    }

    public final void E() {
        if (((gr4) this.d) != null) {
            int i = op8.G(8)[((gr4) this.d).b];
            qk0 qk0Var = (qk0) this.b;
            int i2 = qk0Var.b;
            for (int i3 = 0; i3 < i2; i3++) {
                for (int i4 = 0; i4 < i2; i4++) {
                    if (zt2.a(i, i3, i4)) {
                        qk0Var.a(i4, i3);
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
        ((tmb) this.d).e(new f00(this, (byte) 1));
        this.a = false;
    }

    public final boolean H(String str, String str2) {
        synchronized (this) {
            if (!((s16) ((AtomicMarkableReference) this.b).getReference()).c(str, str2)) {
                return false;
            }
            AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) this.b;
            atomicMarkableReference.set((s16) atomicMarkableReference.getReference(), true);
            byb bybVar = new byb(this, (byte) 17);
            AtomicReference atomicReference = (AtomicReference) this.c;
            while (!atomicReference.compareAndSet(null, bybVar)) {
                if (atomicReference.get() != null) {
                    return true;
                }
            }
            ((f23) ((p17) ((os2) this.d).b).c).a(bybVar);
            return true;
        }
    }

    public final void I(boolean z) {
        if (!((boolean[]) this.c)[0]) {
            otc otcVar = (otc) ((ey) this.d).d;
            otcVar.G3 = z;
            otcVar.invalidate();
        }
    }

    public final void J(ViewGroup viewGroup, stb stbVar, wc0 wc0Var, uc0 uc0Var) {
        Objects.requireNonNull(viewGroup);
        Context context = viewGroup.getContext();
        if (((ViewGroup) this.b) != viewGroup) {
            if (this.a) {
                int i = bd0.G;
                ((rc0) this.d).b(false);
            }
            this.b = viewGroup;
            this.c = (WindowManager) context.getSystemService(WindowManager.class);
            rc0 rc0Var = new rc0(this, context, stbVar, uc0Var);
            this.d = rc0Var;
            m0 m0Var = new m0(this, (byte) 27);
            WeakHashMap weakHashMap = knc.a;
            cnc.i(rc0Var, m0Var);
        }
        ((rc0) this.d).a(wc0Var);
        if (!this.a) {
            if (((rc0) this.d).getParent() != null) {
                ((WindowManager) this.c).removeView((rc0) this.d);
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 1000, 0, -3);
            layoutParams.softInputMode = 16;
            layoutParams.flags |= -1945959040;
            pl.m(layoutParams);
            pl.u3((WindowManager) this.c, (rc0) this.d, layoutParams);
            ((WindowManager) this.c).addView((rc0) this.d, layoutParams);
            viewGroup.requestDisallowInterceptTouchEvent(true);
            this.a = true;
        }
    }

    public final void L(Runnable runnable, Executor executor) {
        synchronized (this.b) {
            if (this.a) {
                ((ArrayDeque) this.c).add(new nrf(runnable, executor));
                return;
            }
            this.a = true;
            O(runnable, executor);
        }
    }

    public final void M(SpannableString spannableString, int i) {
        al[] alVarArr = (al[]) this.b;
        int i2 = i + 1;
        spannableString.setSpan(alVarArr[0], i, i2, 0);
        int i3 = i + 2;
        spannableString.setSpan(alVarArr[1], i2, i3, 0);
        spannableString.setSpan(alVarArr[2], i3, i + 3, 0);
    }

    public final void N() {
        synchronized (this.b) {
            if (((ArrayDeque) this.c).isEmpty()) {
                this.a = false;
                return;
            }
            nrf nrfVar = (nrf) ((ArrayDeque) this.c).remove();
            O(nrfVar.b, nrfVar.a);
        }
    }

    public final void O(Runnable runnable, Executor executor) {
        try {
            executor.execute(new qv4(this, runnable, (byte) 24));
        } catch (RejectedExecutionException unused) {
            N();
        }
    }

    public final void c(defpackage.yjc r13, defpackage.lk7[][][] r14, int r15, defpackage.lk7 r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk4.c(yjc, lk7[][][], int, lk7):void");
    }

    @Override
    public final h93 createDataSource() {
        pd3 pd3Var = new pd3((String) this.d, 8000, 8000, this.a, (up4) this.b);
        t8c t8cVar = (t8c) this.c;
        if (t8cVar != null) {
            pd3Var.addTransferListener(t8cVar);
        }
        return pd3Var;
    }

    @Override
    public final boolean d() {
        return ((ur5) this.d).b.d();
    }

    public final void e(View view) {
        ArrayList arrayList = (ArrayList) this.c;
        if (arrayList.isEmpty()) {
            ((AnimatorSet) this.d).start();
        }
        if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
    }

    @Override
    public final v7c e0(int i, int i2) {
        SparseArray sparseArray = (SparseArray) this.d;
        ha4 ha4Var = (ha4) this.b;
        if (i2 != 3 && i2 != 5) {
            this.a = true;
        }
        if (i2 != 3) {
            return ha4Var.e0(i, i2);
        }
        pkb pkbVar = (pkb) sparseArray.get(i);
        if (pkbVar != null) {
            return pkbVar;
        }
        pkb pkbVar2 = new pkb(ha4Var.e0(i, i2), (mkb) this.c);
        sparseArray.put(i, pkbVar2);
        return pkbVar2;
    }

    public final void f(j5d j5dVar) {
        ArrayList arrayList = (ArrayList) u();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m75 m75Var = (m75) obj;
            try {
                try {
                    pl.e3(new ft6(m75Var.c, (i5d) this.b, m75Var.a, "websocket error: ".concat(n75.b(j5dVar)), (byte) 25));
                } catch (Throwable unused) {
                    m75Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void g() {
        ArrayList arrayList = (ArrayList) u();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m75 m75Var = (m75) obj;
            try {
                try {
                    m75Var.getClass();
                } catch (Throwable unused) {
                    m75Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final int l(int i, int i2, int i3) {
        boolean b;
        boolean z = this.a;
        qk0 qk0Var = (qk0) this.b;
        if (z) {
            b = qk0Var.b(i2, i);
        } else {
            b = qk0Var.b(i, i2);
        }
        int i4 = i3 << 1;
        if (b) {
            return i4 | 1;
        }
        return i4;
    }

    public final ValueAnimator m(al alVar, int i, int i2, int i3, int i4) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i, i2);
        ofInt.addUpdateListener(new tk(this, alVar, (byte) 15));
        ofInt.setDuration(i4);
        ofInt.setStartDelay(i3);
        ofInt.setInterpolator(k63.f);
        return ofInt;
    }

    @Override
    public final void m0(k4a k4aVar) {
        ((ha4) this.b).m0(k4aVar);
    }

    public final oo3 n(yjc yjcVar) {
        int i;
        String str = (String) this.b;
        int length = str.length();
        CharsetEncoder[] charsetEncoderArr = ((av3) this.c).a;
        lk7[][][] lk7VarArr = (lk7[][][]) Array.newInstance(lk7.class, length + 1, charsetEncoderArr.length, 4);
        c(yjcVar, lk7VarArr, 0, null);
        for (int i2 = 1; i2 <= length; i2++) {
            for (int i3 = 0; i3 < charsetEncoderArr.length; i3++) {
                for (int i4 = 0; i4 < 4; i4++) {
                    lk7 lk7Var = lk7VarArr[i2][i3][i4];
                    if (lk7Var != null && i2 < length) {
                        c(yjcVar, lk7VarArr, i2, lk7Var);
                    }
                }
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        int i7 = -1;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            for (int i9 = 0; i9 < 4; i9++) {
                lk7 lk7Var2 = lk7VarArr[length][i8][i9];
                if (lk7Var2 != null && (i = lk7Var2.f) < i6) {
                    i5 = i8;
                    i7 = i9;
                    i6 = i;
                }
            }
        }
        if (i5 >= 0) {
            return new oo3(this, yjcVar, lk7VarArr[length][i5][i7]);
        }
        throw new Exception(en4.x("Internal error: failed to encode \"", str, "\""));
    }

    public final mw6 o(UUID uuid, d84 d84Var) {
        String str;
        String str2 = d84Var.b;
        if (this.a || TextUtils.isEmpty(str2)) {
            str2 = (String) this.c;
        }
        if (!TextUtils.isEmpty(str2)) {
            HashMap hashMap = new HashMap();
            UUID uuid2 = n61.f;
            if (uuid2.equals(uuid)) {
                str = "text/xml";
            } else if (n61.d.equals(uuid)) {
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
            return hqe.a(((qk4) this.b).createDataSource(), str2, d84Var.a, hashMap);
        }
        Map map = Collections.EMPTY_MAP;
        Uri uri = Uri.EMPTY;
        v2f.l(uri, "The uri must be set.");
        throw new nw6(new n93(uri, 1, null, map, 0L, -1L, null, 0), uri, ye9.h, 0L, new IllegalStateException("No license URL"));
    }

    public final mw6 p(e84 e84Var) {
        boolean z;
        Charset charset = StandardCharsets.UTF_8;
        byte[][] bArr = {"{\"signedRequest\":\"".getBytes(charset), e84Var.a, "\"}".getBytes(charset)};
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
        v2f.d(j, "the total number of elements (%s) in the arrays must fit in an int", z);
        byte[] bArr2 = new byte[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            byte[] bArr3 = bArr[i4];
            System.arraycopy(bArr3, 0, bArr2, i3, bArr3.length);
            i3 += bArr3.length;
        }
        h93 createDataSource = ((qk4) this.b).createDataSource();
        String str = e84Var.b;
        String n47Var = n47.i.toString();
        String valueOf = String.valueOf(i2);
        e3e.a("Content-Length", valueOf);
        return hqe.a(createDataSource, str, bArr2, ye9.g(2, new Object[]{"Content-Type", n47Var, "Content-Length", valueOf}, null));
    }

    @Override
    public final void s(int i, boolean z, boolean z2) {
        String str;
        ArrayList arrayList = (ArrayList) this.c;
        ur5 ur5Var = (ur5) this.d;
        HashMap hashMap = (HashMap) this.b;
        if (!hashMap.isEmpty() && ur5Var.b != null && !this.a && !z) {
            this.a = true;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Object obj = hashMap.get(arrayList.get(i2));
                ?? obj2 = new Object();
                arrayList2.add(obj2);
                if (obj instanceof qs6) {
                    qs6 qs6Var = (qs6) obj;
                    String str2 = qs6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.l = qs6Var;
                    }
                    obj2.k = qs6Var.s;
                    obj2.e = qs6Var.c;
                    CharSequence charSequence = qs6Var.I;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    } else {
                        str = null;
                    }
                    obj2.d = str;
                    obj2.i = qs6Var.n;
                    obj2.j = qs6Var.r;
                    obj2.h = qs6Var.x;
                }
            }
            ur5Var.e(arrayList2, false);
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
                arrayList.add((m75) obj);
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
        int k = (int) k(iArr, i2);
        int i7 = iArr[2];
        qk0 qk0Var = (qk0) this.b;
        int i8 = qk0Var.b;
        int i9 = qk0Var.a;
        int[] iArr2 = (int[]) this.d;
        Arrays.fill(iArr2, 0);
        int i10 = i;
        while (true) {
            f2 = Float.NaN;
            if (i10 >= 0) {
                if (qk0Var.b(k, i10)) {
                    iArr2[2] = iArr2[2] + 1;
                    i10--;
                } else {
                    while (i10 >= 0 && !qk0Var.b(k, i10)) {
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
                        while (i10 >= 0 && qk0Var.b(k, i10)) {
                            int i12 = iArr2[0];
                            if (i12 > i7) {
                                break;
                            }
                            iArr2[0] = i12 + 1;
                            i10--;
                        }
                        if (iArr2[0] <= i7) {
                            int i13 = i + 1;
                            while (i13 < i8 && qk0Var.b(k, i13)) {
                                iArr2[c] = iArr2[c] + 1;
                                i13++;
                            }
                            if (i13 != i8) {
                                while (i13 < i8 && !qk0Var.b(k, i13)) {
                                    int i14 = iArr2[3];
                                    if (i14 >= i7) {
                                        break;
                                    }
                                    iArr2[3] = i14 + 1;
                                    i13++;
                                }
                                if (i13 != i8 && iArr2[3] < i7) {
                                    while (i13 < i8 && qk0Var.b(k, i13)) {
                                        int i15 = iArr2[4];
                                        if (i15 >= i7) {
                                            break;
                                        }
                                        iArr2[4] = i15 + 1;
                                        i13++;
                                    }
                                    int i16 = iArr2[4];
                                    if (i16 < i7 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i16) - i6) * 5 < (i6 << 1) && r(iArr2)) {
                                        f3 = k(iArr2, i13);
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
            int i19 = k;
            while (true) {
                if (i19 < 0) {
                    break;
                } else if (qk0Var.b(i19, i17)) {
                    iArr2[c] = iArr2[c] + 1;
                    i19--;
                } else {
                    while (i19 >= 0 && !qk0Var.b(i19, i17)) {
                        int i20 = iArr2[1];
                        if (i20 > i18) {
                            break;
                        }
                        iArr2[1] = i20 + 1;
                        i19--;
                    }
                    if (i19 >= 0 && iArr2[1] <= i18) {
                        while (i19 >= 0 && qk0Var.b(i19, i17)) {
                            int i21 = iArr2[0];
                            if (i21 > i18) {
                                break;
                            }
                            iArr2[0] = i21 + 1;
                            i19--;
                        }
                        if (iArr2[0] <= i18) {
                            int i22 = k + 1;
                            while (i22 < i9 && qk0Var.b(i22, i17)) {
                                iArr2[c] = iArr2[c] + 1;
                                i22++;
                            }
                            if (i22 != i9) {
                                while (i22 < i9 && !qk0Var.b(i22, i17)) {
                                    int i23 = iArr2[3];
                                    if (i23 >= i18) {
                                        break;
                                    }
                                    iArr2[3] = i23 + 1;
                                    i22++;
                                }
                                if (i22 != i9 && iArr2[3] < i18) {
                                    while (i22 < i9 && qk0Var.b(i22, i17)) {
                                        int i24 = iArr2[4];
                                        if (i24 >= i18) {
                                            break;
                                        }
                                        iArr2[4] = i24 + 1;
                                        i22++;
                                    }
                                    int i25 = iArr2[4];
                                    if (i25 < i18 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i25) - i6) * 5 < i6 && r(iArr2)) {
                                        f2 = k(iArr2, i22);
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
                    if (!qk0Var.b(i26 - i27, i17 - i27)) {
                        break;
                    }
                    iArr2[c] = iArr2[c] + 1;
                    i27++;
                    z = r16 == true ? 1 : 0;
                }
                r16 = z;
                if (iArr2[c] != 0) {
                    while (i17 >= i27 && i26 >= i27 && !qk0Var.b(i26 - i27, i17 - i27)) {
                        iArr2[1] = iArr2[1] + 1;
                        i27++;
                    }
                    if (iArr2[1] != 0) {
                        while (i17 >= i27 && i26 >= i27 && qk0Var.b(i26 - i27, i17 - i27)) {
                            iArr2[r16] = iArr2[r16] + 1;
                            i27++;
                        }
                        if (iArr2[r16] != 0) {
                            int i28 = qk0Var.b;
                            int i29 = 1;
                            while (true) {
                                int i30 = i17 + i29;
                                c2 = c4;
                                if (i30 >= i28 || (i5 = i26 + i29) >= i9 || !qk0Var.b(i5, i30)) {
                                    break;
                                }
                                iArr2[c] = iArr2[c] + 1;
                                i29++;
                                c4 = c2;
                            }
                            while (true) {
                                int i31 = i17 + i29;
                                if (i31 >= i28 || (i4 = i26 + i29) >= i9 || qk0Var.b(i4, i31)) {
                                    break;
                                }
                                iArr2[c2] = iArr2[c2] + 1;
                                i29++;
                            }
                            if (iArr2[c2] != 0) {
                                while (true) {
                                    int i32 = i17 + i29;
                                    if (i32 >= i28 || (i3 = i26 + i29) >= i9 || !qk0Var.b(i3, i32)) {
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
                                                ok4 ok4Var = (ok4) arrayList.get(i36);
                                                float f8 = ok4Var.c;
                                                float f9 = ok4Var.a;
                                                float f10 = ok4Var.b;
                                                if (Math.abs(f3 - f10) <= f7 && Math.abs(f4 - f9) <= f7) {
                                                    float abs = Math.abs(f7 - f8);
                                                    if (abs <= 1.0f || abs <= f8) {
                                                        int i37 = ok4Var.d;
                                                        int i38 = i37 + 1;
                                                        float f11 = i37;
                                                        float f12 = (f9 * f11) + f4;
                                                        float f13 = i38;
                                                        arrayList.set(i36, new ok4(f12 / f13, a10.z(f11, f10, f3, f13), a10.z(f11, ok4Var.c, f7, f13), i38));
                                                        return true;
                                                    }
                                                }
                                            }
                                            arrayList.add(new ok4(f4, f3, f7, 1));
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
            ok4 ok4Var = (ok4) obj;
            if (ok4Var.d >= 2) {
                i++;
                f3 += ok4Var.c;
            }
        }
        if (i >= 3) {
            float f4 = f3 / size;
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList.get(i3);
                i3++;
                f2 += Math.abs(((ok4) obj2).c - f4);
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
            ((z64) ((ckb) this.b)).a(new el4((byte) 2));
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
    public final void b() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void j(Editable editable) {
    }

    public qk4(ha4 ha4Var, mkb mkbVar) {
        this.b = ha4Var;
        this.c = mkbVar;
        this.d = new SparseArray();
    }

    public qk4(qk0 qk0Var, byte b) {
        switch (b) {
            case 3:
                int i = qk0Var.b;
                if (i >= 21 && (i & 3) == 1) {
                    this.b = qk0Var;
                    return;
                }
                throw fr4.a();
            default:
                this.b = qk0Var;
                this.c = new ArrayList();
                this.d = new int[5];
                return;
        }
    }

    public qk4(byte b) {
        switch (b) {
            case 13:
                this.b = new Object();
                this.c = new ArrayDeque();
                this.d = new AtomicReference();
                return;
            default:
                this.b = new up4();
                return;
        }
    }

    public qk4(os2 os2Var, boolean z) {
        this.d = os2Var;
        this.c = new AtomicReference(null);
        this.a = z;
        this.b = new AtomicMarkableReference(new s16(z ? 8192 : 1024), false);
    }
}
