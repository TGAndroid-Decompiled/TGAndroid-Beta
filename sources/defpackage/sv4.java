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
public final class sv4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public sv4() {
        this.b = new ib8();
        this.c = new ib8();
        this.d = new ib8();
        this.e = new ib8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.n08 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sv4.a(long, n08):void");
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((h44) this.d) != null) {
                h44 h44Var = (h44) this.f;
                h44 h44Var2 = h44Var;
                if (h44Var == null) {
                    Object obj = new Object();
                    this.f = obj;
                    h44Var2 = obj;
                }
                h44Var2.c = null;
                h44Var2.b = false;
                h44Var2.d = null;
                h44Var2.a = false;
                WeakHashMap weakHashMap = lkc.a;
                ColorStateList c = dkc.c(view);
                if (c != null) {
                    h44Var2.b = true;
                    h44Var2.c = c;
                }
                PorterDuff.Mode d = dkc.d(view);
                if (d != null) {
                    h44Var2.a = true;
                    h44Var2.d = d;
                }
                if (h44Var2.b || h44Var2.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = fq.b;
                    pg9.n(background, h44Var2, drawableState);
                    return;
                }
            }
            h44 h44Var3 = (h44) this.e;
            if (h44Var3 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = fq.b;
                pg9.n(background, h44Var3, drawableState2);
                return;
            }
            h44 h44Var4 = (h44) this.d;
            if (h44Var4 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = fq.b;
                pg9.n(background, h44Var4, drawableState3);
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        ib8 ib8Var = (ib8) this.b;
        if (ib8Var.f == null) {
            ib8Var.a();
        }
        float[] fArr = ib8Var.f;
        ib8 ib8Var2 = (ib8) this.c;
        if (ib8Var2.f == null) {
            ib8Var2.a();
        }
        float[] fArr2 = ib8Var2.f;
        ib8 ib8Var3 = (ib8) this.d;
        if (ib8Var3.f == null) {
            ib8Var3.a();
        }
        float[] fArr3 = ib8Var3.f;
        ib8 ib8Var4 = (ib8) this.e;
        if (ib8Var4.f == null) {
            ib8Var4.a();
        }
        float[] fArr4 = ib8Var4.f;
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
            kd9 kd9Var = (kd9) priorityQueue.poll();
            String str = ifc.a;
            int i2 = 0;
            while (true) {
                arrayList = kd9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((ld9) this.b).o(kd9Var.b, (n08) arrayList.get(i2));
                ((ArrayDeque) this.c).push((n08) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            kd9 kd9Var2 = (kd9) this.f;
            if (kd9Var2 != null && kd9Var2.b == kd9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(kd9Var);
        }
    }

    public final egc e(pb4 pb4Var) {
        wn3 b = ((h27) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        ou4[] ou4VarArr = (ou4[]) b.b;
        ou4[] l = l(ou4VarArr);
        ou4[] ou4VarArr2 = (ou4[]) b.c;
        ou4[] l2 = l(ou4VarArr2);
        k13 k13Var = ou4.k;
        Arrays.sort(l, k13Var);
        Arrays.sort(l2, k13Var);
        int length = ou4VarArr.length + ou4VarArr2.length;
        this.f = pb4Var;
        nv4 nv4Var = (nv4) this.e;
        if (nv4Var != null && Arrays.equals(l, nv4Var.a) && Arrays.equals(l2, ((nv4) this.e).b) && hashMap.equals(((nv4) this.e).c) && ((mv4) this.c).equals(((nv4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        h44 h44Var = (h44) this.e;
        if (h44Var != null) {
            return (ColorStateList) h44Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        h44 h44Var = (h44) this.e;
        if (h44Var != null) {
            return (PorterDuff.Mode) h44Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = l49.z;
        gq9 v = gq9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        View view2 = (View) this.b;
        lkc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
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
                dkc.f(view, v.n(1));
            }
            if (typedArray.hasValue(2)) {
                dkc.g(view, js3.b(typedArray.getInt(2, -1), null));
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

    public final egc k(ou4[] ou4VarArr, ou4[] ou4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (ou4 ou4Var : ou4VarArr) {
            hashMap2.put(Integer.valueOf(ou4Var.b), (String) hashMap.get(Integer.valueOf(ou4Var.b)));
        }
        for (ou4 ou4Var2 : ou4VarArr2) {
            hashMap2.put(Integer.valueOf(ou4Var2.b), (String) hashMap.get(Integer.valueOf(ou4Var2.b)));
        }
        this.a++;
        nv4 a = nv4.a(ou4VarArr, ou4VarArr2, hashMap2, (String) this.d, (mv4) this.c, (nv4) this.e);
        this.e = a;
        return new egc(a, z, i);
    }

    public final ou4[] l(ou4[] ou4VarArr) {
        ou4[] ou4VarArr2 = (ou4[]) ou4VarArr.clone();
        if (((nv4) this.e) != null) {
            for (int i = 0; i < ou4VarArr2.length; i++) {
                ou4 ou4Var = ou4VarArr2[i];
                ou4 b = ((nv4) this.e).b(ou4Var.a, ou4Var.c);
                if (b != null && b.c(ou4VarArr2[i])) {
                    ou4VarArr2[i] = b;
                }
            }
        }
        return ou4VarArr2;
    }

    public final void m(Runnable runnable) {
        xjb xjbVar = (xjb) this.b;
        if (!xjbVar.a.getLooper().getThread().isAlive()) {
            return;
        }
        xjbVar.e(runnable);
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            h44 h44Var = (h44) this.d;
            h44 h44Var2 = h44Var;
            if (h44Var == null) {
                Object obj = new Object();
                this.d = obj;
                h44Var2 = obj;
            }
            h44Var2.c = colorStateList;
            h44Var2.b = true;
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
        kze.p(z);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        h44 h44Var = (h44) this.e;
        h44 h44Var2 = h44Var;
        if (h44Var == null) {
            Object obj = new Object();
            this.e = obj;
            h44Var2 = obj;
        }
        h44Var2.c = colorStateList;
        h44Var2.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        h44 h44Var = (h44) this.e;
        h44 h44Var2 = h44Var;
        if (h44Var == null) {
            Object obj = new Object();
            this.e = obj;
            h44Var2 = obj;
        }
        h44Var2.d = mode;
        h44Var2.a = true;
        b();
    }

    public final boolean r() {
        if (((ib8) this.b).b() && ((ib8) this.c).b() && ((ib8) this.d).b() && ((ib8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final defpackage.egc s(int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sv4.s(int):egc");
    }

    public final void t(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (!obj2.equals(obj)) {
            v74 v74Var = ((m74) this.d).b;
            ((Integer) obj2).getClass();
            int intValue = ((Integer) obj).intValue();
            v74Var.y1();
            v74Var.l.h.b(40, intValue, 0).b();
            v74Var.m.e(21, new ye(intValue, (byte) 4));
        }
    }

    public sv4(h27 h27Var, mv4 mv4Var, String str) {
        this.b = h27Var;
        this.c = mv4Var;
        this.d = str;
    }

    public sv4(ld9 ld9Var) {
        this.b = ld9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public sv4(Object obj, Looper looper, Looper looper2, vjb vjbVar, m74 m74Var) {
        this.b = vjbVar.a(looper, null);
        this.c = vjbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = m74Var;
    }

    public sv4(int[] iArr, v4c[] v4cVarArr, int[] iArr2, int[][][] iArr3, v4c v4cVar) {
        this.b = iArr;
        this.c = v4cVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = v4cVar;
        this.a = iArr.length;
    }

    public sv4(View view) {
        this.a = -1;
        this.b = view;
        this.c = fq.a();
    }
}
