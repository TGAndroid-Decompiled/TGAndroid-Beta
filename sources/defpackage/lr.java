package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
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
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public class lr implements jl0, e25, zwa {
    public final byte a;
    public int b;
    public Object c;
    public Object d;

    public lr(byte b) {
        this.a = b;
        switch (b) {
            case 19:
                this.c = new Object[8];
                this.b = 0;
                return;
            default:
                int i = fn0.y;
                this.c = new t06[i];
                this.d = new Bitmap[i];
                return;
        }
    }

    public static defpackage.lr h(android.content.res.Resources r28, int r29, android.content.res.Resources.Theme r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lr.h(android.content.res.Resources, int, android.content.res.Resources$Theme):lr");
    }

    public static void k(Canvas canvas, rn rnVar, g34 g34Var, float f) {
        if (rnVar != null) {
            rnVar.setAlpha((int) (f * 255.0f));
            rnVar.draw(canvas);
        } else if (g34Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = g34Var.f;
            canvas.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), g34Var.f.w());
            g34Var.f.setAlpha(f);
            g34Var.f.g(canvas);
            canvas.restore();
        }
    }

    public final void A(int i, long j, m93 m93Var) {
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) this.c).cancel();
        }
        int[] iArr = new int[1];
        this.b = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i);
        this.c = ofInt;
        ofInt.addUpdateListener(new gm(this, iArr, (byte) 27));
        ((ValueAnimator) this.c).addListener(new fi4(this, i, iArr, (byte) 1));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(m93Var);
        ((ValueAnimator) this.c).start();
    }

    public final void B(long j, int i, long j2) {
        w67 w67Var = new w67(1, i, null, 3, null, ayc.n0(j), ayc.n0(j2));
        fd7 fd7Var = (fd7) this.c;
        fd7Var.getClass();
        i(new ez2(this, fd7Var, w67Var, (byte) 18));
    }

    public final void C(String str, pg4 pg4Var) {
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
                ft7.h("cannot store more than MAX_VALUE elements");
                return;
            }
        }
        int i3 = this.b;
        int i4 = i3 << 1;
        objArr[i4] = str;
        objArr[i4 + 1] = pg4Var;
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
        for (int i4 = 0; i4 < fn0.y; i4++) {
            if (z || (bitmap = ((Bitmap[]) this.d)[i4]) == null || bitmap.isRecycled()) {
                Bitmap bitmap2 = ((Bitmap[]) this.d)[i4];
                if (bitmap2 != null) {
                    Utilities.e.b(new bn0(bitmap2, (byte) 0));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            t06[] t06VarArr = (t06[]) this.c;
            if (t06VarArr[i4] == null) {
                t06VarArr[i4] = new t06((i2 * i) << 1);
            }
        }
    }

    @Override
    public final il0 b(xg3 xg3Var, long j) {
        long j2;
        switch (this.a) {
            case 5:
                long j3 = xg3Var.d;
                long l = l(xg3Var);
                long m = xg3Var.m();
                xg3Var.a(Math.max(6, ((dt4) this.c).c), false);
                long l2 = l(xg3Var);
                long m2 = xg3Var.m();
                if (l <= j && l2 > j) {
                    return new il0(-9223372036854775807L, 0, m);
                }
                if (l2 <= j) {
                    return new il0(l2, -2, m2);
                }
                return new il0(l, -1, j3);
            default:
                long j4 = xg3Var.d;
                int min = (int) Math.min(112800L, xg3Var.c - j4);
                ye8 ye8Var = (ye8) this.d;
                ye8Var.K(min);
                xg3Var.h(ye8Var.a, 0, min, false);
                int i = ye8Var.c;
                long j5 = -1;
                long j6 = -1;
                long j7 = -9223372036854775807L;
                while (true) {
                    if (ye8Var.a() >= 188) {
                        byte[] bArr = ye8Var.a;
                        int i2 = ye8Var.b;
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
                            long a = lqf.a(ye8Var, i2, this.b);
                            if (a != j2) {
                                long b = ((udc) this.c).b(a);
                                if (b > j) {
                                    if (j7 == j2) {
                                        return new il0(b, -1, j4);
                                    }
                                    return new il0(-9223372036854775807L, 0, j4 + j6);
                                }
                                j7 = b;
                                if (100000 + j7 > j) {
                                    return new il0(-9223372036854775807L, 0, j4 + i2);
                                }
                                j6 = i2;
                            }
                            ye8Var.N(i3);
                            j5 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                if (j7 != j2) {
                    return new il0(j7, -2, j4 + j5);
                }
                return il0.d;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 5:
                return;
            default:
                byte[] bArr = ayc.b;
                ((ye8) this.d).L(bArr.length, bArr);
                return;
        }
    }

    public final void d() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            zx3.a(drawable);
            da4 da4Var = (da4) this.d;
            if (da4Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = gr.b;
                hv9.n(drawable, da4Var, drawableState);
            }
        }
    }

    public final er9 e(boolean z) {
        e16 e16Var;
        e16 e16Var2;
        if (z && (e16Var2 = (e16) this.d) != null) {
            throw e16Var2.a();
        }
        er9 j = er9.j(this.b, (Object[]) this.c, this);
        if (z && (e16Var = (e16) this.d) != null) {
            throw e16Var.a();
        }
        return j;
    }

    public f16 f() {
        return e(false);
    }

    public final void i(ny2 ny2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            id7 id7Var = (id7) it.next();
            ayc.c0(id7Var.a, new kt6(ny2Var, id7Var.b, (byte) 29));
        }
    }

    public final void j(int i, ix4 ix4Var, int i2, Object obj, long j) {
        i(new wu6(this, new w67(1, i, ix4Var, i2, obj, ayc.n0(j), -9223372036854775807L), (byte) 10));
    }

    public final long l(xg3 xg3Var) {
        long j;
        boolean a;
        int c;
        long j2 = xg3Var.c;
        w41 w41Var = (w41) this.d;
        dt4 dt4Var = (dt4) this.c;
        while (true) {
            if (xg3Var.m() < j2 - 6) {
                int i = this.b;
                long m = xg3Var.m();
                ye8 ye8Var = new ye8(17);
                xg3Var.h(ye8Var.a, 0, 2, false);
                if (ye8Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                    xg3Var.f = 0;
                    xg3Var.a((int) (m - xg3Var.d), false);
                    a = false;
                    j = 6;
                } else {
                    byte[] bArr = ye8Var.a;
                    int i2 = 0;
                    j = 6;
                    while (i2 < 15 && (c = xg3Var.c(2 + i2, 15 - i2, bArr)) != -1) {
                        i2 += c;
                    }
                    ye8Var.M(i2 + 2);
                    xg3Var.f = 0;
                    xg3Var.a((int) (m - xg3Var.d), false);
                    a = xaf.a(ye8Var, dt4Var, i, w41Var);
                }
                if (a) {
                    break;
                }
                xg3Var.a(1, false);
            } else {
                j = 6;
                break;
            }
        }
        if (xg3Var.m() >= j2 - j) {
            xg3Var.a((int) (j2 - xg3Var.m()), false);
            return dt4Var.j;
        }
        return w41Var.a;
    }

    public final Object m(int i) {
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

    public final String n() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.b + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((Object[]) this.c)[i2];
            if (obj instanceof fra) {
                fra fraVar = (fra) obj;
                boolean a = q46.a(fraVar.e(), txb.c);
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
                        sb.append(fraVar.g(i3));
                    }
                }
            } else if (obj != sye.b) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        return sb.toString();
    }

    public final boolean o() {
        ColorStateList colorStateList;
        if (((Shader) this.c) == null && (colorStateList = (ColorStateList) this.d) != null && colorStateList.isStateful()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        ac7 ac7Var = (ac7) this.d;
        ib7 ib7Var = ac7Var.j;
        ha7 ha7Var = (ha7) this.c;
        int i = this.b;
        ib7Var.getClass();
        ib7 ib7Var2 = ac7Var.j;
        if (i == -1) {
            ib7Var2.t();
            ib7Var2.t.w0(list);
        } else {
            ib7Var2.t();
            ib7Var2.t.Z(i, list);
        }
        zw8 zw8Var = new zw8();
        zw8Var.a.b(20);
        zw8Var.b();
        ib7Var2.n(ha7Var);
    }

    public final void p(rn6 rn6Var, int i, int i2, ix4 ix4Var, int i3, Object obj, long j, long j2) {
        i(new hd7(this, rn6Var, new w67(i, i2, ix4Var, i3, obj, ayc.n0(j), ayc.n0(j2)), (byte) 1));
    }

    public final void q(rn6 rn6Var, int i) {
        r(rn6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override
    public final boolean q0() {
        c18 c18Var = (c18) this.d;
        c18Var.O1(c18Var.M0(this.b, (fi7) this.c, "forward", "copy_link"));
        return false;
    }

    public final void r(rn6 rn6Var, int i, int i2, ix4 ix4Var, int i3, Object obj, long j, long j2) {
        i(new hd7(this, rn6Var, new w67(i, i2, ix4Var, i3, obj, ayc.n0(j), ayc.n0(j2)), (byte) 0));
    }

    public final void s(rn6 rn6Var, int i, int i2, ix4 ix4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        i(new nh(this, rn6Var, new w67(i, i2, ix4Var, i3, obj, ayc.n0(j), ayc.n0(j2)), iOException, z));
    }

    public final void t(rn6 rn6Var, int i, IOException iOException, boolean z) {
        s(rn6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                return n();
            default:
                return super.toString();
        }
    }

    public final void u(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = qj9.f;
        xh8 R = xh8.R(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) R.c;
        m4d.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) R.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = kfe.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                zx3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(R.D(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(zx3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            R.X();
        }
    }

    public final void v(rn6 rn6Var, int i, int i2, ix4 ix4Var, int i3, Object obj, long j, long j2, int i4) {
        i(new cp(this, rn6Var, new w67(i, i2, ix4Var, i3, obj, ayc.n0(j), ayc.n0(j2)), i4, (byte) 5));
    }

    public lr x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, v06.b(objArr.length, i));
        }
        ime.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public lr y(Set set) {
        if (j19.B(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, v06.b(objArr.length, size));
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
        A(i, 200L, m93.f);
    }

    private final void w() {
    }

    @Override
    public final void J() {
    }

    @Override
    public final void g(Throwable th) {
    }

    public lr(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 20;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public lr(uo9 uo9Var, byte b) {
        this.a = b;
        this.d = uo9Var;
    }

    public lr(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    public lr(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public lr(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public lr(ov9 ov9Var) {
        this.a = (byte) 15;
        this.c = new SparseArray();
        this.d = ov9Var;
        this.b = -1;
    }

    public lr(dt4 dt4Var, int i) {
        this.a = (byte) 5;
        this.c = dt4Var;
        this.b = i;
        this.d = new Object();
    }

    public lr(int i, udc udcVar) {
        this.a = (byte) 18;
        this.b = i;
        this.c = udcVar;
        this.d = new ye8();
    }

    public lr(int i, jrb jrbVar, b73 b73Var) {
        this.a = (byte) 16;
        this.b = i;
        this.c = jrbVar;
        this.d = b73Var;
    }

    public lr(int i) {
        this.a = (byte) 6;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public lr(byte b, boolean z) {
        this.a = b;
    }

    public lr(ix4 ix4Var, int i, String str) {
        this.a = (byte) 8;
        this.c = ix4Var;
        this.b = i;
        this.d = str;
    }

    public lr(ac7 ac7Var, ha7 ha7Var, int i) {
        this.a = (byte) 9;
        this.d = ac7Var;
        this.c = ha7Var;
        this.b = i;
    }
}
