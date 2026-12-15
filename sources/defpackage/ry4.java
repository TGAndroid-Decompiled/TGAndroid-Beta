package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.WeakHashMap;
public final class ry4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ry4() {
        this.b = new ph8();
        this.c = new ph8();
        this.d = new ph8();
        this.e = new ph8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.t68 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ry4.a(long, t68):void");
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((d64) this.d) != null) {
                d64 d64Var = (d64) this.f;
                d64 d64Var2 = d64Var;
                if (d64Var == null) {
                    Object obj = new Object();
                    this.f = obj;
                    d64Var2 = obj;
                }
                d64Var2.c = null;
                d64Var2.b = false;
                d64Var2.d = null;
                d64Var2.a = false;
                WeakHashMap weakHashMap = trc.a;
                ColorStateList c = lrc.c(view);
                if (c != null) {
                    d64Var2.b = true;
                    d64Var2.c = c;
                }
                PorterDuff.Mode d = lrc.d(view);
                if (d != null) {
                    d64Var2.a = true;
                    d64Var2.d = d;
                }
                if (d64Var2.b || d64Var2.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = fq.b;
                    qm9.n(background, d64Var2, drawableState);
                    return;
                }
            }
            d64 d64Var3 = (d64) this.e;
            if (d64Var3 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = fq.b;
                qm9.n(background, d64Var3, drawableState2);
                return;
            }
            d64 d64Var4 = (d64) this.d;
            if (d64Var4 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = fq.b;
                qm9.n(background, d64Var4, drawableState3);
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        ph8 ph8Var = (ph8) this.b;
        if (ph8Var.f == null) {
            ph8Var.a();
        }
        float[] fArr = ph8Var.f;
        ph8 ph8Var2 = (ph8) this.c;
        if (ph8Var2.f == null) {
            ph8Var2.a();
        }
        float[] fArr2 = ph8Var2.f;
        ph8 ph8Var3 = (ph8) this.d;
        if (ph8Var3.f == null) {
            ph8Var3.a();
        }
        float[] fArr3 = ph8Var3.f;
        ph8 ph8Var4 = (ph8) this.e;
        if (ph8Var4.f == null) {
            ph8Var4.a();
        }
        float[] fArr4 = ph8Var4.f;
        for (int i = 0; i < 200; i++) {
            byteBuffer.put((byte) (fArr2[i] * 255.0f));
            byteBuffer.put((byte) (fArr3[i] * 255.0f));
            byteBuffer.put((byte) (fArr4[i] * 255.0f));
            byteBuffer.put((byte) (fArr[i] * 255.0f));
        }
        byteBuffer.position(0);
    }

    public final void d(int i) {
        ArrayList arrayList;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        while (priorityQueue.size() > i) {
            sj9 sj9Var = (sj9) priorityQueue.poll();
            String str = pmc.a;
            int i2 = 0;
            while (true) {
                arrayList = sj9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((tj9) this.b).u(sj9Var.b, (t68) arrayList.get(i2));
                ((ArrayDeque) this.c).push((t68) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            sj9 sj9Var2 = (sj9) this.f;
            if (sj9Var2 != null && sj9Var2.b == sj9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(sj9Var);
        }
    }

    public final mnc e(me4 me4Var) {
        lp3 b = ((p67) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        lx4[] lx4VarArr = (lx4[]) b.b;
        lx4[] l = l(lx4VarArr);
        lx4[] lx4VarArr2 = (lx4[]) b.c;
        lx4[] l2 = l(lx4VarArr2);
        v23 v23Var = lx4.k;
        Arrays.sort(l, v23Var);
        Arrays.sort(l2, v23Var);
        int length = lx4VarArr.length + lx4VarArr2.length;
        this.f = me4Var;
        my4 my4Var = (my4) this.e;
        if (my4Var != null && Arrays.equals(l, my4Var.a) && Arrays.equals(l2, ((my4) this.e).b) && hashMap.equals(((my4) this.e).c) && ((ly4) this.c).equals(((my4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        d64 d64Var = (d64) this.e;
        if (d64Var != null) {
            return (ColorStateList) d64Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        d64 d64Var = (d64) this.e;
        if (d64Var != null) {
            return (PorterDuff.Mode) d64Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = za9.z;
        cn9 v = cn9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        View view2 = (View) this.b;
        trc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                fq fqVar = (fq) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (fqVar) {
                    i2 = fqVar.a.i(context2, i3);
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                lrc.f(view, v.m(1));
            }
            if (typedArray.hasValue(2)) {
                lrc.g(view, cu3.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            v.z();
        }
    }

    public final void i() {
        this.a = -1;
        n(null);
        b();
    }

    public final void j(int i) {
        ColorStateList colorStateList;
        this.a = i;
        fq fqVar = (fq) this.c;
        if (fqVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (fqVar) {
                colorStateList = fqVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final mnc k(lx4[] lx4VarArr, lx4[] lx4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (lx4 lx4Var : lx4VarArr) {
            hashMap2.put(Integer.valueOf(lx4Var.b), (String) hashMap.get(Integer.valueOf(lx4Var.b)));
        }
        for (lx4 lx4Var2 : lx4VarArr2) {
            hashMap2.put(Integer.valueOf(lx4Var2.b), (String) hashMap.get(Integer.valueOf(lx4Var2.b)));
        }
        this.a++;
        my4 b = my4.b(lx4VarArr, lx4VarArr2, hashMap2, (String) this.d, (ly4) this.c, (my4) this.e);
        this.e = b;
        ?? obj = new Object();
        obj.c = b;
        obj.a = z;
        obj.b = i;
        return obj;
    }

    public final lx4[] l(lx4[] lx4VarArr) {
        lx4[] lx4VarArr2 = (lx4[]) lx4VarArr.clone();
        if (((my4) this.e) != null) {
            for (int i = 0; i < lx4VarArr2.length; i++) {
                lx4 lx4Var = lx4VarArr2[i];
                lx4 c = ((my4) this.e).c(lx4Var.a, lx4Var.c);
                if (c != null && c.c(lx4VarArr2[i])) {
                    lx4VarArr2[i] = c;
                }
            }
        }
        return lx4VarArr2;
    }

    public final void m(Runnable runnable) {
        crb crbVar = (crb) this.b;
        if (!crbVar.a.getLooper().getThread().isAlive()) {
            return;
        }
        crbVar.e(runnable);
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            d64 d64Var = (d64) this.d;
            d64 d64Var2 = d64Var;
            if (d64Var == null) {
                Object obj = new Object();
                this.d = obj;
                d64Var2 = obj;
            }
            d64Var2.c = colorStateList;
            d64Var2.b = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void o(int i) {
        boolean z;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        m7f.p(z);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        d64 d64Var = (d64) this.e;
        d64 d64Var2 = d64Var;
        if (d64Var == null) {
            Object obj = new Object();
            this.e = obj;
            d64Var2 = obj;
        }
        d64Var2.c = colorStateList;
        d64Var2.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        d64 d64Var = (d64) this.e;
        d64 d64Var2 = d64Var;
        if (d64Var == null) {
            Object obj = new Object();
            this.e = obj;
            d64Var2 = obj;
        }
        d64Var2.d = mode;
        d64Var2.a = true;
        b();
    }

    public final boolean r() {
        if (((ph8) this.b).b() && ((ph8) this.c).b() && ((ph8) this.d).b() && ((ph8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final defpackage.mnc s(int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ry4.s(int):mnc");
    }

    public final void t(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (!obj2.equals(obj)) {
            r94 r94Var = ((i94) this.d).b;
            ((Integer) obj2).getClass();
            int intValue = ((Integer) obj).intValue();
            r94Var.y1();
            r94Var.l.h.b(40, intValue, 0).b();
            r94Var.m.e(21, new te(intValue, (byte) 4));
        }
    }

    public ry4(p67 p67Var, ly4 ly4Var, String str) {
        this.b = p67Var;
        this.c = ly4Var;
        this.d = str;
    }

    public ry4(tj9 tj9Var) {
        this.b = tj9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public ry4(Object obj, Looper looper, Looper looper2, arb arbVar, i94 i94Var) {
        this.b = arbVar.a(looper, null);
        this.c = arbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = i94Var;
    }

    public ry4(int[] iArr, ccc[] cccVarArr, int[] iArr2, int[][][] iArr3, ccc cccVar) {
        this.b = iArr;
        this.c = cccVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = cccVar;
        this.a = iArr.length;
    }

    public ry4(View view) {
        this.a = -1;
        this.b = view;
        this.c = fq.a();
    }
}
