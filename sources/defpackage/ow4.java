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
public final class ow4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ow4() {
        this.b = new fd8();
        this.c = new fd8();
        this.d = new fd8();
        this.e = new fd8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.j28 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ow4.a(long, j28):void");
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((k44) this.d) != null) {
                k44 k44Var = (k44) this.f;
                k44 k44Var2 = k44Var;
                if (k44Var == null) {
                    Object obj = new Object();
                    this.f = obj;
                    k44Var2 = obj;
                }
                k44Var2.c = null;
                k44Var2.b = false;
                k44Var2.d = null;
                k44Var2.a = false;
                WeakHashMap weakHashMap = imc.a;
                ColorStateList c = amc.c(view);
                if (c != null) {
                    k44Var2.b = true;
                    k44Var2.c = c;
                }
                PorterDuff.Mode d = amc.d(view);
                if (d != null) {
                    k44Var2.a = true;
                    k44Var2.d = d;
                }
                if (k44Var2.b || k44Var2.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = ep.b;
                    ni9.n(background, k44Var2, drawableState);
                    return;
                }
            }
            k44 k44Var3 = (k44) this.e;
            if (k44Var3 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = ep.b;
                ni9.n(background, k44Var3, drawableState2);
                return;
            }
            k44 k44Var4 = (k44) this.d;
            if (k44Var4 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = ep.b;
                ni9.n(background, k44Var4, drawableState3);
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        fd8 fd8Var = (fd8) this.b;
        if (fd8Var.f == null) {
            fd8Var.a();
        }
        float[] fArr = fd8Var.f;
        fd8 fd8Var2 = (fd8) this.c;
        if (fd8Var2.f == null) {
            fd8Var2.a();
        }
        float[] fArr2 = fd8Var2.f;
        fd8 fd8Var3 = (fd8) this.d;
        if (fd8Var3.f == null) {
            fd8Var3.a();
        }
        float[] fArr3 = fd8Var3.f;
        fd8 fd8Var4 = (fd8) this.e;
        if (fd8Var4.f == null) {
            fd8Var4.a();
        }
        float[] fArr4 = fd8Var4.f;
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
            if9 if9Var = (if9) priorityQueue.poll();
            String str = ghc.a;
            int i2 = 0;
            while (true) {
                arrayList = if9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((jf9) this.b).f(if9Var.b, (j28) arrayList.get(i2));
                ((ArrayDeque) this.c).push((j28) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            if9 if9Var2 = (if9) this.f;
            if (if9Var2 != null && if9Var2.b == if9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(if9Var);
        }
    }

    public final cic e(jc4 jc4Var) {
        un3 b = ((n37) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        kv4[] kv4VarArr = (kv4[]) b.b;
        kv4[] l = l(kv4VarArr);
        kv4[] kv4VarArr2 = (kv4[]) b.c;
        kv4[] l2 = l(kv4VarArr2);
        i13 i13Var = kv4.k;
        Arrays.sort(l, i13Var);
        Arrays.sort(l2, i13Var);
        int length = kv4VarArr.length + kv4VarArr2.length;
        this.f = jc4Var;
        jw4 jw4Var = (jw4) this.e;
        if (jw4Var != null && Arrays.equals(l, jw4Var.a) && Arrays.equals(l2, ((jw4) this.e).b) && hashMap.equals(((jw4) this.e).c) && ((iw4) this.c).equals(((jw4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        k44 k44Var = (k44) this.e;
        if (k44Var != null) {
            return (ColorStateList) k44Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        k44 k44Var = (k44) this.e;
        if (k44Var != null) {
            return (PorterDuff.Mode) k44Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = j69.z;
        ds9 s = ds9.s(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) s.c;
        View view2 = (View) this.b;
        imc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) s.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                ep epVar = (ep) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (epVar) {
                    i2 = epVar.a.i(context2, i3);
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                amc.f(view, s.j(1));
            }
            if (typedArray.hasValue(2)) {
                amc.g(view, js3.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            s.x();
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
        ep epVar = (ep) this.c;
        if (epVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (epVar) {
                colorStateList = epVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final cic k(kv4[] kv4VarArr, kv4[] kv4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (kv4 kv4Var : kv4VarArr) {
            hashMap2.put(Integer.valueOf(kv4Var.b), (String) hashMap.get(Integer.valueOf(kv4Var.b)));
        }
        for (kv4 kv4Var2 : kv4VarArr2) {
            hashMap2.put(Integer.valueOf(kv4Var2.b), (String) hashMap.get(Integer.valueOf(kv4Var2.b)));
        }
        this.a++;
        jw4 b = jw4.b(kv4VarArr, kv4VarArr2, hashMap2, (String) this.d, (iw4) this.c, (jw4) this.e);
        this.e = b;
        return new cic(b, z, i);
    }

    public final kv4[] l(kv4[] kv4VarArr) {
        kv4[] kv4VarArr2 = (kv4[]) kv4VarArr.clone();
        if (((jw4) this.e) != null) {
            for (int i = 0; i < kv4VarArr2.length; i++) {
                kv4 kv4Var = kv4VarArr2[i];
                kv4 c = ((jw4) this.e).c(kv4Var.a, kv4Var.c);
                if (c != null && c.c(kv4VarArr2[i])) {
                    kv4VarArr2[i] = c;
                }
            }
        }
        return kv4VarArr2;
    }

    public final void m(Runnable runnable) {
        wlb wlbVar = (wlb) this.b;
        if (!wlbVar.a.getLooper().getThread().isAlive()) {
            return;
        }
        wlbVar.e(runnable);
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            k44 k44Var = (k44) this.d;
            k44 k44Var2 = k44Var;
            if (k44Var == null) {
                Object obj = new Object();
                this.d = obj;
                k44Var2 = obj;
            }
            k44Var2.c = colorStateList;
            k44Var2.b = true;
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
        u1f.p(z);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        k44 k44Var = (k44) this.e;
        k44 k44Var2 = k44Var;
        if (k44Var == null) {
            Object obj = new Object();
            this.e = obj;
            k44Var2 = obj;
        }
        k44Var2.c = colorStateList;
        k44Var2.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        k44 k44Var = (k44) this.e;
        k44 k44Var2 = k44Var;
        if (k44Var == null) {
            Object obj = new Object();
            this.e = obj;
            k44Var2 = obj;
        }
        k44Var2.d = mode;
        k44Var2.a = true;
        b();
    }

    public final boolean r() {
        if (((fd8) this.b).b() && ((fd8) this.c).b() && ((fd8) this.d).b() && ((fd8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final defpackage.cic s(int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ow4.s(int):cic");
    }

    public final void t(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (!obj2.equals(obj)) {
            y74 y74Var = ((p74) this.d).b;
            ((Integer) obj2).getClass();
            int intValue = ((Integer) obj).intValue();
            y74Var.y1();
            y74Var.l.h.b(40, intValue, 0).b();
            y74Var.m.e(21, new xd(intValue, (byte) 4));
        }
    }

    public ow4(n37 n37Var, iw4 iw4Var, String str) {
        this.b = n37Var;
        this.c = iw4Var;
        this.d = str;
    }

    public ow4(jf9 jf9Var) {
        this.b = jf9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public ow4(Object obj, Looper looper, Looper looper2, ulb ulbVar, p74 p74Var) {
        this.b = ulbVar.a(looper, null);
        this.c = ulbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = p74Var;
    }

    public ow4(int[] iArr, u6c[] u6cVarArr, int[] iArr2, int[][][] iArr3, u6c u6cVar) {
        this.b = iArr;
        this.c = u6cVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = u6cVar;
        this.a = iArr.length;
    }

    public ow4(View view) {
        this.a = -1;
        this.b = view;
        this.c = ep.a();
    }
}
