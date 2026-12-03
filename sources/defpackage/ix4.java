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
public final class ix4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ix4() {
        this.b = new yd8();
        this.c = new yd8();
        this.d = new yd8();
        this.e = new yd8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.c38 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ix4.a(long, c38):void");
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((f54) this.d) != null) {
                f54 f54Var = (f54) this.f;
                f54 f54Var2 = f54Var;
                if (f54Var == null) {
                    Object obj = new Object();
                    this.f = obj;
                    f54Var2 = obj;
                }
                f54Var2.c = null;
                f54Var2.b = false;
                f54Var2.d = null;
                f54Var2.a = false;
                WeakHashMap weakHashMap = jnc.a;
                ColorStateList c = bnc.c(view);
                if (c != null) {
                    f54Var2.b = true;
                    f54Var2.c = c;
                }
                PorterDuff.Mode d = bnc.d(view);
                if (d != null) {
                    f54Var2.a = true;
                    f54Var2.d = d;
                }
                if (f54Var2.b || f54Var2.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = rp.b;
                    fj9.n(background, f54Var2, drawableState);
                    return;
                }
            }
            f54 f54Var3 = (f54) this.e;
            if (f54Var3 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = rp.b;
                fj9.n(background, f54Var3, drawableState2);
                return;
            }
            f54 f54Var4 = (f54) this.d;
            if (f54Var4 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = rp.b;
                fj9.n(background, f54Var4, drawableState3);
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        yd8 yd8Var = (yd8) this.b;
        if (yd8Var.f == null) {
            yd8Var.a();
        }
        float[] fArr = yd8Var.f;
        yd8 yd8Var2 = (yd8) this.c;
        if (yd8Var2.f == null) {
            yd8Var2.a();
        }
        float[] fArr2 = yd8Var2.f;
        yd8 yd8Var3 = (yd8) this.d;
        if (yd8Var3.f == null) {
            yd8Var3.a();
        }
        float[] fArr3 = yd8Var3.f;
        yd8 yd8Var4 = (yd8) this.e;
        if (yd8Var4.f == null) {
            yd8Var4.a();
        }
        float[] fArr4 = yd8Var4.f;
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
            bg9 bg9Var = (bg9) priorityQueue.poll();
            String str = gic.a;
            int i2 = 0;
            while (true) {
                arrayList = bg9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((cg9) this.b).q(bg9Var.b, (c38) arrayList.get(i2));
                ((ArrayDeque) this.c).push((c38) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            bg9 bg9Var2 = (bg9) this.f;
            if (bg9Var2 != null && bg9Var2.b == bg9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(bg9Var);
        }
    }

    public final cjc e(dd4 dd4Var) {
        no3 b = ((g47) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        dw4[] dw4VarArr = (dw4[]) b.b;
        dw4[] l = l(dw4VarArr);
        dw4[] dw4VarArr2 = (dw4[]) b.c;
        dw4[] l2 = l(dw4VarArr2);
        b23 b23Var = dw4.k;
        Arrays.sort(l, b23Var);
        Arrays.sort(l2, b23Var);
        int length = dw4VarArr.length + dw4VarArr2.length;
        this.f = dd4Var;
        dx4 dx4Var = (dx4) this.e;
        if (dx4Var != null && Arrays.equals(l, dx4Var.a) && Arrays.equals(l2, ((dx4) this.e).b) && hashMap.equals(((dx4) this.e).c) && ((cx4) this.c).equals(((dx4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        f54 f54Var = (f54) this.e;
        if (f54Var != null) {
            return (ColorStateList) f54Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        f54 f54Var = (f54) this.e;
        if (f54Var != null) {
            return (PorterDuff.Mode) f54Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = f79.z;
        xs9 v = xs9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        View view2 = (View) this.b;
        jnc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                rp rpVar = (rp) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (rpVar) {
                    i2 = rpVar.a.i(context2, i3);
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                bnc.f(view, v.n(1));
            }
            if (typedArray.hasValue(2)) {
                bnc.g(view, dt3.b(typedArray.getInt(2, -1), null));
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
        rp rpVar = (rp) this.c;
        if (rpVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (rpVar) {
                colorStateList = rpVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final cjc k(dw4[] dw4VarArr, dw4[] dw4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (dw4 dw4Var : dw4VarArr) {
            hashMap2.put(Integer.valueOf(dw4Var.b), (String) hashMap.get(Integer.valueOf(dw4Var.b)));
        }
        for (dw4 dw4Var2 : dw4VarArr2) {
            hashMap2.put(Integer.valueOf(dw4Var2.b), (String) hashMap.get(Integer.valueOf(dw4Var2.b)));
        }
        this.a++;
        dx4 b = dx4.b(dw4VarArr, dw4VarArr2, hashMap2, (String) this.d, (cx4) this.c, (dx4) this.e);
        this.e = b;
        ?? obj = new Object();
        obj.c = b;
        obj.a = z;
        obj.b = i;
        return obj;
    }

    public final dw4[] l(dw4[] dw4VarArr) {
        dw4[] dw4VarArr2 = (dw4[]) dw4VarArr.clone();
        if (((dx4) this.e) != null) {
            for (int i = 0; i < dw4VarArr2.length; i++) {
                dw4 dw4Var = dw4VarArr2[i];
                dw4 c = ((dx4) this.e).c(dw4Var.a, dw4Var.c);
                if (c != null && c.c(dw4VarArr2[i])) {
                    dw4VarArr2[i] = c;
                }
            }
        }
        return dw4VarArr2;
    }

    public final void m(Runnable runnable) {
        smb smbVar = (smb) this.b;
        if (!smbVar.a.getLooper().getThread().isAlive()) {
            return;
        }
        smbVar.e(runnable);
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            f54 f54Var = (f54) this.d;
            f54 f54Var2 = f54Var;
            if (f54Var == null) {
                Object obj = new Object();
                this.d = obj;
                f54Var2 = obj;
            }
            f54Var2.c = colorStateList;
            f54Var2.b = true;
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
        v2f.p(z);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        f54 f54Var = (f54) this.e;
        f54 f54Var2 = f54Var;
        if (f54Var == null) {
            Object obj = new Object();
            this.e = obj;
            f54Var2 = obj;
        }
        f54Var2.c = colorStateList;
        f54Var2.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        f54 f54Var = (f54) this.e;
        f54 f54Var2 = f54Var;
        if (f54Var == null) {
            Object obj = new Object();
            this.e = obj;
            f54Var2 = obj;
        }
        f54Var2.d = mode;
        f54Var2.a = true;
        b();
    }

    public final boolean r() {
        if (((yd8) this.b).b() && ((yd8) this.c).b() && ((yd8) this.d).b() && ((yd8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final defpackage.cjc s(int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ix4.s(int):cjc");
    }

    public final void t(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (!obj2.equals(obj)) {
            t84 t84Var = ((k84) this.d).b;
            ((Integer) obj2).getClass();
            int intValue = ((Integer) obj).intValue();
            t84Var.y1();
            t84Var.l.h.b(40, intValue, 0).b();
            t84Var.m.e(21, new fe(intValue, (byte) 4));
        }
    }

    public ix4(g47 g47Var, cx4 cx4Var, String str) {
        this.b = g47Var;
        this.c = cx4Var;
        this.d = str;
    }

    public ix4(cg9 cg9Var) {
        this.b = cg9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public ix4(Object obj, Looper looper, Looper looper2, qmb qmbVar, k84 k84Var) {
        this.b = qmbVar.a(looper, null);
        this.c = qmbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = k84Var;
    }

    public ix4(int[] iArr, r7c[] r7cVarArr, int[] iArr2, int[][][] iArr3, r7c r7cVar) {
        this.b = iArr;
        this.c = r7cVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = r7cVar;
        this.a = iArr.length;
    }

    public ix4(View view) {
        this.a = -1;
        this.b = view;
        this.c = rp.a();
    }
}
