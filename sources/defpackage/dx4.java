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
public final class dx4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public dx4() {
        this.b = new de8();
        this.c = new de8();
        this.d = new de8();
        this.e = new de8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.h48 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dx4.a(long, h48):void");
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((k44) this.d) != null) {
                k44 k44Var = (k44) this.f;
                if (k44Var == null) {
                    k44Var = new k44();
                    this.f = k44Var;
                }
                k44Var.d = null;
                k44Var.c = false;
                k44Var.e = null;
                k44Var.b = false;
                WeakHashMap weakHashMap = fqf.a;
                ColorStateList c = xpf.c(view);
                if (c != null) {
                    k44Var.c = true;
                    k44Var.d = c;
                }
                PorterDuff.Mode d = xpf.d(view);
                if (d != null) {
                    k44Var.b = true;
                    k44Var.e = d;
                }
                if (k44Var.c || k44Var.b) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = tq.b;
                    ci9.n(background, k44Var, drawableState);
                    return;
                }
            }
            k44 k44Var2 = (k44) this.e;
            if (k44Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = tq.b;
                ci9.n(background, k44Var2, drawableState2);
                return;
            }
            k44 k44Var3 = (k44) this.d;
            if (k44Var3 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = tq.b;
                ci9.n(background, k44Var3, drawableState3);
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        de8 de8Var = (de8) this.b;
        if (de8Var.f == null) {
            de8Var.a();
        }
        float[] fArr = de8Var.f;
        de8 de8Var2 = (de8) this.c;
        if (de8Var2.f == null) {
            de8Var2.a();
        }
        float[] fArr2 = de8Var2.f;
        de8 de8Var3 = (de8) this.d;
        if (de8Var3.f == null) {
            de8Var3.a();
        }
        float[] fArr3 = de8Var3.f;
        de8 de8Var4 = (de8) this.e;
        if (de8Var4.f == null) {
            de8Var4.a();
        }
        float[] fArr4 = de8Var4.f;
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
            gf9 gf9Var = (gf9) priorityQueue.poll();
            String str = pjf.a;
            int i2 = 0;
            while (true) {
                arrayList = gf9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((hf9) this.b).s(gf9Var.b, (h48) arrayList.get(i2));
                ((ArrayDeque) this.c).push((h48) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            gf9 gf9Var2 = (gf9) this.f;
            if (gf9Var2 != null && gf9Var2.b == gf9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(gf9Var);
        }
    }

    public final lkf e(bd4 bd4Var) {
        oh2 b = ((z37) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        zv4[] zv4VarArr = (zv4[]) b.b;
        zv4[] l = l(zv4VarArr);
        zv4[] zv4VarArr2 = (zv4[]) b.c;
        zv4[] l2 = l(zv4VarArr2);
        m03 m03Var = zv4.k;
        Arrays.sort(l, m03Var);
        Arrays.sort(l2, m03Var);
        int length = zv4VarArr.length + zv4VarArr2.length;
        this.f = bd4Var;
        yw4 yw4Var = (yw4) this.e;
        if (yw4Var != null && Arrays.equals(l, yw4Var.a) && Arrays.equals(l2, ((yw4) this.e).b) && hashMap.equals(((yw4) this.e).c) && ((xw4) this.c).equals(((yw4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        k44 k44Var = (k44) this.e;
        if (k44Var != null) {
            return (ColorStateList) k44Var.d;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        k44 k44Var = (k44) this.e;
        if (k44Var != null) {
            return (PorterDuff.Mode) k44Var.e;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = v69.z;
        c27 I = c27.I(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) I.c;
        View view2 = (View) this.b;
        fqf.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) I.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                tq tqVar = (tq) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (tqVar) {
                    i2 = tqVar.a.i(context2, i3);
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                xpf.f(view, I.A(1));
            }
            if (typedArray.hasValue(2)) {
                xpf.g(view, dt3.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            I.N();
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
        tq tqVar = (tq) this.c;
        if (tqVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (tqVar) {
                colorStateList = tqVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final lkf k(zv4[] zv4VarArr, zv4[] zv4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (zv4 zv4Var : zv4VarArr) {
            hashMap2.put(Integer.valueOf(zv4Var.b), (String) hashMap.get(Integer.valueOf(zv4Var.b)));
        }
        for (zv4 zv4Var2 : zv4VarArr2) {
            hashMap2.put(Integer.valueOf(zv4Var2.b), (String) hashMap.get(Integer.valueOf(zv4Var2.b)));
        }
        this.a++;
        yw4 b = yw4.b(zv4VarArr, zv4VarArr2, hashMap2, (String) this.d, (xw4) this.c, (yw4) this.e);
        this.e = b;
        ?? obj = new Object();
        obj.c = b;
        obj.a = z;
        obj.b = i;
        return obj;
    }

    public final zv4[] l(zv4[] zv4VarArr) {
        zv4[] zv4VarArr2 = (zv4[]) zv4VarArr.clone();
        if (((yw4) this.e) != null) {
            for (int i = 0; i < zv4VarArr2.length; i++) {
                zv4 zv4Var = zv4VarArr2[i];
                zv4 c = ((yw4) this.e).c(zv4Var.a, zv4Var.c);
                if (c != null && c.c(zv4VarArr2[i])) {
                    zv4VarArr2[i] = c;
                }
            }
        }
        return zv4VarArr2;
    }

    public final void m(Runnable runnable) {
        zjb zjbVar = (zjb) this.b;
        if (!zjbVar.a.getLooper().getThread().isAlive()) {
            return;
        }
        zjbVar.f(runnable);
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            k44 k44Var = (k44) this.d;
            if (k44Var == null) {
                k44Var = new k44();
                this.d = k44Var;
            }
            k44Var.d = colorStateList;
            k44Var.c = true;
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
        a7i.q(z);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        k44 k44Var = (k44) this.e;
        if (k44Var == null) {
            k44Var = new k44();
            this.e = k44Var;
        }
        k44Var.d = colorStateList;
        k44Var.c = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        k44 k44Var = (k44) this.e;
        if (k44Var == null) {
            k44Var = new k44();
            this.e = k44Var;
        }
        k44Var.e = mode;
        k44Var.b = true;
        b();
    }

    public final boolean r() {
        if (((de8) this.b).b() && ((de8) this.c).b() && ((de8) this.d).b() && ((de8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final defpackage.lkf s(int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dx4.s(int):lkf");
    }

    public final void t(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (!obj2.equals(obj)) {
            e84 e84Var = ((u74) this.d).b;
            ((Integer) obj2).getClass();
            int intValue = ((Integer) obj).intValue();
            e84Var.B1();
            e84Var.l.h.b(40, intValue, 0).b();
            e84Var.m.e(21, new zf(intValue, (byte) 5));
        }
    }

    public dx4(z37 z37Var, xw4 xw4Var, String str) {
        this.b = z37Var;
        this.c = xw4Var;
        this.d = str;
    }

    public dx4(hf9 hf9Var) {
        this.b = hf9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public dx4(Object obj, Looper looper, Looper looper2, xjb xjbVar, u74 u74Var) {
        this.b = xjbVar.a(looper, null);
        this.c = xjbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = u74Var;
    }

    public dx4(int[] iArr, j8f[] j8fVarArr, int[] iArr2, int[][][] iArr3, j8f j8fVar) {
        this.b = iArr;
        this.c = j8fVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = j8fVar;
        this.a = iArr.length;
    }

    public dx4(View view) {
        this.a = -1;
        this.b = view;
        this.c = tq.a();
    }
}
