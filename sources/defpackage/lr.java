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
public class lr implements jl0, c25, zva {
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
                int i = en0.y;
                this.c = new p06[i];
                this.d = new Bitmap[i];
                return;
        }
    }

    public static defpackage.lr h(android.content.res.Resources r28, int r29, android.content.res.Resources.Theme r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lr.h(android.content.res.Resources, int, android.content.res.Resources$Theme):lr");
    }

    public static void k(Canvas canvas, rn rnVar, e34 e34Var, float f) {
        if (rnVar != null) {
            rnVar.setAlpha((int) (f * 255.0f));
            rnVar.draw(canvas);
        } else if (e34Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = e34Var.f;
            canvas.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), e34Var.f.w());
            e34Var.f.setAlpha(f);
            e34Var.f.g(canvas);
            canvas.restore();
        }
    }

    public final void A(int i, long j, k93 k93Var) {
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
        ((ValueAnimator) this.c).addListener(new di4(this, i, iArr, (byte) 1));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(k93Var);
        ((ValueAnimator) this.c).start();
    }

    public final void B(long j, int i, long j2) {
        h67 h67Var = new h67(1, i, null, 3, null, swc.n0(j), swc.n0(j2));
        qc7 qc7Var = (qc7) this.c;
        qc7Var.getClass();
        i(new cz2(this, qc7Var, h67Var, (byte) 18));
    }

    public final void C(String str, ng4 ng4Var) {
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
                rs7.h("cannot store more than MAX_VALUE elements");
                return;
            }
        }
        int i3 = this.b;
        int i4 = i3 << 1;
        objArr[i4] = str;
        objArr[i4 + 1] = ng4Var;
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
        for (int i4 = 0; i4 < en0.y; i4++) {
            if (z || (bitmap = ((Bitmap[]) this.d)[i4]) == null || bitmap.isRecycled()) {
                Bitmap bitmap2 = ((Bitmap[]) this.d)[i4];
                if (bitmap2 != null) {
                    Utilities.e.b(new an0(bitmap2, (byte) 0));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            p06[] p06VarArr = (p06[]) this.c;
            if (p06VarArr[i4] == null) {
                p06VarArr[i4] = new p06((i2 * i) << 1);
            }
        }
    }

    @Override
    public final il0 b(vg3 vg3Var, long j) {
        long j2;
        switch (this.a) {
            case 5:
                long j3 = vg3Var.d;
                long l = l(vg3Var);
                long m = vg3Var.m();
                vg3Var.a(Math.max(6, ((bt4) this.c).c), false);
                long l2 = l(vg3Var);
                long m2 = vg3Var.m();
                if (l <= j && l2 > j) {
                    return new il0(-9223372036854775807L, 0, m);
                }
                if (l2 <= j) {
                    return new il0(l2, -2, m2);
                }
                return new il0(l, -1, j3);
            default:
                long j4 = vg3Var.d;
                int min = (int) Math.min(112800L, vg3Var.c - j4);
                yd8 yd8Var = (yd8) this.d;
                yd8Var.K(min);
                vg3Var.h(yd8Var.a, 0, min, false);
                int i = yd8Var.c;
                long j5 = -1;
                long j6 = -1;
                long j7 = -9223372036854775807L;
                while (true) {
                    if (yd8Var.a() >= 188) {
                        byte[] bArr = yd8Var.a;
                        int i2 = yd8Var.b;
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
                            long a = fpf.a(yd8Var, i2, this.b);
                            if (a != j2) {
                                long b = ((kcc) this.c).b(a);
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
                            yd8Var.N(i3);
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
                byte[] bArr = swc.b;
                ((yd8) this.d).L(bArr.length, bArr);
                return;
        }
    }

    public final void d() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            xx3.a(drawable);
            ba4 ba4Var = (ba4) this.d;
            if (ba4Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = gr.b;
                hu9.n(drawable, ba4Var, drawableState);
            }
        }
    }

    public final eq9 e(boolean z) {
        a16 a16Var;
        a16 a16Var2;
        if (z && (a16Var2 = (a16) this.d) != null) {
            throw a16Var2.a();
        }
        eq9 j = eq9.j(this.b, (Object[]) this.c, this);
        if (z && (a16Var = (a16) this.d) != null) {
            throw a16Var.a();
        }
        return j;
    }

    public b16 f() {
        return e(false);
    }

    public final void i(ly2 ly2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            tc7 tc7Var = (tc7) it.next();
            swc.c0(tc7Var.a, new ht6(ly2Var, tc7Var.b, (byte) 28));
        }
    }

    public final void j(int i, gx4 gx4Var, int i2, Object obj, long j) {
        i(new tu6(this, new h67(1, i, gx4Var, i2, obj, swc.n0(j), -9223372036854775807L), (byte) 10));
    }

    public final long l(vg3 vg3Var) {
        long j;
        boolean a;
        int c;
        long j2 = vg3Var.c;
        u41 u41Var = (u41) this.d;
        bt4 bt4Var = (bt4) this.c;
        while (true) {
            if (vg3Var.m() < j2 - 6) {
                int i = this.b;
                long m = vg3Var.m();
                yd8 yd8Var = new yd8(17);
                vg3Var.h(yd8Var.a, 0, 2, false);
                if (yd8Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                    vg3Var.f = 0;
                    vg3Var.a((int) (m - vg3Var.d), false);
                    a = false;
                    j = 6;
                } else {
                    byte[] bArr = yd8Var.a;
                    int i2 = 0;
                    j = 6;
                    while (i2 < 15 && (c = vg3Var.c(2 + i2, 15 - i2, bArr)) != -1) {
                        i2 += c;
                    }
                    yd8Var.M(i2 + 2);
                    vg3Var.f = 0;
                    vg3Var.a((int) (m - vg3Var.d), false);
                    a = t9f.a(yd8Var, bt4Var, i, u41Var);
                }
                if (a) {
                    break;
                }
                vg3Var.a(1, false);
            } else {
                j = 6;
                break;
            }
        }
        if (vg3Var.m() >= j2 - j) {
            vg3Var.a((int) (j2 - vg3Var.m()), false);
            return bt4Var.j;
        }
        return u41Var.a;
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
            if (obj instanceof fqa) {
                fqa fqaVar = (fqa) obj;
                boolean a = n46.a(fqaVar.e(), vwb.c);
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
                        sb.append(fqaVar.g(i3));
                    }
                }
            } else if (obj != jxe.b) {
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
        lb7 lb7Var = (lb7) this.d;
        ta7 ta7Var = lb7Var.j;
        s97 s97Var = (s97) this.c;
        int i = this.b;
        ta7Var.getClass();
        ta7 ta7Var2 = lb7Var.j;
        if (i == -1) {
            ta7Var2.t();
            ta7Var2.t.w0(list);
        } else {
            ta7Var2.t();
            ta7Var2.t.Z(i, list);
        }
        zv8 zv8Var = new zv8();
        zv8Var.a.b(20);
        zv8Var.b();
        ta7Var2.n(s97Var);
    }

    public final void p(on6 on6Var, int i, int i2, gx4 gx4Var, int i3, Object obj, long j, long j2) {
        i(new sc7(this, on6Var, new h67(i, i2, gx4Var, i3, obj, swc.n0(j), swc.n0(j2)), (byte) 1));
    }

    @Override
    public final boolean p0() {
        o08 o08Var = (o08) this.d;
        o08Var.O1(o08Var.M0(this.b, (qh7) this.c, "forward", "copy_link"));
        return false;
    }

    public final void q(on6 on6Var, int i) {
        r(on6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void r(on6 on6Var, int i, int i2, gx4 gx4Var, int i3, Object obj, long j, long j2) {
        i(new sc7(this, on6Var, new h67(i, i2, gx4Var, i3, obj, swc.n0(j), swc.n0(j2)), (byte) 0));
    }

    public final void s(on6 on6Var, int i, int i2, gx4 gx4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        i(new nh(this, on6Var, new h67(i, i2, gx4Var, i3, obj, swc.n0(j), swc.n0(j2)), iOException, z));
    }

    public final void t(on6 on6Var, int i, IOException iOException, boolean z) {
        s(on6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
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
        int[] iArr = qi9.f;
        xg8 R = xg8.R(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) R.c;
        b3d.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) R.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = fee.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                xx3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(R.D(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(xx3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            R.X();
        }
    }

    public final void v(on6 on6Var, int i, int i2, gx4 gx4Var, int i3, Object obj, long j, long j2, int i4) {
        i(new cp(this, on6Var, new h67(i, i2, gx4Var, i3, obj, swc.n0(j), swc.n0(j2)), i4, (byte) 5));
    }

    public lr x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, r06.b(objArr.length, i));
        }
        fle.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public lr y(Set set) {
        if (k09.B(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, r06.b(objArr.length, size));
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
        A(i, 200L, k93.f);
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

    public lr(un9 un9Var, byte b) {
        this.a = b;
        this.d = un9Var;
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

    public lr(ou9 ou9Var) {
        this.a = (byte) 15;
        this.c = new SparseArray();
        this.d = ou9Var;
        this.b = -1;
    }

    public lr(bt4 bt4Var, int i) {
        this.a = (byte) 5;
        this.c = bt4Var;
        this.b = i;
        this.d = new Object();
    }

    public lr(int i, kcc kccVar) {
        this.a = (byte) 18;
        this.b = i;
        this.c = kccVar;
        this.d = new yd8();
    }

    public lr(int i, kqb kqbVar, z63 z63Var) {
        this.a = (byte) 16;
        this.b = i;
        this.c = kqbVar;
        this.d = z63Var;
    }

    public lr(int i) {
        this.a = (byte) 6;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public lr(byte b, boolean z) {
        this.a = b;
    }

    public lr(gx4 gx4Var, int i, String str) {
        this.a = (byte) 8;
        this.c = gx4Var;
        this.b = i;
        this.d = str;
    }

    public lr(lb7 lb7Var, s97 s97Var, int i) {
        this.a = (byte) 9;
        this.d = lb7Var;
        this.c = s97Var;
        this.b = i;
    }
}
