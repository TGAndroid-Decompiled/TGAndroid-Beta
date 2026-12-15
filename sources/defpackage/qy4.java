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
public final class qy4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public qy4() {
        this.b = new oh8();
        this.c = new oh8();
        this.d = new oh8();
        this.e = new oh8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.s68 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qy4.a(long, s68):void");
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((c64) this.d) != null) {
                c64 c64Var = (c64) this.f;
                c64 c64Var2 = c64Var;
                if (c64Var == null) {
                    Object obj = new Object();
                    this.f = obj;
                    c64Var2 = obj;
                }
                c64Var2.c = null;
                c64Var2.b = false;
                c64Var2.d = null;
                c64Var2.a = false;
                WeakHashMap weakHashMap = rrc.a;
                ColorStateList c = jrc.c(view);
                if (c != null) {
                    c64Var2.b = true;
                    c64Var2.c = c;
                }
                PorterDuff.Mode d = jrc.d(view);
                if (d != null) {
                    c64Var2.a = true;
                    c64Var2.d = d;
                }
                if (c64Var2.b || c64Var2.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = fq.b;
                    pm9.n(background, c64Var2, drawableState);
                    return;
                }
            }
            c64 c64Var3 = (c64) this.e;
            if (c64Var3 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = fq.b;
                pm9.n(background, c64Var3, drawableState2);
                return;
            }
            c64 c64Var4 = (c64) this.d;
            if (c64Var4 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = fq.b;
                pm9.n(background, c64Var4, drawableState3);
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        oh8 oh8Var = (oh8) this.b;
        if (oh8Var.f == null) {
            oh8Var.a();
        }
        float[] fArr = oh8Var.f;
        oh8 oh8Var2 = (oh8) this.c;
        if (oh8Var2.f == null) {
            oh8Var2.a();
        }
        float[] fArr2 = oh8Var2.f;
        oh8 oh8Var3 = (oh8) this.d;
        if (oh8Var3.f == null) {
            oh8Var3.a();
        }
        float[] fArr3 = oh8Var3.f;
        oh8 oh8Var4 = (oh8) this.e;
        if (oh8Var4.f == null) {
            oh8Var4.a();
        }
        float[] fArr4 = oh8Var4.f;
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
            rj9 rj9Var = (rj9) priorityQueue.poll();
            String str = nmc.a;
            int i2 = 0;
            while (true) {
                arrayList = rj9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((sj9) this.b).u(rj9Var.b, (s68) arrayList.get(i2));
                ((ArrayDeque) this.c).push((s68) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            rj9 rj9Var2 = (rj9) this.f;
            if (rj9Var2 != null && rj9Var2.b == rj9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(rj9Var);
        }
    }

    public final knc e(le4 le4Var) {
        lp3 b = ((o67) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        kx4[] kx4VarArr = (kx4[]) b.b;
        kx4[] l = l(kx4VarArr);
        kx4[] kx4VarArr2 = (kx4[]) b.c;
        kx4[] l2 = l(kx4VarArr2);
        v23 v23Var = kx4.k;
        Arrays.sort(l, v23Var);
        Arrays.sort(l2, v23Var);
        int length = kx4VarArr.length + kx4VarArr2.length;
        this.f = le4Var;
        ly4 ly4Var = (ly4) this.e;
        if (ly4Var != null && Arrays.equals(l, ly4Var.a) && Arrays.equals(l2, ((ly4) this.e).b) && hashMap.equals(((ly4) this.e).c) && ((ky4) this.c).equals(((ly4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        c64 c64Var = (c64) this.e;
        if (c64Var != null) {
            return (ColorStateList) c64Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        c64 c64Var = (c64) this.e;
        if (c64Var != null) {
            return (PorterDuff.Mode) c64Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = ya9.z;
        bn9 v = bn9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        View view2 = (View) this.b;
        rrc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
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
                jrc.f(view, v.m(1));
            }
            if (typedArray.hasValue(2)) {
                jrc.g(view, bu3.b(typedArray.getInt(2, -1), null));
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

    public final knc k(kx4[] kx4VarArr, kx4[] kx4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (kx4 kx4Var : kx4VarArr) {
            hashMap2.put(Integer.valueOf(kx4Var.b), (String) hashMap.get(Integer.valueOf(kx4Var.b)));
        }
        for (kx4 kx4Var2 : kx4VarArr2) {
            hashMap2.put(Integer.valueOf(kx4Var2.b), (String) hashMap.get(Integer.valueOf(kx4Var2.b)));
        }
        this.a++;
        ly4 b = ly4.b(kx4VarArr, kx4VarArr2, hashMap2, (String) this.d, (ky4) this.c, (ly4) this.e);
        this.e = b;
        ?? obj = new Object();
        obj.c = b;
        obj.a = z;
        obj.b = i;
        return obj;
    }

    public final kx4[] l(kx4[] kx4VarArr) {
        kx4[] kx4VarArr2 = (kx4[]) kx4VarArr.clone();
        if (((ly4) this.e) != null) {
            for (int i = 0; i < kx4VarArr2.length; i++) {
                kx4 kx4Var = kx4VarArr2[i];
                kx4 c = ((ly4) this.e).c(kx4Var.a, kx4Var.c);
                if (c != null && c.c(kx4VarArr2[i])) {
                    kx4VarArr2[i] = c;
                }
            }
        }
        return kx4VarArr2;
    }

    public final void m(Runnable runnable) {
        yqb yqbVar = (yqb) this.b;
        if (!yqbVar.a.getLooper().getThread().isAlive()) {
            return;
        }
        yqbVar.e(runnable);
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            c64 c64Var = (c64) this.d;
            c64 c64Var2 = c64Var;
            if (c64Var == null) {
                Object obj = new Object();
                this.d = obj;
                c64Var2 = obj;
            }
            c64Var2.c = colorStateList;
            c64Var2.b = true;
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
        k7f.p(z);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        c64 c64Var = (c64) this.e;
        c64 c64Var2 = c64Var;
        if (c64Var == null) {
            Object obj = new Object();
            this.e = obj;
            c64Var2 = obj;
        }
        c64Var2.c = colorStateList;
        c64Var2.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        c64 c64Var = (c64) this.e;
        c64 c64Var2 = c64Var;
        if (c64Var == null) {
            Object obj = new Object();
            this.e = obj;
            c64Var2 = obj;
        }
        c64Var2.d = mode;
        c64Var2.a = true;
        b();
    }

    public final boolean r() {
        if (((oh8) this.b).b() && ((oh8) this.c).b() && ((oh8) this.d).b() && ((oh8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final defpackage.knc s(int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qy4.s(int):knc");
    }

    public final void t(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (!obj2.equals(obj)) {
            q94 q94Var = ((h94) this.d).b;
            ((Integer) obj2).getClass();
            int intValue = ((Integer) obj).intValue();
            q94Var.y1();
            q94Var.l.h.b(40, intValue, 0).b();
            q94Var.m.e(21, new te(intValue, (byte) 4));
        }
    }

    public qy4(o67 o67Var, ky4 ky4Var, String str) {
        this.b = o67Var;
        this.c = ky4Var;
        this.d = str;
    }

    public qy4(sj9 sj9Var) {
        this.b = sj9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public qy4(Object obj, Looper looper, Looper looper2, wqb wqbVar, h94 h94Var) {
        this.b = wqbVar.a(looper, null);
        this.c = wqbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = h94Var;
    }

    public qy4(int[] iArr, acc[] accVarArr, int[] iArr2, int[][][] iArr3, acc accVar) {
        this.b = iArr;
        this.c = accVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = accVar;
        this.a = iArr.length;
    }

    public qy4(View view) {
        this.a = -1;
        this.b = view;
        this.c = fq.a();
    }
}
