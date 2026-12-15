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
public class kq implements yj0, sw4, fna {
    public final byte a;
    public int b;
    public Object c;
    public Object d;

    public kq(byte b) {
        this.a = b;
        switch (b) {
            case 17:
                this.c = new Object[8];
                this.b = 0;
                return;
            default:
                int i = ol0.y;
                this.c = new nu5[i];
                this.d = new Bitmap[i];
                return;
        }
    }

    public static defpackage.kq g(android.content.res.Resources r28, int r29, android.content.res.Resources.Theme r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kq.g(android.content.res.Resources, int, android.content.res.Resources$Theme):kq");
    }

    public final void A(long j, int i, long j2) {
        lz6 lz6Var = new lz6(1, i, null, 3, null, gmc.i0(j), gmc.i0(j2));
        w57 w57Var = (w57) this.c;
        w57Var.getClass();
        h(new ww2(this, w57Var, lz6Var, (byte) 18));
    }

    public final void B(String str, vb4 vb4Var) {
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
                f57.a("cannot store more than MAX_VALUE elements");
                return;
            }
        }
        int i3 = this.b;
        int i4 = i3 << 1;
        objArr[i4] = str;
        objArr[i4 + 1] = vb4Var;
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
            nu5[] nu5VarArr = (nu5[]) this.c;
            if (nu5VarArr[i4] == null) {
                nu5VarArr[i4] = new nu5((i2 * i) << 1);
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
                yd3Var.a(Math.max(6, ((bo4) this.c).c), false);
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
                p68 p68Var = (p68) this.d;
                p68Var.K(min);
                yd3Var.f(p68Var.a, 0, min, false);
                int i = p68Var.c;
                long j7 = -1;
                long j8 = -1;
                long j9 = -9223372036854775807L;
                while (true) {
                    if (p68Var.a() >= 188) {
                        byte[] bArr = p68Var.a;
                        int i2 = p68Var.b;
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
                            long a = pcf.a(p68Var, i2, this.b);
                            if (a != j2) {
                                long b = ((u2c) this.c).b(a);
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
                            p68Var.N(i3);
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
            zt3.a(drawable);
            a64 a64Var = (a64) this.d;
            if (a64Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = fq.b;
                mm9.n(drawable, a64Var, drawableState);
            }
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 4:
                return;
            default:
                byte[] bArr = gmc.b;
                ((p68) this.d).L(bArr.length, bArr);
                return;
        }
    }

    public final ki9 e(boolean z) {
        zu5 zu5Var;
        zu5 zu5Var2;
        if (z && (zu5Var2 = (zu5) this.d) != null) {
            throw zu5Var2.a();
        }
        ki9 g = ki9.g(this.b, (Object[]) this.c, this);
        if (z && (zu5Var = (zu5) this.d) != null) {
            throw zu5Var.a();
        }
        return g;
    }

    public av5 f() {
        return e(false);
    }

    public final void h(ew2 ew2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            z57 z57Var = (z57) it.next();
            gmc.X(z57Var.a, new lo6(ew2Var, z57Var.b, (byte) 18));
        }
    }

    public final void i(int i, fs4 fs4Var, int i2, Object obj, long j) {
        h(new et6(this, new lz6(1, i, fs4Var, i2, obj, gmc.i0(j), -9223372036854775807L), (byte) 8));
    }

    public final long j(yd3 yd3Var) {
        long j;
        boolean a;
        int e;
        long j2 = yd3Var.c;
        e31 e31Var = (e31) this.d;
        bo4 bo4Var = (bo4) this.c;
        while (true) {
            if (yd3Var.g() < j2 - 6) {
                int i = this.b;
                long g = yd3Var.g();
                p68 p68Var = new p68(17);
                yd3Var.f(p68Var.a, 0, 2, false);
                if (p68Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                    yd3Var.f = 0;
                    yd3Var.a((int) (g - yd3Var.d), false);
                    a = false;
                    j = 6;
                } else {
                    byte[] bArr = p68Var.a;
                    int i2 = 0;
                    j = 6;
                    while (i2 < 15 && (e = yd3Var.e(2 + i2, 15 - i2, bArr)) != -1) {
                        i2 += e;
                    }
                    p68Var.M(i2 + 2);
                    yd3Var.f = 0;
                    yd3Var.a((int) (g - yd3Var.d), false);
                    a = mwe.a(p68Var, bo4Var, i, e31Var);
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
            return bo4Var.j;
        }
        return e31Var.a;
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
            if (obj instanceof lha) {
                lha lhaVar = (lha) obj;
                boolean a = by5.a(lhaVar.e(), onb.c);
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
                        sb.append(lhaVar.g(i3));
                    }
                }
            } else if (obj != en7.c) {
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

    public final void o(zg6 zg6Var, int i, int i2, fs4 fs4Var, int i3, Object obj, long j, long j2) {
        h(new y57(this, zg6Var, new lz6(i, i2, fs4Var, i3, obj, gmc.i0(j), gmc.i0(j2)), (byte) 1));
    }

    @Override
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        r47 r47Var = (r47) this.d;
        a47 a47Var = r47Var.j;
        x27 x27Var = (x27) this.c;
        int i = this.b;
        a47Var.getClass();
        a47 a47Var2 = r47Var.j;
        if (i == -1) {
            a47Var2.t();
            a47Var2.t.w0(list);
        } else {
            a47Var2.t();
            a47Var2.t.Z(i, list);
        }
        po8 po8Var = new po8();
        po8Var.a.b(20);
        po8Var.b();
        a47Var2.n(x27Var);
    }

    public final void p(zg6 zg6Var, int i) {
        q(zg6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void q(zg6 zg6Var, int i, int i2, fs4 fs4Var, int i3, Object obj, long j, long j2) {
        h(new y57(this, zg6Var, new lz6(i, i2, fs4Var, i3, obj, gmc.i0(j), gmc.i0(j2)), (byte) 0));
    }

    @Override
    public final boolean q0() {
        jt7 jt7Var = (jt7) this.d;
        jt7Var.I1(jt7Var.G0(this.b, (xa7) this.c, "forward", "copy_link"));
        return false;
    }

    public final void r(zg6 zg6Var, int i, int i2, fs4 fs4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        h(new mg(this, zg6Var, new lz6(i, i2, fs4Var, i3, obj, gmc.i0(j), gmc.i0(j2)), iOException, z));
    }

    public final void s(zg6 zg6Var, int i, IOException iOException, boolean z) {
        r(zg6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public final void t(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = va9.f;
        ym9 v = ym9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        jrc.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = u1e.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                zt3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(v.m(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(zt3.b(typedArray.getInt(3, -1), null));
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

    public final void u(zg6 zg6Var, int i, int i2, fs4 fs4Var, int i3, Object obj, long j, long j2, int i4) {
        h(new ao(this, zg6Var, new lz6(i, i2, fs4Var, i3, obj, gmc.i0(j), gmc.i0(j2)), i4, (byte) 5));
    }

    public kq w(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, pu5.b(objArr.length, i));
        }
        i7e.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public kq x(Set set) {
        if (zs8.B(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, pu5.b(objArr.length, size));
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
        ((ValueAnimator) this.c).addListener(new ld4(this, i, iArr, (byte) 1));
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
    public final void k(Throwable th) {
    }

    public kq(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 18;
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

    public kq(ag9 ag9Var) {
        this.a = (byte) 12;
        this.d = ag9Var;
    }

    public kq(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public kq(dy9 dy9Var) {
        this.a = (byte) 14;
        this.c = new SparseArray();
        this.d = dy9Var;
        this.b = -1;
    }

    public kq(bo4 bo4Var, int i) {
        this.a = (byte) 4;
        this.c = bo4Var;
        this.b = i;
        this.d = new Object();
    }

    public kq(int i, u2c u2cVar) {
        this.a = (byte) 16;
        this.b = i;
        this.c = u2cVar;
        this.d = new p68();
    }

    public kq(int i) {
        this.a = (byte) 5;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public kq(byte b, boolean z) {
        this.a = b;
    }

    public kq(fs4 fs4Var, int i, String str) {
        this.a = (byte) 7;
        this.c = fs4Var;
        this.b = i;
        this.d = str;
    }

    public kq(r47 r47Var, x27 x27Var, int i) {
        this.a = (byte) 8;
        this.d = r47Var;
        this.c = x27Var;
        this.b = i;
    }
}
