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
public class kp implements oi0, yt4, tha {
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
                this.c = new jq5[i];
                this.d = new Bitmap[i];
                return;
        }
    }

    public static defpackage.kp g(android.content.res.Resources r28, int r29, android.content.res.Resources.Theme r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kp.g(android.content.res.Resources, int, android.content.res.Resources$Theme):kp");
    }

    public final void A(int i, long j, v43 v43Var) {
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) this.c).cancel();
        }
        int[] iArr = new int[1];
        this.b = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i);
        this.c = ofInt;
        ofInt.addUpdateListener(new lk(this, iArr, (byte) 24));
        ((ValueAnimator) this.c).addListener(new a12(this, i, iArr, (byte) 1));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(v43Var);
        ((ValueAnimator) this.c).start();
    }

    @Override
    public final boolean B() {
        ep7 ep7Var = (ep7) this.d;
        ep7Var.R0(ep7Var.p0(this.b, (a77) this.c, "forward", "copy_link"));
        return false;
    }

    public final void C(long j, int i, long j2) {
        pv6 pv6Var = new pv6(1, i, null, 3, null, egc.i0(j), egc.i0(j2));
        a27 a27Var = (a27) this.c;
        a27Var.getClass();
        h(new pu2(this, a27Var, pv6Var, (byte) 18));
    }

    public final void D(String str, l94 l94Var) {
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
                j17.c("cannot store more than MAX_VALUE elements");
                return;
            }
        }
        int i3 = this.b;
        int i4 = i3 << 1;
        objArr[i4] = str;
        objArr[i4 + 1] = l94Var;
        this.b = i3 + 1;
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
            jq5[] jq5VarArr = (jq5[]) this.c;
            if (jq5VarArr[i4] == null) {
                jq5VarArr[i4] = new jq5((i2 * i) << 1);
            }
        }
    }

    public final void b() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            pr3.a(drawable);
            o34 o34Var = (o34) this.d;
            if (o34Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = fp.b;
                mh9.n(drawable, o34Var, drawableState);
            }
        }
    }

    @Override
    public final ni0 c(ob3 ob3Var, long j) {
        long j2;
        switch (this.a) {
            case 4:
                long j3 = ob3Var.d;
                long k = k(ob3Var);
                long e = ob3Var.e();
                ob3Var.a(Math.max(6, ((hl4) this.c).c), false);
                long k2 = k(ob3Var);
                long e2 = ob3Var.e();
                if (k <= j && k2 > j) {
                    return new ni0(-9223372036854775807L, 0, e);
                }
                if (k2 <= j) {
                    return new ni0(k2, -2, e2);
                }
                return new ni0(k, -1, j3);
            default:
                long j4 = ob3Var.d;
                int min = (int) Math.min(112800L, ob3Var.c - j4);
                i18 i18Var = (i18) this.d;
                i18Var.K(min);
                ob3Var.d(i18Var.a, 0, min, false);
                int i = i18Var.c;
                long j5 = -1;
                long j6 = -1;
                long j7 = -9223372036854775807L;
                while (true) {
                    if (i18Var.a() >= 188) {
                        byte[] bArr = i18Var.a;
                        int i2 = i18Var.b;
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
                            long a = b6f.a(i18Var, i2, this.b);
                            if (a != j2) {
                                long b = ((rwb) this.c).b(a);
                                if (b > j) {
                                    if (j7 == j2) {
                                        return new ni0(b, -1, j4);
                                    }
                                    return new ni0(-9223372036854775807L, 0, j4 + j6);
                                }
                                j7 = b;
                                if (100000 + j7 > j) {
                                    return new ni0(-9223372036854775807L, 0, j4 + i2);
                                }
                                j6 = i2;
                            }
                            i18Var.N(i3);
                            j5 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                if (j7 != j2) {
                    return new ni0(j7, -2, j4 + j5);
                }
                return ni0.d;
        }
    }

    public final dd9 d(boolean z) {
        vq5 vq5Var;
        vq5 vq5Var2;
        if (z && (vq5Var2 = (vq5) this.d) != null) {
            throw vq5Var2.a();
        }
        dd9 g = dd9.g(this.b, (Object[]) this.c, this);
        if (z && (vq5Var = (vq5) this.d) != null) {
            throw vq5Var.a();
        }
        return g;
    }

    public wq5 e() {
        return d(false);
    }

    @Override
    public final void f() {
        switch (this.a) {
            case 4:
                return;
            default:
                byte[] bArr = egc.b;
                ((i18) this.d).L(bArr.length, bArr);
                return;
        }
    }

    public final void h(xt2 xt2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            d27 d27Var = (d27) it.next();
            egc.X(d27Var.a, new vp6(xt2Var, d27Var.b, (byte) 15));
        }
    }

    public final void i(int i, np4 np4Var, int i2, Object obj, long j) {
        h(new yo6(this, new pv6(1, i, np4Var, i2, obj, egc.i0(j), -9223372036854775807L), (byte) 7));
    }

    public final long k(ob3 ob3Var) {
        long j;
        boolean a;
        int j2;
        long j3 = ob3Var.c;
        w11 w11Var = (w11) this.d;
        hl4 hl4Var = (hl4) this.c;
        while (true) {
            if (ob3Var.e() < j3 - 6) {
                int i = this.b;
                long e = ob3Var.e();
                i18 i18Var = new i18(17);
                ob3Var.d(i18Var.a, 0, 2, false);
                if (i18Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                    ob3Var.f = 0;
                    ob3Var.a((int) (e - ob3Var.d), false);
                    a = false;
                    j = 6;
                } else {
                    byte[] bArr = i18Var.a;
                    int i2 = 0;
                    j = 6;
                    while (i2 < 15 && (j2 = ob3Var.j(2 + i2, 15 - i2, bArr)) != -1) {
                        i2 += j2;
                    }
                    i18Var.M(i2 + 2);
                    ob3Var.f = 0;
                    ob3Var.a((int) (e - ob3Var.d), false);
                    a = cqe.a(i18Var, hl4Var, i, w11Var);
                }
                if (a) {
                    break;
                }
                ob3Var.a(1, false);
            } else {
                j = 6;
                break;
            }
        }
        if (ob3Var.e() >= j3 - j) {
            ob3Var.a((int) (j3 - ob3Var.e()), false);
            return hl4Var.j;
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
            if (obj instanceof hca) {
                hca hcaVar = (hca) obj;
                boolean a = xt5.a(hcaVar.e(), rhb.c);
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
                        sb.append(hcaVar.g(i3));
                    }
                }
            } else if (obj != cj7.c) {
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

    public final void o(rc6 rc6Var, int i, int i2, np4 np4Var, int i3, Object obj, long j, long j2) {
        h(new c27(this, rc6Var, new pv6(i, i2, np4Var, i3, obj, egc.i0(j), egc.i0(j2)), (byte) 1));
    }

    @Override
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        v07 v07Var = (v07) this.d;
        d07 d07Var = v07Var.j;
        cz6 cz6Var = (cz6) this.c;
        int i = this.b;
        d07Var.getClass();
        d07 d07Var2 = v07Var.j;
        if (i == -1) {
            d07Var2.t();
            d07Var2.t.w0(list);
        } else {
            d07Var2.t();
            d07Var2.t.Z(i, list);
        }
        ij8 ij8Var = new ij8();
        ij8Var.a.b(20);
        ij8Var.b();
        d07Var2.n(cz6Var);
    }

    public final void p(rc6 rc6Var, int i) {
        q(rc6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void q(rc6 rc6Var, int i, int i2, np4 np4Var, int i3, Object obj, long j, long j2) {
        h(new c27(this, rc6Var, new pv6(i, i2, np4Var, i3, obj, egc.i0(j), egc.i0(j2)), (byte) 0));
    }

    public final void r(rc6 rc6Var, int i, int i2, np4 np4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        h(new sf(this, rc6Var, new pv6(i, i2, np4Var, i3, obj, egc.i0(j), egc.i0(j2)), iOException, z));
    }

    public final void s(rc6 rc6Var, int i, IOException iOException, boolean z) {
        r(rc6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public final void t(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = k59.f;
        er9 v = er9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        hlc.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = svd.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                pr3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(v.n(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(pr3.b(typedArray.getInt(3, -1), null));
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

    public final void v(rc6 rc6Var, int i, int i2, np4 np4Var, int i3, Object obj, long j, long j2, int i4) {
        h(new an(this, rc6Var, new pv6(i, i2, np4Var, i3, obj, egc.i0(j), egc.i0(j2)), i4, (byte) 5));
    }

    public kp x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, lq5.b(objArr.length, i));
        }
        x0e.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public kp y(Set set) {
        if (tn8.A(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, lq5.b(objArr.length, size));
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
        A(i, 200L, v43.f);
    }

    private final void w() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void j(Throwable th) {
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

    public kp(ra9 ra9Var) {
        this.a = (byte) 13;
        this.d = ra9Var;
    }

    public kp(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public kp(bv9 bv9Var) {
        this.a = (byte) 15;
        this.c = new SparseArray();
        this.d = bv9Var;
        this.b = -1;
    }

    public kp(hl4 hl4Var, int i) {
        this.a = (byte) 4;
        this.c = hl4Var;
        this.b = i;
        this.d = new Object();
    }

    public kp(int i, rwb rwbVar) {
        this.a = (byte) 17;
        this.b = i;
        this.c = rwbVar;
        this.d = new i18();
    }

    public kp(int i) {
        this.a = (byte) 5;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public kp(byte b, boolean z) {
        this.a = b;
    }

    public kp(np4 np4Var, int i, String str) {
        this.a = (byte) 7;
        this.c = np4Var;
        this.b = i;
        this.d = str;
    }

    public kp(v07 v07Var, cz6 cz6Var, int i) {
        this.a = (byte) 8;
        this.d = v07Var;
        this.c = cz6Var;
        this.b = i;
    }
}
