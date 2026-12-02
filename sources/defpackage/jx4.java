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
public final class jx4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public jx4() {
        this.b = new zd8();
        this.c = new zd8();
        this.d = new zd8();
        this.e = new zd8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.d38 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jx4.a(long, d38):void");
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((f54) this.d) != null) {
                f54 f54Var = (f54) this.f;
                f54 f54Var2 = f54Var;
                if (f54Var == null) {
                    Object obj = new Object();
                    this.f = obj;
                    f54Var2 = obj;
                }
                f54Var2.c = null;
                f54Var2.b = false;
                f54Var2.d = null;
                f54Var2.a = false;
                WeakHashMap weakHashMap = knc.a;
                ColorStateList c = cnc.c(view);
                if (c != null) {
                    f54Var2.b = true;
                    f54Var2.c = c;
                }
                PorterDuff.Mode d = cnc.d(view);
                if (d != null) {
                    f54Var2.a = true;
                    f54Var2.d = d;
                }
                if (f54Var2.b || f54Var2.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = rp.b;
                    gj9.n(background, f54Var2, drawableState);
                    return;
                }
            }
            f54 f54Var3 = (f54) this.e;
            if (f54Var3 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = rp.b;
                gj9.n(background, f54Var3, drawableState2);
                return;
            }
            f54 f54Var4 = (f54) this.d;
            if (f54Var4 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = rp.b;
                gj9.n(background, f54Var4, drawableState3);
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        zd8 zd8Var = (zd8) this.b;
        if (zd8Var.f == null) {
            zd8Var.a();
        }
        float[] fArr = zd8Var.f;
        zd8 zd8Var2 = (zd8) this.c;
        if (zd8Var2.f == null) {
            zd8Var2.a();
        }
        float[] fArr2 = zd8Var2.f;
        zd8 zd8Var3 = (zd8) this.d;
        if (zd8Var3.f == null) {
            zd8Var3.a();
        }
        float[] fArr3 = zd8Var3.f;
        zd8 zd8Var4 = (zd8) this.e;
        if (zd8Var4.f == null) {
            zd8Var4.a();
        }
        float[] fArr4 = zd8Var4.f;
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
            cg9 cg9Var = (cg9) priorityQueue.poll();
            String str = hic.a;
            int i2 = 0;
            while (true) {
                arrayList = cg9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((dg9) this.b).q(cg9Var.b, (d38) arrayList.get(i2));
                ((ArrayDeque) this.c).push((d38) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            cg9 cg9Var2 = (cg9) this.f;
            if (cg9Var2 != null && cg9Var2.b == cg9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(cg9Var);
        }
    }

    public final djc e(ed4 ed4Var) {
        no3 b = ((h47) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        ew4[] ew4VarArr = (ew4[]) b.b;
        ew4[] l = l(ew4VarArr);
        ew4[] ew4VarArr2 = (ew4[]) b.c;
        ew4[] l2 = l(ew4VarArr2);
        b23 b23Var = ew4.k;
        Arrays.sort(l, b23Var);
        Arrays.sort(l2, b23Var);
        int length = ew4VarArr.length + ew4VarArr2.length;
        this.f = ed4Var;
        ex4 ex4Var = (ex4) this.e;
        if (ex4Var != null && Arrays.equals(l, ex4Var.a) && Arrays.equals(l2, ((ex4) this.e).b) && hashMap.equals(((ex4) this.e).c) && ((dx4) this.c).equals(((ex4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        f54 f54Var = (f54) this.e;
        if (f54Var != null) {
            return (ColorStateList) f54Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        f54 f54Var = (f54) this.e;
        if (f54Var != null) {
            return (PorterDuff.Mode) f54Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = g79.z;
        ys9 v = ys9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        View view2 = (View) this.b;
        knc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                rp rpVar = (rp) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (rpVar) {
                    i2 = rpVar.a.i(context2, i3);
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                cnc.f(view, v.n(1));
            }
            if (typedArray.hasValue(2)) {
                cnc.g(view, dt3.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            v.y();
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
        rp rpVar = (rp) this.c;
        if (rpVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (rpVar) {
                colorStateList = rpVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final djc k(ew4[] ew4VarArr, ew4[] ew4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (ew4 ew4Var : ew4VarArr) {
            hashMap2.put(Integer.valueOf(ew4Var.b), (String) hashMap.get(Integer.valueOf(ew4Var.b)));
        }
        for (ew4 ew4Var2 : ew4VarArr2) {
            hashMap2.put(Integer.valueOf(ew4Var2.b), (String) hashMap.get(Integer.valueOf(ew4Var2.b)));
        }
        this.a++;
        ex4 b = ex4.b(ew4VarArr, ew4VarArr2, hashMap2, (String) this.d, (dx4) this.c, (ex4) this.e);
        this.e = b;
        ?? obj = new Object();
        obj.c = b;
        obj.a = z;
        obj.b = i;
        return obj;
    }

    public final ew4[] l(ew4[] ew4VarArr) {
        ew4[] ew4VarArr2 = (ew4[]) ew4VarArr.clone();
        if (((ex4) this.e) != null) {
            for (int i = 0; i < ew4VarArr2.length; i++) {
                ew4 ew4Var = ew4VarArr2[i];
                ew4 c = ((ex4) this.e).c(ew4Var.a, ew4Var.c);
                if (c != null && c.c(ew4VarArr2[i])) {
                    ew4VarArr2[i] = c;
                }
            }
        }
        return ew4VarArr2;
    }

    public final void m(Runnable runnable) {
        tmb tmbVar = (tmb) this.b;
        if (!tmbVar.a.getLooper().getThread().isAlive()) {
            return;
        }
        tmbVar.e(runnable);
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            f54 f54Var = (f54) this.d;
            f54 f54Var2 = f54Var;
            if (f54Var == null) {
                Object obj = new Object();
                this.d = obj;
                f54Var2 = obj;
            }
            f54Var2.c = colorStateList;
            f54Var2.b = true;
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
        w2f.p(z);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        f54 f54Var = (f54) this.e;
        f54 f54Var2 = f54Var;
        if (f54Var == null) {
            Object obj = new Object();
            this.e = obj;
            f54Var2 = obj;
        }
        f54Var2.c = colorStateList;
        f54Var2.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        f54 f54Var = (f54) this.e;
        f54 f54Var2 = f54Var;
        if (f54Var == null) {
            Object obj = new Object();
            this.e = obj;
            f54Var2 = obj;
        }
        f54Var2.d = mode;
        f54Var2.a = true;
        b();
    }

    public final boolean r() {
        if (((zd8) this.b).b() && ((zd8) this.c).b() && ((zd8) this.d).b() && ((zd8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final defpackage.djc s(int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jx4.s(int):djc");
    }

    public final void t(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (!obj2.equals(obj)) {
            t84 t84Var = ((k84) this.d).b;
            ((Integer) obj2).getClass();
            int intValue = ((Integer) obj).intValue();
            t84Var.y1();
            t84Var.l.h.b(40, intValue, 0).b();
            t84Var.m.e(21, new fe(intValue, (byte) 4));
        }
    }

    public jx4(h47 h47Var, dx4 dx4Var, String str) {
        this.b = h47Var;
        this.c = dx4Var;
        this.d = str;
    }

    public jx4(dg9 dg9Var) {
        this.b = dg9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public jx4(Object obj, Looper looper, Looper looper2, rmb rmbVar, k84 k84Var) {
        this.b = rmbVar.a(looper, null);
        this.c = rmbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = k84Var;
    }

    public jx4(int[] iArr, s7c[] s7cVarArr, int[] iArr2, int[][][] iArr3, s7c s7cVar) {
        this.b = iArr;
        this.c = s7cVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = s7cVar;
        this.a = iArr.length;
    }

    public jx4(View view) {
        this.a = -1;
        this.b = view;
        this.c = rp.a();
    }
}
