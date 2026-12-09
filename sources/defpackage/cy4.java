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
public final class cy4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public cy4() {
        this.b = new tg8();
        this.c = new tg8();
        this.d = new tg8();
        this.e = new tg8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.z58 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cy4.a(long, z58):void");
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((o54) this.d) != null) {
                o54 o54Var = (o54) this.f;
                o54 o54Var2 = o54Var;
                if (o54Var == null) {
                    Object obj = new Object();
                    this.f = obj;
                    o54Var2 = obj;
                }
                o54Var2.c = null;
                o54Var2.b = false;
                o54Var2.d = null;
                o54Var2.a = false;
                WeakHashMap weakHashMap = aqc.a;
                ColorStateList c = spc.c(view);
                if (c != null) {
                    o54Var2.b = true;
                    o54Var2.c = c;
                }
                PorterDuff.Mode d = spc.d(view);
                if (d != null) {
                    o54Var2.a = true;
                    o54Var2.d = d;
                }
                if (o54Var2.b || o54Var2.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = eq.b;
                    rl9.n(background, o54Var2, drawableState);
                    return;
                }
            }
            o54 o54Var3 = (o54) this.e;
            if (o54Var3 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = eq.b;
                rl9.n(background, o54Var3, drawableState2);
                return;
            }
            o54 o54Var4 = (o54) this.d;
            if (o54Var4 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = eq.b;
                rl9.n(background, o54Var4, drawableState3);
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        tg8 tg8Var = (tg8) this.b;
        if (tg8Var.f == null) {
            tg8Var.a();
        }
        float[] fArr = tg8Var.f;
        tg8 tg8Var2 = (tg8) this.c;
        if (tg8Var2.f == null) {
            tg8Var2.a();
        }
        float[] fArr2 = tg8Var2.f;
        tg8 tg8Var3 = (tg8) this.d;
        if (tg8Var3.f == null) {
            tg8Var3.a();
        }
        float[] fArr3 = tg8Var3.f;
        tg8 tg8Var4 = (tg8) this.e;
        if (tg8Var4.f == null) {
            tg8Var4.a();
        }
        float[] fArr4 = tg8Var4.f;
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
            vi9 vi9Var = (vi9) priorityQueue.poll();
            String str = wkc.a;
            int i2 = 0;
            while (true) {
                arrayList = vi9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((wi9) this.b).q(vi9Var.b, (z58) arrayList.get(i2));
                ((ArrayDeque) this.c).push((z58) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            vi9 vi9Var2 = (vi9) this.f;
            if (vi9Var2 != null && vi9Var2.b == vi9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(vi9Var);
        }
    }

    public final tlc e(wd4 wd4Var) {
        xo3 b = ((c67) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        xw4[] xw4VarArr = (xw4[]) b.b;
        xw4[] l = l(xw4VarArr);
        xw4[] xw4VarArr2 = (xw4[]) b.c;
        xw4[] l2 = l(xw4VarArr2);
        l23 l23Var = xw4.k;
        Arrays.sort(l, l23Var);
        Arrays.sort(l2, l23Var);
        int length = xw4VarArr.length + xw4VarArr2.length;
        this.f = wd4Var;
        xx4 xx4Var = (xx4) this.e;
        if (xx4Var != null && Arrays.equals(l, xx4Var.a) && Arrays.equals(l2, ((xx4) this.e).b) && hashMap.equals(((xx4) this.e).c) && ((wx4) this.c).equals(((xx4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        o54 o54Var = (o54) this.e;
        if (o54Var != null) {
            return (ColorStateList) o54Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        o54 o54Var = (o54) this.e;
        if (o54Var != null) {
            return (PorterDuff.Mode) o54Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = da9.z;
        kv9 v = kv9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        View view2 = (View) this.b;
        aqc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                eq eqVar = (eq) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (eqVar) {
                    i2 = eqVar.a.i(context2, i3);
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                spc.f(view, v.l(1));
            }
            if (typedArray.hasValue(2)) {
                spc.g(view, nt3.b(typedArray.getInt(2, -1), null));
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
        eq eqVar = (eq) this.c;
        if (eqVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (eqVar) {
                colorStateList = eqVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final tlc k(xw4[] xw4VarArr, xw4[] xw4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (xw4 xw4Var : xw4VarArr) {
            hashMap2.put(Integer.valueOf(xw4Var.b), (String) hashMap.get(Integer.valueOf(xw4Var.b)));
        }
        for (xw4 xw4Var2 : xw4VarArr2) {
            hashMap2.put(Integer.valueOf(xw4Var2.b), (String) hashMap.get(Integer.valueOf(xw4Var2.b)));
        }
        this.a++;
        xx4 b = xx4.b(xw4VarArr, xw4VarArr2, hashMap2, (String) this.d, (wx4) this.c, (xx4) this.e);
        this.e = b;
        ?? obj = new Object();
        obj.c = b;
        obj.a = z;
        obj.b = i;
        return obj;
    }

    public final xw4[] l(xw4[] xw4VarArr) {
        xw4[] xw4VarArr2 = (xw4[]) xw4VarArr.clone();
        if (((xx4) this.e) != null) {
            for (int i = 0; i < xw4VarArr2.length; i++) {
                xw4 xw4Var = xw4VarArr2[i];
                xw4 c = ((xx4) this.e).c(xw4Var.a, xw4Var.c);
                if (c != null && c.c(xw4VarArr2[i])) {
                    xw4VarArr2[i] = c;
                }
            }
        }
        return xw4VarArr2;
    }

    public final void m(Runnable runnable) {
        kpb kpbVar = (kpb) this.b;
        if (!kpbVar.a.getLooper().getThread().isAlive()) {
            return;
        }
        kpbVar.e(runnable);
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            o54 o54Var = (o54) this.d;
            o54 o54Var2 = o54Var;
            if (o54Var == null) {
                Object obj = new Object();
                this.d = obj;
                o54Var2 = obj;
            }
            o54Var2.c = colorStateList;
            o54Var2.b = true;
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
        p5f.p(z);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        o54 o54Var = (o54) this.e;
        o54 o54Var2 = o54Var;
        if (o54Var == null) {
            Object obj = new Object();
            this.e = obj;
            o54Var2 = obj;
        }
        o54Var2.c = colorStateList;
        o54Var2.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        o54 o54Var = (o54) this.e;
        o54 o54Var2 = o54Var;
        if (o54Var == null) {
            Object obj = new Object();
            this.e = obj;
            o54Var2 = obj;
        }
        o54Var2.d = mode;
        o54Var2.a = true;
        b();
    }

    public final boolean r() {
        if (((tg8) this.b).b() && ((tg8) this.c).b() && ((tg8) this.d).b() && ((tg8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final defpackage.tlc s(int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cy4.s(int):tlc");
    }

    public final void t(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (!obj2.equals(obj)) {
            b94 b94Var = ((s84) this.d).b;
            ((Integer) obj2).getClass();
            int intValue = ((Integer) obj).intValue();
            b94Var.y1();
            b94Var.l.h.b(40, intValue, 0).b();
            b94Var.m.e(21, new te(intValue, (byte) 4));
        }
    }

    public cy4(c67 c67Var, wx4 wx4Var, String str) {
        this.b = c67Var;
        this.c = wx4Var;
        this.d = str;
    }

    public cy4(wi9 wi9Var) {
        this.b = wi9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public cy4(Object obj, Looper looper, Looper looper2, ipb ipbVar, s84 s84Var) {
        this.b = ipbVar.a(looper, null);
        this.c = ipbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = s84Var;
    }

    public cy4(int[] iArr, gac[] gacVarArr, int[] iArr2, int[][][] iArr3, gac gacVar) {
        this.b = iArr;
        this.c = gacVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = gacVar;
        this.a = iArr.length;
    }

    public cy4(View view) {
        this.a = -1;
        this.b = view;
        this.c = eq.a();
    }
}
