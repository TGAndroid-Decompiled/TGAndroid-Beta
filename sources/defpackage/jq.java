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
public class jq implements xj0, hw4, cma {
    public final byte a;
    public int b;
    public Object c;
    public Object d;

    public jq(byte b) {
        this.a = b;
        switch (b) {
            case 17:
                this.c = new Object[8];
                this.b = 0;
                return;
            default:
                int i = nl0.y;
                this.c = new tt5[i];
                this.d = new Bitmap[i];
                return;
        }
    }

    public static defpackage.jq g(android.content.res.Resources r28, int r29, android.content.res.Resources.Theme r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq.g(android.content.res.Resources, int, android.content.res.Resources$Theme):jq");
    }

    public final void A(int i, long j, t63 t63Var) {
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
        ((ValueAnimator) this.c).addListener(new yc4(this, i, iArr, (byte) 1));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(t63Var);
        ((ValueAnimator) this.c).start();
    }

    public final void B(long j, int i, long j2) {
        cz6 cz6Var = new cz6(1, i, null, 3, null, wkc.i0(j), wkc.i0(j2));
        n57 n57Var = (n57) this.c;
        n57Var.getClass();
        h(new lw2(this, n57Var, cz6Var, (byte) 18));
    }

    public final void C(String str, ib4 ib4Var) {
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
                w47.b("cannot store more than MAX_VALUE elements");
                return;
            }
        }
        int i3 = this.b;
        int i4 = i3 << 1;
        objArr[i4] = str;
        objArr[i4 + 1] = ib4Var;
        this.b = i3 + 1;
    }

    @Override
    public final boolean F() {
        zs7 zs7Var = (zs7) this.d;
        zs7Var.H1(zs7Var.F0(this.b, (pa7) this.c, "forward", "copy_link"));
        return false;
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
        for (int i4 = 0; i4 < nl0.y; i4++) {
            if (z || (bitmap = ((Bitmap[]) this.d)[i4]) == null || bitmap.isRecycled()) {
                Bitmap bitmap2 = ((Bitmap[]) this.d)[i4];
                if (bitmap2 != null) {
                    Utilities.e.b(new bz(bitmap2, (byte) 12));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            tt5[] tt5VarArr = (tt5[]) this.c;
            if (tt5VarArr[i4] == null) {
                tt5VarArr[i4] = new tt5((i2 * i) << 1);
            }
        }
    }

    @Override
    public final wj0 b(md3 md3Var, long j) {
        long j2;
        switch (this.a) {
            case 4:
                long j3 = md3Var.d;
                long j4 = j(md3Var);
                long f = md3Var.f();
                md3Var.a(Math.max(6, ((on4) this.c).c), false);
                long j5 = j(md3Var);
                long f2 = md3Var.f();
                if (j4 <= j && j5 > j) {
                    return new wj0(-9223372036854775807L, 0, f);
                }
                if (j5 <= j) {
                    return new wj0(j5, -2, f2);
                }
                return new wj0(j4, -1, j3);
            default:
                long j6 = md3Var.d;
                int min = (int) Math.min(112800L, md3Var.c - j6);
                z58 z58Var = (z58) this.d;
                z58Var.K(min);
                md3Var.d(z58Var.a, 0, min, false);
                int i = z58Var.c;
                long j7 = -1;
                long j8 = -1;
                long j9 = -9223372036854775807L;
                while (true) {
                    if (z58Var.a() >= 188) {
                        byte[] bArr = z58Var.a;
                        int i2 = z58Var.b;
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
                            long a = cbf.a(z58Var, i2, this.b);
                            if (a != j2) {
                                long b = ((i1c) this.c).b(a);
                                if (b > j) {
                                    if (j9 == j2) {
                                        return new wj0(b, -1, j6);
                                    }
                                    return new wj0(-9223372036854775807L, 0, j6 + j8);
                                }
                                j9 = b;
                                if (100000 + j9 > j) {
                                    return new wj0(-9223372036854775807L, 0, j6 + i2);
                                }
                                j8 = i2;
                            }
                            z58Var.N(i3);
                            j7 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                if (j9 != j2) {
                    return new wj0(j9, -2, j6 + j7);
                }
                return wj0.d;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 4:
                return;
            default:
                byte[] bArr = wkc.b;
                ((z58) this.d).L(bArr.length, bArr);
                return;
        }
    }

    public final void d() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            nt3.a(drawable);
            o54 o54Var = (o54) this.d;
            if (o54Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = eq.b;
                rl9.n(drawable, o54Var, drawableState);
            }
        }
    }

    public final rh9 e(boolean z) {
        fu5 fu5Var;
        fu5 fu5Var2;
        if (z && (fu5Var2 = (fu5) this.d) != null) {
            throw fu5Var2.a();
        }
        rh9 g = rh9.g(this.b, (Object[]) this.c, this);
        if (z && (fu5Var = (fu5) this.d) != null) {
            throw fu5Var.a();
        }
        return g;
    }

    public gu5 f() {
        return e(false);
    }

    public final void h(uv2 uv2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            q57 q57Var = (q57) it.next();
            wkc.X(q57Var.a, new qn6(uv2Var, q57Var.b, (byte) 19));
        }
    }

    public final void i(int i, ur4 ur4Var, int i2, Object obj, long j) {
        h(new ns6(this, new cz6(1, i, ur4Var, i2, obj, wkc.i0(j), -9223372036854775807L), (byte) 7));
    }

    public final long j(md3 md3Var) {
        long j;
        boolean a;
        int h;
        long j2 = md3Var.c;
        e31 e31Var = (e31) this.d;
        on4 on4Var = (on4) this.c;
        while (true) {
            if (md3Var.f() < j2 - 6) {
                int i = this.b;
                long f = md3Var.f();
                z58 z58Var = new z58(17);
                md3Var.d(z58Var.a, 0, 2, false);
                if (z58Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                    md3Var.f = 0;
                    md3Var.a((int) (f - md3Var.d), false);
                    a = false;
                    j = 6;
                } else {
                    byte[] bArr = z58Var.a;
                    int i2 = 0;
                    j = 6;
                    while (i2 < 15 && (h = md3Var.h(2 + i2, 15 - i2, bArr)) != -1) {
                        i2 += h;
                    }
                    z58Var.M(i2 + 2);
                    md3Var.f = 0;
                    md3Var.a((int) (f - md3Var.d), false);
                    a = xue.a(z58Var, on4Var, i, e31Var);
                }
                if (a) {
                    break;
                }
                md3Var.a(1, false);
            } else {
                j = 6;
                break;
            }
        }
        if (md3Var.f() >= j2 - j) {
            md3Var.a((int) (j2 - md3Var.f()), false);
            return on4Var.j;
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
            if (obj instanceof oga) {
                oga ogaVar = (oga) obj;
                boolean a = hx5.a(ogaVar.e(), hmb.c);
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
                        sb.append(ogaVar.g(i3));
                    }
                }
            } else if (obj != um7.c) {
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

    public final void o(eg6 eg6Var, int i, int i2, ur4 ur4Var, int i3, Object obj, long j, long j2) {
        h(new p57(this, eg6Var, new cz6(i, i2, ur4Var, i3, obj, wkc.i0(j), wkc.i0(j2)), (byte) 1));
    }

    @Override
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        i47 i47Var = (i47) this.d;
        q37 q37Var = i47Var.j;
        p27 p27Var = (p27) this.c;
        int i = this.b;
        q37Var.getClass();
        q37 q37Var2 = i47Var.j;
        if (i == -1) {
            q37Var2.t();
            q37Var2.t.w0(list);
        } else {
            q37Var2.t();
            q37Var2.t.Z(i, list);
        }
        zn8 zn8Var = new zn8();
        zn8Var.a.b(20);
        zn8Var.b();
        q37Var2.n(p27Var);
    }

    public final void p(eg6 eg6Var, int i) {
        q(eg6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void q(eg6 eg6Var, int i, int i2, ur4 ur4Var, int i3, Object obj, long j, long j2) {
        h(new p57(this, eg6Var, new cz6(i, i2, ur4Var, i3, obj, wkc.i0(j), wkc.i0(j2)), (byte) 0));
    }

    public final void r(eg6 eg6Var, int i, int i2, ur4 ur4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        h(new mg(this, eg6Var, new cz6(i, i2, ur4Var, i3, obj, wkc.i0(j), wkc.i0(j2)), iOException, z));
    }

    public final void t(eg6 eg6Var, int i, IOException iOException, boolean z) {
        r(eg6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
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
        int[] iArr = da9.f;
        kv9 v = kv9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        aqc.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = i0e.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                nt3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(v.l(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(nt3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            v.y();
        }
    }

    public final void v(eg6 eg6Var, int i, int i2, ur4 ur4Var, int i3, Object obj, long j, long j2, int i4) {
        h(new zn(this, eg6Var, new cz6(i, i2, ur4Var, i3, obj, wkc.i0(j), wkc.i0(j2)), i4, (byte) 5));
    }

    public jq x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, vt5.b(objArr.length, i));
        }
        s5e.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public jq y(Set set) {
        if (js8.A(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, vt5.b(objArr.length, size));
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
        A(i, 200L, t63.f);
    }

    private final void w() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void k(Throwable th) {
    }

    public jq(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 18;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public jq(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    public jq(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public jq(hf9 hf9Var) {
        this.a = (byte) 12;
        this.d = hf9Var;
    }

    public jq(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public jq(gx9 gx9Var) {
        this.a = (byte) 14;
        this.c = new SparseArray();
        this.d = gx9Var;
        this.b = -1;
    }

    public jq(on4 on4Var, int i) {
        this.a = (byte) 4;
        this.c = on4Var;
        this.b = i;
        this.d = new Object();
    }

    public jq(int i, i1c i1cVar) {
        this.a = (byte) 16;
        this.b = i;
        this.c = i1cVar;
        this.d = new z58();
    }

    public jq(int i) {
        this.a = (byte) 5;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public jq(byte b, boolean z) {
        this.a = b;
    }

    public jq(ur4 ur4Var, int i, String str) {
        this.a = (byte) 7;
        this.c = ur4Var;
        this.b = i;
        this.d = str;
    }

    public jq(i47 i47Var, p27 p27Var, int i) {
        this.a = (byte) 8;
        this.d = i47Var;
        this.c = p27Var;
        this.b = i;
    }
}
