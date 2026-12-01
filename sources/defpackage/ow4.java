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
        this.b = new jd8();
        this.c = new jd8();
        this.d = new jd8();
        this.e = new jd8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.n28 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ow4.a(long, n28):void");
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
                WeakHashMap weakHashMap = pmc.a;
                ColorStateList c = hmc.c(view);
                if (c != null) {
                    k44Var2.b = true;
                    k44Var2.c = c;
                }
                PorterDuff.Mode d = hmc.d(view);
                if (d != null) {
                    k44Var2.a = true;
                    k44Var2.d = d;
                }
                if (k44Var2.b || k44Var2.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = ep.b;
                    qi9.n(background, k44Var2, drawableState);
                    return;
                }
            }
            k44 k44Var3 = (k44) this.e;
            if (k44Var3 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = ep.b;
                qi9.n(background, k44Var3, drawableState2);
                return;
            }
            k44 k44Var4 = (k44) this.d;
            if (k44Var4 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = ep.b;
                qi9.n(background, k44Var4, drawableState3);
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        jd8 jd8Var = (jd8) this.b;
        if (jd8Var.f == null) {
            jd8Var.a();
        }
        float[] fArr = jd8Var.f;
        jd8 jd8Var2 = (jd8) this.c;
        if (jd8Var2.f == null) {
            jd8Var2.a();
        }
        float[] fArr2 = jd8Var2.f;
        jd8 jd8Var3 = (jd8) this.d;
        if (jd8Var3.f == null) {
            jd8Var3.a();
        }
        float[] fArr3 = jd8Var3.f;
        jd8 jd8Var4 = (jd8) this.e;
        if (jd8Var4.f == null) {
            jd8Var4.a();
        }
        float[] fArr4 = jd8Var4.f;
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
            mf9 mf9Var = (mf9) priorityQueue.poll();
            String str = mhc.a;
            int i2 = 0;
            while (true) {
                arrayList = mf9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((nf9) this.b).t(mf9Var.b, (n28) arrayList.get(i2));
                ((ArrayDeque) this.c).push((n28) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            mf9 mf9Var2 = (mf9) this.f;
            if (mf9Var2 != null && mf9Var2.b == mf9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(mf9Var);
        }
    }

    public final iic e(jc4 jc4Var) {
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
        int[] iArr = o69.z;
        is9 s = is9.s(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) s.c;
        View view2 = (View) this.b;
        pmc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) s.c, i);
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
                hmc.f(view, s.j(1));
            }
            if (typedArray.hasValue(2)) {
                hmc.g(view, js3.b(typedArray.getInt(2, -1), null));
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

    public final iic k(kv4[] kv4VarArr, kv4[] kv4VarArr2, HashMap hashMap, boolean z, int i) {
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
        return new iic(b, z, i);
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
        amb ambVar = (amb) this.b;
        if (!ambVar.a.getLooper().getThread().isAlive()) {
            return;
        }
        ambVar.e(runnable);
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
        y1f.p(z);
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
        if (((jd8) this.b).b() && ((jd8) this.c).b() && ((jd8) this.d).b() && ((jd8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final defpackage.iic s(int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ow4.s(int):iic");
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

    public ow4(nf9 nf9Var) {
        this.b = nf9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public ow4(Object obj, Looper looper, Looper looper2, ylb ylbVar, p74 p74Var) {
        this.b = ylbVar.a(looper, null);
        this.c = ylbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = p74Var;
    }

    public ow4(int[] iArr, z6c[] z6cVarArr, int[] iArr2, int[][][] iArr3, z6c z6cVar) {
        this.b = iArr;
        this.c = z6cVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = z6cVar;
        this.a = iArr.length;
    }

    public ow4(View view) {
        this.a = -1;
        this.b = view;
        this.c = ep.a();
    }
}
