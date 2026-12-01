package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.Editable;
import android.text.Layout;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class sq9 extends ViewGroup {
    public final RectF E;
    public final RectF F;
    private final Path G;
    public final lm H;
    public short I;
    public boolean J;
    public boolean K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public dob a;
    public final ysb b;
    public int[] c;
    public int[] d;
    public int[] e;
    public int[] f;
    public rq9 h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    public final Paint y;

    public sq9(Context context, ysb ysbVar) {
        super(context);
        this.c = new int[0];
        this.d = new int[0];
        this.e = new int[0];
        this.f = new int[0];
        Paint paint = new Paint(1);
        this.n = paint;
        this.r = new Paint(1);
        this.s = new Paint(1);
        Paint paint2 = new Paint(1);
        this.w = paint2;
        this.x = new Paint(1);
        this.y = new Paint(1);
        this.E = new RectF();
        this.F = new RectF();
        this.G = new Path();
        this.b = ysbVar;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(gl.O(0.66f));
        paint2.setStyle(style);
        paint2.setStrokeWidth(gl.M(2.0f));
        paint2.setStrokeJoin(Paint.Join.ROUND);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        this.H = new lm(this, 0L, 220L, q53.h);
        b();
    }

    public final TL_iv.pageTableCell a() {
        ViewParent parent;
        TL_iv.pageTableCell pagetablecell;
        dob dobVar = this.a;
        TL_iv.pageTableCell pagetablecell2 = null;
        if (dobVar != null && dobVar.b != 0 && dobVar.c != 0) {
            View findFocus = findFocus();
            if (findFocus == null) {
                parent = null;
            } else {
                parent = findFocus.getParent();
            }
            while (parent != null && parent != this) {
                if (parent instanceof tq9) {
                    pagetablecell = ((tq9) parent).b;
                    break;
                }
                parent = parent.getParent();
            }
            pagetablecell = null;
            if (pagetablecell != null) {
                return pagetablecell;
            }
            if (this.h != null) {
                ArrayList arrayList = this.a.g;
                int size = arrayList.size();
                int i = Integer.MAX_VALUE;
                int i2 = 0;
                int i3 = Integer.MAX_VALUE;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    TL_iv.pageTableCell pagetablecell3 = (TL_iv.pageTableCell) obj;
                    if (((LinkedHashSet) ((fg9) this.h).b).contains(pagetablecell3)) {
                        int b = this.a.b(pagetablecell3);
                        int a = this.a.a(pagetablecell3);
                        if (b < i || (b == i && a < i3)) {
                            pagetablecell2 = pagetablecell3;
                            i = b;
                            i3 = a;
                        }
                    }
                }
            }
        }
        return pagetablecell2;
    }

    public final void b() {
        int i = ctb.hi;
        ysb ysbVar = this.b;
        this.n.setColor(ctb.v0(i, ysbVar));
        int v0 = ctb.v0(ctb.M6, ysbVar);
        int red = Color.red(v0);
        int green = Color.green(v0);
        int blue = Color.blue(v0);
        this.r.setColor(ctb.v0(ctb.gi, ysbVar));
        this.s.setColor(Color.argb(20, red, green, blue));
        this.I = (short) 255;
        int i2 = ctb.Fi;
        this.w.setColor(ctb.v0(i2, ysbVar));
        Paint.Style style = Paint.Style.FILL;
        Paint paint = this.x;
        paint.setStyle(style);
        this.P = ctb.v0(ctb.E6, ysbVar);
        this.Q = ctb.v0(ctb.Ji, ysbVar);
        paint.setColor(this.P);
        Paint paint2 = this.y;
        paint2.setStyle(style);
        paint2.setColor(ctb.v0(i2, ysbVar));
        invalidate();
    }

    public final boolean c(int i, int i2) {
        if (i < 0 || i2 < i) {
            return false;
        }
        while (i <= i2) {
            if (!n(i)) {
                return false;
            }
            i++;
        }
        return true;
    }

    public final boolean d(int i, int i2) {
        if (i < 0 || i2 < i) {
            return false;
        }
        while (i <= i2) {
            if (!o(i)) {
                return false;
            }
            i++;
        }
        return true;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sq9.dispatchDraw(android.graphics.Canvas):void");
    }

    public final boolean e(int i) {
        if (i >= 0 && i < this.a.c) {
            for (int i2 = 0; i2 < this.a.b; i2++) {
                if (p(i2, i)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final float f(int i, int i2) {
        int i3;
        dob dobVar = this.a;
        int i4 = dobVar.c;
        int i5 = dobVar.b;
        int[] iArr = this.e;
        int i6 = 0;
        if (i == iArr[0]) {
            i3 = 0;
        } else {
            if (i == iArr[i4]) {
                i3 = i4 - 1;
            }
            return 0.0f;
        }
        int[] iArr2 = this.f;
        if (i2 != iArr2[0]) {
            if (i2 == iArr2[i5]) {
                i6 = i5 - 1;
            }
            return 0.0f;
        }
        if (i3 >= 0 && i6 >= 0 && p(i6, i3)) {
            return Math.min(gl.O(10.0f), Math.min(this.c[i3], this.d[i6]) / 2.0f);
        }
        return 0.0f;
    }

    public final void g(Canvas canvas, int i, int i2) {
        float O = i - gl.O(1.0f);
        float O2 = gl.O(1.0f) + i2;
        float f = this.f[this.a.b];
        float M = gl.M(16.0f) + f;
        float min = Math.min(gl.O(10.0f), (O2 - O) / 2.0f);
        float f2 = f(i, this.f[this.a.b]);
        float f3 = f(i2, this.f[this.a.b]);
        this.G.rewind();
        this.G.moveTo(O, f - f2);
        this.G.lineTo(O, M - min);
        float f4 = min * 2.0f;
        float f5 = M - f4;
        RectF rectF = this.F;
        rectF.set(O, f5, O + f4, M);
        this.G.arcTo(rectF, 180.0f, -90.0f);
        this.G.lineTo(O2 - min, M);
        rectF.set(O2 - f4, f5, O2, M);
        this.G.arcTo(rectF, 90.0f, -90.0f);
        this.G.lineTo(O2, f - f3);
        if (f3 > 0.0f) {
            float f6 = f3 * 2.0f;
            rectF.set(O2 - f6, f - f6, O2, f);
            this.G.arcTo(rectF, 0.0f, 90.0f);
        } else {
            this.G.lineTo(O2, f);
        }
        this.G.lineTo(O + f2, f);
        if (f2 > 0.0f) {
            float f7 = f2 * 2.0f;
            rectF.set(O, f - f7, f7 + O, f);
            this.G.arcTo(rectF, 90.0f, 90.0f);
        } else {
            this.G.lineTo(O, f);
        }
        this.G.close();
        canvas.drawPath(this.G, this.y);
    }

    public dob getModel() {
        return this.a;
    }

    public final void h(Canvas canvas, int i, int i2) {
        float O = i - gl.O(1.0f);
        float O2 = gl.O(1.0f) + i2;
        float M = this.e[0] - gl.M(16.0f);
        float min = Math.min(gl.O(10.0f), (O2 - O) / 2.0f);
        float f = f(this.e[0], i);
        float f2 = f(this.e[0], i2);
        this.G.rewind();
        this.G.moveTo(this.e[0] + f, O);
        this.G.lineTo(M + min, O);
        float f3 = min * 2.0f;
        float f4 = M + f3;
        RectF rectF = this.F;
        rectF.set(M, O, f4, O + f3);
        this.G.arcTo(rectF, 270.0f, -90.0f);
        this.G.lineTo(M, O2 - min);
        rectF.set(M, O2 - f3, f4, O2);
        this.G.arcTo(rectF, 180.0f, -90.0f);
        this.G.lineTo(this.e[0] + f2, O2);
        if (f2 > 0.0f) {
            int i3 = this.e[0];
            float f5 = f2 * 2.0f;
            rectF.set(i3, O2 - f5, i3 + f5, O2);
            this.G.arcTo(rectF, 90.0f, 90.0f);
        } else {
            this.G.lineTo(this.e[0], O2);
        }
        this.G.lineTo(this.e[0], O + f);
        if (f > 0.0f) {
            int i4 = this.e[0];
            float f6 = f * 2.0f;
            rectF.set(i4, O, i4 + f6, f6 + O);
            this.G.arcTo(rectF, 180.0f, 90.0f);
        } else {
            this.G.lineTo(this.e[0], O);
        }
        this.G.close();
        canvas.drawPath(this.G, this.y);
    }

    public final void i(float f, int i, int i2, Canvas canvas) {
        float f2;
        float f3;
        float f4 = f(i, i2);
        if (f4 <= 0.0f) {
            return;
        }
        if (i == this.e[0]) {
            f2 = i + f4;
        } else {
            f2 = i - f4;
        }
        if (i2 == this.f[0]) {
            f3 = i2 + f4;
        } else {
            f3 = i2 - f4;
        }
        RectF rectF = this.F;
        rectF.set(f2 - f4, f3 - f4, f2 + f4, f3 + f4);
        canvas.drawArc(rectF, f, 90.0f, false, this.w);
    }

    public final int j() {
        for (int i = 0; i < this.a.c; i++) {
            if (e(i)) {
                return i;
            }
        }
        return -1;
    }

    public final int k() {
        for (int i = 0; i < this.a.b; i++) {
            if (t(i)) {
                return i;
            }
        }
        return -1;
    }

    public final boolean l() {
        dob dobVar = this.a;
        if (dobVar != null && this.h != null) {
            ArrayList arrayList = dobVar.g;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((LinkedHashSet) ((fg9) this.h).b).contains((TL_iv.pageTableCell) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final tq9 m(TL_iv.pageTableCell pagetablecell) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof tq9) {
                tq9 tq9Var = (tq9) childAt;
                if (tq9Var.b == pagetablecell) {
                    return tq9Var;
                }
            }
        }
        return null;
    }

    public final boolean n(int i) {
        if (i < 0 || i >= this.a.c) {
            return false;
        }
        for (int i2 = 0; i2 < this.a.b; i2++) {
            if (!p(i2, i)) {
                return false;
            }
        }
        return true;
    }

    public final boolean o(int i) {
        if (i < 0 || i >= this.a.b) {
            return false;
        }
        for (int i2 = 0; i2 < this.a.c; i2++) {
            if (!p(i, i2)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.a != null) {
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                View childAt = getChildAt(i5);
                if (childAt instanceof tq9) {
                    tq9 tq9Var = (tq9) childAt;
                    int b = this.a.b(tq9Var.b);
                    int a = this.a.a(tq9Var.b);
                    if (b >= 0 && a >= 0) {
                        int i6 = this.e[a];
                        int i7 = this.f[b];
                        tq9Var.layout(i6, i7, tq9Var.getMeasuredWidth() + i6, tq9Var.getMeasuredHeight() + i7);
                    }
                }
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int round;
        int i7;
        int i8;
        int i9;
        int ceil;
        float f = 20.0f;
        int M = gl.M(20.0f);
        int M2 = gl.M(4.0f);
        int M3 = gl.M(4.0f);
        int M4 = gl.M(10.0f);
        dob dobVar = this.a;
        if (dobVar != null && dobVar.b != 0 && dobVar.c != 0) {
            int size = (View.MeasureSpec.getSize(i) - M) - M3;
            dob dobVar2 = this.a;
            int i10 = dobVar2.b;
            int i11 = dobVar2.c;
            this.c = new int[i11];
            this.d = new int[i10];
            if (!dobVar2.a.compact) {
                f = 50.0f;
            }
            int M5 = gl.M(f);
            if (this.a.a.compact) {
                i3 = 5;
            } else {
                i3 = 12;
            }
            int M6 = gl.M(i3 << 1);
            if (i11 > 1) {
                i4 = Math.round(size * 0.8f);
            } else {
                i4 = size;
            }
            int max = Math.max(1, Math.max(M5, i4) - M6);
            ArrayList arrayList = new ArrayList();
            int i12 = 0;
            while (i12 < getChildCount()) {
                View childAt = getChildAt(i12);
                if (childAt instanceof tq9) {
                    tq9 tq9Var = (tq9) childAt;
                    wk9 wk9Var = tq9Var.a;
                    int a = this.a.a(tq9Var.b);
                    if (a >= 0 && a < i11) {
                        int i13 = i12;
                        Editable text = wk9Var.getText();
                        if (text == null) {
                            i7 = M;
                            i8 = M3;
                            ceil = 0;
                        } else {
                            i7 = M;
                            i8 = M3;
                            ceil = (int) Math.ceil(Layout.getDesiredWidth(text, wk9Var.getPaint()));
                        }
                        i9 = i13;
                        arrayList.add(n5f.b(text, wk9Var.getPaint(), a, dob.n(tq9Var.b), M6, max, ceil));
                        i12 = i9 + 1;
                        M = i7;
                        M3 = i8;
                    }
                }
                i7 = M;
                i8 = M3;
                i9 = i12;
                i12 = i9 + 1;
                M = i7;
                M3 = i8;
            }
            int i14 = M;
            int i15 = M3;
            System.arraycopy(n5f.a(i11, size, M5, arrayList), 0, this.c, 0, i11);
            int i16 = 0;
            for (int i17 : this.c) {
                i16 += i17;
            }
            if (i16 < size && i11 > 0) {
                int i18 = size - i16;
                for (int i19 = 0; i19 < i11; i19++) {
                    if (i19 == i11 - 1) {
                        round = i18;
                    } else {
                        round = Math.round((this.c[i19] * i18) / i16);
                    }
                    int[] iArr = this.c;
                    int i20 = iArr[i19] + round;
                    iArr[i19] = i20;
                    i18 -= round;
                    i16 -= i20 - round;
                }
            }
            for (int i21 = 0; i21 < getChildCount(); i21++) {
                View childAt2 = getChildAt(i21);
                if (childAt2 instanceof tq9) {
                    tq9 tq9Var2 = (tq9) childAt2;
                    int b = this.a.b(tq9Var2.b);
                    int a2 = this.a.a(tq9Var2.b);
                    int n = dob.n(tq9Var2.b);
                    int i22 = 0;
                    for (int i23 = a2; i23 < a2 + n && i23 < i11; i23++) {
                        i22 += this.c[i23];
                    }
                    tq9Var2.measure(View.MeasureSpec.makeMeasureSpec(i22, 1073741824), 0);
                    if (dob.o(tq9Var2.b) == 1) {
                        int measuredHeight = tq9Var2.getMeasuredHeight();
                        int[] iArr2 = this.d;
                        if (measuredHeight > iArr2[b]) {
                            iArr2[b] = tq9Var2.getMeasuredHeight();
                        }
                    }
                }
            }
            for (int i24 = 0; i24 < getChildCount(); i24++) {
                View childAt3 = getChildAt(i24);
                if (childAt3 instanceof tq9) {
                    tq9 tq9Var3 = (tq9) childAt3;
                    int b2 = this.a.b(tq9Var3.b);
                    int o = dob.o(tq9Var3.b);
                    if (o > 1) {
                        int i25 = b2;
                        int i26 = 0;
                        while (true) {
                            i5 = b2 + o;
                            if (i25 >= i5 || i25 >= i10) {
                                break;
                            }
                            i26 += this.d[i25];
                            i25++;
                        }
                        int measuredHeight2 = tq9Var3.getMeasuredHeight();
                        if (measuredHeight2 > i26) {
                            int i27 = measuredHeight2 - i26;
                            int max2 = i27 / Math.max(o, 1);
                            int max3 = i27 % Math.max(o, 1);
                            while (b2 < i5 && b2 < i10) {
                                int[] iArr3 = this.d;
                                int i28 = iArr3[b2];
                                if (max3 > 0) {
                                    i6 = 1;
                                } else {
                                    i6 = 0;
                                }
                                iArr3[b2] = i6 + max2 + i28;
                                if (max3 > 0) {
                                    max3--;
                                }
                                b2++;
                            }
                        }
                    }
                }
            }
            for (int i29 = 0; i29 < getChildCount(); i29++) {
                View childAt4 = getChildAt(i29);
                if (childAt4 instanceof tq9) {
                    tq9 tq9Var4 = (tq9) childAt4;
                    int b3 = this.a.b(tq9Var4.b);
                    int a3 = this.a.a(tq9Var4.b);
                    int n2 = dob.n(tq9Var4.b);
                    int o2 = dob.o(tq9Var4.b);
                    int i30 = 0;
                    for (int i31 = a3; i31 < a3 + n2 && i31 < i11; i31++) {
                        i30 += this.c[i31];
                    }
                    int i32 = 0;
                    for (int i33 = b3; i33 < b3 + o2 && i33 < i10; i33++) {
                        i32 += this.d[i33];
                    }
                    tq9Var4.measure(View.MeasureSpec.makeMeasureSpec(i30, 1073741824), View.MeasureSpec.makeMeasureSpec(i32, 1073741824));
                }
            }
            int[] iArr4 = new int[i11 + 1];
            this.e = iArr4;
            iArr4[0] = i14;
            int i34 = 0;
            while (i34 < i11) {
                int[] iArr5 = this.e;
                int i35 = i34 + 1;
                iArr5[i35] = iArr5[i34] + this.c[i34];
                i34 = i35;
            }
            int[] iArr6 = new int[i10 + 1];
            this.f = iArr6;
            iArr6[0] = M2;
            int i36 = 0;
            while (i36 < i10) {
                int[] iArr7 = this.f;
                int i37 = i36 + 1;
                iArr7[i37] = iArr7[i36] + this.d[i36];
                i36 = i37;
            }
            setMeasuredDimension(Math.max(this.e[i11] + i15, size + i14 + i15), this.f[i10] + M4);
            return;
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), M2 + M4);
        this.c = new int[0];
        this.d = new int[0];
        this.e = new int[0];
        this.f = new int[0];
    }

    public final boolean p(int i, int i2) {
        rq9 rq9Var;
        dob dobVar = this.a;
        if (dobVar != null && (rq9Var = this.h) != null && i >= 0 && i < dobVar.b && i2 >= 0 && i2 < dobVar.c) {
            return ((LinkedHashSet) ((fg9) rq9Var).b).contains(dobVar.d[i][i2]);
        }
        return false;
    }

    public final int q() {
        for (int i = this.a.c - 1; i >= 0; i--) {
            if (e(i)) {
                return i;
            }
        }
        return -1;
    }

    public final int r() {
        for (int i = this.a.b - 1; i >= 0; i--) {
            if (t(i)) {
                return i;
            }
        }
        return -1;
    }

    public final void s() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (getChildAt(childCount) instanceof tq9) {
                removeViewAt(childCount);
            }
        }
        dob dobVar = this.a;
        if (dobVar != null) {
            int size = dobVar.g.size();
            for (int i = 0; i < size; i++) {
                tq9 tq9Var = new tq9(getContext(), this.b);
                tq9Var.setCompact(this.a.a.compact);
                tq9Var.b((TL_iv.pageTableCell) this.a.g.get(i));
                addView(tq9Var);
            }
        }
    }

    public void setModel(dob dobVar) {
        this.a = dobVar;
        s();
    }

    public void setSelectionProvider(rq9 rq9Var) {
        this.h = rq9Var;
        invalidate();
    }

    public final boolean t(int i) {
        if (i >= 0 && i < this.a.b) {
            for (int i2 = 0; i2 < this.a.c; i2++) {
                if (p(i, i2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean u() {
        if (!l()) {
            return false;
        }
        boolean d = d(k(), r());
        boolean c = c(j(), q());
        if (d && !c) {
            return false;
        }
        return true;
    }

    public final boolean v() {
        if (!l()) {
            return false;
        }
        boolean d = d(k(), r());
        if (c(j(), q()) && !d) {
            return false;
        }
        return true;
    }
}
