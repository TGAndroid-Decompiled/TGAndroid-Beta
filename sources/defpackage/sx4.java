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
public final class sx4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public sx4() {
        this.b = new hf8();
        this.c = new hf8();
        this.d = new hf8();
        this.e = new hf8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.l48 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sx4.a(long, l48):void");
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
                WeakHashMap weakHashMap = zoc.a;
                ColorStateList c = roc.c(view);
                if (c != null) {
                    g54Var2.b = true;
                    g54Var2.c = c;
                }
                PorterDuff.Mode d = roc.d(view);
                if (d != null) {
                    g54Var2.a = true;
                    g54Var2.d = d;
                }
                if (g54Var2.b || g54Var2.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = sp.b;
                    mk9.n(background, g54Var2, drawableState);
                    return;
                }
            }
            g54 g54Var3 = (g54) this.e;
            if (g54Var3 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = sp.b;
                mk9.n(background, g54Var3, drawableState2);
                return;
            }
            g54 g54Var4 = (g54) this.d;
            if (g54Var4 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = sp.b;
                mk9.n(background, g54Var4, drawableState3);
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        hf8 hf8Var = (hf8) this.b;
        if (hf8Var.f == null) {
            hf8Var.a();
        }
        float[] fArr = hf8Var.f;
        hf8 hf8Var2 = (hf8) this.c;
        if (hf8Var2.f == null) {
            hf8Var2.a();
        }
        float[] fArr2 = hf8Var2.f;
        hf8 hf8Var3 = (hf8) this.d;
        if (hf8Var3.f == null) {
            hf8Var3.a();
        }
        float[] fArr3 = hf8Var3.f;
        hf8 hf8Var4 = (hf8) this.e;
        if (hf8Var4.f == null) {
            hf8Var4.a();
        }
        float[] fArr4 = hf8Var4.f;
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
            hh9 hh9Var = (hh9) priorityQueue.poll();
            String str = wjc.a;
            int i2 = 0;
            while (true) {
                arrayList = hh9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((ih9) this.b).q(hh9Var.b, (l48) arrayList.get(i2));
                ((ArrayDeque) this.c).push((l48) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            hh9 hh9Var2 = (hh9) this.f;
            if (hh9Var2 != null && hh9Var2.b == hh9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(hh9Var);
        }
    }

    public final skc e(od4 od4Var) {
        oo3 b = ((s47) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        nw4[] nw4VarArr = (nw4[]) b.b;
        nw4[] l = l(nw4VarArr);
        nw4[] nw4VarArr2 = (nw4[]) b.c;
        nw4[] l2 = l(nw4VarArr2);
        b23 b23Var = nw4.k;
        Arrays.sort(l, b23Var);
        Arrays.sort(l2, b23Var);
        int length = nw4VarArr.length + nw4VarArr2.length;
        this.f = od4Var;
        nx4 nx4Var = (nx4) this.e;
        if (nx4Var != null && Arrays.equals(l, nx4Var.a) && Arrays.equals(l2, ((nx4) this.e).b) && hashMap.equals(((nx4) this.e).c) && ((mx4) this.c).equals(((nx4) this.e).d)) {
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
        int[] iArr = p89.z;
        du9 u = du9.u(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) u.c;
        View view2 = (View) this.b;
        zoc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) u.c, i);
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
                roc.f(view, u.j(1));
            }
            if (typedArray.hasValue(2)) {
                roc.g(view, ft3.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            u.x();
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

    public final skc k(nw4[] nw4VarArr, nw4[] nw4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (nw4 nw4Var : nw4VarArr) {
            hashMap2.put(Integer.valueOf(nw4Var.b), (String) hashMap.get(Integer.valueOf(nw4Var.b)));
        }
        for (nw4 nw4Var2 : nw4VarArr2) {
            hashMap2.put(Integer.valueOf(nw4Var2.b), (String) hashMap.get(Integer.valueOf(nw4Var2.b)));
        }
        this.a++;
        nx4 b = nx4.b(nw4VarArr, nw4VarArr2, hashMap2, (String) this.d, (mx4) this.c, (nx4) this.e);
        this.e = b;
        ?? obj = new Object();
        obj.c = b;
        obj.a = z;
        obj.b = i;
        return obj;
    }

    public final nw4[] l(nw4[] nw4VarArr) {
        nw4[] nw4VarArr2 = (nw4[]) nw4VarArr.clone();
        if (((nx4) this.e) != null) {
            for (int i = 0; i < nw4VarArr2.length; i++) {
                nw4 nw4Var = nw4VarArr2[i];
                nw4 c = ((nx4) this.e).c(nw4Var.a, nw4Var.c);
                if (c != null && c.c(nw4VarArr2[i])) {
                    nw4VarArr2[i] = c;
                }
            }
        }
        return nw4VarArr2;
    }

    public final void m(Runnable runnable) {
        gob gobVar = (gob) this.b;
        if (!gobVar.a.getLooper().getThread().isAlive()) {
            return;
        }
        gobVar.e(runnable);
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
        q4f.p(z);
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
        if (((hf8) this.b).b() && ((hf8) this.c).b() && ((hf8) this.d).b() && ((hf8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final defpackage.skc s(int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sx4.s(int):skc");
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
            t84Var.m.e(21, new ge(intValue, (byte) 4));
        }
    }

    public sx4(s47 s47Var, mx4 mx4Var, String str) {
        this.b = s47Var;
        this.c = mx4Var;
        this.d = str;
    }

    public sx4(ih9 ih9Var) {
        this.b = ih9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public sx4(Object obj, Looper looper, Looper looper2, eob eobVar, k84 k84Var) {
        this.b = eobVar.a(looper, null);
        this.c = eobVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = k84Var;
    }

    public sx4(int[] iArr, g9c[] g9cVarArr, int[] iArr2, int[][][] iArr3, g9c g9cVar) {
        this.b = iArr;
        this.c = g9cVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = g9cVar;
        this.a = iArr.length;
    }

    public sx4(View view) {
        this.a = -1;
        this.b = view;
        this.c = sp.a();
    }
}
