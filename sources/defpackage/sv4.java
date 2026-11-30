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
        this.b = new fc8();
        this.c = new fc8();
        this.d = new fc8();
        this.e = new fc8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.i18 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sv4.a(long, i18):void");
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((o34) this.d) != null) {
                o34 o34Var = (o34) this.f;
                o34 o34Var2 = o34Var;
                if (o34Var == null) {
                    Object obj = new Object();
                    this.f = obj;
                    o34Var2 = obj;
                }
                o34Var2.c = null;
                o34Var2.b = false;
                o34Var2.d = null;
                o34Var2.a = false;
                WeakHashMap weakHashMap = hlc.a;
                ColorStateList c = zkc.c(view);
                if (c != null) {
                    o34Var2.b = true;
                    o34Var2.c = c;
                }
                PorterDuff.Mode d = zkc.d(view);
                if (d != null) {
                    o34Var2.a = true;
                    o34Var2.d = d;
                }
                if (o34Var2.b || o34Var2.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = fp.b;
                    mh9.n(background, o34Var2, drawableState);
                    return;
                }
            }
            o34 o34Var3 = (o34) this.e;
            if (o34Var3 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = fp.b;
                mh9.n(background, o34Var3, drawableState2);
                return;
            }
            o34 o34Var4 = (o34) this.d;
            if (o34Var4 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = fp.b;
                mh9.n(background, o34Var4, drawableState3);
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        fc8 fc8Var = (fc8) this.b;
        if (fc8Var.f == null) {
            fc8Var.a();
        }
        float[] fArr = fc8Var.f;
        fc8 fc8Var2 = (fc8) this.c;
        if (fc8Var2.f == null) {
            fc8Var2.a();
        }
        float[] fArr2 = fc8Var2.f;
        fc8 fc8Var3 = (fc8) this.d;
        if (fc8Var3.f == null) {
            fc8Var3.a();
        }
        float[] fArr3 = fc8Var3.f;
        fc8 fc8Var4 = (fc8) this.e;
        if (fc8Var4.f == null) {
            fc8Var4.a();
        }
        float[] fArr4 = fc8Var4.f;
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
            he9 he9Var = (he9) priorityQueue.poll();
            String str = egc.a;
            int i2 = 0;
            while (true) {
                arrayList = he9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((ie9) this.b).v(he9Var.b, (i18) arrayList.get(i2));
                ((ArrayDeque) this.c).push((i18) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            he9 he9Var2 = (he9) this.f;
            if (he9Var2 != null && he9Var2.b == he9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(he9Var);
        }
    }

    public final ahc e(ob4 ob4Var) {
        cn3 b = ((p27) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        ou4[] ou4VarArr = (ou4[]) b.b;
        ou4[] l = l(ou4VarArr);
        ou4[] ou4VarArr2 = (ou4[]) b.c;
        ou4[] l2 = l(ou4VarArr2);
        p03 p03Var = ou4.k;
        Arrays.sort(l, p03Var);
        Arrays.sort(l2, p03Var);
        int length = ou4VarArr.length + ou4VarArr2.length;
        this.f = ob4Var;
        nv4 nv4Var = (nv4) this.e;
        if (nv4Var != null && Arrays.equals(l, nv4Var.a) && Arrays.equals(l2, ((nv4) this.e).b) && hashMap.equals(((nv4) this.e).c) && ((mv4) this.c).equals(((nv4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        o34 o34Var = (o34) this.e;
        if (o34Var != null) {
            return (ColorStateList) o34Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        o34 o34Var = (o34) this.e;
        if (o34Var != null) {
            return (PorterDuff.Mode) o34Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = k59.z;
        er9 v = er9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        View view2 = (View) this.b;
        hlc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                fp fpVar = (fp) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (fpVar) {
                    i2 = fpVar.a.i(context2, i3);
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                zkc.f(view, v.n(1));
            }
            if (typedArray.hasValue(2)) {
                zkc.g(view, pr3.b(typedArray.getInt(2, -1), null));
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
        fp fpVar = (fp) this.c;
        if (fpVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (fpVar) {
                colorStateList = fpVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final ahc k(ou4[] ou4VarArr, ou4[] ou4VarArr2, HashMap hashMap, boolean z, int i) {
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
        return new ahc(a, z, i);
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
        ukb ukbVar = (ukb) this.b;
        if (!ukbVar.a.getLooper().getThread().isAlive()) {
            return;
        }
        ukbVar.e(runnable);
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            o34 o34Var = (o34) this.d;
            o34 o34Var2 = o34Var;
            if (o34Var == null) {
                Object obj = new Object();
                this.d = obj;
                o34Var2 = obj;
            }
            o34Var2.c = colorStateList;
            o34Var2.b = true;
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
        u0f.p(z);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        o34 o34Var = (o34) this.e;
        o34 o34Var2 = o34Var;
        if (o34Var == null) {
            Object obj = new Object();
            this.e = obj;
            o34Var2 = obj;
        }
        o34Var2.c = colorStateList;
        o34Var2.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        o34 o34Var = (o34) this.e;
        o34 o34Var2 = o34Var;
        if (o34Var == null) {
            Object obj = new Object();
            this.e = obj;
            o34Var2 = obj;
        }
        o34Var2.d = mode;
        o34Var2.a = true;
        b();
    }

    public final boolean r() {
        if (((fc8) this.b).b() && ((fc8) this.c).b() && ((fc8) this.d).b() && ((fc8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final defpackage.ahc s(int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sv4.s(int):ahc");
    }

    public final void t(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (!obj2.equals(obj)) {
            d74 d74Var = ((u64) this.d).b;
            ((Integer) obj2).getClass();
            int intValue = ((Integer) obj).intValue();
            d74Var.y1();
            d74Var.l.h.b(40, intValue, 0).b();
            d74Var.m.e(21, new yd(intValue, (byte) 4));
        }
    }

    public sv4(p27 p27Var, mv4 mv4Var, String str) {
        this.b = p27Var;
        this.c = mv4Var;
        this.d = str;
    }

    public sv4(ie9 ie9Var) {
        this.b = ie9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public sv4(Object obj, Looper looper, Looper looper2, skb skbVar, u64 u64Var) {
        this.b = skbVar.a(looper, null);
        this.c = skbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = u64Var;
    }

    public sv4(int[] iArr, s5c[] s5cVarArr, int[] iArr2, int[][][] iArr3, s5c s5cVar) {
        this.b = iArr;
        this.c = s5cVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = s5cVar;
        this.a = iArr.length;
    }

    public sv4(View view) {
        this.a = -1;
        this.b = view;
        this.c = fp.a();
    }
}
