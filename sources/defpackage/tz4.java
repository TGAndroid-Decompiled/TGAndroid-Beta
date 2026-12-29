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
public final class tz4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public tz4() {
        this.b = new zi8();
        this.c = new zi8();
        this.d = new zi8();
        this.e = new zi8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.r88 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tz4.a(long, r88):void");
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((i64) this.d) != null) {
                i64 i64Var = (i64) this.f;
                if (i64Var == null) {
                    i64Var = new i64();
                    this.f = i64Var;
                }
                i64Var.d = null;
                i64Var.c = false;
                i64Var.e = null;
                i64Var.b = false;
                WeakHashMap weakHashMap = cif.a;
                ColorStateList c = uhf.c(view);
                if (c != null) {
                    i64Var.c = true;
                    i64Var.d = c;
                }
                PorterDuff.Mode d = uhf.d(view);
                if (d != null) {
                    i64Var.b = true;
                    i64Var.e = d;
                }
                if (i64Var.c || i64Var.b) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = rq.b;
                    pn9.n(background, i64Var, drawableState);
                    return;
                }
            }
            i64 i64Var2 = (i64) this.e;
            if (i64Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = rq.b;
                pn9.n(background, i64Var2, drawableState2);
                return;
            }
            i64 i64Var3 = (i64) this.d;
            if (i64Var3 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = rq.b;
                pn9.n(background, i64Var3, drawableState3);
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        zi8 zi8Var = (zi8) this.b;
        if (zi8Var.f == null) {
            zi8Var.a();
        }
        float[] fArr = zi8Var.f;
        zi8 zi8Var2 = (zi8) this.c;
        if (zi8Var2.f == null) {
            zi8Var2.a();
        }
        float[] fArr2 = zi8Var2.f;
        zi8 zi8Var3 = (zi8) this.d;
        if (zi8Var3.f == null) {
            zi8Var3.a();
        }
        float[] fArr3 = zi8Var3.f;
        zi8 zi8Var4 = (zi8) this.e;
        if (zi8Var4.f == null) {
            zi8Var4.a();
        }
        float[] fArr4 = zi8Var4.f;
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
            qk9 qk9Var = (qk9) priorityQueue.poll();
            String str = lbf.a;
            int i2 = 0;
            while (true) {
                arrayList = qk9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((rk9) this.b).s(qk9Var.b, (r88) arrayList.get(i2));
                ((ArrayDeque) this.c).push((r88) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            qk9 qk9Var2 = (qk9) this.f;
            if (qk9Var2 != null && qk9Var2.b == qk9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(qk9Var);
        }
    }

    public final hcf e(ef4 ef4Var) {
        cl2 b = ((w77) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        py4[] py4VarArr = (py4[]) b.b;
        py4[] l = l(py4VarArr);
        py4[] py4VarArr2 = (py4[]) b.c;
        py4[] l2 = l(py4VarArr2);
        b23 b23Var = py4.k;
        Arrays.sort(l, b23Var);
        Arrays.sort(l2, b23Var);
        int length = py4VarArr.length + py4VarArr2.length;
        this.f = ef4Var;
        oz4 oz4Var = (oz4) this.e;
        if (oz4Var != null && Arrays.equals(l, oz4Var.a) && Arrays.equals(l2, ((oz4) this.e).b) && hashMap.equals(((oz4) this.e).c) && ((nz4) this.c).equals(((oz4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        i64 i64Var = (i64) this.e;
        if (i64Var != null) {
            return (ColorStateList) i64Var.d;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        i64 i64Var = (i64) this.e;
        if (i64Var != null) {
            return (PorterDuff.Mode) i64Var.e;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = dc9.z;
        cc7 L = cc7.L(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) L.c;
        View view2 = (View) this.b;
        cif.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) L.c, i);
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
                uhf.f(view, L.x(1));
            }
            if (typedArray.hasValue(2)) {
                uhf.g(view, tu3.b(typedArray.getInt(2, -1), null));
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

    public final hcf k(py4[] py4VarArr, py4[] py4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (py4 py4Var : py4VarArr) {
            hashMap2.put(Integer.valueOf(py4Var.b), (String) hashMap.get(Integer.valueOf(py4Var.b)));
        }
        for (py4 py4Var2 : py4VarArr2) {
            hashMap2.put(Integer.valueOf(py4Var2.b), (String) hashMap.get(Integer.valueOf(py4Var2.b)));
        }
        this.a++;
        oz4 b = oz4.b(py4VarArr, py4VarArr2, hashMap2, (String) this.d, (nz4) this.c, (oz4) this.e);
        this.e = b;
        ?? obj = new Object();
        obj.c = b;
        obj.a = z;
        obj.b = i;
        return obj;
    }

    public final py4[] l(py4[] py4VarArr) {
        py4[] py4VarArr2 = (py4[]) py4VarArr.clone();
        if (((oz4) this.e) != null) {
            for (int i = 0; i < py4VarArr2.length; i++) {
                py4 py4Var = py4VarArr2[i];
                py4 c = ((oz4) this.e).c(py4Var.a, py4Var.c);
                if (c != null && c.c(py4VarArr2[i])) {
                    py4VarArr2[i] = c;
                }
            }
        }
        return py4VarArr2;
    }

    public final void m(Runnable runnable) {
        krb krbVar = (krb) this.b;
        if (!krbVar.a.getLooper().getThread().isAlive()) {
            return;
        }
        krbVar.f(runnable);
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            i64 i64Var = (i64) this.d;
            if (i64Var == null) {
                i64Var = new i64();
                this.d = i64Var;
            }
            i64Var.d = colorStateList;
            i64Var.c = true;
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
        wyh.q(z);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        i64 i64Var = (i64) this.e;
        if (i64Var == null) {
            i64Var = new i64();
            this.e = i64Var;
        }
        i64Var.d = colorStateList;
        i64Var.c = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        i64 i64Var = (i64) this.e;
        if (i64Var == null) {
            i64Var = new i64();
            this.e = i64Var;
        }
        i64Var.e = mode;
        i64Var.b = true;
        b();
    }

    public final boolean r() {
        if (((zi8) this.b).b() && ((zi8) this.c).b() && ((zi8) this.d).b() && ((zi8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final defpackage.hcf s(int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tz4.s(int):hcf");
    }

    public final void t(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (!obj2.equals(obj)) {
            fa4 fa4Var = ((v94) this.d).b;
            ((Integer) obj2).getClass();
            int intValue = ((Integer) obj).intValue();
            fa4Var.B1();
            fa4Var.l.h.b(40, intValue, 0).b();
            fa4Var.m.e(21, new xf(intValue, (byte) 5));
        }
    }

    public tz4(w77 w77Var, nz4 nz4Var, String str) {
        this.b = w77Var;
        this.c = nz4Var;
        this.d = str;
    }

    public tz4(rk9 rk9Var) {
        this.b = rk9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public tz4(Object obj, Looper looper, Looper looper2, irb irbVar, v94 v94Var) {
        this.b = irbVar.a(looper, null);
        this.c = irbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = v94Var;
    }

    public tz4(int[] iArr, b0f[] b0fVarArr, int[] iArr2, int[][][] iArr3, b0f b0fVar) {
        this.b = iArr;
        this.c = b0fVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = b0fVar;
        this.a = iArr.length;
    }

    public tz4(View view) {
        this.a = -1;
        this.b = view;
        this.c = rq.a();
    }
}
