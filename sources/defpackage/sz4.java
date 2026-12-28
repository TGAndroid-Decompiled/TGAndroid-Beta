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
public final class sz4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public sz4() {
        this.b = new gh8();
        this.c = new gh8();
        this.d = new gh8();
        this.e = new gh8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.z68 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sz4.a(long, z68):void");
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((h64) this.d) != null) {
                h64 h64Var = (h64) this.f;
                if (h64Var == null) {
                    h64Var = new h64();
                    this.f = h64Var;
                }
                h64Var.d = null;
                h64Var.c = false;
                h64Var.e = null;
                h64Var.b = false;
                WeakHashMap weakHashMap = fef.a;
                ColorStateList c = xdf.c(view);
                if (c != null) {
                    h64Var.c = true;
                    h64Var.d = c;
                }
                PorterDuff.Mode d = xdf.d(view);
                if (d != null) {
                    h64Var.b = true;
                    h64Var.e = d;
                }
                if (h64Var.c || h64Var.b) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = rq.b;
                    wl9.n(background, h64Var, drawableState);
                    return;
                }
            }
            h64 h64Var2 = (h64) this.e;
            if (h64Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = rq.b;
                wl9.n(background, h64Var2, drawableState2);
                return;
            }
            h64 h64Var3 = (h64) this.d;
            if (h64Var3 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = rq.b;
                wl9.n(background, h64Var3, drawableState3);
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        gh8 gh8Var = (gh8) this.b;
        if (gh8Var.f == null) {
            gh8Var.a();
        }
        float[] fArr = gh8Var.f;
        gh8 gh8Var2 = (gh8) this.c;
        if (gh8Var2.f == null) {
            gh8Var2.a();
        }
        float[] fArr2 = gh8Var2.f;
        gh8 gh8Var3 = (gh8) this.d;
        if (gh8Var3.f == null) {
            gh8Var3.a();
        }
        float[] fArr3 = gh8Var3.f;
        gh8 gh8Var4 = (gh8) this.e;
        if (gh8Var4.f == null) {
            gh8Var4.a();
        }
        float[] fArr4 = gh8Var4.f;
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
            yi9 yi9Var = (yi9) priorityQueue.poll();
            String str = t7f.a;
            int i2 = 0;
            while (true) {
                arrayList = yi9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((zi9) this.b).s(yi9Var.b, (z68) arrayList.get(i2));
                ((ArrayDeque) this.c).push((z68) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            yi9 yi9Var2 = (yi9) this.f;
            if (yi9Var2 != null && yi9Var2.b == yi9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(yi9Var);
        }
    }

    public final q8f e(df4 df4Var) {
        bl2 b = ((p67) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        oy4[] oy4VarArr = (oy4[]) b.b;
        oy4[] l = l(oy4VarArr);
        oy4[] oy4VarArr2 = (oy4[]) b.c;
        oy4[] l2 = l(oy4VarArr2);
        a23 a23Var = oy4.k;
        Arrays.sort(l, a23Var);
        Arrays.sort(l2, a23Var);
        int length = oy4VarArr.length + oy4VarArr2.length;
        this.f = df4Var;
        nz4 nz4Var = (nz4) this.e;
        if (nz4Var != null && Arrays.equals(l, nz4Var.a) && Arrays.equals(l2, ((nz4) this.e).b) && hashMap.equals(((nz4) this.e).c) && ((mz4) this.c).equals(((nz4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        h64 h64Var = (h64) this.e;
        if (h64Var != null) {
            return (ColorStateList) h64Var.d;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        h64 h64Var = (h64) this.e;
        if (h64Var != null) {
            return (PorterDuff.Mode) h64Var.e;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = ka9.z;
        wa7 L = wa7.L(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) L.c;
        View view2 = (View) this.b;
        fef.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) L.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                rq rqVar = (rq) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (rqVar) {
                    i2 = rqVar.a.i(context2, i3);
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                xdf.f(view, L.x(1));
            }
            if (typedArray.hasValue(2)) {
                xdf.g(view, su3.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            L.Q();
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
        rq rqVar = (rq) this.c;
        if (rqVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (rqVar) {
                colorStateList = rqVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final q8f k(oy4[] oy4VarArr, oy4[] oy4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (oy4 oy4Var : oy4VarArr) {
            hashMap2.put(Integer.valueOf(oy4Var.b), (String) hashMap.get(Integer.valueOf(oy4Var.b)));
        }
        for (oy4 oy4Var2 : oy4VarArr2) {
            hashMap2.put(Integer.valueOf(oy4Var2.b), (String) hashMap.get(Integer.valueOf(oy4Var2.b)));
        }
        this.a++;
        nz4 b = nz4.b(oy4VarArr, oy4VarArr2, hashMap2, (String) this.d, (mz4) this.c, (nz4) this.e);
        this.e = b;
        ?? obj = new Object();
        obj.c = b;
        obj.a = z;
        obj.b = i;
        return obj;
    }

    public final oy4[] l(oy4[] oy4VarArr) {
        oy4[] oy4VarArr2 = (oy4[]) oy4VarArr.clone();
        if (((nz4) this.e) != null) {
            for (int i = 0; i < oy4VarArr2.length; i++) {
                oy4 oy4Var = oy4VarArr2[i];
                oy4 c = ((nz4) this.e).c(oy4Var.a, oy4Var.c);
                if (c != null && c.c(oy4VarArr2[i])) {
                    oy4VarArr2[i] = c;
                }
            }
        }
        return oy4VarArr2;
    }

    public final void m(Runnable runnable) {
        cpb cpbVar = (cpb) this.b;
        if (!cpbVar.a.getLooper().getThread().isAlive()) {
            return;
        }
        cpbVar.f(runnable);
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            h64 h64Var = (h64) this.d;
            if (h64Var == null) {
                h64Var = new h64();
                this.d = h64Var;
            }
            h64Var.d = colorStateList;
            h64Var.c = true;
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
        evh.q(z);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        h64 h64Var = (h64) this.e;
        if (h64Var == null) {
            h64Var = new h64();
            this.e = h64Var;
        }
        h64Var.d = colorStateList;
        h64Var.c = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        h64 h64Var = (h64) this.e;
        if (h64Var == null) {
            h64Var = new h64();
            this.e = h64Var;
        }
        h64Var.e = mode;
        h64Var.b = true;
        b();
    }

    public final boolean r() {
        if (((gh8) this.b).b() && ((gh8) this.c).b() && ((gh8) this.d).b() && ((gh8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final defpackage.q8f s(int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sz4.s(int):q8f");
    }

    public final void t(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (!obj2.equals(obj)) {
            ea4 ea4Var = ((u94) this.d).b;
            ((Integer) obj2).getClass();
            int intValue = ((Integer) obj).intValue();
            ea4Var.B1();
            ea4Var.l.h.b(40, intValue, 0).b();
            ea4Var.m.e(21, new xf(intValue, (byte) 5));
        }
    }

    public sz4(p67 p67Var, mz4 mz4Var, String str) {
        this.b = p67Var;
        this.c = mz4Var;
        this.d = str;
    }

    public sz4(zi9 zi9Var) {
        this.b = zi9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public sz4(Object obj, Looper looper, Looper looper2, apb apbVar, u94 u94Var) {
        this.b = apbVar.a(looper, null);
        this.c = apbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = u94Var;
    }

    public sz4(int[] iArr, xwe[] xweVarArr, int[] iArr2, int[][][] iArr3, xwe xweVar) {
        this.b = iArr;
        this.c = xweVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = xweVar;
        this.a = iArr.length;
    }

    public sz4(View view) {
        this.a = -1;
        this.b = view;
        this.c = rq.a();
    }
}
