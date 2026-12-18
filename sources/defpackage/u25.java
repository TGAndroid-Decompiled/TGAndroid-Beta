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
public final class u25 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public u25() {
        this.b = new ho8();
        this.c = new ho8();
        this.d = new ho8();
        this.e = new ho8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void a(long r10, defpackage.jd8 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u25.a(long, jd8):void");
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((w84) this.d) != null) {
                w84 w84Var = (w84) this.f;
                if (w84Var == null) {
                    w84Var = new w84();
                    this.f = w84Var;
                }
                w84Var.d = null;
                w84Var.c = false;
                w84Var.e = null;
                w84Var.b = false;
                WeakHashMap weakHashMap = c2d.a;
                ColorStateList c = u1d.c(view);
                if (c != null) {
                    w84Var.c = true;
                    w84Var.d = c;
                }
                PorterDuff.Mode d = u1d.d(view);
                if (d != null) {
                    w84Var.b = true;
                    w84Var.e = d;
                }
                if (w84Var.c || w84Var.b) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = gq.b;
                    qt9.n(background, w84Var, drawableState);
                    return;
                }
            }
            w84 w84Var2 = (w84) this.e;
            if (w84Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = gq.b;
                qt9.n(background, w84Var2, drawableState2);
                return;
            }
            w84 w84Var3 = (w84) this.d;
            if (w84Var3 != null) {
                int[] drawableState3 = view.getDrawableState();
                PorterDuff.Mode mode3 = gq.b;
                qt9.n(background, w84Var3, drawableState3);
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        ho8 ho8Var = (ho8) this.b;
        if (ho8Var.f == null) {
            ho8Var.a();
        }
        float[] fArr = ho8Var.f;
        ho8 ho8Var2 = (ho8) this.c;
        if (ho8Var2.f == null) {
            ho8Var2.a();
        }
        float[] fArr2 = ho8Var2.f;
        ho8 ho8Var3 = (ho8) this.d;
        if (ho8Var3.f == null) {
            ho8Var3.a();
        }
        float[] fArr3 = ho8Var3.f;
        ho8 ho8Var4 = (ho8) this.e;
        if (ho8Var4.f == null) {
            ho8Var4.a();
        }
        float[] fArr4 = ho8Var4.f;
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
            rq9 rq9Var = (rq9) priorityQueue.poll();
            String str = ovc.a;
            int i2 = 0;
            while (true) {
                arrayList = rq9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((sq9) this.b).j(rq9Var.b, (jd8) arrayList.get(i2));
                ((ArrayDeque) this.c).push((jd8) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            rq9 rq9Var2 = (rq9) this.f;
            if (rq9Var2 != null && rq9Var2.b == rq9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(rq9Var);
        }
    }

    public final lwc e(yh4 yh4Var) {
        re3 b = ((hc7) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        q15[] q15VarArr = (q15[]) b.b;
        q15[] l = l(q15VarArr);
        q15[] q15VarArr2 = (q15[]) b.c;
        q15[] l2 = l(q15VarArr2);
        a43 a43Var = q15.k;
        Arrays.sort(l, a43Var);
        Arrays.sort(l2, a43Var);
        int length = q15VarArr.length + q15VarArr2.length;
        this.f = yh4Var;
        p25 p25Var = (p25) this.e;
        if (p25Var != null && Arrays.equals(l, p25Var.a) && Arrays.equals(l2, ((p25) this.e).b) && hashMap.equals(((p25) this.e).c) && ((o25) this.c).equals(((p25) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        w84 w84Var = (w84) this.e;
        if (w84Var != null) {
            return (ColorStateList) w84Var.d;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        w84 w84Var = (w84) this.e;
        if (w84Var != null) {
            return (PorterDuff.Mode) w84Var.e;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = wh9.z;
        e29 T = e29.T(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) T.c;
        View view2 = (View) this.b;
        c2d.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) T.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                gq gqVar = (gq) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (gqVar) {
                    i2 = gqVar.a.i(context2, i3);
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                u1d.f(view, T.D(1));
            }
            if (typedArray.hasValue(2)) {
                u1d.g(view, sw3.b(typedArray.getInt(2, -1), null));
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
        gq gqVar = (gq) this.c;
        if (gqVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (gqVar) {
                colorStateList = gqVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final lwc k(q15[] q15VarArr, q15[] q15VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (q15 q15Var : q15VarArr) {
            hashMap2.put(Integer.valueOf(q15Var.b), (String) hashMap.get(Integer.valueOf(q15Var.b)));
        }
        for (q15 q15Var2 : q15VarArr2) {
            hashMap2.put(Integer.valueOf(q15Var2.b), (String) hashMap.get(Integer.valueOf(q15Var2.b)));
        }
        this.a++;
        p25 b = p25.b(q15VarArr, q15VarArr2, hashMap2, (String) this.d, (o25) this.c, (p25) this.e);
        this.e = b;
        ?? obj = new Object();
        obj.c = b;
        obj.a = z;
        obj.b = i;
        return obj;
    }

    public final q15[] l(q15[] q15VarArr) {
        q15[] q15VarArr2 = (q15[]) q15VarArr.clone();
        if (((p25) this.e) != null) {
            for (int i = 0; i < q15VarArr2.length; i++) {
                q15 q15Var = q15VarArr2[i];
                q15 c = ((p25) this.e).c(q15Var.a, q15Var.c);
                if (c != null && c.c(q15VarArr2[i])) {
                    q15VarArr2[i] = c;
                }
            }
        }
        return q15VarArr2;
    }

    public final void m(Runnable runnable) {
        fzb fzbVar = (fzb) this.b;
        if (!fzbVar.a.getLooper().getThread().isAlive()) {
            return;
        }
        fzbVar.f(runnable);
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            w84 w84Var = (w84) this.d;
            if (w84Var == null) {
                w84Var = new w84();
                this.d = w84Var;
            }
            w84Var.d = colorStateList;
            w84Var.c = true;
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
        nif.q(z);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        w84 w84Var = (w84) this.e;
        if (w84Var == null) {
            w84Var = new w84();
            this.e = w84Var;
        }
        w84Var.d = colorStateList;
        w84Var.c = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        w84 w84Var = (w84) this.e;
        if (w84Var == null) {
            w84Var = new w84();
            this.e = w84Var;
        }
        w84Var.e = mode;
        w84Var.b = true;
        b();
    }

    public final boolean r() {
        if (((ho8) this.b).b() && ((ho8) this.c).b() && ((ho8) this.d).b() && ((ho8) this.e).b()) {
            return true;
        }
        return false;
    }

    public final defpackage.lwc s(int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u25.s(int):lwc");
    }

    public final void t(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (!obj2.equals(obj)) {
            vc4 vc4Var = ((lc4) this.d).b;
            ((Integer) obj2).getClass();
            int intValue = ((Integer) obj).intValue();
            vc4Var.B1();
            vc4Var.l.h.b(40, intValue, 0).b();
            vc4Var.m.e(21, new ue(intValue, (byte) 4));
        }
    }

    public u25(hc7 hc7Var, o25 o25Var, String str) {
        this.b = hc7Var;
        this.c = o25Var;
        this.d = str;
    }

    public u25(sq9 sq9Var) {
        this.b = sq9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public u25(Object obj, Looper looper, Looper looper2, dzb dzbVar, lc4 lc4Var) {
        this.b = dzbVar.a(looper, null);
        this.c = dzbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = lc4Var;
    }

    public u25(int[] iArr, okc[] okcVarArr, int[] iArr2, int[][][] iArr3, okc okcVar) {
        this.b = iArr;
        this.c = okcVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = okcVar;
        this.a = iArr.length;
    }

    public u25(View view) {
        this.a = -1;
        this.b = view;
        this.c = gq.a();
    }
}
