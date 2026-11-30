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
import java.util.PriorityQueue;
import java.util.WeakHashMap;
public final class ko {
    public int a;
    public final Object b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;

    public ko() {
        this.b = new ya8();
        this.c = new ya8();
        this.d = new ya8();
        this.e = new ya8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.b08 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ko.a(long, b08):void");
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((l34) this.d) != null) {
                l34 l34Var = (l34) this.f;
                l34 l34Var2 = l34Var;
                if (l34Var == null) {
                    Object obj = new Object();
                    this.f = obj;
                    l34Var2 = obj;
                }
                l34Var2.c = null;
                l34Var2.b = false;
                l34Var2.d = null;
                l34Var2.a = false;
                WeakHashMap weakHashMap = zjc.a;
                ColorStateList c = rjc.c(view);
                if (c != null) {
                    l34Var2.b = true;
                    l34Var2.c = c;
                }
                PorterDuff.Mode d = rjc.d(view);
                if (d != null) {
                    l34Var2.a = true;
                    l34Var2.d = d;
                }
                if (l34Var2.b || l34Var2.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = fp.b;
                    fg9.n(background, l34Var2, drawableState);
                    return;
                }
            }
            l34 l34Var3 = (l34) this.e;
            if (l34Var3 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = fp.b;
                fg9.n(background, l34Var3, drawableState2);
                return;
            }
            l34 l34Var4 = (l34) this.d;
            if (l34Var4 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = fp.b;
                fg9.n(background, l34Var4, drawableState3);
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        ya8 ya8Var = (ya8) this.b;
        if (ya8Var.f == null) {
            ya8Var.a();
        }
        float[] fArr = ya8Var.f;
        ya8 ya8Var2 = (ya8) this.c;
        if (ya8Var2.f == null) {
            ya8Var2.a();
        }
        float[] fArr2 = ya8Var2.f;
        ya8 ya8Var3 = (ya8) this.d;
        if (ya8Var3.f == null) {
            ya8Var3.a();
        }
        float[] fArr3 = ya8Var3.f;
        ya8 ya8Var4 = (ya8) this.e;
        if (ya8Var4.f == null) {
            ya8Var4.a();
        }
        float[] fArr4 = ya8Var4.f;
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
            ad9 ad9Var = (ad9) priorityQueue.poll();
            String str = xec.a;
            int i2 = 0;
            while (true) {
                arrayList = ad9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((bd9) this.b).m(ad9Var.b, (b08) arrayList.get(i2));
                ((ArrayDeque) this.c).push((b08) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            ad9 ad9Var2 = (ad9) this.f;
            if (ad9Var2 != null && ad9Var2.b == ad9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(ad9Var);
        }
    }

    public final ColorStateList e() {
        l34 l34Var = (l34) this.e;
        if (l34Var != null) {
            return (ColorStateList) l34Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode f() {
        l34 l34Var = (l34) this.e;
        if (l34Var != null) {
            return (PorterDuff.Mode) l34Var.d;
        }
        return null;
    }

    public final void g(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = e49.z;
        uq9 v = uq9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        View view2 = (View) this.b;
        zjc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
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
                    k(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                rjc.f(view, v.k(1));
            }
            if (typedArray.hasValue(2)) {
                rjc.g(view, mr3.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            v.y();
        }
    }

    public final void h() {
        this.a = -1;
        k(null);
        b();
    }

    public final void i(int i) {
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
        k(colorStateList);
        b();
    }

    public final void j(Runnable runnable) {
        njb njbVar = (njb) this.b;
        if (!njbVar.a.getLooper().getThread().isAlive()) {
            return;
        }
        njbVar.e(runnable);
    }

    public final void k(ColorStateList colorStateList) {
        if (colorStateList != null) {
            l34 l34Var = (l34) this.d;
            l34 l34Var2 = l34Var;
            if (l34Var == null) {
                Object obj = new Object();
                this.d = obj;
                l34Var2 = obj;
            }
            l34Var2.c = colorStateList;
            l34Var2.b = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void l(int i) {
        boolean z;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        yye.p(z);
        this.a = i;
        d(i);
    }

    public final void m(ColorStateList colorStateList) {
        l34 l34Var = (l34) this.e;
        l34 l34Var2 = l34Var;
        if (l34Var == null) {
            Object obj = new Object();
            this.e = obj;
            l34Var2 = obj;
        }
        l34Var2.c = colorStateList;
        l34Var2.b = true;
        b();
    }

    public final void n(PorterDuff.Mode mode) {
        l34 l34Var = (l34) this.e;
        l34 l34Var2 = l34Var;
        if (l34Var == null) {
            Object obj = new Object();
            this.e = obj;
            l34Var2 = obj;
        }
        l34Var2.d = mode;
        l34Var2.a = true;
        b();
    }

    public final boolean o() {
        if (((ya8) this.b).b() && ((ya8) this.c).b() && ((ya8) this.d).b() && ((ya8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final void p(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (!obj2.equals(obj)) {
            b74 b74Var = ((s64) this.d).b;
            ((Integer) obj2).getClass();
            int intValue = ((Integer) obj).intValue();
            b74Var.y1();
            b74Var.l.h.b(40, intValue, 0).b();
            b74Var.m.e(21, new xd(intValue, (byte) 4));
        }
    }

    public ko(bd9 bd9Var) {
        this.b = bd9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public ko(Object obj, Looper looper, Looper looper2, ljb ljbVar, s64 s64Var) {
        this.b = ljbVar.a(looper, null);
        this.c = ljbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = s64Var;
    }

    public ko(int[] iArr, l4c[] l4cVarArr, int[] iArr2, int[][][] iArr3, l4c l4cVar) {
        this.b = iArr;
        this.c = l4cVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = l4cVar;
        this.a = iArr.length;
    }

    public ko(View view) {
        this.a = -1;
        this.b = view;
        this.c = fp.a();
    }
}
