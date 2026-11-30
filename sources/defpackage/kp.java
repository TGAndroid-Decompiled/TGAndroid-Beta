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
public class kp implements oi0, tt4, nga {
    public final byte a;
    public int b;
    public Object c;
    public Object d;

    public kp(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.c = new tj0();
                return;
            case 18:
                this.c = new Object[8];
                this.b = 0;
                return;
            default:
                int i = ek0.y;
                this.c = new fp5[i];
                this.d = new Bitmap[i];
                return;
        }
    }

    public static defpackage.kp g(android.content.res.Resources r28, int r29, android.content.res.Resources.Theme r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kp.g(android.content.res.Resources, int, android.content.res.Resources$Theme):kp");
    }

    public final void A(int i, long j, t43 t43Var) {
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) this.c).cancel();
        }
        int[] iArr = new int[1];
        this.b = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i);
        this.c = ofInt;
        ofInt.addUpdateListener(new kk(this, iArr, (byte) 24));
        ((ValueAnimator) this.c).addListener(new a12(this, i, iArr, (byte) 1));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(t43Var);
        ((ValueAnimator) this.c).start();
    }

    public final void B(long j, int i, long j2) {
        nu6 nu6Var = new nu6(1, i, null, 3, null, xec.i0(j), xec.i0(j2));
        z07 z07Var = (z07) this.c;
        z07Var.getClass();
        h(new ou2(this, z07Var, nu6Var, (byte) 18));
    }

    public final void C(String str, j94 j94Var) {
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
                l07.e("cannot store more than MAX_VALUE elements");
                return;
            }
        }
        int i3 = this.b;
        int i4 = i3 << 1;
        objArr[i4] = str;
        objArr[i4 + 1] = j94Var;
        this.b = i3 + 1;
    }

    @Override
    public final boolean E() {
        zn7 zn7Var = (zn7) this.d;
        zn7Var.I0(zn7Var.m0(this.b, (y57) this.c, "forward", "copy_link"));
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
        for (int i4 = 0; i4 < ek0.y; i4++) {
            if (z || ((Bitmap[]) this.d)[i4] == null) {
                Bitmap bitmap = ((Bitmap[]) this.d)[i4];
                if (bitmap != null) {
                    Utilities.e.c(new oz(bitmap, (byte) 8));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            fp5[] fp5VarArr = (fp5[]) this.c;
            if (fp5VarArr[i4] == null) {
                fp5VarArr[i4] = new fp5((i2 * i) << 1);
            }
        }
    }

    public final void b() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            mr3.a(drawable);
            l34 l34Var = (l34) this.d;
            if (l34Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = fp.b;
                fg9.n(drawable, l34Var, drawableState);
            }
        }
    }

    @Override
    public final ni0 c(lb3 lb3Var, long j) {
        long j2;
        switch (this.a) {
            case 4:
                long j3 = lb3Var.d;
                long j4 = j(lb3Var);
                long e = lb3Var.e();
                lb3Var.a(Math.max(6, ((cl4) this.c).c), false);
                long j5 = j(lb3Var);
                long e2 = lb3Var.e();
                if (j4 <= j && j5 > j) {
                    return new ni0(-9223372036854775807L, 0, e);
                }
                if (j5 <= j) {
                    return new ni0(j5, -2, e2);
                }
                return new ni0(j4, -1, j3);
            default:
                long j6 = lb3Var.d;
                int min = (int) Math.min(112800L, lb3Var.c - j6);
                b08 b08Var = (b08) this.d;
                b08Var.K(min);
                lb3Var.d(b08Var.a, 0, min, false);
                int i = b08Var.c;
                long j7 = -1;
                long j8 = -1;
                long j9 = -9223372036854775807L;
                while (true) {
                    if (b08Var.a() >= 188) {
                        byte[] bArr = b08Var.a;
                        int i2 = b08Var.b;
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
                            long a = p3f.a(b08Var, i2, this.b);
                            if (a != j2) {
                                long b = ((kvb) this.c).b(a);
                                if (b > j) {
                                    if (j9 == j2) {
                                        return new ni0(b, -1, j6);
                                    }
                                    return new ni0(-9223372036854775807L, 0, j6 + j8);
                                }
                                j9 = b;
                                if (100000 + j9 > j) {
                                    return new ni0(-9223372036854775807L, 0, j6 + i2);
                                }
                                j8 = i2;
                            }
                            b08Var.N(i3);
                            j7 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                if (j9 != j2) {
                    return new ni0(j9, -2, j6 + j7);
                }
                return ni0.d;
        }
    }

    public final wb9 d(boolean z) {
        rp5 rp5Var;
        rp5 rp5Var2;
        if (z && (rp5Var2 = (rp5) this.d) != null) {
            throw rp5Var2.a();
        }
        wb9 g = wb9.g(this.b, (Object[]) this.c, this);
        if (z && (rp5Var = (rp5) this.d) != null) {
            throw rp5Var.a();
        }
        return g;
    }

    public sp5 e() {
        return d(false);
    }

    @Override
    public final void f() {
        switch (this.a) {
            case 4:
                return;
            default:
                byte[] bArr = xec.b;
                ((b08) this.d).L(bArr.length, bArr);
                return;
        }
    }

    public final void h(xt2 xt2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            c17 c17Var = (c17) it.next();
            xec.X(c17Var.a, new ro6(xt2Var, c17Var.b, (byte) 14));
        }
    }

    public final void i(int i, ip4 ip4Var, int i2, Object obj, long j) {
        h(new wn6(this, new nu6(1, i, ip4Var, i2, obj, xec.i0(j), -9223372036854775807L), (byte) 7));
    }

    public final long j(lb3 lb3Var) {
        long j;
        boolean a;
        int i;
        long j2 = lb3Var.c;
        w11 w11Var = (w11) this.d;
        cl4 cl4Var = (cl4) this.c;
        while (true) {
            if (lb3Var.e() < j2 - 6) {
                int i2 = this.b;
                long e = lb3Var.e();
                b08 b08Var = new b08(17);
                lb3Var.d(b08Var.a, 0, 2, false);
                if (b08Var.g(0, ByteOrder.BIG_ENDIAN) != i2) {
                    lb3Var.f = 0;
                    lb3Var.a((int) (e - lb3Var.d), false);
                    a = false;
                    j = 6;
                } else {
                    byte[] bArr = b08Var.a;
                    int i3 = 0;
                    j = 6;
                    while (i3 < 15 && (i = lb3Var.i(2 + i3, 15 - i3, bArr)) != -1) {
                        i3 += i;
                    }
                    b08Var.M(i3 + 2);
                    lb3Var.f = 0;
                    lb3Var.a((int) (e - lb3Var.d), false);
                    a = eoe.a(b08Var, cl4Var, i2, w11Var);
                }
                if (a) {
                    break;
                }
                lb3Var.a(1, false);
            } else {
                j = 6;
                break;
            }
        }
        if (lb3Var.e() >= j2 - j) {
            lb3Var.a((int) (j2 - lb3Var.e()), false);
            return cl4Var.j;
        }
        return w11Var.a;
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
            if (obj instanceof bba) {
                bba bbaVar = (bba) obj;
                boolean a = us5.a(bbaVar.e(), kgb.c);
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
                        sb.append(bbaVar.g(i3));
                    }
                }
            } else if (obj != zh7.c) {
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

    public final void o(nb6 nb6Var, int i, int i2, ip4 ip4Var, int i3, Object obj, long j, long j2) {
        h(new b17(this, nb6Var, new nu6(i, i2, ip4Var, i3, obj, xec.i0(j), xec.i0(j2)), (byte) 1));
    }

    @Override
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        uz6 uz6Var = (uz6) this.d;
        cz6 cz6Var = uz6Var.j;
        by6 by6Var = (by6) this.c;
        int i = this.b;
        cz6Var.getClass();
        cz6 cz6Var2 = uz6Var.j;
        if (i == -1) {
            cz6Var2.t();
            cz6Var2.t.w0(list);
        } else {
            cz6Var2.t();
            cz6Var2.t.Z(i, list);
        }
        ai8 ai8Var = new ai8();
        ai8Var.a.b(20);
        ai8Var.b();
        cz6Var2.n(by6Var);
    }

    public final void p(nb6 nb6Var, int i) {
        q(nb6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void q(nb6 nb6Var, int i, int i2, ip4 ip4Var, int i3, Object obj, long j, long j2) {
        h(new b17(this, nb6Var, new nu6(i, i2, ip4Var, i3, obj, xec.i0(j), xec.i0(j2)), (byte) 0));
    }

    public final void r(nb6 nb6Var, int i, int i2, ip4 ip4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        h(new rf(this, nb6Var, new nu6(i, i2, ip4Var, i3, obj, xec.i0(j), xec.i0(j2)), iOException, z));
    }

    public final void s(nb6 nb6Var, int i, IOException iOException, boolean z) {
        r(nb6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public final void t(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = e49.f;
        uq9 v = uq9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        zjc.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = vtd.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                mr3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(v.k(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(mr3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            v.y();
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

    public final void v(nb6 nb6Var, int i, int i2, ip4 ip4Var, int i3, Object obj, long j, long j2, int i4) {
        h(new zm(this, nb6Var, new nu6(i, i2, ip4Var, i3, obj, xec.i0(j), xec.i0(j2)), i4, (byte) 5));
    }

    public kp x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, hp5.b(objArr.length, i));
        }
        xyd.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public kp y(Set set) {
        if (km8.A(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, hp5.b(objArr.length, size));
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
        A(i, 200L, t43.f);
    }

    private final void w() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void k(Throwable th) {
    }

    public kp(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 19;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public kp(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    public kp(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public kp(l99 l99Var) {
        this.a = (byte) 13;
        this.d = l99Var;
    }

    public kp(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public kp(eu9 eu9Var) {
        this.a = (byte) 15;
        this.c = new SparseArray();
        this.d = eu9Var;
        this.b = -1;
    }

    public kp(cl4 cl4Var, int i) {
        this.a = (byte) 4;
        this.c = cl4Var;
        this.b = i;
        this.d = new Object();
    }

    public kp(int i, kvb kvbVar) {
        this.a = (byte) 17;
        this.b = i;
        this.c = kvbVar;
        this.d = new b08();
    }

    public kp(int i) {
        this.a = (byte) 5;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public kp(byte b, boolean z) {
        this.a = b;
    }

    public kp(ip4 ip4Var, int i, String str) {
        this.a = (byte) 7;
        this.c = ip4Var;
        this.b = i;
        this.d = str;
    }

    public kp(uz6 uz6Var, by6 by6Var, int i) {
        this.a = (byte) 8;
        this.d = uz6Var;
        this.c = by6Var;
        this.b = i;
    }
}
