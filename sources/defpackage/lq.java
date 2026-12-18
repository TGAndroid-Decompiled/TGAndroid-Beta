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
public class lq implements jk0, z05, jva {
    public final byte a;
    public int b;
    public Object c;
    public Object d;

    public lq(byte b) {
        this.a = b;
        switch (b) {
            case 19:
                this.c = new Object[8];
                this.b = 0;
                return;
            default:
                int i = em0.y;
                this.c = new mz5[i];
                this.d = new Bitmap[i];
                return;
        }
    }

    public static defpackage.lq h(android.content.res.Resources r28, int r29, android.content.res.Resources.Theme r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lq.h(android.content.res.Resources, int, android.content.res.Resources$Theme):lq");
    }

    public static void k(Canvas canvas, rm rmVar, y14 y14Var, float f) {
        if (rmVar != null) {
            rmVar.setAlpha((int) (f * 255.0f));
            rmVar.draw(canvas);
        } else if (y14Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = y14Var.f;
            canvas.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), y14Var.f.w());
            y14Var.f.setAlpha(f);
            y14Var.f.g(canvas);
            canvas.restore();
        }
    }

    public final void A(int i, long j, i83 i83Var) {
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) this.c).cancel();
        }
        int[] iArr = new int[1];
        this.b = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i);
        this.c = ofInt;
        ofInt.addUpdateListener(new gl(this, iArr, (byte) 27));
        ((ValueAnimator) this.c).addListener(new bh4(this, i, iArr, (byte) 1));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(i83Var);
        ((ValueAnimator) this.c).start();
    }

    public final void B(long j, int i, long j2) {
        k57 k57Var = new k57(1, i, null, 3, null, ovc.n0(j), ovc.n0(j2));
        sb7 sb7Var = (sb7) this.c;
        sb7Var.getClass();
        i(new by2(this, sb7Var, k57Var, (byte) 18));
    }

    public final void C(String str, lf4 lf4Var) {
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
                tr7.i("cannot store more than MAX_VALUE elements");
                return;
            }
        }
        int i3 = this.b;
        int i4 = i3 << 1;
        objArr[i4] = str;
        objArr[i4 + 1] = lf4Var;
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
        for (int i4 = 0; i4 < em0.y; i4++) {
            if (z || (bitmap = ((Bitmap[]) this.d)[i4]) == null || bitmap.isRecycled()) {
                Bitmap bitmap2 = ((Bitmap[]) this.d)[i4];
                if (bitmap2 != null) {
                    Utilities.e.b(new am0(bitmap2, (byte) 0));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            mz5[] mz5VarArr = (mz5[]) this.c;
            if (mz5VarArr[i4] == null) {
                mz5VarArr[i4] = new mz5((i2 * i) << 1);
            }
        }
    }

    public final void b() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            sw3.a(drawable);
            w84 w84Var = (w84) this.d;
            if (w84Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = gq.b;
                qt9.n(drawable, w84Var, drawableState);
            }
        }
    }

    @Override
    public final ik0 c(tf3 tf3Var, long j) {
        long j2;
        switch (this.a) {
            case 5:
                long j3 = tf3Var.d;
                long l = l(tf3Var);
                long m = tf3Var.m();
                tf3Var.a(Math.max(6, ((wr4) this.c).c), false);
                long l2 = l(tf3Var);
                long m2 = tf3Var.m();
                if (l <= j && l2 > j) {
                    return new ik0(-9223372036854775807L, 0, m);
                }
                if (l2 <= j) {
                    return new ik0(l2, -2, m2);
                }
                return new ik0(l, -1, j3);
            default:
                long j4 = tf3Var.d;
                int min = (int) Math.min(112800L, tf3Var.c - j4);
                jd8 jd8Var = (jd8) this.d;
                jd8Var.K(min);
                tf3Var.l(jd8Var.a, 0, min, false);
                int i = jd8Var.c;
                long j5 = -1;
                long j6 = -1;
                long j7 = -9223372036854775807L;
                while (true) {
                    if (jd8Var.a() >= 188) {
                        byte[] bArr = jd8Var.a;
                        int i2 = jd8Var.b;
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
                            long a = ynf.a(jd8Var, i2, this.b);
                            if (a != j2) {
                                long b = ((pbc) this.c).b(a);
                                if (b > j) {
                                    if (j7 == j2) {
                                        return new ik0(b, -1, j4);
                                    }
                                    return new ik0(-9223372036854775807L, 0, j4 + j6);
                                }
                                j7 = b;
                                if (100000 + j7 > j) {
                                    return new ik0(-9223372036854775807L, 0, j4 + i2);
                                }
                                j6 = i2;
                            }
                            jd8Var.N(i3);
                            j5 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                if (j7 != j2) {
                    return new ik0(j7, -2, j4 + j5);
                }
                return ik0.d;
        }
    }

    public final mp9 d(boolean z) {
        xz5 xz5Var;
        xz5 xz5Var2;
        if (z && (xz5Var2 = (xz5) this.d) != null) {
            throw xz5Var2.a();
        }
        mp9 j = mp9.j(this.b, (Object[]) this.c, this);
        if (z && (xz5Var = (xz5) this.d) != null) {
            throw xz5Var.a();
        }
        return j;
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 5:
                return;
            default:
                byte[] bArr = ovc.b;
                ((jd8) this.d).L(bArr.length, bArr);
                return;
        }
    }

    public yz5 f() {
        return d(false);
    }

    public final void i(kx2 kx2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            vb7 vb7Var = (vb7) it.next();
            ovc.c0(vb7Var.a, new ps6(kx2Var, vb7Var.b, (byte) 27));
        }
    }

    public final void j(int i, ew4 ew4Var, int i2, Object obj, long j) {
        i(new mt6(this, new k57(1, i, ew4Var, i2, obj, ovc.n0(j), -9223372036854775807L), (byte) 9));
    }

    public final long l(tf3 tf3Var) {
        long j;
        boolean a;
        int c;
        long j2 = tf3Var.c;
        w31 w31Var = (w31) this.d;
        wr4 wr4Var = (wr4) this.c;
        while (true) {
            if (tf3Var.m() < j2 - 6) {
                int i = this.b;
                long m = tf3Var.m();
                jd8 jd8Var = new jd8(17);
                tf3Var.l(jd8Var.a, 0, 2, false);
                if (jd8Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                    tf3Var.f = 0;
                    tf3Var.a((int) (m - tf3Var.d), false);
                    a = false;
                    j = 6;
                } else {
                    byte[] bArr = jd8Var.a;
                    int i2 = 0;
                    j = 6;
                    while (i2 < 15 && (c = tf3Var.c(2 + i2, 15 - i2, bArr)) != -1) {
                        i2 += c;
                    }
                    jd8Var.M(i2 + 2);
                    tf3Var.f = 0;
                    tf3Var.a((int) (m - tf3Var.d), false);
                    a = k8f.a(jd8Var, wr4Var, i, w31Var);
                }
                if (a) {
                    break;
                }
                tf3Var.a(1, false);
            } else {
                j = 6;
                break;
            }
        }
        if (tf3Var.m() >= j2 - j) {
            tf3Var.a((int) (j2 - tf3Var.m()), false);
            return wr4Var.j;
        }
        return w31Var.a;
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
            if (obj instanceof opa) {
                opa opaVar = (opa) obj;
                boolean a = j36.a(opaVar.e(), svb.c);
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
                        sb.append(opaVar.g(i3));
                    }
                }
            } else if (obj != ewe.b) {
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
        na7 na7Var = (na7) this.d;
        w97 w97Var = na7Var.j;
        v87 v87Var = (v87) this.c;
        int i = this.b;
        w97Var.getClass();
        w97 w97Var2 = na7Var.j;
        if (i == -1) {
            w97Var2.t();
            w97Var2.t.w0(list);
        } else {
            w97Var2.t();
            w97Var2.t.Z(i, list);
        }
        mv8 mv8Var = new mv8();
        mv8Var.a.b(20);
        mv8Var.b();
        w97Var2.n(v87Var);
    }

    public final void p(im6 im6Var, int i, int i2, ew4 ew4Var, int i3, Object obj, long j, long j2) {
        i(new ub7(this, im6Var, new k57(i, i2, ew4Var, i3, obj, ovc.n0(j), ovc.n0(j2)), (byte) 1));
    }

    public final void q(im6 im6Var, int i) {
        r(im6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void r(im6 im6Var, int i, int i2, ew4 ew4Var, int i3, Object obj, long j, long j2) {
        i(new ub7(this, im6Var, new k57(i, i2, ew4Var, i3, obj, ovc.n0(j), ovc.n0(j2)), (byte) 0));
    }

    @Override
    public final boolean r0() {
        pz7 pz7Var = (pz7) this.d;
        pz7Var.P1(pz7Var.N0(this.b, (ug7) this.c, "forward", "copy_link"));
        return false;
    }

    public final void s(im6 im6Var, int i, int i2, ew4 ew4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        i(new ng(this, im6Var, new k57(i, i2, ew4Var, i3, obj, ovc.n0(j), ovc.n0(j2)), iOException, z));
    }

    public final void t(im6 im6Var, int i, IOException iOException, boolean z) {
        s(im6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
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
        int[] iArr = wh9.f;
        e29 T = e29.T(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) T.c;
        c2d.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) T.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = tce.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                sw3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(T.D(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(sw3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            T.X();
        }
    }

    public final void v(im6 im6Var, int i, int i2, ew4 ew4Var, int i3, Object obj, long j, long j2, int i4) {
        i(new bo(this, im6Var, new k57(i, i2, ew4Var, i3, obj, ovc.n0(j), ovc.n0(j2)), i4, (byte) 5));
    }

    public lq x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, oz5.b(objArr.length, i));
        }
        sje.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public lq y(Set set) {
        if (wz8.B(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, oz5.b(objArr.length, size));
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
        A(i, 200L, i83.f);
    }

    private final void w() {
    }

    @Override
    public final void L() {
    }

    @Override
    public final void g(Throwable th) {
    }

    public lq(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 20;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public lq(bn9 bn9Var, byte b) {
        this.a = b;
        this.d = bn9Var;
    }

    public lq(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    public lq(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public lq(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public lq(xt9 xt9Var) {
        this.a = (byte) 15;
        this.c = new SparseArray();
        this.d = xt9Var;
        this.b = -1;
    }

    public lq(wr4 wr4Var, int i) {
        this.a = (byte) 5;
        this.c = wr4Var;
        this.b = i;
        this.d = new Object();
    }

    public lq(int i, pbc pbcVar) {
        this.a = (byte) 18;
        this.b = i;
        this.c = pbcVar;
        this.d = new jd8();
    }

    public lq(int i, hpb hpbVar, re3 re3Var) {
        this.a = (byte) 16;
        this.b = i;
        this.c = hpbVar;
        this.d = re3Var;
    }

    public lq(int i) {
        this.a = (byte) 6;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public lq(byte b, boolean z) {
        this.a = b;
    }

    public lq(ew4 ew4Var, int i, String str) {
        this.a = (byte) 8;
        this.c = ew4Var;
        this.b = i;
        this.d = str;
    }

    public lq(na7 na7Var, v87 v87Var, int i) {
        this.a = (byte) 9;
        this.d = na7Var;
        this.c = v87Var;
        this.b = i;
    }
}
