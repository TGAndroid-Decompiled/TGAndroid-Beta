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
public final class ay4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ay4() {
        this.b = new kg8();
        this.c = new kg8();
        this.d = new kg8();
        this.e = new kg8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.o58 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ay4.a(long, o58):void");
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((m54) this.d) != null) {
                m54 m54Var = (m54) this.f;
                m54 m54Var2 = m54Var;
                if (m54Var == null) {
                    Object obj = new Object();
                    this.f = obj;
                    m54Var2 = obj;
                }
                m54Var2.c = null;
                m54Var2.b = false;
                m54Var2.d = null;
                m54Var2.a = false;
                WeakHashMap weakHashMap = qpc.a;
                ColorStateList c = ipc.c(view);
                if (c != null) {
                    m54Var2.b = true;
                    m54Var2.c = c;
                }
                PorterDuff.Mode d = ipc.d(view);
                if (d != null) {
                    m54Var2.a = true;
                    m54Var2.d = d;
                }
                if (m54Var2.b || m54Var2.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = eq.b;
                    jl9.n(background, m54Var2, drawableState);
                    return;
                }
            }
            m54 m54Var3 = (m54) this.e;
            if (m54Var3 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = eq.b;
                jl9.n(background, m54Var3, drawableState2);
                return;
            }
            m54 m54Var4 = (m54) this.d;
            if (m54Var4 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = eq.b;
                jl9.n(background, m54Var4, drawableState3);
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        kg8 kg8Var = (kg8) this.b;
        if (kg8Var.f == null) {
            kg8Var.a();
        }
        float[] fArr = kg8Var.f;
        kg8 kg8Var2 = (kg8) this.c;
        if (kg8Var2.f == null) {
            kg8Var2.a();
        }
        float[] fArr2 = kg8Var2.f;
        kg8 kg8Var3 = (kg8) this.d;
        if (kg8Var3.f == null) {
            kg8Var3.a();
        }
        float[] fArr3 = kg8Var3.f;
        kg8 kg8Var4 = (kg8) this.e;
        if (kg8Var4.f == null) {
            kg8Var4.a();
        }
        float[] fArr4 = kg8Var4.f;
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
            mi9 mi9Var = (mi9) priorityQueue.poll();
            String str = nkc.a;
            int i2 = 0;
            while (true) {
                arrayList = mi9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((ni9) this.b).q(mi9Var.b, (o58) arrayList.get(i2));
                ((ArrayDeque) this.c).push((o58) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            mi9 mi9Var2 = (mi9) this.f;
            if (mi9Var2 != null && mi9Var2.b == mi9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(mi9Var);
        }
    }

    public final klc e(vd4 vd4Var) {
        wo3 b = ((q57) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        vw4[] vw4VarArr = (vw4[]) b.b;
        vw4[] l = l(vw4VarArr);
        vw4[] vw4VarArr2 = (vw4[]) b.c;
        vw4[] l2 = l(vw4VarArr2);
        j23 j23Var = vw4.k;
        Arrays.sort(l, j23Var);
        Arrays.sort(l2, j23Var);
        int length = vw4VarArr.length + vw4VarArr2.length;
        this.f = vd4Var;
        vx4 vx4Var = (vx4) this.e;
        if (vx4Var != null && Arrays.equals(l, vx4Var.a) && Arrays.equals(l2, ((vx4) this.e).b) && hashMap.equals(((vx4) this.e).c) && ((ux4) this.c).equals(((vx4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        m54 m54Var = (m54) this.e;
        if (m54Var != null) {
            return (ColorStateList) m54Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        m54 m54Var = (m54) this.e;
        if (m54Var != null) {
            return (PorterDuff.Mode) m54Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = u99.z;
        op9 v = op9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        View view2 = (View) this.b;
        qpc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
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
                ipc.f(view, v.l(1));
            }
            if (typedArray.hasValue(2)) {
                ipc.g(view, lt3.b(typedArray.getInt(2, -1), null));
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

    public final klc k(vw4[] vw4VarArr, vw4[] vw4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (vw4 vw4Var : vw4VarArr) {
            hashMap2.put(Integer.valueOf(vw4Var.b), (String) hashMap.get(Integer.valueOf(vw4Var.b)));
        }
        for (vw4 vw4Var2 : vw4VarArr2) {
            hashMap2.put(Integer.valueOf(vw4Var2.b), (String) hashMap.get(Integer.valueOf(vw4Var2.b)));
        }
        this.a++;
        vx4 b = vx4.b(vw4VarArr, vw4VarArr2, hashMap2, (String) this.d, (ux4) this.c, (vx4) this.e);
        this.e = b;
        ?? obj = new Object();
        obj.c = b;
        obj.a = z;
        obj.b = i;
        return obj;
    }

    public final vw4[] l(vw4[] vw4VarArr) {
        vw4[] vw4VarArr2 = (vw4[]) vw4VarArr.clone();
        if (((vx4) this.e) != null) {
            for (int i = 0; i < vw4VarArr2.length; i++) {
                vw4 vw4Var = vw4VarArr2[i];
                vw4 c = ((vx4) this.e).c(vw4Var.a, vw4Var.c);
                if (c != null && c.c(vw4VarArr2[i])) {
                    vw4VarArr2[i] = c;
                }
            }
        }
        return vw4VarArr2;
    }

    public final void m(Runnable runnable) {
        gpb gpbVar = (gpb) this.b;
        if (!gpbVar.a.getLooper().getThread().isAlive()) {
            return;
        }
        gpbVar.e(runnable);
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            m54 m54Var = (m54) this.d;
            m54 m54Var2 = m54Var;
            if (m54Var == null) {
                Object obj = new Object();
                this.d = obj;
                m54Var2 = obj;
            }
            m54Var2.c = colorStateList;
            m54Var2.b = true;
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
        g5f.p(z);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        m54 m54Var = (m54) this.e;
        m54 m54Var2 = m54Var;
        if (m54Var == null) {
            Object obj = new Object();
            this.e = obj;
            m54Var2 = obj;
        }
        m54Var2.c = colorStateList;
        m54Var2.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        m54 m54Var = (m54) this.e;
        m54 m54Var2 = m54Var;
        if (m54Var == null) {
            Object obj = new Object();
            this.e = obj;
            m54Var2 = obj;
        }
        m54Var2.d = mode;
        m54Var2.a = true;
        b();
    }

    public final boolean r() {
        if (((kg8) this.b).b() && ((kg8) this.c).b() && ((kg8) this.d).b() && ((kg8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final defpackage.klc s(int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ay4.s(int):klc");
    }

    public final void t(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (!obj2.equals(obj)) {
            a94 a94Var = ((r84) this.d).b;
            ((Integer) obj2).getClass();
            int intValue = ((Integer) obj).intValue();
            a94Var.y1();
            a94Var.l.h.b(40, intValue, 0).b();
            a94Var.m.e(21, new se(intValue, (byte) 4));
        }
    }

    public ay4(q57 q57Var, ux4 ux4Var, String str) {
        this.b = q57Var;
        this.c = ux4Var;
        this.d = str;
    }

    public ay4(ni9 ni9Var) {
        this.b = ni9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public ay4(Object obj, Looper looper, Looper looper2, epb epbVar, r84 r84Var) {
        this.b = epbVar.a(looper, null);
        this.c = epbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = r84Var;
    }

    public ay4(int[] iArr, aac[] aacVarArr, int[] iArr2, int[][][] iArr3, aac aacVar) {
        this.b = iArr;
        this.c = aacVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = aacVar;
        this.a = iArr.length;
    }

    public ay4(View view) {
        this.a = -1;
        this.b = view;
        this.c = eq.a();
    }
}
