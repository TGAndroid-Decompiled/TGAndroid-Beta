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
public final class kx4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public kx4() {
        this.b = new zd8();
        this.c = new zd8();
        this.d = new zd8();
        this.e = new zd8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.d38 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kx4.a(long, d38):void");
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((g54) this.d) != null) {
                g54 g54Var = (g54) this.f;
                g54 g54Var2 = g54Var;
                if (g54Var == null) {
                    Object obj = new Object();
                    this.f = obj;
                    g54Var2 = obj;
                }
                g54Var2.c = null;
                g54Var2.b = false;
                g54Var2.d = null;
                g54Var2.a = false;
                WeakHashMap weakHashMap = knc.a;
                ColorStateList c = cnc.c(view);
                if (c != null) {
                    g54Var2.b = true;
                    g54Var2.c = c;
                }
                PorterDuff.Mode d = cnc.d(view);
                if (d != null) {
                    g54Var2.a = true;
                    g54Var2.d = d;
                }
                if (g54Var2.b || g54Var2.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = sp.b;
                    gj9.n(background, g54Var2, drawableState);
                    return;
                }
            }
            g54 g54Var3 = (g54) this.e;
            if (g54Var3 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = sp.b;
                gj9.n(background, g54Var3, drawableState2);
                return;
            }
            g54 g54Var4 = (g54) this.d;
            if (g54Var4 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = sp.b;
                gj9.n(background, g54Var4, drawableState3);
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
        oo3 b = ((i47) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        fw4[] fw4VarArr = (fw4[]) b.b;
        fw4[] l = l(fw4VarArr);
        fw4[] fw4VarArr2 = (fw4[]) b.c;
        fw4[] l2 = l(fw4VarArr2);
        c23 c23Var = fw4.k;
        Arrays.sort(l, c23Var);
        Arrays.sort(l2, c23Var);
        int length = fw4VarArr.length + fw4VarArr2.length;
        this.f = ed4Var;
        fx4 fx4Var = (fx4) this.e;
        if (fx4Var != null && Arrays.equals(l, fx4Var.a) && Arrays.equals(l2, ((fx4) this.e).b) && hashMap.equals(((fx4) this.e).c) && ((ex4) this.c).equals(((fx4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        g54 g54Var = (g54) this.e;
        if (g54Var != null) {
            return (ColorStateList) g54Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        g54 g54Var = (g54) this.e;
        if (g54Var != null) {
            return (PorterDuff.Mode) g54Var.d;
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
                sp spVar = (sp) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (spVar) {
                    i2 = spVar.a.i(context2, i3);
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                cnc.f(view, v.n(1));
            }
            if (typedArray.hasValue(2)) {
                cnc.g(view, et3.b(typedArray.getInt(2, -1), null));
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
        sp spVar = (sp) this.c;
        if (spVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (spVar) {
                colorStateList = spVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final djc k(fw4[] fw4VarArr, fw4[] fw4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (fw4 fw4Var : fw4VarArr) {
            hashMap2.put(Integer.valueOf(fw4Var.b), (String) hashMap.get(Integer.valueOf(fw4Var.b)));
        }
        for (fw4 fw4Var2 : fw4VarArr2) {
            hashMap2.put(Integer.valueOf(fw4Var2.b), (String) hashMap.get(Integer.valueOf(fw4Var2.b)));
        }
        this.a++;
        fx4 b = fx4.b(fw4VarArr, fw4VarArr2, hashMap2, (String) this.d, (ex4) this.c, (fx4) this.e);
        this.e = b;
        ?? obj = new Object();
        obj.c = b;
        obj.a = z;
        obj.b = i;
        return obj;
    }

    public final fw4[] l(fw4[] fw4VarArr) {
        fw4[] fw4VarArr2 = (fw4[]) fw4VarArr.clone();
        if (((fx4) this.e) != null) {
            for (int i = 0; i < fw4VarArr2.length; i++) {
                fw4 fw4Var = fw4VarArr2[i];
                fw4 c = ((fx4) this.e).c(fw4Var.a, fw4Var.c);
                if (c != null && c.c(fw4VarArr2[i])) {
                    fw4VarArr2[i] = c;
                }
            }
        }
        return fw4VarArr2;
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
            g54 g54Var = (g54) this.d;
            g54 g54Var2 = g54Var;
            if (g54Var == null) {
                Object obj = new Object();
                this.d = obj;
                g54Var2 = obj;
            }
            g54Var2.c = colorStateList;
            g54Var2.b = true;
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
        v2f.p(z);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        g54 g54Var = (g54) this.e;
        g54 g54Var2 = g54Var;
        if (g54Var == null) {
            Object obj = new Object();
            this.e = obj;
            g54Var2 = obj;
        }
        g54Var2.c = colorStateList;
        g54Var2.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        g54 g54Var = (g54) this.e;
        g54 g54Var2 = g54Var;
        if (g54Var == null) {
            Object obj = new Object();
            this.e = obj;
            g54Var2 = obj;
        }
        g54Var2.d = mode;
        g54Var2.a = true;
        b();
    }

    public final boolean r() {
        if (((zd8) this.b).b() && ((zd8) this.c).b() && ((zd8) this.d).b() && ((zd8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final defpackage.djc s(int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kx4.s(int):djc");
    }

    public final void t(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (!obj2.equals(obj)) {
            u84 u84Var = ((l84) this.d).b;
            ((Integer) obj2).getClass();
            int intValue = ((Integer) obj).intValue();
            u84Var.y1();
            u84Var.l.h.b(40, intValue, 0).b();
            u84Var.m.e(21, new ge(intValue, (byte) 4));
        }
    }

    public kx4(i47 i47Var, ex4 ex4Var, String str) {
        this.b = i47Var;
        this.c = ex4Var;
        this.d = str;
    }

    public kx4(dg9 dg9Var) {
        this.b = dg9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public kx4(Object obj, Looper looper, Looper looper2, rmb rmbVar, l84 l84Var) {
        this.b = rmbVar.a(looper, null);
        this.c = rmbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = l84Var;
    }

    public kx4(int[] iArr, s7c[] s7cVarArr, int[] iArr2, int[][][] iArr3, s7c s7cVar) {
        this.b = iArr;
        this.c = s7cVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = s7cVar;
        this.a = iArr.length;
    }

    public kx4(View view) {
        this.a = -1;
        this.b = view;
        this.c = sp.a();
    }
}
