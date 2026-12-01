package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.widget.ImageView;
import java.io.IOException;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.Utilities;
public class jp implements zi0, uu4, via {
    public final byte a;
    public int b;
    public Object c;
    public Object d;

    public jp(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.c = new ek0();
                return;
            case 18:
                this.c = new Object[8];
                this.b = 0;
                return;
            default:
                int i = pk0.y;
                this.c = new fr5[i];
                this.d = new Bitmap[i];
                return;
        }
    }

    public static defpackage.jp g(android.content.res.Resources r28, int r29, android.content.res.Resources.Theme r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jp.g(android.content.res.Resources, int, android.content.res.Resources$Theme):jp");
    }

    public final void A(int i, long j, q53 q53Var) {
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) this.c).cancel();
        }
        int[] iArr = new int[1];
        this.b = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i);
        this.c = ofInt;
        ofInt.addUpdateListener(new kk(this, iArr, (byte) 25));
        ((ValueAnimator) this.c).addListener(new rb9(this, i, iArr));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(q53Var);
        ((ValueAnimator) this.c).start();
    }

    public final void B(long j, int i, long j2) {
        mw6 mw6Var = new mw6(1, i, null, 3, null, ghc.i0(j), ghc.i0(j2));
        y27 y27Var = (y27) this.c;
        y27Var.getClass();
        h(new iv2(this, y27Var, mw6Var, (byte) 18));
    }

    public final void C(String str, ga4 ga4Var) {
        Object[] objArr = (Object[]) this.c;
        int length = objArr.length;
        int i = (this.b + 1) << 1;
        if (i > length) {
            if (i >= 0) {
                int i2 = length + (length >> 1) + 1;
                if (i2 < i) {
                    i2 = Integer.highestOneBit(i - 1) << 1;
                }
                if (i2 < 0) {
                    i2 = Integer.MAX_VALUE;
                }
                objArr = Arrays.copyOf(objArr, i2);
                this.c = objArr;
            } else {
                h27.c("cannot store more than MAX_VALUE elements");
                return;
            }
        }
        int i3 = this.b;
        int i4 = i3 << 1;
        objArr[i4] = str;
        objArr[i4 + 1] = ga4Var;
        this.b = i3 + 1;
    }

    @Override
    public final boolean G() {
        dq7 dq7Var = (dq7) this.d;
        dq7Var.R0(dq7Var.p0(this.b, (z77) this.c, "forward", "copy_link"));
        return false;
    }

    public final void a(int i, int i2) {
        boolean z;
        int i3 = (i2 << 16) + i;
        if (this.b != i3) {
            z = true;
        } else {
            z = false;
        }
        this.b = i3;
        for (int i4 = 0; i4 < pk0.y; i4++) {
            if (z || ((Bitmap[]) this.d)[i4] == null) {
                Bitmap bitmap = ((Bitmap[]) this.d)[i4];
                if (bitmap != null) {
                    Utilities.e.c(new rz(bitmap, (byte) 10));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            fr5[] fr5VarArr = (fr5[]) this.c;
            if (fr5VarArr[i4] == null) {
                fr5VarArr[i4] = new fr5((i2 * i) << 1);
            }
        }
    }

    @Override
    public final yi0 b(ic3 ic3Var, long j) {
        long j2;
        switch (this.a) {
            case 4:
                long j3 = ic3Var.d;
                long k = k(ic3Var);
                long e = ic3Var.e();
                ic3Var.a(Math.max(6, ((em4) this.c).c), false);
                long k2 = k(ic3Var);
                long e2 = ic3Var.e();
                if (k <= j && k2 > j) {
                    return new yi0(-9223372036854775807L, 0, e);
                }
                if (k2 <= j) {
                    return new yi0(k2, -2, e2);
                }
                return new yi0(k, -1, j3);
            default:
                long j4 = ic3Var.d;
                int min = (int) Math.min(112800L, ic3Var.c - j4);
                j28 j28Var = (j28) this.d;
                j28Var.K(min);
                ic3Var.d(j28Var.a, 0, min, false);
                int i = j28Var.c;
                long j5 = -1;
                long j6 = -1;
                long j7 = -9223372036854775807L;
                while (true) {
                    if (j28Var.a() >= 188) {
                        byte[] bArr = j28Var.a;
                        int i2 = j28Var.b;
                        while (true) {
                            if (i2 < i) {
                                j2 = -9223372036854775807L;
                                if (bArr[i2] != 71) {
                                    i2++;
                                }
                            } else {
                                j2 = -9223372036854775807L;
                            }
                        }
                        int i3 = i2 + 188;
                        if (i3 <= i) {
                            long a = d7f.a(j28Var, i2, this.b);
                            if (a != j2) {
                                long b = ((uxb) this.c).b(a);
                                if (b > j) {
                                    if (j7 == j2) {
                                        return new yi0(b, -1, j4);
                                    }
                                    return new yi0(-9223372036854775807L, 0, j4 + j6);
                                }
                                j7 = b;
                                if (100000 + j7 > j) {
                                    return new yi0(-9223372036854775807L, 0, j4 + i2);
                                }
                                j6 = i2;
                            }
                            j28Var.N(i3);
                            j5 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                if (j7 != j2) {
                    return new yi0(j7, -2, j4 + j5);
                }
                return yi0.d;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 4:
                return;
            default:
                byte[] bArr = ghc.b;
                ((j28) this.d).L(bArr.length, bArr);
                return;
        }
    }

    public final void d() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            js3.a(drawable);
            k44 k44Var = (k44) this.d;
            if (k44Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = ep.b;
                ni9.n(drawable, k44Var, drawableState);
            }
        }
    }

    public final ee9 e(boolean z) {
        rr5 rr5Var;
        rr5 rr5Var2;
        if (z && (rr5Var2 = (rr5) this.d) != null) {
            throw rr5Var2.a();
        }
        ee9 g = ee9.g(this.b, (Object[]) this.c, this);
        if (z && (rr5Var = (rr5) this.d) != null) {
            throw rr5Var.a();
        }
        return g;
    }

    public sr5 f() {
        return e(false);
    }

    public final void h(ru2 ru2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            b37 b37Var = (b37) it.next();
            ghc.X(b37Var.a, new sq6(ru2Var, b37Var.b, (byte) 14));
        }
    }

    public final void i(int i, jq4 jq4Var, int i2, Object obj, long j) {
        h(new wp6(this, new mw6(1, i, jq4Var, i2, obj, ghc.i0(j), -9223372036854775807L), (byte) 7));
    }

    public final long k(ic3 ic3Var) {
        long j;
        boolean a;
        int h;
        long j2 = ic3Var.c;
        h21 h21Var = (h21) this.d;
        em4 em4Var = (em4) this.c;
        while (true) {
            if (ic3Var.e() < j2 - 6) {
                int i = this.b;
                long e = ic3Var.e();
                j28 j28Var = new j28(17);
                ic3Var.d(j28Var.a, 0, 2, false);
                if (j28Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                    ic3Var.f = 0;
                    ic3Var.a((int) (e - ic3Var.d), false);
                    a = false;
                    j = 6;
                } else {
                    byte[] bArr = j28Var.a;
                    int i2 = 0;
                    j = 6;
                    while (i2 < 15 && (h = ic3Var.h(2 + i2, 15 - i2, bArr)) != -1) {
                        i2 += h;
                    }
                    j28Var.M(i2 + 2);
                    ic3Var.f = 0;
                    ic3Var.a((int) (e - ic3Var.d), false);
                    a = hre.a(j28Var, em4Var, i, h21Var);
                }
                if (a) {
                    break;
                }
                ic3Var.a(1, false);
            } else {
                j = 6;
                break;
            }
        }
        if (ic3Var.e() >= j2 - j) {
            ic3Var.a((int) (j2 - ic3Var.e()), false);
            return em4Var.j;
        }
        return h21Var.a;
    }

    public final Object l(int i) {
        SparseArray sparseArray = (SparseArray) this.c;
        if (this.b == -1) {
            this.b = 0;
        }
        while (true) {
            int i2 = this.b;
            if (i2 <= 0 || i >= sparseArray.keyAt(i2)) {
                break;
            }
            this.b--;
        }
        while (this.b < sparseArray.size() - 1 && i >= sparseArray.keyAt(this.b + 1)) {
            this.b++;
        }
        return sparseArray.valueAt(this.b);
    }

    public final String m() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.b + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((Object[]) this.c)[i2];
            if (obj instanceof ida) {
                ida idaVar = (ida) obj;
                boolean a = uu5.a(idaVar.e(), tib.c);
                int[] iArr = (int[]) this.d;
                if (a) {
                    if (iArr[i2] != -1) {
                        sb.append("[");
                        sb.append(((int[]) this.d)[i2]);
                        sb.append("]");
                    }
                } else {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(idaVar.g(i3));
                    }
                }
            } else if (obj != ck7.c) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        return sb.toString();
    }

    public final boolean n() {
        ColorStateList colorStateList;
        if (((Shader) this.c) == null && (colorStateList = (ColorStateList) this.d) != null && colorStateList.isStateful()) {
            return true;
        }
        return false;
    }

    public final void o(od6 od6Var, int i, int i2, jq4 jq4Var, int i3, Object obj, long j, long j2) {
        h(new a37(this, od6Var, new mw6(i, i2, jq4Var, i3, obj, ghc.i0(j), ghc.i0(j2)), (byte) 1));
    }

    @Override
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        t17 t17Var = (t17) this.d;
        b17 b17Var = t17Var.j;
        a07 a07Var = (a07) this.c;
        int i = this.b;
        b17Var.getClass();
        b17 b17Var2 = t17Var.j;
        if (i == -1) {
            b17Var2.t();
            b17Var2.t.w0(list);
        } else {
            b17Var2.t();
            b17Var2.t.Z(i, list);
        }
        kk8 kk8Var = new kk8();
        kk8Var.a.b(20);
        kk8Var.b();
        b17Var2.n(a07Var);
    }

    public final void p(od6 od6Var, int i) {
        q(od6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void q(od6 od6Var, int i, int i2, jq4 jq4Var, int i3, Object obj, long j, long j2) {
        h(new a37(this, od6Var, new mw6(i, i2, jq4Var, i3, obj, ghc.i0(j), ghc.i0(j2)), (byte) 0));
    }

    public final void r(od6 od6Var, int i, int i2, jq4 jq4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        h(new rf(this, od6Var, new mw6(i, i2, jq4Var, i3, obj, ghc.i0(j), ghc.i0(j2)), iOException, z));
    }

    public final void s(od6 od6Var, int i, IOException iOException, boolean z) {
        r(od6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public final void t(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = j69.f;
        ds9 s = ds9.s(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) s.c;
        imc.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) s.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = swd.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                js3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(s.j(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(js3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            s.x();
        }
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return m();
            default:
                return super.toString();
        }
    }

    public final void u(od6 od6Var, int i, int i2, jq4 jq4Var, int i3, Object obj, long j, long j2, int i4) {
        h(new zm(this, od6Var, new mw6(i, i2, jq4Var, i3, obj, ghc.i0(j), ghc.i0(j2)), i4, (byte) 5));
    }

    public jp x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, hr5.b(objArr.length, i));
        }
        b2e.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public jp y(Set set) {
        if (vo8.A(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, hr5.b(objArr.length, size));
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            x(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public final void z(int i) {
        A(i, 200L, q53.f);
    }

    private final void v() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void j(Throwable th) {
    }

    public jp(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 19;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public jp(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    public jp(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public jp(qb9 qb9Var) {
        this.a = (byte) 13;
        this.d = qb9Var;
    }

    public jp(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public jp(aw9 aw9Var) {
        this.a = (byte) 15;
        this.c = new SparseArray();
        this.d = aw9Var;
        this.b = -1;
    }

    public jp(em4 em4Var, int i) {
        this.a = (byte) 4;
        this.c = em4Var;
        this.b = i;
        this.d = new Object();
    }

    public jp(int i, uxb uxbVar) {
        this.a = (byte) 17;
        this.b = i;
        this.c = uxbVar;
        this.d = new j28();
    }

    public jp(int i) {
        this.a = (byte) 5;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public jp(byte b, boolean z) {
        this.a = b;
    }

    public jp(jq4 jq4Var, int i, String str) {
        this.a = (byte) 7;
        this.c = jq4Var;
        this.b = i;
        this.d = str;
    }

    public jp(t17 t17Var, a07 a07Var, int i) {
        this.a = (byte) 8;
        this.d = t17Var;
        this.c = a07Var;
        this.b = i;
    }
}
