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
public final class oy4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public oy4() {
        this.b = new lh8();
        this.c = new lh8();
        this.d = new lh8();
        this.e = new lh8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.p68 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy4.a(long, p68):void");
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((a64) this.d) != null) {
                a64 a64Var = (a64) this.f;
                a64 a64Var2 = a64Var;
                if (a64Var == null) {
                    Object obj = new Object();
                    this.f = obj;
                    a64Var2 = obj;
                }
                a64Var2.c = null;
                a64Var2.b = false;
                a64Var2.d = null;
                a64Var2.a = false;
                WeakHashMap weakHashMap = jrc.a;
                ColorStateList c = brc.c(view);
                if (c != null) {
                    a64Var2.b = true;
                    a64Var2.c = c;
                }
                PorterDuff.Mode d = brc.d(view);
                if (d != null) {
                    a64Var2.a = true;
                    a64Var2.d = d;
                }
                if (a64Var2.b || a64Var2.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = fq.b;
                    mm9.n(background, a64Var2, drawableState);
                    return;
                }
            }
            a64 a64Var3 = (a64) this.e;
            if (a64Var3 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = fq.b;
                mm9.n(background, a64Var3, drawableState2);
                return;
            }
            a64 a64Var4 = (a64) this.d;
            if (a64Var4 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = fq.b;
                mm9.n(background, a64Var4, drawableState3);
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        lh8 lh8Var = (lh8) this.b;
        if (lh8Var.f == null) {
            lh8Var.a();
        }
        float[] fArr = lh8Var.f;
        lh8 lh8Var2 = (lh8) this.c;
        if (lh8Var2.f == null) {
            lh8Var2.a();
        }
        float[] fArr2 = lh8Var2.f;
        lh8 lh8Var3 = (lh8) this.d;
        if (lh8Var3.f == null) {
            lh8Var3.a();
        }
        float[] fArr3 = lh8Var3.f;
        lh8 lh8Var4 = (lh8) this.e;
        if (lh8Var4.f == null) {
            lh8Var4.a();
        }
        float[] fArr4 = lh8Var4.f;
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
            oj9 oj9Var = (oj9) priorityQueue.poll();
            String str = gmc.a;
            int i2 = 0;
            while (true) {
                arrayList = oj9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((pj9) this.b).v(oj9Var.b, (p68) arrayList.get(i2));
                ((ArrayDeque) this.c).push((p68) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            oj9 oj9Var2 = (oj9) this.f;
            if (oj9Var2 != null && oj9Var2.b == oj9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(oj9Var);
        }
    }

    public final dnc e(je4 je4Var) {
        jp3 b = ((l67) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        ix4[] ix4VarArr = (ix4[]) b.b;
        ix4[] l = l(ix4VarArr);
        ix4[] ix4VarArr2 = (ix4[]) b.c;
        ix4[] l2 = l(ix4VarArr2);
        v23 v23Var = ix4.k;
        Arrays.sort(l, v23Var);
        Arrays.sort(l2, v23Var);
        int length = ix4VarArr.length + ix4VarArr2.length;
        this.f = je4Var;
        jy4 jy4Var = (jy4) this.e;
        if (jy4Var != null && Arrays.equals(l, jy4Var.a) && Arrays.equals(l2, ((jy4) this.e).b) && hashMap.equals(((jy4) this.e).c) && ((iy4) this.c).equals(((jy4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        a64 a64Var = (a64) this.e;
        if (a64Var != null) {
            return (ColorStateList) a64Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        a64 a64Var = (a64) this.e;
        if (a64Var != null) {
            return (PorterDuff.Mode) a64Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = va9.z;
        ym9 v = ym9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        View view2 = (View) this.b;
        jrc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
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
                brc.f(view, v.m(1));
            }
            if (typedArray.hasValue(2)) {
                brc.g(view, zt3.b(typedArray.getInt(2, -1), null));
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

    public final dnc k(ix4[] ix4VarArr, ix4[] ix4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (ix4 ix4Var : ix4VarArr) {
            hashMap2.put(Integer.valueOf(ix4Var.b), (String) hashMap.get(Integer.valueOf(ix4Var.b)));
        }
        for (ix4 ix4Var2 : ix4VarArr2) {
            hashMap2.put(Integer.valueOf(ix4Var2.b), (String) hashMap.get(Integer.valueOf(ix4Var2.b)));
        }
        this.a++;
        jy4 b = jy4.b(ix4VarArr, ix4VarArr2, hashMap2, (String) this.d, (iy4) this.c, (jy4) this.e);
        this.e = b;
        ?? obj = new Object();
        obj.c = b;
        obj.a = z;
        obj.b = i;
        return obj;
    }

    public final ix4[] l(ix4[] ix4VarArr) {
        ix4[] ix4VarArr2 = (ix4[]) ix4VarArr.clone();
        if (((jy4) this.e) != null) {
            for (int i = 0; i < ix4VarArr2.length; i++) {
                ix4 ix4Var = ix4VarArr2[i];
                ix4 c = ((jy4) this.e).c(ix4Var.a, ix4Var.c);
                if (c != null && c.c(ix4VarArr2[i])) {
                    ix4VarArr2[i] = c;
                }
            }
        }
        return ix4VarArr2;
    }

    public final void m(Runnable runnable) {
        rqb rqbVar = (rqb) this.b;
        if (!rqbVar.a.getLooper().getThread().isAlive()) {
            return;
        }
        rqbVar.e(runnable);
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            a64 a64Var = (a64) this.d;
            a64 a64Var2 = a64Var;
            if (a64Var == null) {
                Object obj = new Object();
                this.d = obj;
                a64Var2 = obj;
            }
            a64Var2.c = colorStateList;
            a64Var2.b = true;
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
        a7f.p(z);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        a64 a64Var = (a64) this.e;
        a64 a64Var2 = a64Var;
        if (a64Var == null) {
            Object obj = new Object();
            this.e = obj;
            a64Var2 = obj;
        }
        a64Var2.c = colorStateList;
        a64Var2.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        a64 a64Var = (a64) this.e;
        a64 a64Var2 = a64Var;
        if (a64Var == null) {
            Object obj = new Object();
            this.e = obj;
            a64Var2 = obj;
        }
        a64Var2.d = mode;
        a64Var2.a = true;
        b();
    }

    public final boolean r() {
        if (((lh8) this.b).b() && ((lh8) this.c).b() && ((lh8) this.d).b() && ((lh8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final defpackage.dnc s(int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy4.s(int):dnc");
    }

    public final void t(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (!obj2.equals(obj)) {
            o94 o94Var = ((f94) this.d).b;
            ((Integer) obj2).getClass();
            int intValue = ((Integer) obj).intValue();
            o94Var.y1();
            o94Var.l.h.b(40, intValue, 0).b();
            o94Var.m.e(21, new te(intValue, (byte) 4));
        }
    }

    public oy4(l67 l67Var, iy4 iy4Var, String str) {
        this.b = l67Var;
        this.c = iy4Var;
        this.d = str;
    }

    public oy4(pj9 pj9Var) {
        this.b = pj9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public oy4(Object obj, Looper looper, Looper looper2, pqb pqbVar, f94 f94Var) {
        this.b = pqbVar.a(looper, null);
        this.c = pqbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = f94Var;
    }

    public oy4(int[] iArr, tbc[] tbcVarArr, int[] iArr2, int[][][] iArr3, tbc tbcVar) {
        this.b = iArr;
        this.c = tbcVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = tbcVar;
        this.a = iArr.length;
    }

    public oy4(View view) {
        this.a = -1;
        this.b = view;
        this.c = fq.a();
    }
}
