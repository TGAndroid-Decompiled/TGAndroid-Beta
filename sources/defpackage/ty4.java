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
public final class ty4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ty4() {
        this.b = new rh8();
        this.c = new rh8();
        this.d = new rh8();
        this.e = new rh8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.v68 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ty4.a(long, v68):void");
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((d64) this.d) != null) {
                d64 d64Var = (d64) this.f;
                d64 d64Var2 = d64Var;
                if (d64Var == null) {
                    Object obj = new Object();
                    this.f = obj;
                    d64Var2 = obj;
                }
                d64Var2.c = null;
                d64Var2.b = false;
                d64Var2.d = null;
                d64Var2.a = false;
                WeakHashMap weakHashMap = vrc.a;
                ColorStateList c = nrc.c(view);
                if (c != null) {
                    d64Var2.b = true;
                    d64Var2.c = c;
                }
                PorterDuff.Mode d = nrc.d(view);
                if (d != null) {
                    d64Var2.a = true;
                    d64Var2.d = d;
                }
                if (d64Var2.b || d64Var2.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = fq.b;
                    sm9.n(background, d64Var2, drawableState);
                    return;
                }
            }
            d64 d64Var3 = (d64) this.e;
            if (d64Var3 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = fq.b;
                sm9.n(background, d64Var3, drawableState2);
                return;
            }
            d64 d64Var4 = (d64) this.d;
            if (d64Var4 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = fq.b;
                sm9.n(background, d64Var4, drawableState3);
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        rh8 rh8Var = (rh8) this.b;
        if (rh8Var.f == null) {
            rh8Var.a();
        }
        float[] fArr = rh8Var.f;
        rh8 rh8Var2 = (rh8) this.c;
        if (rh8Var2.f == null) {
            rh8Var2.a();
        }
        float[] fArr2 = rh8Var2.f;
        rh8 rh8Var3 = (rh8) this.d;
        if (rh8Var3.f == null) {
            rh8Var3.a();
        }
        float[] fArr3 = rh8Var3.f;
        rh8 rh8Var4 = (rh8) this.e;
        if (rh8Var4.f == null) {
            rh8Var4.a();
        }
        float[] fArr4 = rh8Var4.f;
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
            uj9 uj9Var = (uj9) priorityQueue.poll();
            String str = smc.a;
            int i2 = 0;
            while (true) {
                arrayList = uj9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((vj9) this.b).u(uj9Var.b, (v68) arrayList.get(i2));
                ((ArrayDeque) this.c).push((v68) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            uj9 uj9Var2 = (uj9) this.f;
            if (uj9Var2 != null && uj9Var2.b == uj9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(uj9Var);
        }
    }

    public final pnc e(me4 me4Var) {
        lp3 b = ((r67) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        nx4[] nx4VarArr = (nx4[]) b.b;
        nx4[] l = l(nx4VarArr);
        nx4[] nx4VarArr2 = (nx4[]) b.c;
        nx4[] l2 = l(nx4VarArr2);
        v23 v23Var = nx4.k;
        Arrays.sort(l, v23Var);
        Arrays.sort(l2, v23Var);
        int length = nx4VarArr.length + nx4VarArr2.length;
        this.f = me4Var;
        oy4 oy4Var = (oy4) this.e;
        if (oy4Var != null && Arrays.equals(l, oy4Var.a) && Arrays.equals(l2, ((oy4) this.e).b) && hashMap.equals(((oy4) this.e).c) && ((ny4) this.c).equals(((oy4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        d64 d64Var = (d64) this.e;
        if (d64Var != null) {
            return (ColorStateList) d64Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        d64 d64Var = (d64) this.e;
        if (d64Var != null) {
            return (PorterDuff.Mode) d64Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = bb9.z;
        en9 v = en9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        View view2 = (View) this.b;
        vrc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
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
                nrc.f(view, v.m(1));
            }
            if (typedArray.hasValue(2)) {
                nrc.g(view, cu3.b(typedArray.getInt(2, -1), null));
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

    public final pnc k(nx4[] nx4VarArr, nx4[] nx4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (nx4 nx4Var : nx4VarArr) {
            hashMap2.put(Integer.valueOf(nx4Var.b), (String) hashMap.get(Integer.valueOf(nx4Var.b)));
        }
        for (nx4 nx4Var2 : nx4VarArr2) {
            hashMap2.put(Integer.valueOf(nx4Var2.b), (String) hashMap.get(Integer.valueOf(nx4Var2.b)));
        }
        this.a++;
        oy4 b = oy4.b(nx4VarArr, nx4VarArr2, hashMap2, (String) this.d, (ny4) this.c, (oy4) this.e);
        this.e = b;
        ?? obj = new Object();
        obj.c = b;
        obj.a = z;
        obj.b = i;
        return obj;
    }

    public final nx4[] l(nx4[] nx4VarArr) {
        nx4[] nx4VarArr2 = (nx4[]) nx4VarArr.clone();
        if (((oy4) this.e) != null) {
            for (int i = 0; i < nx4VarArr2.length; i++) {
                nx4 nx4Var = nx4VarArr2[i];
                nx4 c = ((oy4) this.e).c(nx4Var.a, nx4Var.c);
                if (c != null && c.c(nx4VarArr2[i])) {
                    nx4VarArr2[i] = c;
                }
            }
        }
        return nx4VarArr2;
    }

    public final void m(Runnable runnable) {
        erb erbVar = (erb) this.b;
        if (!erbVar.a.getLooper().getThread().isAlive()) {
            return;
        }
        erbVar.e(runnable);
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            d64 d64Var = (d64) this.d;
            d64 d64Var2 = d64Var;
            if (d64Var == null) {
                Object obj = new Object();
                this.d = obj;
                d64Var2 = obj;
            }
            d64Var2.c = colorStateList;
            d64Var2.b = true;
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
        o7f.p(z);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        d64 d64Var = (d64) this.e;
        d64 d64Var2 = d64Var;
        if (d64Var == null) {
            Object obj = new Object();
            this.e = obj;
            d64Var2 = obj;
        }
        d64Var2.c = colorStateList;
        d64Var2.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        d64 d64Var = (d64) this.e;
        d64 d64Var2 = d64Var;
        if (d64Var == null) {
            Object obj = new Object();
            this.e = obj;
            d64Var2 = obj;
        }
        d64Var2.d = mode;
        d64Var2.a = true;
        b();
    }

    public final boolean r() {
        if (((rh8) this.b).b() && ((rh8) this.c).b() && ((rh8) this.d).b() && ((rh8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final defpackage.pnc s(int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ty4.s(int):pnc");
    }

    public final void t(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (!obj2.equals(obj)) {
            r94 r94Var = ((i94) this.d).b;
            ((Integer) obj2).getClass();
            int intValue = ((Integer) obj).intValue();
            r94Var.y1();
            r94Var.l.h.b(40, intValue, 0).b();
            r94Var.m.e(21, new te(intValue, (byte) 4));
        }
    }

    public ty4(r67 r67Var, ny4 ny4Var, String str) {
        this.b = r67Var;
        this.c = ny4Var;
        this.d = str;
    }

    public ty4(vj9 vj9Var) {
        this.b = vj9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public ty4(Object obj, Looper looper, Looper looper2, crb crbVar, i94 i94Var) {
        this.b = crbVar.a(looper, null);
        this.c = crbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = i94Var;
    }

    public ty4(int[] iArr, ecc[] eccVarArr, int[] iArr2, int[][][] iArr3, ecc eccVar) {
        this.b = iArr;
        this.c = eccVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = eccVar;
        this.a = iArr.length;
    }

    public ty4(View view) {
        this.a = -1;
        this.b = view;
        this.c = fq.a();
    }
}
