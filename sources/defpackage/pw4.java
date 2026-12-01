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
public final class pw4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public pw4() {
        this.b = new id8();
        this.c = new id8();
        this.d = new id8();
        this.e = new id8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.m28 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pw4.a(long, m28):void");
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((l44) this.d) != null) {
                l44 l44Var = (l44) this.f;
                l44 l44Var2 = l44Var;
                if (l44Var == null) {
                    Object obj = new Object();
                    this.f = obj;
                    l44Var2 = obj;
                }
                l44Var2.c = null;
                l44Var2.b = false;
                l44Var2.d = null;
                l44Var2.a = false;
                WeakHashMap weakHashMap = lmc.a;
                ColorStateList c = dmc.c(view);
                if (c != null) {
                    l44Var2.b = true;
                    l44Var2.c = c;
                }
                PorterDuff.Mode d = dmc.d(view);
                if (d != null) {
                    l44Var2.a = true;
                    l44Var2.d = d;
                }
                if (l44Var2.b || l44Var2.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = ep.b;
                    qi9.n(background, l44Var2, drawableState);
                    return;
                }
            }
            l44 l44Var3 = (l44) this.e;
            if (l44Var3 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = ep.b;
                qi9.n(background, l44Var3, drawableState2);
                return;
            }
            l44 l44Var4 = (l44) this.d;
            if (l44Var4 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = ep.b;
                qi9.n(background, l44Var4, drawableState3);
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        id8 id8Var = (id8) this.b;
        if (id8Var.f == null) {
            id8Var.a();
        }
        float[] fArr = id8Var.f;
        id8 id8Var2 = (id8) this.c;
        if (id8Var2.f == null) {
            id8Var2.a();
        }
        float[] fArr2 = id8Var2.f;
        id8 id8Var3 = (id8) this.d;
        if (id8Var3.f == null) {
            id8Var3.a();
        }
        float[] fArr3 = id8Var3.f;
        id8 id8Var4 = (id8) this.e;
        if (id8Var4.f == null) {
            id8Var4.a();
        }
        float[] fArr4 = id8Var4.f;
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
            lf9 lf9Var = (lf9) priorityQueue.poll();
            String str = jhc.a;
            int i2 = 0;
            while (true) {
                arrayList = lf9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((mf9) this.b).f(lf9Var.b, (m28) arrayList.get(i2));
                ((ArrayDeque) this.c).push((m28) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            lf9 lf9Var2 = (lf9) this.f;
            if (lf9Var2 != null && lf9Var2.b == lf9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(lf9Var);
        }
    }

    public final fic e(kc4 kc4Var) {
        vn3 b = ((o37) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        lv4[] lv4VarArr = (lv4[]) b.b;
        lv4[] l = l(lv4VarArr);
        lv4[] lv4VarArr2 = (lv4[]) b.c;
        lv4[] l2 = l(lv4VarArr2);
        i13 i13Var = lv4.k;
        Arrays.sort(l, i13Var);
        Arrays.sort(l2, i13Var);
        int length = lv4VarArr.length + lv4VarArr2.length;
        this.f = kc4Var;
        kw4 kw4Var = (kw4) this.e;
        if (kw4Var != null && Arrays.equals(l, kw4Var.a) && Arrays.equals(l2, ((kw4) this.e).b) && hashMap.equals(((kw4) this.e).c) && ((jw4) this.c).equals(((kw4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        l44 l44Var = (l44) this.e;
        if (l44Var != null) {
            return (ColorStateList) l44Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        l44 l44Var = (l44) this.e;
        if (l44Var != null) {
            return (PorterDuff.Mode) l44Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = m69.z;
        gs9 s = gs9.s(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) s.c;
        View view2 = (View) this.b;
        lmc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) s.c, i);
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
                dmc.f(view, s.j(1));
            }
            if (typedArray.hasValue(2)) {
                dmc.g(view, ks3.b(typedArray.getInt(2, -1), null));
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

    public final fic k(lv4[] lv4VarArr, lv4[] lv4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (lv4 lv4Var : lv4VarArr) {
            hashMap2.put(Integer.valueOf(lv4Var.b), (String) hashMap.get(Integer.valueOf(lv4Var.b)));
        }
        for (lv4 lv4Var2 : lv4VarArr2) {
            hashMap2.put(Integer.valueOf(lv4Var2.b), (String) hashMap.get(Integer.valueOf(lv4Var2.b)));
        }
        this.a++;
        kw4 b = kw4.b(lv4VarArr, lv4VarArr2, hashMap2, (String) this.d, (jw4) this.c, (kw4) this.e);
        this.e = b;
        return new fic(b, z, i);
    }

    public final lv4[] l(lv4[] lv4VarArr) {
        lv4[] lv4VarArr2 = (lv4[]) lv4VarArr.clone();
        if (((kw4) this.e) != null) {
            for (int i = 0; i < lv4VarArr2.length; i++) {
                lv4 lv4Var = lv4VarArr2[i];
                lv4 c = ((kw4) this.e).c(lv4Var.a, lv4Var.c);
                if (c != null && c.c(lv4VarArr2[i])) {
                    lv4VarArr2[i] = c;
                }
            }
        }
        return lv4VarArr2;
    }

    public final void m(Runnable runnable) {
        zlb zlbVar = (zlb) this.b;
        if (!zlbVar.a.getLooper().getThread().isAlive()) {
            return;
        }
        zlbVar.e(runnable);
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            l44 l44Var = (l44) this.d;
            l44 l44Var2 = l44Var;
            if (l44Var == null) {
                Object obj = new Object();
                this.d = obj;
                l44Var2 = obj;
            }
            l44Var2.c = colorStateList;
            l44Var2.b = true;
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
        x1f.p(z);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        l44 l44Var = (l44) this.e;
        l44 l44Var2 = l44Var;
        if (l44Var == null) {
            Object obj = new Object();
            this.e = obj;
            l44Var2 = obj;
        }
        l44Var2.c = colorStateList;
        l44Var2.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        l44 l44Var = (l44) this.e;
        l44 l44Var2 = l44Var;
        if (l44Var == null) {
            Object obj = new Object();
            this.e = obj;
            l44Var2 = obj;
        }
        l44Var2.d = mode;
        l44Var2.a = true;
        b();
    }

    public final boolean r() {
        if (((id8) this.b).b() && ((id8) this.c).b() && ((id8) this.d).b() && ((id8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final defpackage.fic s(int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pw4.s(int):fic");
    }

    public final void t(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (!obj2.equals(obj)) {
            z74 z74Var = ((q74) this.d).b;
            ((Integer) obj2).getClass();
            int intValue = ((Integer) obj).intValue();
            z74Var.y1();
            z74Var.l.h.b(40, intValue, 0).b();
            z74Var.m.e(21, new xd(intValue, (byte) 4));
        }
    }

    public pw4(o37 o37Var, jw4 jw4Var, String str) {
        this.b = o37Var;
        this.c = jw4Var;
        this.d = str;
    }

    public pw4(mf9 mf9Var) {
        this.b = mf9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public pw4(Object obj, Looper looper, Looper looper2, xlb xlbVar, q74 q74Var) {
        this.b = xlbVar.a(looper, null);
        this.c = xlbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = q74Var;
    }

    public pw4(int[] iArr, x6c[] x6cVarArr, int[] iArr2, int[][][] iArr3, x6c x6cVar) {
        this.b = iArr;
        this.c = x6cVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = x6cVar;
        this.a = iArr.length;
    }

    public pw4(View view) {
        this.a = -1;
        this.b = view;
        this.c = ep.a();
    }
}
