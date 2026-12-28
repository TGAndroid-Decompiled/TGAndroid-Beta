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
public final class sm4 implements qh8, f93, yb4 {
    public static final rm4 f = new Object();
    public static sm4 h;
    public final byte a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;

    public sm4(View view) {
        this.a = (byte) 7;
        yl[] ylVarArr = {new yl(), new yl(), new yl()};
        this.c = ylVarArr;
        this.d = new ArrayList();
        AnimatorSet animatorSet = new AnimatorSet();
        this.e = animatorSet;
        animatorSet.playTogether(o(ylVarArr[0], 0, 255, 0, 300), o(ylVarArr[1], 0, 255, 150, 300), o(ylVarArr[2], 0, 255, 300, 300), o(ylVarArr[0], 255, 0, 1000, 400), o(ylVarArr[1], 255, 0, 1000, 400), o(ylVarArr[2], 255, 0, 1000, 400));
        animatorSet.addListener(new i8(this, view));
    }

    public static double Q(qm4 qm4Var, qm4 qm4Var2) {
        double d = qm4Var.a - qm4Var2.a;
        double d2 = qm4Var.b - qm4Var2.b;
        return (d2 * d2) + (d * d);
    }

    public static void a(um7[][][] um7VarArr, int i, um7 um7Var) {
        um7[] um7VarArr2 = um7VarArr[i + um7Var.d][um7Var.c];
        en7 en7Var = um7Var.a;
        int ordinal = en7Var.ordinal();
        char c = 2;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        c = 0;
                    } else {
                        fn4.f(en7Var, "Illegal mode ");
                        return;
                    }
                } else {
                    c = 3;
                }
            } else {
                c = 1;
            }
        }
        um7 um7Var2 = um7VarArr2[c];
        if (um7Var2 != null && um7Var2.f <= um7Var.f) {
            return;
        }
        um7VarArr2[c] = um7Var;
    }

    public static boolean i(en7 en7Var, char c) {
        int i;
        int ordinal = en7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        return q64.c(String.valueOf(c));
                    }
                    return false;
                }
            } else {
                int[] iArr = q64.a;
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

    public static sm4 t() {
        sm4 sm4Var = h;
        if (sm4Var == null) {
            sm4 sm4Var2 = new sm4((byte) 2, false);
            h = sm4Var2;
            return sm4Var2;
        }
        return sm4Var;
    }

    public static l9f v(int i) {
        int F = vs8.F(i);
        if (F != 0) {
            if (F != 1) {
                return l9f.c(40);
            }
            return l9f.c(26);
        }
        return l9f.c(9);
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
        dn4 dn4Var = ((FirebaseMessaging) this.e).a;
        dn4Var.a();
        Context context = dn4Var.a;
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

    public final ft4 G() {
        ft4 ft4Var = (ft4) this.e;
        if (ft4Var != null) {
            return ft4Var;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            i2 = n(i3, 8, i2);
        }
        int n = n(8, 7, n(8, 8, n(7, 8, i2)));
        for (int i4 = 5; i4 >= 0; i4--) {
            n = n(8, i4, n);
        }
        int i5 = ((ol0) this.c).b;
        int i6 = i5 - 7;
        for (int i7 = i5 - 1; i7 >= i6; i7--) {
            i = n(8, i7, i);
        }
        for (int i8 = i5 - 8; i8 < i5; i8++) {
            i = n(i8, 8, i);
        }
        ft4 a = ft4.a(n, i);
        if (a == null) {
            a = ft4.a(n ^ 21522, i ^ 21522);
        }
        this.e = a;
        if (a != null) {
            return a;
        }
        throw et4.a();
    }

    public final l9f H() {
        l9f l9fVar = (l9f) this.d;
        if (l9fVar != null) {
            return l9fVar;
        }
        int i = ((ol0) this.c).b;
        int i2 = (i - 17) / 4;
        if (i2 <= 6) {
            l9f c = l9f.c(i2);
            this.d = c;
            return c;
        }
        int i3 = i - 11;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 5; i6 >= 0; i6--) {
            for (int i7 = i - 9; i7 >= i3; i7--) {
                i5 = n(i7, i6, i5);
            }
        }
        l9f b = l9f.b(i5);
        if (b != null && (b.a << 2) + 17 == i) {
            this.d = b;
            return b;
        }
        for (int i8 = 5; i8 >= 0; i8--) {
            for (int i9 = i - 9; i9 >= i3; i9--) {
                i4 = n(i8, i9, i4);
            }
        }
        l9f b2 = l9f.b(i4);
        if (b2 != null && (b2.a << 2) + 17 == i) {
            this.d = b2;
            return b2;
        }
        throw et4.a();
    }

    public final void I() {
        if (((ft4) this.e) != null) {
            int i = vs8.G(8)[((ft4) this.e).b];
            ol0 ol0Var = (ol0) this.c;
            int i2 = ol0Var.b;
            for (int i3 = 0; i3 < i2; i3++) {
                for (int i4 = 0; i4 < i2; i4++) {
                    if (du2.a(i, i3, i4)) {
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
        ((cpb) this.e).f(new qz(this, (byte) 4));
        this.b = false;
    }

    public final boolean N(String str, String str2) {
        synchronized (this) {
            if (!((r46) ((AtomicMarkableReference) this.c).getReference()).c(str, str2)) {
                return false;
            }
            AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) this.c;
            atomicMarkableReference.set((r46) atomicMarkableReference.getReference(), true);
            dwe dweVar = new dwe(this, (byte) 13);
            AtomicReference atomicReference = (AtomicReference) this.d;
            while (!atomicReference.compareAndSet(null, dweVar)) {
                if (atomicReference.get() != null) {
                    return true;
                }
            }
            ((d23) ((w37) ((ai4) this.e).c).c).a(dweVar);
            return true;
        }
    }

    public final void O(boolean z) {
        if (!((boolean[]) this.d)[0]) {
            nkf nkfVar = (nkf) ((cz) this.e).d;
            nkfVar.N3 = z;
            nkfVar.invalidate();
        }
    }

    public final void P(ViewGroup viewGroup, wie wieVar, zd0 zd0Var, xd0 xd0Var) {
        Objects.requireNonNull(viewGroup);
        Context context = viewGroup.getContext();
        if (((ViewGroup) this.c) != viewGroup) {
            if (this.b) {
                int i = de0.J;
                ((ud0) this.e).b(false);
            }
            this.c = viewGroup;
            this.d = (WindowManager) context.getSystemService(WindowManager.class);
            ud0 ud0Var = new ud0(this, context, wieVar, xd0Var);
            this.e = ud0Var;
            l0 l0Var = new l0(this, (byte) 29);
            WeakHashMap weakHashMap = fef.a;
            xdf.i(ud0Var, l0Var);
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
                ((ArrayDeque) this.d).add(new gii(runnable, executor));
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
            gii giiVar = (gii) ((ArrayDeque) this.d).remove();
            U(giiVar.b, giiVar.a);
        }
    }

    public final void U(Runnable runnable, Executor executor) {
        try {
            executor.execute(new zng(this, runnable, (byte) 22));
        } catch (RejectedExecutionException unused) {
            T();
        }
    }

    @Override
    public final axe X0(int i, int i2) {
        SparseArray sparseArray = (SparseArray) this.e;
        yb4 yb4Var = (yb4) this.c;
        if (i2 != 3 && i2 != 5) {
            this.b = true;
        }
        if (i2 != 3) {
            return yb4Var.X0(i, i2);
        }
        ymb ymbVar = (ymb) sparseArray.get(i);
        if (ymbVar != null) {
            return ymbVar;
        }
        ymb ymbVar2 = new ymb(yb4Var.X0(i, i2), (vmb) this.d);
        sparseArray.put(i, ymbVar2);
        return ymbVar2;
    }

    @Override
    public final void Z0(f7a f7aVar) {
        ((yb4) this.c).Z0(f7aVar);
    }

    public final void b(defpackage.l9f r15, defpackage.um7[][][] r16, int r17, defpackage.um7 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sm4.b(l9f, um7[][][], int, um7):void");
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
    public final h93 createDataSource() {
        ge3 ge3Var = new ge3((String) this.e, 8000, 8000, this.b, (jf4) this.c);
        yxe yxeVar = (yxe) this.d;
        if (yxeVar != null) {
            ge3Var.addTransferListener(yxeVar);
        }
        return ge3Var;
    }

    @Override
    public final boolean d() {
        switch (this.a) {
            case 5:
                return true;
            default:
                return ((ou5) this.e).b.d();
        }
    }

    public final void e(kwf kwfVar) {
        ArrayList arrayList = (ArrayList) u();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mb5 mb5Var = (mb5) obj;
            try {
                try {
                    nm.h3(new qv6(mb5Var.c, (jwf) this.c, mb5Var.a, "websocket error: ".concat(nb5.b(kwfVar)), (byte) 25));
                } catch (Throwable unused) {
                    mb5Var.getClass();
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
            mb5 mb5Var = (mb5) obj;
            try {
                try {
                    mb5Var.getClass();
                } catch (Throwable unused) {
                    mb5Var.getClass();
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
    public final void j() {
        byte b = this.a;
    }

    @Override
    public final void m(int i, boolean z, boolean z2) {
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
                        yu6 yu6Var = (yu6) obj;
                        String str3 = yu6Var.h;
                        if (str3 != null) {
                            obj2.c = str3;
                        } else {
                            obj2.l = yu6Var;
                        }
                        obj2.e = yu6Var.c;
                        obj2.k = yu6Var.s;
                        CharSequence charSequence = yu6Var.I;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = yu6Var.n;
                        obj2.j = yu6Var.r;
                        obj2.h = yu6Var.x;
                        frb frbVar = yu6Var.N;
                        if (frbVar != null && yu6Var.H) {
                            obj2.m = frbVar;
                            obj2.n = yu6Var.O;
                        }
                        System.currentTimeMillis();
                    }
                    ((yv1) ((v22) this.e).n1).C6(i, arrayList2, z2);
                    return;
                }
                return;
            default:
                ArrayList arrayList3 = (ArrayList) this.d;
                ou5 ou5Var = (ou5) this.e;
                HashMap hashMap2 = (HashMap) this.c;
                if (!hashMap2.isEmpty() && ou5Var.b != null && !this.b && !z) {
                    this.b = true;
                    ArrayList arrayList4 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        Object obj3 = hashMap2.get(arrayList3.get(i3));
                        ?? obj4 = new Object();
                        arrayList4.add(obj4);
                        if (obj3 instanceof yu6) {
                            yu6 yu6Var2 = (yu6) obj3;
                            String str4 = yu6Var2.h;
                            if (str4 != null) {
                                obj4.c = str4;
                            } else {
                                obj4.l = yu6Var2;
                            }
                            obj4.k = yu6Var2.s;
                            obj4.e = yu6Var2.c;
                            CharSequence charSequence2 = yu6Var2.I;
                            if (charSequence2 != null) {
                                str2 = charSequence2.toString();
                            } else {
                                str2 = null;
                            }
                            obj4.d = str2;
                            obj4.i = yu6Var2.n;
                            obj4.j = yu6Var2.r;
                            obj4.h = yu6Var2.x;
                        }
                    }
                    ou5Var.e(arrayList4, false);
                    return;
                }
                return;
        }
    }

    public final int n(int i, int i2, int i3) {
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
    public final void n0() {
        SparseArray sparseArray = (SparseArray) this.e;
        ((yb4) this.c).n0();
        if (this.b) {
            for (int i = 0; i < sparseArray.size(); i++) {
                ((ymb) sparseArray.valueAt(i)).i = true;
            }
        }
    }

    public final ValueAnimator o(yl ylVar, int i, int i2, int i3, int i4) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i, i2);
        ofInt.addUpdateListener(new rl(this, ylVar, (byte) 15));
        ofInt.setDuration(i4);
        ofInt.setStartDelay(i3);
        ofInt.setInterpolator(h63.f);
        return ofInt;
    }

    public final wa7 p(l9f l9fVar, boolean z) {
        int i;
        CharsetEncoder[] charsetEncoderArr = ((mw3) this.d).a;
        String str = (String) this.c;
        int length = str.length();
        if (length == 0) {
            return new wa7(this, l9fVar, new um7(this, en7.BYTE, 0, 0, 0, null, l9fVar), z);
        }
        um7[][][] um7VarArr = (um7[][][]) Array.newInstance(um7.class, length + 1, charsetEncoderArr.length, 4);
        b(l9fVar, um7VarArr, 0, null);
        for (int i2 = 1; i2 <= length; i2++) {
            for (int i3 = 0; i3 < charsetEncoderArr.length; i3++) {
                for (int i4 = 0; i4 < 4; i4++) {
                    um7 um7Var = um7VarArr[i2][i3][i4];
                    if (um7Var != null && i2 < length) {
                        b(l9fVar, um7VarArr, i2, um7Var);
                    }
                }
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        int i7 = -1;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            for (int i9 = 0; i9 < 4; i9++) {
                um7 um7Var2 = um7VarArr[length][i8][i9];
                if (um7Var2 != null && (i = um7Var2.f) < i6) {
                    i5 = i8;
                    i7 = i9;
                    i6 = i;
                }
            }
        }
        if (i5 >= 0) {
            return new wa7(this, l9fVar, um7VarArr[length][i5][i7], z);
        }
        throw new Exception(ss6.o("Internal error: failed to encode \"", str, "\""));
    }

    public final wy6 q(UUID uuid, k94 k94Var) {
        String str;
        String str2 = k94Var.b;
        if (this.b || TextUtils.isEmpty(str2)) {
            str2 = (String) this.d;
        }
        if (!TextUtils.isEmpty(str2)) {
            HashMap hashMap = new HashMap();
            UUID uuid2 = h71.f;
            if (uuid2.equals(uuid)) {
                str = "text/xml";
            } else if (h71.d.equals(uuid)) {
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
            return oih.a(((sm4) this.c).createDataSource(), str2, k94Var.a, hashMap);
        }
        Map map = Collections.EMPTY_MAP;
        Uri uri = Uri.EMPTY;
        evh.l(uri, "The uri must be set.");
        throw new xy6(new n93(uri, 1, null, map, 0L, -1L, null, 0), uri, th9.h, 0L, new IllegalStateException("No license URL"));
    }

    public final wy6 r(l94 l94Var) {
        boolean z;
        Charset charset = StandardCharsets.UTF_8;
        byte[][] bArr = {"{\"signedRequest\":\"".getBytes(charset), l94Var.a, "\"}".getBytes(charset)};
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
        evh.d(j, "the total number of elements (%s) in the arrays must fit in an int", z);
        byte[] bArr2 = new byte[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            byte[] bArr3 = bArr[i4];
            System.arraycopy(bArr3, 0, bArr2, i3, bArr3.length);
            i3 += bArr3.length;
        }
        h93 createDataSource = ((sm4) this.c).createDataSource();
        String str = l94Var.b;
        String u67Var = u67.i.toString();
        String valueOf = String.valueOf(i2);
        ebh.a("Content-Length", valueOf);
        return oih.a(createDataSource, str, bArr2, th9.j(2, new Object[]{"Content-Type", u67Var, "Content-Length", valueOf}, null));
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
                arrayList.add((mb5) obj);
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
                                                qm4 qm4Var = (qm4) arrayList.get(i36);
                                                float f8 = qm4Var.c;
                                                float f9 = qm4Var.a;
                                                float f10 = qm4Var.b;
                                                if (Math.abs(f3 - f10) <= f7 && Math.abs(f4 - f9) <= f7) {
                                                    float abs = Math.abs(f7 - f8);
                                                    if (abs <= 1.0f || abs <= f8) {
                                                        int i37 = qm4Var.d;
                                                        int i38 = i37 + 1;
                                                        float f11 = i37;
                                                        float f12 = (f9 * f11) + f4;
                                                        float f13 = i38;
                                                        arrayList.set(i36, new qm4(f12 / f13, h50.A(f11, f10, f3, f13), h50.A(f11, qm4Var.c, f7, f13), i38));
                                                        return true;
                                                    }
                                                }
                                            }
                                            arrayList.add(new qm4(f4, f3, f7, 1));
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
        qm4[] qm4VarArr = new qm4[3];
        int size2 = arrayList.size();
        float f2 = 0.0f;
        int i = 0;
        int i2 = 0;
        float f3 = 0.0f;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            qm4 qm4Var = (qm4) obj;
            if (qm4Var.d >= 2) {
                if (i < 3) {
                    qm4VarArr[i] = qm4Var;
                }
                i++;
                f3 += qm4Var.c;
            }
        }
        if (i >= 3) {
            float f4 = f3 / size;
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList.get(i3);
                i3++;
                f2 += Math.abs(((qm4) obj2).c - f4);
            }
            if (f2 <= f3 * 0.05f) {
                if (i <= 3) {
                    qm4 qm4Var2 = qm4VarArr[0];
                    qm4 qm4Var3 = qm4VarArr[1];
                    qm4 qm4Var4 = qm4VarArr[2];
                    double[] dArr = {Q(qm4Var2, qm4Var3), Q(qm4Var3, qm4Var4), Q(qm4Var2, qm4Var4)};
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
            ((c84) ((lmb) this.c)).a(new fn4((byte) 7));
        }
        this.b = true;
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

    public sm4(uv7 uv7Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = uv7Var;
        this.c = hashMap;
        this.d = arrayList;
    }

    public sm4(byte b, boolean z) {
        this.a = b;
    }

    public sm4(jwf jwfVar) {
        this.a = (byte) 11;
        this.d = new ArrayList();
        this.b = true;
        this.c = jwfVar;
    }

    public sm4(yb4 yb4Var, vmb vmbVar) {
        this.a = (byte) 14;
        this.c = yb4Var;
        this.d = vmbVar;
        this.e = new SparseArray();
    }

    public sm4(ol0 ol0Var, byte b) {
        this.a = b;
        switch (b) {
            case 3:
                int i = ol0Var.b;
                if (i >= 21 && i <= 177 && (i & 3) == 1 && ol0Var.a == i) {
                    this.c = ol0Var;
                    return;
                }
                throw et4.a();
            default:
                this.c = ol0Var;
                this.d = new ArrayList();
                this.e = new int[5];
                return;
        }
    }

    public sm4(Context context, Looper looper, Looper looper2, y94 y94Var, apb apbVar) {
        this.a = (byte) 1;
        this.c = context.getApplicationContext();
        this.e = apbVar.a(looper, null);
        this.d = new o10(this, apbVar.a(looper2, null), y94Var);
    }

    public sm4(String str, boolean z, sm4 sm4Var) {
        this.a = (byte) 9;
        evh.f((z && TextUtils.isEmpty(str)) ? false : true);
        this.c = sm4Var;
        this.d = str;
        this.b = z;
        this.e = new HashMap();
    }

    public sm4(byte b) {
        this.a = b;
        switch (b) {
            case 15:
                this.c = new Object();
                this.d = new ArrayDeque();
                this.e = new AtomicReference();
                return;
            default:
                this.c = new jf4((byte) 8);
                return;
        }
    }

    public sm4(String str, Charset charset, boolean z, x74 x74Var) {
        this.a = (byte) 13;
        this.c = str;
        this.b = z;
        this.d = new mw3(str, charset);
        this.e = x74Var;
    }

    public sm4(ai4 ai4Var, boolean z) {
        this.a = (byte) 16;
        this.e = ai4Var;
        this.d = new AtomicReference(null);
        this.b = z;
        this.c = new AtomicMarkableReference(new r46(z ? 8192 : 1024), false);
    }

    public sm4(FirebaseMessaging firebaseMessaging, lmb lmbVar) {
        this.a = (byte) 8;
        this.e = firebaseMessaging;
        this.c = lmbVar;
    }

    public sm4(boolean[] zArr, cz czVar) {
        this.a = (byte) 4;
        this.d = zArr;
        this.e = czVar;
        this.c = new float[4];
    }
}
