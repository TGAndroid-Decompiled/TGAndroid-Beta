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
public final class fhb {
    public jd6 a;
    public bn b;
    public final fd6 c;
    public xm d;
    public StaticLayout e;
    public xm f;
    public StaticLayout g;
    public dhb[] h;
    public final ArrayList i;
    public final Stack j;
    public final xl0 k;
    public int l;
    public int m;
    public CharSequence n;
    public chb o;
    public chb p;
    public boolean q;
    public final gn r;
    public final qh6 s;
    private Path t;
    public final AtomicReference u;
    public final ghb v;

    public fhb(ghb ghbVar) {
        this.v = ghbVar;
        this.c = new fd6(ghbVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new gn(ghbVar.L, 0L, 400L, f73.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new xl0(ghbVar, arrayList, new ppa(this, (byte) 20));
        qh6 qh6Var = new qh6();
        this.s = qh6Var;
        qh6Var.m(this.t);
        qh6Var.k(4.0f);
        qh6Var.h(gyb.p1(0.3f, -1), gyb.p1(0.1f, -1), gyb.p1(0.2f, -1), gyb.p1(0.7f, -1));
        qh6Var.setCallback(ghbVar);
    }

    public final int a(int i) {
        int i2;
        chb chbVar = this.o;
        int i3 = 0;
        if (chbVar != null) {
            i2 = bm.M(8.0f) + chbVar.b();
        } else {
            i2 = 0;
        }
        chb chbVar2 = this.p;
        if (chbVar2 != null) {
            i3 = bm.M(8.0f) + chbVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        ghb ghbVar = this.v;
        if (staticLayout == null) {
            return i - ((ghbVar.H << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!ghbVar.b) {
            return i - ((ghbVar.H << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * ghbVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        ghb ghbVar = this.v;
        hhb hhbVar = ghbVar.L;
        float d = this.r.d(this.q);
        if (f > 0.0f) {
            float U1 = bm.U1(f, 0.7f * f, d);
            if (U1 >= 1.0f) {
                c(canvas, d);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, hhbVar.getWidth(), hhbVar.getHeight(), (int) (U1 * 255.0f), 31);
                c(canvas2, d);
                canvas2.restore();
            }
            if (d <= 0.0f && !this.q) {
                return;
            }
            qh6 qh6Var = this.s;
            qh6Var.setAlpha((int) (d * 255.0f * U1));
            qh6Var.draw(canvas2);
            ghbVar.invalidate();
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        ghb ghbVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = ghbVar.a;
        hhb hhbVar = ghbVar.L;
        if (this.o != null) {
            canvas.save();
            canvas.translate(ghbVar.G, ghbVar.H);
            chb chbVar = this.o;
            int width = ghbVar.getWidth();
            int i3 = ghbVar.G;
            chbVar.a(canvas, (width - i3) - i3);
            int b = this.o.b();
            canvas.restore();
            i = bm.M(8.0f) + b;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(ghbVar.G, ghbVar.H + i);
        if (this.c.g(canvas)) {
            ghbVar.invalidate();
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
            if (hhbVar.W.w()) {
                canvas.save();
                canvas.translate(ghbVar.G, ghbVar.H + i);
                hhbVar.W.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(ghbVar.G, ghbVar.H + i);
                d(this.g, canvas, arrayList3);
                xm update = bn.update(0, ghbVar, this.f, this.g);
                this.f = update;
                bn.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, ghbVar.G, ghbVar.H + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    dhb[] dhbVarArr = this.h;
                    if (i4 >= dhbVarArr.length) {
                        break;
                    }
                    dhb dhbVar = dhbVarArr[i4];
                    if (dhbVar != null) {
                        canvas.save();
                        float f3 = dhbVar.c;
                        float f4 = dhbVar.e;
                        int i5 = (f3 > f4 ? 1 : (f3 == f4 ? 0 : -1));
                        float f5 = ghbVar.x;
                        if (i5 == 0) {
                            if (f5 != f2) {
                                canvas.translate(ghbVar.G + f4, ghbVar.H + i + dhbVar.f);
                                canvas.saveLayerAlpha(0.0f, 0.0f, dhbVar.b.getWidth(), dhbVar.b.getHeight(), (int) (ghbVar.x * 255.0f), 31);
                                d(dhbVar.b, canvas, arrayList);
                                if (z) {
                                    f(dhbVar.b, ghbVar.G + dhbVar.e, ghbVar.H + i + dhbVar.f);
                                }
                                dhbVar.b.draw(canvas);
                                xm update2 = bn.update(0, ghbVar, dhbVar.a, dhbVar.b);
                                dhbVar.a = update2;
                                arrayList2 = arrayList;
                                i2 = i4;
                                bn.drawAnimatedEmojis(canvas, dhbVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, ghbVar.x, porterDuffColorFilter);
                                canvas.restore();
                            }
                        } else {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float U1 = bm.U1(f3, f4, f5);
                            float U12 = bm.U1(dhbVar.d, dhbVar.f, f73.g.getInterpolation(ghbVar.x));
                            canvas.translate(ghbVar.G + U1, ghbVar.H + i + U12);
                            if (z) {
                                f(dhbVar.b, ghbVar.G + U1, ghbVar.H + i + U12);
                            }
                            dhbVar.b.draw(canvas);
                            xm update3 = bn.update(0, ghbVar, dhbVar.a, dhbVar.b);
                            dhbVar.a = update3;
                            bn.drawAnimatedEmojis(canvas, dhbVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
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
            canvas.translate(ghbVar.G, ghbVar.H + i);
            if (hhbVar.W.w()) {
                hhbVar.W.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            xm update4 = bn.update(0, ghbVar, this.d, this.e);
            this.d = update4;
            bn.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, ghbVar.G, ghbVar.H + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(ghbVar.G, (bm.X1(ghbVar.x, this.m, this.l) + ghbVar.H) - this.p.b());
            chb chbVar2 = this.p;
            int width2 = ghbVar.getWidth();
            int i6 = ghbVar.G;
            chbVar2.a(canvas, (width2 - i6) - i6);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            fza.g(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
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
        ghb ghbVar = this.v;
        hhb hhbVar = ghbVar.L;
        TextPaint textPaint = ghbVar.d;
        fhb[] fhbVarArr = ghbVar.r;
        TextPaint textPaint2 = ghbVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            chb chbVar = this.o;
            if (chbVar != null) {
                i6 = bm.M(4.0f) + chbVar.b();
                this.l = i6;
            } else {
                i6 = 0;
            }
            chb chbVar2 = this.p;
            if (chbVar2 != null) {
                i6 = ss9.v(4.0f, chbVar2.b(), i6);
                this.l = i6;
            }
            this.m = i6;
            if (this == fhbVarArr[0]) {
                ghbVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = ghb.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        chb chbVar3 = this.o;
        if (chbVar3 != null) {
            i2 = bm.M(8.0f) + chbVar3.b();
        } else {
            i2 = 0;
        }
        chb chbVar4 = this.p;
        if (chbVar4 != null) {
            this.l = ss9.v(8.0f, chbVar4.b(), this.l);
        }
        this.l += i2;
        float measureText = textPaint2.measureText(" ");
        if (this.e.getLineCount() > 3) {
            z = true;
        } else {
            z = false;
        }
        ghbVar.b = z;
        if (z) {
            i3 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    ghbVar.b = false;
                }
            }
        } else {
            i3 = 3;
        }
        if (ghbVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == fhbVarArr[0]) {
                String M0 = ki6.M0(2131744973, null);
                ghbVar.w = ghb.a(i, textPaint, M0);
                ghbVar.h = ((ghbVar.H + i2) + topPadding) - bm.O(0.3f);
                ghbVar.n = (ghbVar.G + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            chb chbVar5 = this.o;
            if (chbVar5 != null) {
                i4 = bm.M(8.0f) + chbVar5.b();
            } else {
                i4 = 0;
            }
            int i7 = topPadding2 + i4;
            chb chbVar6 = this.p;
            if (chbVar6 != null) {
                i5 = bm.M(8.0f) + chbVar6.b();
            } else {
                i5 = 0;
            }
            this.m = i7 + i5;
            this.g = ghb.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            fza.c(hhbVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i8 = 0;
                while (true) {
                    dhb[] dhbVarArr = this.h;
                    if (i8 >= dhbVarArr.length) {
                        break;
                    }
                    dhb dhbVar = dhbVarArr[i8];
                    if (dhbVar != null) {
                        bn.release(hhbVar, dhbVar.a);
                    }
                    i8++;
                }
            }
            this.h = new dhb[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i9 = i3; i9 < this.e.getLineCount(); i9++) {
                    int lineStart = this.e.getLineStart(i9);
                    int lineEnd = this.e.getLineEnd(i9);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i9 - 3] = null;
                    } else {
                        StaticLayout a2 = ghb.a(i, textPaint2, subSequence);
                        ?? obj = new Object();
                        this.h[i9 - 3] = obj;
                        obj.b = a2;
                        obj.e = this.e.getLineLeft(i9);
                        obj.f = this.e.getTopPadding() + this.e.getLineTop(i9);
                        if (lineRight < ghbVar.n - bm.M(16.0f)) {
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
            if (this == fhbVarArr[0]) {
                ghbVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            fza.c(ghbVar, this.e, stack, arrayList);
        }
        int i10 = ghbVar.G;
        int i11 = ghbVar.H;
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
            ghb ghbVar = this.v;
            float f5 = lineLeft - (ghbVar.G / 3.0f);
            float lineRight = (ghbVar.G / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f4 = layout.getLineTop(i) - (ghbVar.H / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            if (i >= layout.getLineCount() - 1) {
                f3 = (ghbVar.H / 3.0f) + lineBottom;
            } else {
                f3 = lineBottom;
            }
            this.t.addRect(f + f5, f2 + f4, f + lineRight, f2 + f3, Path.Direction.CW);
            i++;
            f4 = f3;
        }
    }

    public final void g(CharSequence charSequence, chb chbVar, chb chbVar2) {
        this.n = charSequence;
        this.o = chbVar;
        this.p = chbVar2;
        ghb ghbVar = this.v;
        if (chbVar != null) {
            ehb ehbVar = new ehb(this, (byte) 0);
            chbVar.r = ghbVar;
            chbVar.s = ehbVar;
            new ck9(ghbVar);
            chbVar.j.setCallback(ghbVar);
            chbVar.h.a = ghbVar;
            chbVar.i.a = ghbVar;
            chbVar.c();
        }
        chb chbVar3 = this.p;
        if (chbVar3 != null) {
            ehb ehbVar2 = new ehb(this, (byte) 1);
            chbVar3.r = ghbVar;
            chbVar3.s = ehbVar2;
            new ck9(ghbVar);
            chbVar3.j.setCallback(ghbVar);
            chbVar3.h.a = ghbVar;
            chbVar3.i.a = ghbVar;
            chbVar3.c();
        }
        ghbVar.s = 0;
        ghbVar.requestLayout();
    }
}
