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
public final class pp4 implements gb3, qo8, re4 {
    public static final op4 e = new Object();
    public static pp4 f;
    public boolean a;
    public Object b;
    public Object c;
    public Object d;

    public pp4(View view) {
        nl[] nlVarArr = {new nl(), new nl(), new nl()};
        this.b = nlVarArr;
        this.c = new ArrayList();
        AnimatorSet animatorSet = new AnimatorSet();
        this.d = animatorSet;
        animatorSet.playTogether(k(nlVarArr[0], 0, 255, 0, 300), k(nlVarArr[1], 0, 255, 150, 300), k(nlVarArr[2], 0, 255, 300, 300), k(nlVarArr[0], 255, 0, 1000, 400), k(nlVarArr[1], 255, 0, 1000, 400), k(nlVarArr[2], 255, 0, 1000, 400));
        animatorSet.addListener(new k8(this, view));
    }

    public static double H(np4 np4Var, np4 np4Var2) {
        double d = np4Var.a - np4Var2.a;
        double d2 = np4Var.b - np4Var2.b;
        return (d2 * d2) + (d * d);
    }

    public static void a(ps7[][][] ps7VarArr, int i, ps7 ps7Var) {
        ps7[] ps7VarArr2 = ps7VarArr[i + ps7Var.d][ps7Var.c];
        zs7 zs7Var = ps7Var.a;
        int ordinal = zs7Var.ordinal();
        char c = 2;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        c = 0;
                    } else {
                        cq4.g(zs7Var, "Illegal mode ");
                        return;
                    }
                } else {
                    c = 3;
                }
            } else {
                c = 1;
            }
        }
        ps7 ps7Var2 = ps7VarArr2[c];
        if (ps7Var2 != null && ps7Var2.f <= ps7Var.f) {
            return;
        }
        ps7VarArr2[c] = ps7Var;
    }

    public static boolean g(zs7 zs7Var, char c) {
        int i;
        int ordinal = zs7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        return f94.c(String.valueOf(c));
                    }
                    return false;
                }
            } else {
                int[] iArr = f94.a;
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

    public static boolean h(sd0 sd0Var) {
        if (sd0Var.a == null && sd0Var.b == null) {
            return false;
        }
        return true;
    }

    public static float i(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static boolean o(int[] iArr) {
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

    public static pp4 p() {
        pp4 pp4Var = f;
        if (pp4Var == null) {
            ?? obj = new Object();
            f = obj;
            return obj;
        }
        return pp4Var;
    }

    public static jxc s(int i) {
        int F = wz8.F(i);
        if (F != 0) {
            if (F != 1) {
                return jxc.c(40);
            }
            return jxc.c(26);
        }
        return jxc.c(9);
    }

    public final jxc A() {
        jxc jxcVar = (jxc) this.c;
        if (jxcVar != null) {
            return jxcVar;
        }
        int i = ((ml0) this.b).b;
        int i2 = (i - 17) / 4;
        if (i2 <= 6) {
            return jxc.c(i2);
        }
        int i3 = i - 11;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 5; i6 >= 0; i6--) {
            for (int i7 = i - 9; i7 >= i3; i7--) {
                i5 = j(i7, i6, i5);
            }
        }
        jxc b = jxc.b(i5);
        if (b != null && (b.a << 2) + 17 == i) {
            this.c = b;
            return b;
        }
        for (int i8 = 5; i8 >= 0; i8--) {
            for (int i9 = i - 9; i9 >= i3; i9--) {
                i4 = j(i8, i9, i4);
            }
        }
        jxc b2 = jxc.b(i4);
        if (b2 != null && (b2.a << 2) + 17 == i) {
            this.c = b2;
            return b2;
        }
        throw fw4.a();
    }

    public final void B() {
        if (((gw4) this.d) != null) {
            int i = wz8.G(8)[((gw4) this.d).b];
            ml0 ml0Var = (ml0) this.b;
            int i2 = ml0Var.b;
            for (int i3 = 0; i3 < i2; i3++) {
                for (int i4 = 0; i4 < i2; i4++) {
                    if (xv2.a(i, i3, i4)) {
                        ml0Var.a(i4, i3);
                    }
                }
            }
        }
    }

    public final void C(View view) {
        ArrayList arrayList = (ArrayList) this.c;
        arrayList.remove(view);
        if (arrayList.isEmpty()) {
            ((AnimatorSet) this.d).cancel();
        }
    }

    public final void D() {
        if (!this.a) {
            return;
        }
        ((fzb) this.d).f(new a00(this, (byte) 2));
        this.a = false;
    }

    public final boolean E(String str, String str2) {
        synchronized (this) {
            if (!((o96) ((AtomicMarkableReference) this.b).getReference()).c(str, str2)) {
                return false;
            }
            AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) this.b;
            atomicMarkableReference.set((o96) atomicMarkableReference.getReference(), true);
            noc nocVar = new noc(this, (byte) 7);
            AtomicReference atomicReference = (AtomicReference) this.c;
            while (!atomicReference.compareAndSet(null, nocVar)) {
                if (atomicReference.get() != null) {
                    return true;
                }
            }
            ((d43) ((p97) ((nu2) this.d).b).c).a(nocVar);
            return true;
        }
    }

    @Override
    public final void E0() {
        SparseArray sparseArray = (SparseArray) this.d;
        ((re4) this.b).E0();
        if (this.a) {
            for (int i = 0; i < sparseArray.size(); i++) {
                ((zwb) sparseArray.valueAt(i)).i = true;
            }
        }
    }

    public final void F(boolean z) {
        if (!((boolean[]) this.c)[0]) {
            j8d j8dVar = (j8d) ((ty) this.d).d;
            j8dVar.N3 = z;
            j8dVar.invalidate();
        }
    }

    public final void G(ViewGroup viewGroup, f6c f6cVar, sd0 sd0Var, qd0 qd0Var) {
        Objects.requireNonNull(viewGroup);
        Context context = viewGroup.getContext();
        if (((ViewGroup) this.b) != viewGroup) {
            if (this.a) {
                int i = xd0.J;
                ((nd0) this.d).b(false);
            }
            this.b = viewGroup;
            this.c = (WindowManager) context.getSystemService(WindowManager.class);
            nd0 nd0Var = new nd0(this, context, f6cVar, qd0Var);
            this.d = nd0Var;
            l0 l0Var = new l0(this, (byte) 27);
            WeakHashMap weakHashMap = c2d.a;
            u1d.i(nd0Var, l0Var);
        }
        ((nd0) this.d).a(sd0Var);
        if (!this.a) {
            if (((nd0) this.d).getParent() != null) {
                ((WindowManager) this.c).removeView((nd0) this.d);
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 1000, 0, -3);
            layoutParams.softInputMode = 16;
            layoutParams.flags |= -1945959040;
            cm.m(layoutParams);
            cm.v3((WindowManager) this.c, (nd0) this.d, layoutParams);
            ((WindowManager) this.c).addView((nd0) this.d, layoutParams);
            viewGroup.requestDisallowInterceptTouchEvent(true);
            this.a = true;
        }
    }

    public final void I(Runnable runnable, Executor executor) {
        synchronized (this.b) {
            if (this.a) {
                ((ArrayDeque) this.c).add(new g6g(runnable, executor));
                return;
            }
            this.a = true;
            M(runnable, executor);
        }
    }

    @Override
    public final rkc I1(int i, int i2) {
        SparseArray sparseArray = (SparseArray) this.d;
        re4 re4Var = (re4) this.b;
        if (i2 != 3 && i2 != 5) {
            this.a = true;
        }
        if (i2 != 3) {
            return re4Var.I1(i, i2);
        }
        zwb zwbVar = (zwb) sparseArray.get(i);
        if (zwbVar != null) {
            return zwbVar;
        }
        zwb zwbVar2 = new zwb(re4Var.I1(i, i2), (wwb) this.c);
        sparseArray.put(i, zwbVar2);
        return zwbVar2;
    }

    public final void K(SpannableString spannableString, int i) {
        nl[] nlVarArr = (nl[]) this.b;
        int i2 = i + 1;
        spannableString.setSpan(nlVarArr[0], i, i2, 0);
        int i3 = i + 2;
        spannableString.setSpan(nlVarArr[1], i2, i3, 0);
        spannableString.setSpan(nlVarArr[2], i3, i + 3, 0);
    }

    public final void L() {
        synchronized (this.b) {
            if (((ArrayDeque) this.c).isEmpty()) {
                this.a = false;
                return;
            }
            g6g g6gVar = (g6g) ((ArrayDeque) this.c).remove();
            M(g6gVar.b, g6gVar.a);
        }
    }

    public final void M(Runnable runnable, Executor executor) {
        try {
            executor.execute(new vbe(this, runnable, (byte) 22));
        } catch (RejectedExecutionException unused) {
            L();
        }
    }

    @Override
    public final void N(int i, boolean z, boolean z2) {
        String str;
        ArrayList arrayList = (ArrayList) this.c;
        fz5 fz5Var = (fz5) this.d;
        HashMap hashMap = (HashMap) this.b;
        if (!hashMap.isEmpty() && fz5Var.b != null && !this.a && !z) {
            this.a = true;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Object obj = hashMap.get(arrayList.get(i2));
                ?? obj2 = new Object();
                arrayList2.add(obj2);
                if (obj instanceof t07) {
                    t07 t07Var = (t07) obj;
                    String str2 = t07Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.l = t07Var;
                    }
                    obj2.k = t07Var.s;
                    obj2.e = t07Var.c;
                    CharSequence charSequence = t07Var.I;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    } else {
                        str = null;
                    }
                    obj2.d = str;
                    obj2.i = t07Var.n;
                    obj2.j = t07Var.r;
                    obj2.h = t07Var.x;
                }
            }
            fz5Var.e(arrayList2, false);
        }
    }

    @Override
    public final void S1(sfa sfaVar) {
        ((re4) this.b).S1(sfaVar);
    }

    public final void b(defpackage.jxc r13, defpackage.ps7[][][] r14, int r15, defpackage.ps7 r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pp4.b(jxc, ps7[][][], int, ps7):void");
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
    public final ib3 createDataSource() {
        fg3 fg3Var = new fg3((String) this.d, 8000, 8000, this.a, (lu4) this.b);
        olc olcVar = (olc) this.c;
        if (olcVar != null) {
            fg3Var.addTransferListener(olcVar);
        }
        return fg3Var;
    }

    public final void d(fkd fkdVar) {
        ArrayList arrayList = (ArrayList) r();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oe5 oe5Var = (oe5) obj;
            try {
                try {
                    cm.f3(new i17(oe5Var.c, (ekd) this.b, oe5Var.a, "websocket error: ".concat(pe5.b(fkdVar)), (byte) 25));
                } catch (Throwable unused) {
                    oe5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void e() {
        ArrayList arrayList = (ArrayList) r();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oe5 oe5Var = (oe5) obj;
            try {
                try {
                    oe5Var.getClass();
                } catch (Throwable unused) {
                    oe5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    @Override
    public final boolean f() {
        return ((fz5) this.d).b.f();
    }

    public final int j(int i, int i2, int i3) {
        boolean b;
        boolean z = this.a;
        ml0 ml0Var = (ml0) this.b;
        if (z) {
            b = ml0Var.b(i2, i);
        } else {
            b = ml0Var.b(i, i2);
        }
        int i4 = i3 << 1;
        if (b) {
            return i4 | 1;
        }
        return i4;
    }

    public final ValueAnimator k(nl nlVar, int i, int i2, int i3, int i4) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i, i2);
        ofInt.addUpdateListener(new gl(this, nlVar, (byte) 15));
        ofInt.setDuration(i4);
        ofInt.setStartDelay(i3);
        ofInt.setInterpolator(i83.f);
        return ofInt;
    }

    public final re3 l(jxc jxcVar) {
        int i;
        String str = (String) this.b;
        int length = str.length();
        CharsetEncoder[] charsetEncoderArr = ((ly3) this.c).a;
        ps7[][][] ps7VarArr = (ps7[][][]) Array.newInstance(ps7.class, length + 1, charsetEncoderArr.length, 4);
        b(jxcVar, ps7VarArr, 0, null);
        for (int i2 = 1; i2 <= length; i2++) {
            for (int i3 = 0; i3 < charsetEncoderArr.length; i3++) {
                for (int i4 = 0; i4 < 4; i4++) {
                    ps7 ps7Var = ps7VarArr[i2][i3][i4];
                    if (ps7Var != null && i2 < length) {
                        b(jxcVar, ps7VarArr, i2, ps7Var);
                    }
                }
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        int i7 = -1;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            for (int i9 = 0; i9 < 4; i9++) {
                ps7 ps7Var2 = ps7VarArr[length][i8][i9];
                if (ps7Var2 != null && (i = ps7Var2.f) < i6) {
                    i5 = i8;
                    i7 = i9;
                    i6 = i;
                }
            }
        }
        if (i5 >= 0) {
            return new re3(this, jxcVar, ps7VarArr[length][i5][i7]);
        }
        throw new Exception(ny6.m("Internal error: failed to encode \"", str, "\""));
    }

    public final p47 m(UUID uuid, ac4 ac4Var) {
        String str;
        String str2 = ac4Var.b;
        if (this.a || TextUtils.isEmpty(str2)) {
            str2 = (String) this.c;
        }
        if (!TextUtils.isEmpty(str2)) {
            HashMap hashMap = new HashMap();
            UUID uuid2 = r71.f;
            if (uuid2.equals(uuid)) {
                str = "text/xml";
            } else if (r71.d.equals(uuid)) {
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
            return u5f.a(((pp4) this.b).createDataSource(), str2, ac4Var.a, hashMap);
        }
        Map map = Collections.EMPTY_MAP;
        Uri uri = Uri.EMPTY;
        nif.l(uri, "The uri must be set.");
        throw new q47(new ob3(uri, 1, null, map, 0L, -1L, null, 0), uri, mp9.h, 0L, new IllegalStateException("No license URL"));
    }

    public final p47 n(bc4 bc4Var) {
        boolean z;
        Charset charset = StandardCharsets.UTF_8;
        byte[][] bArr = {"{\"signedRequest\":\"".getBytes(charset), bc4Var.a, "\"}".getBytes(charset)};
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
        nif.d(j, "the total number of elements (%s) in the arrays must fit in an int", z);
        byte[] bArr2 = new byte[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            byte[] bArr3 = bArr[i4];
            System.arraycopy(bArr3, 0, bArr2, i3, bArr3.length);
            i3 += bArr3.length;
        }
        ib3 createDataSource = ((pp4) this.b).createDataSource();
        String str = bc4Var.b;
        String mc7Var = mc7.i.toString();
        String valueOf = String.valueOf(i2);
        sje.a("Content-Length", valueOf);
        return u5f.a(createDataSource, str, bArr2, mp9.j(2, new Object[]{"Content-Type", mc7Var, "Content-Length", valueOf}, null));
    }

    public final List r() {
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
                arrayList.add((oe5) obj);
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
        int i7 = (int) i(iArr, i2);
        int i8 = iArr[2];
        ml0 ml0Var = (ml0) this.b;
        int i9 = ml0Var.b;
        int i10 = ml0Var.a;
        int[] iArr2 = (int[]) this.d;
        Arrays.fill(iArr2, 0);
        int i11 = i;
        while (true) {
            f2 = Float.NaN;
            if (i11 >= 0) {
                if (ml0Var.b(i7, i11)) {
                    iArr2[2] = iArr2[2] + 1;
                    i11--;
                } else {
                    while (i11 >= 0 && !ml0Var.b(i7, i11)) {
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
                        while (i11 >= 0 && ml0Var.b(i7, i11)) {
                            int i13 = iArr2[0];
                            if (i13 > i8) {
                                break;
                            }
                            iArr2[0] = i13 + 1;
                            i11--;
                        }
                        if (iArr2[0] <= i8) {
                            int i14 = i + 1;
                            while (i14 < i9 && ml0Var.b(i7, i14)) {
                                iArr2[c] = iArr2[c] + 1;
                                i14++;
                            }
                            if (i14 != i9) {
                                while (i14 < i9 && !ml0Var.b(i7, i14)) {
                                    int i15 = iArr2[3];
                                    if (i15 >= i8) {
                                        break;
                                    }
                                    iArr2[3] = i15 + 1;
                                    i14++;
                                }
                                if (i14 != i9 && iArr2[3] < i8) {
                                    while (i14 < i9 && ml0Var.b(i7, i14)) {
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
                } else if (ml0Var.b(i20, i18)) {
                    iArr2[c] = iArr2[c] + 1;
                    i20--;
                } else {
                    while (i20 >= 0 && !ml0Var.b(i20, i18)) {
                        int i21 = iArr2[1];
                        if (i21 > i19) {
                            break;
                        }
                        iArr2[1] = i21 + 1;
                        i20--;
                    }
                    if (i20 >= 0 && iArr2[1] <= i19) {
                        while (i20 >= 0 && ml0Var.b(i20, i18)) {
                            int i22 = iArr2[0];
                            if (i22 > i19) {
                                break;
                            }
                            iArr2[0] = i22 + 1;
                            i20--;
                        }
                        if (iArr2[0] <= i19) {
                            int i23 = i7 + 1;
                            while (i23 < i10 && ml0Var.b(i23, i18)) {
                                iArr2[c] = iArr2[c] + 1;
                                i23++;
                            }
                            if (i23 != i10) {
                                while (i23 < i10 && !ml0Var.b(i23, i18)) {
                                    int i24 = iArr2[3];
                                    if (i24 >= i19) {
                                        break;
                                    }
                                    iArr2[3] = i24 + 1;
                                    i23++;
                                }
                                if (i23 != i10 && iArr2[3] < i19) {
                                    while (i23 < i10 && ml0Var.b(i23, i18)) {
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
                    if (!ml0Var.b(i27 - i28, i18 - i28)) {
                        break;
                    }
                    iArr2[c] = iArr2[c] + 1;
                    i28++;
                    z = r16 == true ? 1 : 0;
                }
                r16 = z;
                if (iArr2[c] != 0) {
                    while (i18 >= i28 && i27 >= i28 && !ml0Var.b(i27 - i28, i18 - i28)) {
                        iArr2[1] = iArr2[1] + 1;
                        i28++;
                    }
                    if (iArr2[1] != 0) {
                        while (i18 >= i28 && i27 >= i28 && ml0Var.b(i27 - i28, i18 - i28)) {
                            iArr2[r16] = iArr2[r16] + 1;
                            i28++;
                        }
                        if (iArr2[r16] != 0) {
                            int i29 = ml0Var.b;
                            int i30 = 1;
                            while (true) {
                                int i31 = i18 + i30;
                                c2 = c4;
                                if (i31 >= i29 || (i5 = i27 + i30) >= i10 || !ml0Var.b(i5, i31)) {
                                    break;
                                }
                                iArr2[c] = iArr2[c] + 1;
                                i30++;
                                c4 = c2;
                            }
                            while (true) {
                                int i32 = i18 + i30;
                                if (i32 >= i29 || (i4 = i27 + i30) >= i10 || ml0Var.b(i4, i32)) {
                                    break;
                                }
                                iArr2[c2] = iArr2[c2] + 1;
                                i30++;
                            }
                            if (iArr2[c2] != 0) {
                                while (true) {
                                    int i33 = i18 + i30;
                                    if (i33 >= i29 || (i3 = i27 + i30) >= i10 || !ml0Var.b(i3, i33)) {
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
                                                np4 np4Var = (np4) arrayList.get(i37);
                                                float f8 = np4Var.c;
                                                float f9 = np4Var.a;
                                                float f10 = np4Var.b;
                                                if (Math.abs(f3 - f10) <= f7 && Math.abs(f4 - f9) <= f7) {
                                                    float abs = Math.abs(f7 - f8);
                                                    if (abs <= 1.0f || abs <= f8) {
                                                        int i38 = np4Var.d;
                                                        int i39 = i38 + 1;
                                                        float f11 = i38;
                                                        float f12 = (f9 * f11) + f4;
                                                        float f13 = i39;
                                                        arrayList.set(i37, new np4(f12 / f13, y40.A(f11, f10, f3, f13), y40.A(f11, np4Var.c, f7, f13), i39));
                                                        return true;
                                                    }
                                                }
                                            }
                                            arrayList.add(new np4(f4, f3, f7, 1));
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
            np4 np4Var = (np4) obj;
            if (np4Var.d >= 2) {
                i++;
                f3 += np4Var.c;
            }
        }
        if (i >= 3) {
            float f4 = f3 / size;
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList.get(i3);
                i3++;
                f2 += Math.abs(((np4) obj2).c - f4);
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
        Boolean y = y();
        this.c = y;
        if (y == null) {
            ((ra4) ((mwb) this.b)).a(new cq4((byte) 6));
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

    public final Boolean y() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        aq4 aq4Var = ((FirebaseMessaging) this.d).a;
        aq4Var.a();
        Context context = aq4Var.a;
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

    public final gw4 z() {
        gw4 gw4Var = (gw4) this.d;
        if (gw4Var != null) {
            return gw4Var;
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
        int i5 = ((ml0) this.b).b;
        int i6 = i5 - 7;
        for (int i7 = i5 - 1; i7 >= i6; i7--) {
            i = j(8, i7, i);
        }
        for (int i8 = i5 - 8; i8 < i5; i8++) {
            i = j(i8, 8, i);
        }
        gw4 a = gw4.a(j, i);
        if (a == null) {
            a = gw4.a(j ^ 21522, i ^ 21522);
        }
        this.d = a;
        if (a != null) {
            return a;
        }
        throw fw4.a();
    }

    @Override
    public final void J() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void t(Editable editable) {
    }

    public pp4(re4 re4Var, wwb wwbVar) {
        this.b = re4Var;
        this.c = wwbVar;
        this.d = new SparseArray();
    }

    public pp4(ml0 ml0Var, byte b) {
        switch (b) {
            case 3:
                int i = ml0Var.b;
                if (i >= 21 && (i & 3) == 1) {
                    this.b = ml0Var;
                    return;
                }
                throw fw4.a();
            default:
                this.b = ml0Var;
                this.c = new ArrayList();
                this.d = new int[5];
                return;
        }
    }

    public pp4(byte b) {
        switch (b) {
            case 14:
                this.b = new Object();
                this.c = new ArrayDeque();
                this.d = new AtomicReference();
                return;
            default:
                this.b = new lu4((byte) 5);
                return;
        }
    }

    public pp4(nu2 nu2Var, boolean z) {
        this.d = nu2Var;
        this.c = new AtomicReference(null);
        this.a = z;
        this.b = new AtomicMarkableReference(new o96(z ? 8192 : 1024), false);
    }
}
