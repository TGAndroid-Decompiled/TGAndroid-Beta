package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuffColorFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicReference;
public final class chb {
    public gd6 a;
    public bn b;
    public final cd6 c;
    public xm d;
    public StaticLayout e;
    public xm f;
    public StaticLayout g;
    public ahb[] h;
    public final ArrayList i;
    public final Stack j;
    public final xl0 k;
    public int l;
    public int m;
    public CharSequence n;
    public zgb o;
    public zgb p;
    public boolean q;
    public final gn r;
    public final nh6 s;
    private Path t;
    public final AtomicReference u;
    public final dhb v;

    public chb(dhb dhbVar) {
        this.v = dhbVar;
        this.c = new cd6(dhbVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new gn(dhbVar.L, 0L, 400L, f73.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new xl0(dhbVar, arrayList, new mpa(this, (byte) 20));
        nh6 nh6Var = new nh6();
        this.s = nh6Var;
        nh6Var.m(this.t);
        nh6Var.k(4.0f);
        nh6Var.h(cyb.p1(0.3f, -1), cyb.p1(0.1f, -1), cyb.p1(0.2f, -1), cyb.p1(0.7f, -1));
        nh6Var.setCallback(dhbVar);
    }

    public final int a(int i) {
        int i2;
        zgb zgbVar = this.o;
        int i3 = 0;
        if (zgbVar != null) {
            i2 = bm.M(8.0f) + zgbVar.b();
        } else {
            i2 = 0;
        }
        zgb zgbVar2 = this.p;
        if (zgbVar2 != null) {
            i3 = bm.M(8.0f) + zgbVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        dhb dhbVar = this.v;
        if (staticLayout == null) {
            return i - ((dhbVar.H << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!dhbVar.b) {
            return i - ((dhbVar.H << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * dhbVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        dhb dhbVar = this.v;
        ehb ehbVar = dhbVar.L;
        float d = this.r.d(this.q);
        if (f > 0.0f) {
            float U1 = bm.U1(f, 0.7f * f, d);
            if (U1 >= 1.0f) {
                c(canvas, d);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, ehbVar.getWidth(), ehbVar.getHeight(), (int) (U1 * 255.0f), 31);
                c(canvas2, d);
                canvas2.restore();
            }
            if (d <= 0.0f && !this.q) {
                return;
            }
            nh6 nh6Var = this.s;
            nh6Var.setAlpha((int) (d * 255.0f * U1));
            nh6Var.draw(canvas2);
            dhbVar.invalidate();
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        dhb dhbVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = dhbVar.a;
        ehb ehbVar = dhbVar.L;
        if (this.o != null) {
            canvas.save();
            canvas.translate(dhbVar.G, dhbVar.H);
            zgb zgbVar = this.o;
            int width = dhbVar.getWidth();
            int i3 = dhbVar.G;
            zgbVar.a(canvas, (width - i3) - i3);
            int b = this.o.b();
            canvas.restore();
            i = bm.M(8.0f) + b;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(dhbVar.G, dhbVar.H + i);
        if (this.c.g(canvas)) {
            dhbVar.invalidate();
        }
        canvas.restore();
        float f2 = 0.0f;
        if (f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        this.t.rewind();
        ArrayList arrayList3 = this.i;
        if (arrayList3.isEmpty() && this.g != null) {
            if (ehbVar.W.w()) {
                canvas.save();
                canvas.translate(dhbVar.G, dhbVar.H + i);
                ehbVar.W.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(dhbVar.G, dhbVar.H + i);
                d(this.g, canvas, arrayList3);
                xm update = bn.update(0, dhbVar, this.f, this.g);
                this.f = update;
                bn.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, dhbVar.G, dhbVar.H + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    ahb[] ahbVarArr = this.h;
                    if (i4 >= ahbVarArr.length) {
                        break;
                    }
                    ahb ahbVar = ahbVarArr[i4];
                    if (ahbVar != null) {
                        canvas.save();
                        float f3 = ahbVar.c;
                        float f4 = ahbVar.e;
                        int i5 = (f3 > f4 ? 1 : (f3 == f4 ? 0 : -1));
                        float f5 = dhbVar.x;
                        if (i5 == 0) {
                            if (f5 != f2) {
                                canvas.translate(dhbVar.G + f4, dhbVar.H + i + ahbVar.f);
                                canvas.saveLayerAlpha(0.0f, 0.0f, ahbVar.b.getWidth(), ahbVar.b.getHeight(), (int) (dhbVar.x * 255.0f), 31);
                                d(ahbVar.b, canvas, arrayList);
                                if (z) {
                                    f(ahbVar.b, dhbVar.G + ahbVar.e, dhbVar.H + i + ahbVar.f);
                                }
                                ahbVar.b.draw(canvas);
                                xm update2 = bn.update(0, dhbVar, ahbVar.a, ahbVar.b);
                                ahbVar.a = update2;
                                arrayList2 = arrayList;
                                i2 = i4;
                                bn.drawAnimatedEmojis(canvas, ahbVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, dhbVar.x, porterDuffColorFilter);
                                canvas.restore();
                            }
                        } else {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float U1 = bm.U1(f3, f4, f5);
                            float U12 = bm.U1(ahbVar.d, ahbVar.f, f73.g.getInterpolation(dhbVar.x));
                            canvas.translate(dhbVar.G + U1, dhbVar.H + i + U12);
                            if (z) {
                                f(ahbVar.b, dhbVar.G + U1, dhbVar.H + i + U12);
                            }
                            ahbVar.b.draw(canvas);
                            xm update3 = bn.update(0, dhbVar, ahbVar.a, ahbVar.b);
                            ahbVar.a = update3;
                            bn.drawAnimatedEmojis(canvas, ahbVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                        }
                        canvas.restore();
                        i4 = i2 + 1;
                        arrayList = arrayList2;
                        f2 = 0.0f;
                    }
                    arrayList2 = arrayList;
                    i2 = i4;
                    i4 = i2 + 1;
                    arrayList = arrayList2;
                    f2 = 0.0f;
                }
            }
        } else if (this.e != null) {
            canvas.save();
            canvas.translate(dhbVar.G, dhbVar.H + i);
            if (ehbVar.W.w()) {
                ehbVar.W.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            xm update4 = bn.update(0, dhbVar, this.d, this.e);
            this.d = update4;
            bn.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, dhbVar.G, dhbVar.H + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(dhbVar.G, (bm.X1(dhbVar.x, this.m, this.l) + dhbVar.H) - this.p.b());
            zgb zgbVar2 = this.p;
            int width2 = dhbVar.getWidth();
            int i6 = dhbVar.G;
            zgbVar2.a(canvas, (width2 - i6) - i6);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            cza.g(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
        } else {
            staticLayout.draw(canvas);
        }
    }

    public final void e(int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        dhb dhbVar = this.v;
        ehb ehbVar = dhbVar.L;
        TextPaint textPaint = dhbVar.d;
        chb[] chbVarArr = dhbVar.r;
        TextPaint textPaint2 = dhbVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            zgb zgbVar = this.o;
            if (zgbVar != null) {
                i6 = bm.M(4.0f) + zgbVar.b();
                this.l = i6;
            } else {
                i6 = 0;
            }
            zgb zgbVar2 = this.p;
            if (zgbVar2 != null) {
                i6 = ps9.v(4.0f, zgbVar2.b(), i6);
                this.l = i6;
            }
            this.m = i6;
            if (this == chbVarArr[0]) {
                dhbVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = dhb.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        zgb zgbVar3 = this.o;
        if (zgbVar3 != null) {
            i2 = bm.M(8.0f) + zgbVar3.b();
        } else {
            i2 = 0;
        }
        zgb zgbVar4 = this.p;
        if (zgbVar4 != null) {
            this.l = ps9.v(8.0f, zgbVar4.b(), this.l);
        }
        this.l += i2;
        float measureText = textPaint2.measureText(" ");
        if (this.e.getLineCount() > 3) {
            z = true;
        } else {
            z = false;
        }
        dhbVar.b = z;
        if (z) {
            i3 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    dhbVar.b = false;
                }
            }
        } else {
            i3 = 3;
        }
        if (dhbVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == chbVarArr[0]) {
                String M0 = hi6.M0(2131744973, null);
                dhbVar.w = dhb.a(i, textPaint, M0);
                dhbVar.h = ((dhbVar.H + i2) + topPadding) - bm.O(0.3f);
                dhbVar.n = (dhbVar.G + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            zgb zgbVar5 = this.o;
            if (zgbVar5 != null) {
                i4 = bm.M(8.0f) + zgbVar5.b();
            } else {
                i4 = 0;
            }
            int i7 = topPadding2 + i4;
            zgb zgbVar6 = this.p;
            if (zgbVar6 != null) {
                i5 = bm.M(8.0f) + zgbVar6.b();
            } else {
                i5 = 0;
            }
            this.m = i7 + i5;
            this.g = dhb.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            cza.c(ehbVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i8 = 0;
                while (true) {
                    ahb[] ahbVarArr = this.h;
                    if (i8 >= ahbVarArr.length) {
                        break;
                    }
                    ahb ahbVar = ahbVarArr[i8];
                    if (ahbVar != null) {
                        bn.release(ehbVar, ahbVar.a);
                    }
                    i8++;
                }
            }
            this.h = new ahb[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i9 = i3; i9 < this.e.getLineCount(); i9++) {
                    int lineStart = this.e.getLineStart(i9);
                    int lineEnd = this.e.getLineEnd(i9);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i9 - 3] = null;
                    } else {
                        StaticLayout a2 = dhb.a(i, textPaint2, subSequence);
                        ?? obj = new Object();
                        this.h[i9 - 3] = obj;
                        obj.b = a2;
                        obj.e = this.e.getLineLeft(i9);
                        obj.f = this.e.getTopPadding() + this.e.getLineTop(i9);
                        if (lineRight < dhbVar.n - bm.M(16.0f)) {
                            obj.d = topPadding;
                            obj.c = lineRight;
                            lineRight = Math.abs(a2.getLineRight(0) - a2.getLineLeft(0)) + measureText + lineRight;
                        } else {
                            obj.d = obj.f;
                            obj.c = obj.e;
                        }
                    }
                }
            }
        } else {
            if (this == chbVarArr[0]) {
                dhbVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            cza.c(dhbVar, this.e, stack, arrayList);
        }
        int i10 = dhbVar.G;
        int i11 = dhbVar.H;
        xl0 xl0Var = this.k;
        xl0Var.b = i10;
        xl0Var.c = i11;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3;
        float f4 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            dhb dhbVar = this.v;
            float f5 = lineLeft - (dhbVar.G / 3.0f);
            float lineRight = (dhbVar.G / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f4 = layout.getLineTop(i) - (dhbVar.H / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            if (i >= layout.getLineCount() - 1) {
                f3 = (dhbVar.H / 3.0f) + lineBottom;
            } else {
                f3 = lineBottom;
            }
            this.t.addRect(f + f5, f2 + f4, f + lineRight, f2 + f3, Path.Direction.CW);
            i++;
            f4 = f3;
        }
    }

    public final void g(CharSequence charSequence, zgb zgbVar, zgb zgbVar2) {
        this.n = charSequence;
        this.o = zgbVar;
        this.p = zgbVar2;
        dhb dhbVar = this.v;
        if (zgbVar != null) {
            bhb bhbVar = new bhb(this, (byte) 0);
            zgbVar.r = dhbVar;
            zgbVar.s = bhbVar;
            new zj9(dhbVar);
            zgbVar.j.setCallback(dhbVar);
            zgbVar.h.a = dhbVar;
            zgbVar.i.a = dhbVar;
            zgbVar.c();
        }
        zgb zgbVar3 = this.p;
        if (zgbVar3 != null) {
            bhb bhbVar2 = new bhb(this, (byte) 1);
            zgbVar3.r = dhbVar;
            zgbVar3.s = bhbVar2;
            new zj9(dhbVar);
            zgbVar3.j.setCallback(dhbVar);
            zgbVar3.h.a = dhbVar;
            zgbVar3.i.a = dhbVar;
            zgbVar3.c();
        }
        dhbVar.s = 0;
        dhbVar.requestLayout();
    }
}
