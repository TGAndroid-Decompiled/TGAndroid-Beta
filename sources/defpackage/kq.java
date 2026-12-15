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
public class kq implements yj0, vw4, jna {
    public final byte a;
    public int b;
    public Object c;
    public Object d;

    public kq(byte b) {
        this.a = b;
        switch (b) {
            case 18:
                this.c = new Object[8];
                this.b = 0;
                return;
            default:
                int i = ol0.y;
                this.c = new qu5[i];
                this.d = new Bitmap[i];
                return;
        }
    }

    public static defpackage.kq g(android.content.res.Resources r28, int r29, android.content.res.Resources.Theme r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kq.g(android.content.res.Resources, int, android.content.res.Resources$Theme):kq");
    }

    public final void A(long j, int i, long j2) {
        pz6 pz6Var = new pz6(1, i, null, 3, null, pmc.i0(j), pmc.i0(j2));
        a67 a67Var = (a67) this.c;
        a67Var.getClass();
        h(new ww2(this, a67Var, pz6Var, (byte) 18));
    }

    public final void B(String str, yb4 yb4Var) {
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
                j57.a("cannot store more than MAX_VALUE elements");
                return;
            }
        }
        int i3 = this.b;
        int i4 = i3 << 1;
        objArr[i4] = str;
        objArr[i4 + 1] = yb4Var;
        this.b = i3 + 1;
    }

    public final void a(int i, int i2) {
        boolean z;
        Bitmap bitmap;
        int i3 = (i2 << 16) + i;
        if (this.b != i3) {
            z = true;
        } else {
            z = false;
        }
        this.b = i3;
        for (int i4 = 0; i4 < ol0.y; i4++) {
            if (z || (bitmap = ((Bitmap[]) this.d)[i4]) == null || bitmap.isRecycled()) {
                Bitmap bitmap2 = ((Bitmap[]) this.d)[i4];
                if (bitmap2 != null) {
                    Utilities.e.b(new uz(bitmap2, (byte) 11));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            qu5[] qu5VarArr = (qu5[]) this.c;
            if (qu5VarArr[i4] == null) {
                qu5VarArr[i4] = new qu5((i2 * i) << 1);
            }
        }
    }

    @Override
    public final xj0 b(yd3 yd3Var, long j) {
        long j2;
        switch (this.a) {
            case 4:
                long j3 = yd3Var.d;
                long j4 = j(yd3Var);
                long g = yd3Var.g();
                yd3Var.a(Math.max(6, ((eo4) this.c).c), false);
                long j5 = j(yd3Var);
                long g2 = yd3Var.g();
                if (j4 <= j && j5 > j) {
                    return new xj0(-9223372036854775807L, 0, g);
                }
                if (j5 <= j) {
                    return new xj0(j5, -2, g2);
                }
                return new xj0(j4, -1, j3);
            default:
                long j6 = yd3Var.d;
                int min = (int) Math.min(112800L, yd3Var.c - j6);
                t68 t68Var = (t68) this.d;
                t68Var.K(min);
                yd3Var.f(t68Var.a, 0, min, false);
                int i = t68Var.c;
                long j7 = -1;
                long j8 = -1;
                long j9 = -9223372036854775807L;
                while (true) {
                    if (t68Var.a() >= 188) {
                        byte[] bArr = t68Var.a;
                        int i2 = t68Var.b;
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
                            long a = bdf.a(t68Var, i2, this.b);
                            if (a != j2) {
                                long b = ((e3c) this.c).b(a);
                                if (b > j) {
                                    if (j9 == j2) {
                                        return new xj0(b, -1, j6);
                                    }
                                    return new xj0(-9223372036854775807L, 0, j6 + j8);
                                }
                                j9 = b;
                                if (100000 + j9 > j) {
                                    return new xj0(-9223372036854775807L, 0, j6 + i2);
                                }
                                j8 = i2;
                            }
                            t68Var.N(i3);
                            j7 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                if (j9 != j2) {
                    return new xj0(j9, -2, j6 + j7);
                }
                return xj0.d;
        }
    }

    public final void c() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            cu3.a(drawable);
            d64 d64Var = (d64) this.d;
            if (d64Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = fq.b;
                qm9.n(drawable, d64Var, drawableState);
            }
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 4:
                return;
            default:
                byte[] bArr = pmc.b;
                ((t68) this.d).L(bArr.length, bArr);
                return;
        }
    }

    public final oi9 e(boolean z) {
        cv5 cv5Var;
        cv5 cv5Var2;
        if (z && (cv5Var2 = (cv5) this.d) != null) {
            throw cv5Var2.a();
        }
        oi9 g = oi9.g(this.b, (Object[]) this.c, this);
        if (z && (cv5Var = (cv5) this.d) != null) {
            throw cv5Var.a();
        }
        return g;
    }

    public dv5 f() {
        return e(false);
    }

    public final void h(ew2 ew2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            d67 d67Var = (d67) it.next();
            pmc.X(d67Var.a, new oo6(ew2Var, d67Var.b, (byte) 18));
        }
    }

    public final void i(int i, is4 is4Var, int i2, Object obj, long j) {
        h(new ht6(this, new pz6(1, i, is4Var, i2, obj, pmc.i0(j), -9223372036854775807L), (byte) 8));
    }

    public final long j(yd3 yd3Var) {
        long j;
        boolean a;
        int e;
        long j2 = yd3Var.c;
        e31 e31Var = (e31) this.d;
        eo4 eo4Var = (eo4) this.c;
        while (true) {
            if (yd3Var.g() < j2 - 6) {
                int i = this.b;
                long g = yd3Var.g();
                t68 t68Var = new t68(17);
                yd3Var.f(t68Var.a, 0, 2, false);
                if (t68Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                    yd3Var.f = 0;
                    yd3Var.a((int) (g - yd3Var.d), false);
                    a = false;
                    j = 6;
                } else {
                    byte[] bArr = t68Var.a;
                    int i2 = 0;
                    j = 6;
                    while (i2 < 15 && (e = yd3Var.e(2 + i2, 15 - i2, bArr)) != -1) {
                        i2 += e;
                    }
                    t68Var.M(i2 + 2);
                    yd3Var.f = 0;
                    yd3Var.a((int) (g - yd3Var.d), false);
                    a = ywe.a(t68Var, eo4Var, i, e31Var);
                }
                if (a) {
                    break;
                }
                yd3Var.a(1, false);
            } else {
                j = 6;
                break;
            }
        }
        if (yd3Var.g() >= j2 - j) {
            yd3Var.a((int) (j2 - yd3Var.g()), false);
            return eo4Var.j;
        }
        return e31Var.a;
    }

    public final Object k(int i) {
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
            if (obj instanceof pha) {
                pha phaVar = (pha) obj;
                boolean a = ey5.a(phaVar.e(), ynb.c);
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
                        sb.append(phaVar.g(i3));
                    }
                }
            } else if (obj != in7.c) {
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

    public final void o(ch6 ch6Var, int i, int i2, is4 is4Var, int i3, Object obj, long j, long j2) {
        h(new c67(this, ch6Var, new pz6(i, i2, is4Var, i3, obj, pmc.i0(j), pmc.i0(j2)), (byte) 1));
    }

    @Override
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        v47 v47Var = (v47) this.d;
        e47 e47Var = v47Var.j;
        b37 b37Var = (b37) this.c;
        int i = this.b;
        e47Var.getClass();
        e47 e47Var2 = v47Var.j;
        if (i == -1) {
            e47Var2.t();
            e47Var2.t.w0(list);
        } else {
            e47Var2.t();
            e47Var2.t.Z(i, list);
        }
        to8 to8Var = new to8();
        to8Var.a.b(20);
        to8Var.b();
        e47Var2.n(b37Var);
    }

    public final void p(ch6 ch6Var, int i) {
        q(ch6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void q(ch6 ch6Var, int i, int i2, is4 is4Var, int i3, Object obj, long j, long j2) {
        h(new c67(this, ch6Var, new pz6(i, i2, is4Var, i3, obj, pmc.i0(j), pmc.i0(j2)), (byte) 0));
    }

    @Override
    public final boolean q0() {
        nt7 nt7Var = (nt7) this.d;
        nt7Var.I1(nt7Var.G0(this.b, (bb7) this.c, "forward", "copy_link"));
        return false;
    }

    public final void r(ch6 ch6Var, int i, int i2, is4 is4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        h(new mg(this, ch6Var, new pz6(i, i2, is4Var, i3, obj, pmc.i0(j), pmc.i0(j2)), iOException, z));
    }

    public final void s(ch6 ch6Var, int i, IOException iOException, boolean z) {
        r(ch6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public final void t(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = za9.f;
        cn9 v = cn9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        trc.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = g2e.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                cu3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(v.m(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(cu3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            v.z();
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

    public final void u(ch6 ch6Var, int i, int i2, is4 is4Var, int i3, Object obj, long j, long j2, int i4) {
        h(new ao(this, ch6Var, new pz6(i, i2, is4Var, i3, obj, pmc.i0(j), pmc.i0(j2)), i4, (byte) 5));
    }

    public kq w(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, su5.b(objArr.length, i));
        }
        u7e.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public kq x(Set set) {
        if (dt8.B(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, su5.b(objArr.length, size));
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            w(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public final void y(int i) {
        z(i, 200L, f73.f);
    }

    public final void z(int i, long j, f73 f73Var) {
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) this.c).cancel();
        }
        int[] iArr = new int[1];
        this.b = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i);
        this.c = ofInt;
        ofInt.addUpdateListener(new fl(this, iArr, (byte) 27));
        ((ValueAnimator) this.c).addListener(new od4(this, i, iArr, (byte) 1));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(f73Var);
        ((ValueAnimator) this.c).start();
    }

    private final void v() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void l(Throwable th) {
    }

    public kq(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 19;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public kq(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    public kq(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public kq(eg9 eg9Var) {
        this.a = (byte) 12;
        this.d = eg9Var;
    }

    public kq(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public kq(hy9 hy9Var) {
        this.a = (byte) 14;
        this.c = new SparseArray();
        this.d = hy9Var;
        this.b = -1;
    }

    public kq(eo4 eo4Var, int i) {
        this.a = (byte) 4;
        this.c = eo4Var;
        this.b = i;
        this.d = new Object();
    }

    public kq(int i, e3c e3cVar) {
        this.a = (byte) 17;
        this.b = i;
        this.c = e3cVar;
        this.d = new t68();
    }

    public kq(int i, nhb nhbVar, lp3 lp3Var) {
        this.a = (byte) 15;
        this.b = i;
        this.c = nhbVar;
        this.d = lp3Var;
    }

    public kq(int i) {
        this.a = (byte) 5;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public kq(byte b, boolean z) {
        this.a = b;
    }

    public kq(is4 is4Var, int i, String str) {
        this.a = (byte) 7;
        this.c = is4Var;
        this.b = i;
        this.d = str;
    }

    public kq(v47 v47Var, b37 b37Var, int i) {
        this.a = (byte) 8;
        this.d = v47Var;
        this.c = b37Var;
        this.b = i;
    }
}
