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
public class cq implements sj0, cw4, gla {
    public final byte a;
    public int b;
    public Object c;
    public Object d;

    public cq(byte b) {
        this.a = b;
        switch (b) {
            case 17:
                this.c = new Object[8];
                this.b = 0;
                return;
            default:
                int i = il0.y;
                this.c = new ps5[i];
                this.d = new Bitmap[i];
                return;
        }
    }

    public static defpackage.cq g(android.content.res.Resources r28, int r29, android.content.res.Resources.Theme r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq.g(android.content.res.Resources, int, android.content.res.Resources$Theme):cq");
    }

    @Override
    public final boolean A() {
        rr7 rr7Var = (rr7) this.d;
        rr7Var.E1(rr7Var.D0(this.b, (k97) this.c, "forward", "copy_link"));
        return false;
    }

    public final void B(int i, long j, n63 n63Var) {
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) this.c).cancel();
        }
        int[] iArr = new int[1];
        this.b = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i);
        this.c = ofInt;
        ofInt.addUpdateListener(new zk(this, iArr, (byte) 27));
        ((ValueAnimator) this.c).addListener(new uc4(this, i, iArr, (byte) 1));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(n63Var);
        ((ValueAnimator) this.c).start();
    }

    public final void C(long j, int i, long j2) {
        xx6 xx6Var = new xx6(1, i, null, 3, null, dkc.i0(j), dkc.i0(j2));
        j47 j47Var = (j47) this.c;
        j47Var.getClass();
        h(new gw2(this, j47Var, xx6Var, (byte) 18));
    }

    public final void D(String str, eb4 eb4Var) {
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
                s37.b("cannot store more than MAX_VALUE elements");
                return;
            }
        }
        int i3 = this.b;
        int i4 = i3 << 1;
        objArr[i4] = str;
        objArr[i4 + 1] = eb4Var;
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
        for (int i4 = 0; i4 < il0.y; i4++) {
            if (z || (bitmap = ((Bitmap[]) this.d)[i4]) == null || bitmap.isRecycled()) {
                Bitmap bitmap2 = ((Bitmap[]) this.d)[i4];
                if (bitmap2 != null) {
                    Utilities.e.b(new k00(bitmap2, (byte) 10));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            ps5[] ps5VarArr = (ps5[]) this.c;
            if (ps5VarArr[i4] == null) {
                ps5VarArr[i4] = new ps5((i2 * i) << 1);
            }
        }
    }

    @Override
    public final rj0 b(hd3 hd3Var, long j) {
        long j2;
        switch (this.a) {
            case 4:
                long j3 = hd3Var.d;
                long j4 = j(hd3Var);
                long f = hd3Var.f();
                hd3Var.a(Math.max(6, ((kn4) this.c).c), false);
                long j5 = j(hd3Var);
                long f2 = hd3Var.f();
                if (j4 <= j && j5 > j) {
                    return new rj0(-9223372036854775807L, 0, f);
                }
                if (j5 <= j) {
                    return new rj0(j5, -2, f2);
                }
                return new rj0(j4, -1, j3);
            default:
                long j6 = hd3Var.d;
                int min = (int) Math.min(112800L, hd3Var.c - j6);
                r48 r48Var = (r48) this.d;
                r48Var.K(min);
                hd3Var.d(r48Var.a, 0, min, false);
                int i = r48Var.c;
                long j7 = -1;
                long j8 = -1;
                long j9 = -9223372036854775807L;
                while (true) {
                    if (r48Var.a() >= 188) {
                        byte[] bArr = r48Var.a;
                        int i2 = r48Var.b;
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
                            long a = faf.a(r48Var, i2, this.b);
                            if (a != j2) {
                                long b = ((o0c) this.c).b(a);
                                if (b > j) {
                                    if (j9 == j2) {
                                        return new rj0(b, -1, j6);
                                    }
                                    return new rj0(-9223372036854775807L, 0, j6 + j8);
                                }
                                j9 = b;
                                if (100000 + j9 > j) {
                                    return new rj0(-9223372036854775807L, 0, j6 + i2);
                                }
                                j8 = i2;
                            }
                            r48Var.N(i3);
                            j7 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                if (j9 != j2) {
                    return new rj0(j9, -2, j6 + j7);
                }
                return rj0.d;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 4:
                return;
            default:
                byte[] bArr = dkc.b;
                ((r48) this.d).L(bArr.length, bArr);
                return;
        }
    }

    public final void d() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            jt3.a(drawable);
            k54 k54Var = (k54) this.d;
            if (k54Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = xp.b;
                xk9.n(drawable, k54Var, drawableState);
            }
        }
    }

    public final ng9 e(boolean z) {
        bt5 bt5Var;
        bt5 bt5Var2;
        if (z && (bt5Var2 = (bt5) this.d) != null) {
            throw bt5Var2.a();
        }
        ng9 g = ng9.g(this.b, (Object[]) this.c, this);
        if (z && (bt5Var = (bt5) this.d) != null) {
            throw bt5Var.a();
        }
        return g;
    }

    public ct5 f() {
        return e(false);
    }

    public final void h(ov2 ov2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            m47 m47Var = (m47) it.next();
            dkc.X(m47Var.a, new qq6(ov2Var, m47Var.b, (byte) 16));
        }
    }

    public final void i(int i, or4 or4Var, int i2, Object obj, long j) {
        h(new ir6(this, new xx6(1, i, or4Var, i2, obj, dkc.i0(j), -9223372036854775807L), (byte) 7));
    }

    public final long j(hd3 hd3Var) {
        long j;
        boolean a;
        int h;
        long j2 = hd3Var.c;
        z21 z21Var = (z21) this.d;
        kn4 kn4Var = (kn4) this.c;
        while (true) {
            if (hd3Var.f() < j2 - 6) {
                int i = this.b;
                long f = hd3Var.f();
                r48 r48Var = new r48(17);
                hd3Var.d(r48Var.a, 0, 2, false);
                if (r48Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                    hd3Var.f = 0;
                    hd3Var.a((int) (f - hd3Var.d), false);
                    a = false;
                    j = 6;
                } else {
                    byte[] bArr = r48Var.a;
                    int i2 = 0;
                    j = 6;
                    while (i2 < 15 && (h = hd3Var.h(2 + i2, 15 - i2, bArr)) != -1) {
                        i2 += h;
                    }
                    r48Var.M(i2 + 2);
                    hd3Var.f = 0;
                    hd3Var.a((int) (f - hd3Var.d), false);
                    a = eue.a(r48Var, kn4Var, i, z21Var);
                }
                if (a) {
                    break;
                }
                hd3Var.a(1, false);
            } else {
                j = 6;
                break;
            }
        }
        if (hd3Var.f() >= j2 - j) {
            hd3Var.a((int) (j2 - hd3Var.f()), false);
            return kn4Var.j;
        }
        return z21Var.a;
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
            if (obj instanceof tfa) {
                tfa tfaVar = (tfa) obj;
                boolean a = dw5.a(tfaVar.e(), llb.c);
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
                        sb.append(tfaVar.g(i3));
                    }
                }
            } else if (obj != ol7.c) {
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

    public final void o(ze6 ze6Var, int i, int i2, or4 or4Var, int i3, Object obj, long j, long j2) {
        h(new l47(this, ze6Var, new xx6(i, i2, or4Var, i3, obj, dkc.i0(j), dkc.i0(j2)), (byte) 1));
    }

    @Override
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        e37 e37Var = (e37) this.d;
        m27 m27Var = e37Var.j;
        l17 l17Var = (l17) this.c;
        int i = this.b;
        m27Var.getClass();
        m27 m27Var2 = e37Var.j;
        if (i == -1) {
            m27Var2.t();
            m27Var2.t.w0(list);
        } else {
            m27Var2.t();
            m27Var2.t.Z(i, list);
        }
        sm8 sm8Var = new sm8();
        sm8Var.a.b(20);
        sm8Var.b();
        m27Var2.n(l17Var);
    }

    public final void p(ze6 ze6Var, int i) {
        q(ze6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void q(ze6 ze6Var, int i, int i2, or4 or4Var, int i3, Object obj, long j, long j2) {
        h(new l47(this, ze6Var, new xx6(i, i2, or4Var, i3, obj, dkc.i0(j), dkc.i0(j2)), (byte) 0));
    }

    public final void r(ze6 ze6Var, int i, int i2, or4 or4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        h(new gg(this, ze6Var, new xx6(i, i2, or4Var, i3, obj, dkc.i0(j), dkc.i0(j2)), iOException, z));
    }

    public final void t(ze6 ze6Var, int i, IOException iOException, boolean z) {
        r(ze6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return m();
            default:
                return super.toString();
        }
    }

    public final void u(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = y89.f;
        ou9 v = ou9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        gpc.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = pzd.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                jt3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(v.n(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(jt3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            v.y();
        }
    }

    public final void v(ze6 ze6Var, int i, int i2, or4 or4Var, int i3, Object obj, long j, long j2, int i4) {
        h(new sn(this, ze6Var, new xx6(i, i2, or4Var, i3, obj, dkc.i0(j), dkc.i0(j2)), i4, (byte) 5));
    }

    public cq x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, rs5.b(objArr.length, i));
        }
        z4e.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public cq y(Set set) {
        if (er8.A(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, rs5.b(objArr.length, size));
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
        B(i, 200L, n63.f);
    }

    private final void w() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void k(Throwable th) {
    }

    public cq(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 18;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public cq(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    public cq(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public cq(ce9 ce9Var) {
        this.a = (byte) 12;
        this.d = ce9Var;
    }

    public cq(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public cq(kw9 kw9Var) {
        this.a = (byte) 14;
        this.c = new SparseArray();
        this.d = kw9Var;
        this.b = -1;
    }

    public cq(kn4 kn4Var, int i) {
        this.a = (byte) 4;
        this.c = kn4Var;
        this.b = i;
        this.d = new Object();
    }

    public cq(int i, o0c o0cVar) {
        this.a = (byte) 16;
        this.b = i;
        this.c = o0cVar;
        this.d = new r48();
    }

    public cq(int i) {
        this.a = (byte) 5;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public cq(byte b, boolean z) {
        this.a = b;
    }

    public cq(or4 or4Var, int i, String str) {
        this.a = (byte) 7;
        this.c = or4Var;
        this.b = i;
        this.d = str;
    }

    public cq(e37 e37Var, l17 l17Var, int i) {
        this.a = (byte) 8;
        this.d = e37Var;
        this.c = l17Var;
        this.b = i;
    }
}
