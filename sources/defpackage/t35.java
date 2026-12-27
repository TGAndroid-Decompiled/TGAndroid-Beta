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
public final class t35 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public t35() {
        this.b = new pp8();
        this.c = new pp8();
        this.d = new pp8();
        this.e = new pp8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.te8 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t35.a(long, te8):void");
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((x94) this.d) != null) {
                x94 x94Var = (x94) this.f;
                if (x94Var == null) {
                    x94Var = new x94();
                    this.f = x94Var;
                }
                x94Var.d = null;
                x94Var.c = false;
                x94Var.e = null;
                x94Var.b = false;
                WeakHashMap weakHashMap = sne.a;
                ColorStateList c = kne.c(view);
                if (c != null) {
                    x94Var.c = true;
                    x94Var.d = c;
                }
                PorterDuff.Mode d = kne.d(view);
                if (d != null) {
                    x94Var.b = true;
                    x94Var.e = d;
                }
                if (x94Var.c || x94Var.b) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = er.b;
                    cv9.n(background, x94Var, drawableState);
                    return;
                }
            }
            x94 x94Var2 = (x94) this.e;
            if (x94Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = er.b;
                cv9.n(background, x94Var2, drawableState2);
                return;
            }
            x94 x94Var3 = (x94) this.d;
            if (x94Var3 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = er.b;
                cv9.n(background, x94Var3, drawableState3);
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        pp8 pp8Var = (pp8) this.b;
        if (pp8Var.f == null) {
            pp8Var.a();
        }
        float[] fArr = pp8Var.f;
        pp8 pp8Var2 = (pp8) this.c;
        if (pp8Var2.f == null) {
            pp8Var2.a();
        }
        float[] fArr2 = pp8Var2.f;
        pp8 pp8Var3 = (pp8) this.d;
        if (pp8Var3.f == null) {
            pp8Var3.a();
        }
        float[] fArr3 = pp8Var3.f;
        pp8 pp8Var4 = (pp8) this.e;
        if (pp8Var4.f == null) {
            pp8Var4.a();
        }
        float[] fArr4 = pp8Var4.f;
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
            ds9 ds9Var = (ds9) priorityQueue.poll();
            String str = ghe.a;
            int i2 = 0;
            while (true) {
                arrayList = ds9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((es9) this.b).r(ds9Var.b, (te8) arrayList.get(i2));
                ((ArrayDeque) this.c).push((te8) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            ds9 ds9Var2 = (ds9) this.f;
            if (ds9Var2 != null && ds9Var2.b == ds9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(ds9Var);
        }
    }

    public final die e(wi4 wi4Var) {
        t63 b = ((md7) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        o25[] o25VarArr = (o25[]) b.b;
        o25[] l = l(o25VarArr);
        o25[] o25VarArr2 = (o25[]) b.c;
        o25[] l2 = l(o25VarArr2);
        v43 v43Var = o25.k;
        Arrays.sort(l, v43Var);
        Arrays.sort(l2, v43Var);
        int length = o25VarArr.length + o25VarArr2.length;
        this.f = wi4Var;
        o35 o35Var = (o35) this.e;
        if (o35Var != null && Arrays.equals(l, o35Var.a) && Arrays.equals(l2, ((o35) this.e).b) && hashMap.equals(((o35) this.e).c) && ((n35) this.c).equals(((o35) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        x94 x94Var = (x94) this.e;
        if (x94Var != null) {
            return (ColorStateList) x94Var.d;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        x94 x94Var = (x94) this.e;
        if (x94Var != null) {
            return (PorterDuff.Mode) x94Var.e;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = lj9.z;
        sh8 T = sh8.T(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) T.c;
        View view2 = (View) this.b;
        sne.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) T.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                er erVar = (er) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (erVar) {
                    i2 = erVar.a.i(context2, i3);
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                kne.f(view, T.H(1));
            }
            if (typedArray.hasValue(2)) {
                kne.g(view, tx3.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            T.X();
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
        er erVar = (er) this.c;
        if (erVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (erVar) {
                colorStateList = erVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final die k(o25[] o25VarArr, o25[] o25VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (o25 o25Var : o25VarArr) {
            hashMap2.put(Integer.valueOf(o25Var.b), (String) hashMap.get(Integer.valueOf(o25Var.b)));
        }
        for (o25 o25Var2 : o25VarArr2) {
            hashMap2.put(Integer.valueOf(o25Var2.b), (String) hashMap.get(Integer.valueOf(o25Var2.b)));
        }
        this.a++;
        o35 b = o35.b(o25VarArr, o25VarArr2, hashMap2, (String) this.d, (n35) this.c, (o35) this.e);
        this.e = b;
        ?? obj = new Object();
        obj.c = b;
        obj.a = z;
        obj.b = i;
        return obj;
    }

    public final o25[] l(o25[] o25VarArr) {
        o25[] o25VarArr2 = (o25[]) o25VarArr.clone();
        if (((o35) this.e) != null) {
            for (int i = 0; i < o25VarArr2.length; i++) {
                o25 o25Var = o25VarArr2[i];
                o25 c = ((o35) this.e).c(o25Var.a, o25Var.c);
                if (c != null && c.c(o25VarArr2[i])) {
                    o25VarArr2[i] = c;
                }
            }
        }
        return o25VarArr2;
    }

    public final void m(Runnable runnable) {
        a1c a1cVar = (a1c) this.b;
        if (!a1cVar.a.getLooper().getThread().isAlive()) {
            return;
        }
        a1cVar.f(runnable);
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            x94 x94Var = (x94) this.d;
            if (x94Var == null) {
                x94Var = new x94();
                this.d = x94Var;
            }
            x94Var.d = colorStateList;
            x94Var.c = true;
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
        i4h.q(z);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        x94 x94Var = (x94) this.e;
        if (x94Var == null) {
            x94Var = new x94();
            this.e = x94Var;
        }
        x94Var.d = colorStateList;
        x94Var.c = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        x94 x94Var = (x94) this.e;
        if (x94Var == null) {
            x94Var = new x94();
            this.e = x94Var;
        }
        x94Var.e = mode;
        x94Var.b = true;
        b();
    }

    public final boolean r() {
        if (((pp8) this.b).b() && ((pp8) this.c).b() && ((pp8) this.d).b() && ((pp8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final defpackage.die s(int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t35.s(int):die");
    }

    public final void t(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (!obj2.equals(obj)) {
            td4 td4Var = ((jd4) this.d).b;
            ((Integer) obj2).getClass();
            int intValue = ((Integer) obj).intValue();
            td4Var.B1();
            td4Var.l.h.b(40, intValue, 0).b();
            td4Var.m.e(21, new uf(intValue, (byte) 5));
        }
    }

    public t35(md7 md7Var, n35 n35Var, String str) {
        this.b = md7Var;
        this.c = n35Var;
        this.d = str;
    }

    public t35(es9 es9Var) {
        this.b = es9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public t35(Object obj, Looper looper, Looper looper2, y0c y0cVar, jd4 jd4Var) {
        this.b = y0cVar.a(looper, null);
        this.c = y0cVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = jd4Var;
    }

    public t35(int[] iArr, w5e[] w5eVarArr, int[] iArr2, int[][][] iArr3, w5e w5eVar) {
        this.b = iArr;
        this.c = w5eVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = w5eVar;
        this.a = iArr.length;
    }

    public t35(View view) {
        this.a = -1;
        this.b = view;
        this.c = er.a();
    }
}
