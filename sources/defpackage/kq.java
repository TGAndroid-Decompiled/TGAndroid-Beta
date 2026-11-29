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
public class kq implements oj0, yt4, tga {
    public final byte a;
    public int b;
    public Object c;
    public Object d;

    public kq(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.c = new tk0();
                return;
            case 18:
                this.c = new Object[8];
                this.b = 0;
                return;
            default:
                int i = el0.y;
                this.c = new bq5[i];
                this.d = new Bitmap[i];
                return;
        }
    }

    public static defpackage.kq g(android.content.res.Resources r28, int r29, android.content.res.Resources.Theme r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kq.g(android.content.res.Resources, int, android.content.res.Resources$Theme):kq");
    }

    public final void A(int i, long j, r53 r53Var) {
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) this.c).cancel();
        }
        int[] iArr = new int[1];
        this.b = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i);
        this.c = ofInt;
        ofInt.addUpdateListener(new ll(this, iArr, (byte) 24));
        ((ValueAnimator) this.c).addListener(new w12(this, i, iArr, (byte) 1));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(r53Var);
        ((ValueAnimator) this.c).start();
    }

    @Override
    public final boolean B() {
        qo7 qo7Var = (qo7) this.d;
        qo7Var.D0(qo7Var.n0(this.b, (s67) this.c, "forward", "copy_link"));
        return false;
    }

    public final void C(long j, int i, long j2) {
        hv6 hv6Var = new hv6(1, i, null, 3, null, ifc.i0(j), ifc.i0(j2));
        s17 s17Var = (s17) this.c;
        s17Var.getClass();
        h(new kv2(this, s17Var, hv6Var, (byte) 18));
    }

    public final void D(String str, da4 da4Var) {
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
                c17.c("cannot store more than MAX_VALUE elements");
                return;
            }
        }
        int i3 = this.b;
        int i4 = i3 << 1;
        objArr[i4] = str;
        objArr[i4 + 1] = da4Var;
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
        for (int i4 = 0; i4 < el0.y; i4++) {
            if (z || ((Bitmap[]) this.d)[i4] == null) {
                Bitmap bitmap = ((Bitmap[]) this.d)[i4];
                if (bitmap != null) {
                    Utilities.e.c(new f00(bitmap, (byte) 10));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            bq5[] bq5VarArr = (bq5[]) this.c;
            if (bq5VarArr[i4] == null) {
                bq5VarArr[i4] = new bq5((i2 * i) << 1);
            }
        }
    }

    @Override
    public final nj0 b(kc3 kc3Var, long j) {
        long j2;
        switch (this.a) {
            case 4:
                long j3 = kc3Var.d;
                long k = k(kc3Var);
                long e = kc3Var.e();
                kc3Var.a(Math.max(6, ((kl4) this.c).c), false);
                long k2 = k(kc3Var);
                long e2 = kc3Var.e();
                if (k <= j && k2 > j) {
                    return new nj0(-9223372036854775807L, 0, e);
                }
                if (k2 <= j) {
                    return new nj0(k2, -2, e2);
                }
                return new nj0(k, -1, j3);
            default:
                long j4 = kc3Var.d;
                int min = (int) Math.min(112800L, kc3Var.c - j4);
                n08 n08Var = (n08) this.d;
                n08Var.K(min);
                kc3Var.d(n08Var.a, 0, min, false);
                int i = n08Var.c;
                long j5 = -1;
                long j6 = -1;
                long j7 = -9223372036854775807L;
                while (true) {
                    if (n08Var.a() >= 188) {
                        byte[] bArr = n08Var.a;
                        int i2 = n08Var.b;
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
                            long a = b4f.a(n08Var, i2, this.b);
                            if (a != j2) {
                                long b = ((wvb) this.c).b(a);
                                if (b > j) {
                                    if (j7 == j2) {
                                        return new nj0(b, -1, j4);
                                    }
                                    return new nj0(-9223372036854775807L, 0, j4 + j6);
                                }
                                j7 = b;
                                if (100000 + j7 > j) {
                                    return new nj0(-9223372036854775807L, 0, j4 + i2);
                                }
                                j6 = i2;
                            }
                            n08Var.N(i3);
                            j5 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                if (j7 != j2) {
                    return new nj0(j7, -2, j4 + j5);
                }
                return nj0.d;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 4:
                return;
            default:
                byte[] bArr = ifc.b;
                ((n08) this.d).L(bArr.length, bArr);
                return;
        }
    }

    public final void d() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            js3.a(drawable);
            h44 h44Var = (h44) this.d;
            if (h44Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = fq.b;
                pg9.n(drawable, h44Var, drawableState);
            }
        }
    }

    public final gc9 e(boolean z) {
        nq5 nq5Var;
        nq5 nq5Var2;
        if (z && (nq5Var2 = (nq5) this.d) != null) {
            throw nq5Var2.a();
        }
        gc9 g = gc9.g(this.b, (Object[]) this.c, this);
        if (z && (nq5Var = (nq5) this.d) != null) {
            throw nq5Var.a();
        }
        return g;
    }

    public oq5 f() {
        return e(false);
    }

    public final void h(tu2 tu2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            v17 v17Var = (v17) it.next();
            ifc.X(v17Var.a, new mp6(tu2Var, v17Var.b, (byte) 15));
        }
    }

    public final void i(int i, np4 np4Var, int i2, Object obj, long j) {
        h(new qo6(this, new hv6(1, i, np4Var, i2, obj, ifc.i0(j), -9223372036854775807L), (byte) 7));
    }

    public final long k(kc3 kc3Var) {
        long j;
        boolean a;
        int j2;
        long j3 = kc3Var.c;
        v21 v21Var = (v21) this.d;
        kl4 kl4Var = (kl4) this.c;
        while (true) {
            if (kc3Var.e() < j3 - 6) {
                int i = this.b;
                long e = kc3Var.e();
                n08 n08Var = new n08(17);
                kc3Var.d(n08Var.a, 0, 2, false);
                if (n08Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                    kc3Var.f = 0;
                    kc3Var.a((int) (e - kc3Var.d), false);
                    a = false;
                    j = 6;
                } else {
                    byte[] bArr = n08Var.a;
                    int i2 = 0;
                    j = 6;
                    while (i2 < 15 && (j2 = kc3Var.j(2 + i2, 15 - i2, bArr)) != -1) {
                        i2 += j2;
                    }
                    n08Var.M(i2 + 2);
                    kc3Var.f = 0;
                    kc3Var.a((int) (e - kc3Var.d), false);
                    a = uoe.a(n08Var, kl4Var, i, v21Var);
                }
                if (a) {
                    break;
                }
                kc3Var.a(1, false);
            } else {
                j = 6;
                break;
            }
        }
        if (kc3Var.e() >= j3 - j) {
            kc3Var.a((int) (j3 - kc3Var.e()), false);
            return kl4Var.j;
        }
        return v21Var.a;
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
            if (obj instanceof hba) {
                hba hbaVar = (hba) obj;
                boolean a = pt5.a(hbaVar.e(), ugb.c);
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
                        sb.append(hbaVar.g(i3));
                    }
                }
            } else if (obj != vi7.c) {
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

    public final void o(ic6 ic6Var, int i, int i2, np4 np4Var, int i3, Object obj, long j, long j2) {
        h(new u17(this, ic6Var, new hv6(i, i2, np4Var, i3, obj, ifc.i0(j), ifc.i0(j2)), (byte) 1));
    }

    @Override
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        n07 n07Var = (n07) this.d;
        vz6 vz6Var = n07Var.j;
        uy6 uy6Var = (uy6) this.c;
        int i = this.b;
        vz6Var.getClass();
        vz6 vz6Var2 = n07Var.j;
        if (i == -1) {
            vz6Var2.t();
            vz6Var2.t.w0(list);
        } else {
            vz6Var2.t();
            vz6Var2.t.Z(i, list);
        }
        ji8 ji8Var = new ji8();
        ji8Var.a.b(20);
        ji8Var.b();
        vz6Var2.n(uy6Var);
    }

    public final void p(ic6 ic6Var, int i) {
        q(ic6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void q(ic6 ic6Var, int i, int i2, np4 np4Var, int i3, Object obj, long j, long j2) {
        h(new u17(this, ic6Var, new hv6(i, i2, np4Var, i3, obj, ifc.i0(j), ifc.i0(j2)), (byte) 0));
    }

    public final void r(ic6 ic6Var, int i, int i2, np4 np4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        h(new sg(this, ic6Var, new hv6(i, i2, np4Var, i3, obj, ifc.i0(j), ifc.i0(j2)), iOException, z));
    }

    public final void s(ic6 ic6Var, int i, IOException iOException, boolean z) {
        r(ic6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public final void t(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = l49.f;
        gq9 v = gq9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        lkc.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = lud.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                js3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(v.n(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(js3.b(typedArray.getInt(3, -1), null));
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

    public final void v(ic6 ic6Var, int i, int i2, np4 np4Var, int i3, Object obj, long j, long j2, int i4) {
        h(new ao(this, ic6Var, new hv6(i, i2, np4Var, i3, obj, ifc.i0(j), ifc.i0(j2)), i4, (byte) 5));
    }

    public kq x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, dq5.b(objArr.length, i));
        }
        qzd.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public kq y(Set set) {
        if (um8.A(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, dq5.b(objArr.length, size));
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
        A(i, 200L, r53.f);
    }

    private final void w() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void j(Throwable th) {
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

    public kq(u99 u99Var) {
        this.a = (byte) 13;
        this.d = u99Var;
    }

    public kq(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public kq(ou9 ou9Var) {
        this.a = (byte) 15;
        this.c = new SparseArray();
        this.d = ou9Var;
        this.b = -1;
    }

    public kq(kl4 kl4Var, int i) {
        this.a = (byte) 4;
        this.c = kl4Var;
        this.b = i;
        this.d = new Object();
    }

    public kq(int i, wvb wvbVar) {
        this.a = (byte) 17;
        this.b = i;
        this.c = wvbVar;
        this.d = new n08();
    }

    public kq(int i) {
        this.a = (byte) 5;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public kq(byte b, boolean z) {
        this.a = b;
    }

    public kq(np4 np4Var, int i, String str) {
        this.a = (byte) 7;
        this.c = np4Var;
        this.b = i;
        this.d = str;
    }

    public kq(n07 n07Var, uy6 uy6Var, int i) {
        this.a = (byte) 8;
        this.d = n07Var;
        this.c = uy6Var;
        this.b = i;
    }
}
