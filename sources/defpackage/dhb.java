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
public final class dhb {
    public hd6 a;
    public bn b;
    public final dd6 c;
    public xm d;
    public StaticLayout e;
    public xm f;
    public StaticLayout g;
    public bhb[] h;
    public final ArrayList i;
    public final Stack j;
    public final xl0 k;
    public int l;
    public int m;
    public CharSequence n;
    public ahb o;
    public ahb p;
    public boolean q;
    public final gn r;
    public final oh6 s;
    private Path t;
    public final AtomicReference u;
    public final ehb v;

    public dhb(ehb ehbVar) {
        this.v = ehbVar;
        this.c = new dd6(ehbVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new gn(ehbVar.L, 0L, 400L, f73.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new xl0(ehbVar, arrayList, new npa(this, (byte) 20));
        oh6 oh6Var = new oh6();
        this.s = oh6Var;
        oh6Var.m(this.t);
        oh6Var.k(4.0f);
        oh6Var.h(eyb.p1(0.3f, -1), eyb.p1(0.1f, -1), eyb.p1(0.2f, -1), eyb.p1(0.7f, -1));
        oh6Var.setCallback(ehbVar);
    }

    public final int a(int i) {
        int i2;
        ahb ahbVar = this.o;
        int i3 = 0;
        if (ahbVar != null) {
            i2 = bm.M(8.0f) + ahbVar.b();
        } else {
            i2 = 0;
        }
        ahb ahbVar2 = this.p;
        if (ahbVar2 != null) {
            i3 = bm.M(8.0f) + ahbVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        ehb ehbVar = this.v;
        if (staticLayout == null) {
            return i - ((ehbVar.H << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!ehbVar.b) {
            return i - ((ehbVar.H << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * ehbVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        ehb ehbVar = this.v;
        fhb fhbVar = ehbVar.L;
        float d = this.r.d(this.q);
        if (f > 0.0f) {
            float U1 = bm.U1(f, 0.7f * f, d);
            if (U1 >= 1.0f) {
                c(canvas, d);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, fhbVar.getWidth(), fhbVar.getHeight(), (int) (U1 * 255.0f), 31);
                c(canvas2, d);
                canvas2.restore();
            }
            if (d <= 0.0f && !this.q) {
                return;
            }
            oh6 oh6Var = this.s;
            oh6Var.setAlpha((int) (d * 255.0f * U1));
            oh6Var.draw(canvas2);
            ehbVar.invalidate();
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        ehb ehbVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = ehbVar.a;
        fhb fhbVar = ehbVar.L;
        if (this.o != null) {
            canvas.save();
            canvas.translate(ehbVar.G, ehbVar.H);
            ahb ahbVar = this.o;
            int width = ehbVar.getWidth();
            int i3 = ehbVar.G;
            ahbVar.a(canvas, (width - i3) - i3);
            int b = this.o.b();
            canvas.restore();
            i = bm.M(8.0f) + b;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(ehbVar.G, ehbVar.H + i);
        if (this.c.g(canvas)) {
            ehbVar.invalidate();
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
            if (fhbVar.W.w()) {
                canvas.save();
                canvas.translate(ehbVar.G, ehbVar.H + i);
                fhbVar.W.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(ehbVar.G, ehbVar.H + i);
                d(this.g, canvas, arrayList3);
                xm update = bn.update(0, ehbVar, this.f, this.g);
                this.f = update;
                bn.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, ehbVar.G, ehbVar.H + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    bhb[] bhbVarArr = this.h;
                    if (i4 >= bhbVarArr.length) {
                        break;
                    }
                    bhb bhbVar = bhbVarArr[i4];
                    if (bhbVar != null) {
                        canvas.save();
                        float f3 = bhbVar.c;
                        float f4 = bhbVar.e;
                        int i5 = (f3 > f4 ? 1 : (f3 == f4 ? 0 : -1));
                        float f5 = ehbVar.x;
                        if (i5 == 0) {
                            if (f5 != f2) {
                                canvas.translate(ehbVar.G + f4, ehbVar.H + i + bhbVar.f);
                                canvas.saveLayerAlpha(0.0f, 0.0f, bhbVar.b.getWidth(), bhbVar.b.getHeight(), (int) (ehbVar.x * 255.0f), 31);
                                d(bhbVar.b, canvas, arrayList);
                                if (z) {
                                    f(bhbVar.b, ehbVar.G + bhbVar.e, ehbVar.H + i + bhbVar.f);
                                }
                                bhbVar.b.draw(canvas);
                                xm update2 = bn.update(0, ehbVar, bhbVar.a, bhbVar.b);
                                bhbVar.a = update2;
                                arrayList2 = arrayList;
                                i2 = i4;
                                bn.drawAnimatedEmojis(canvas, bhbVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, ehbVar.x, porterDuffColorFilter);
                                canvas.restore();
                            }
                        } else {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float U1 = bm.U1(f3, f4, f5);
                            float U12 = bm.U1(bhbVar.d, bhbVar.f, f73.g.getInterpolation(ehbVar.x));
                            canvas.translate(ehbVar.G + U1, ehbVar.H + i + U12);
                            if (z) {
                                f(bhbVar.b, ehbVar.G + U1, ehbVar.H + i + U12);
                            }
                            bhbVar.b.draw(canvas);
                            xm update3 = bn.update(0, ehbVar, bhbVar.a, bhbVar.b);
                            bhbVar.a = update3;
                            bn.drawAnimatedEmojis(canvas, bhbVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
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
            canvas.translate(ehbVar.G, ehbVar.H + i);
            if (fhbVar.W.w()) {
                fhbVar.W.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            xm update4 = bn.update(0, ehbVar, this.d, this.e);
            this.d = update4;
            bn.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, ehbVar.G, ehbVar.H + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(ehbVar.G, (bm.X1(ehbVar.x, this.m, this.l) + ehbVar.H) - this.p.b());
            ahb ahbVar2 = this.p;
            int width2 = ehbVar.getWidth();
            int i6 = ehbVar.G;
            ahbVar2.a(canvas, (width2 - i6) - i6);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            dza.g(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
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
        ehb ehbVar = this.v;
        fhb fhbVar = ehbVar.L;
        TextPaint textPaint = ehbVar.d;
        dhb[] dhbVarArr = ehbVar.r;
        TextPaint textPaint2 = ehbVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            ahb ahbVar = this.o;
            if (ahbVar != null) {
                i6 = bm.M(4.0f) + ahbVar.b();
                this.l = i6;
            } else {
                i6 = 0;
            }
            ahb ahbVar2 = this.p;
            if (ahbVar2 != null) {
                i6 = qs9.v(4.0f, ahbVar2.b(), i6);
                this.l = i6;
            }
            this.m = i6;
            if (this == dhbVarArr[0]) {
                ehbVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = ehb.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        ahb ahbVar3 = this.o;
        if (ahbVar3 != null) {
            i2 = bm.M(8.0f) + ahbVar3.b();
        } else {
            i2 = 0;
        }
        ahb ahbVar4 = this.p;
        if (ahbVar4 != null) {
            this.l = qs9.v(8.0f, ahbVar4.b(), this.l);
        }
        this.l += i2;
        float measureText = textPaint2.measureText(" ");
        if (this.e.getLineCount() > 3) {
            z = true;
        } else {
            z = false;
        }
        ehbVar.b = z;
        if (z) {
            i3 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    ehbVar.b = false;
                }
            }
        } else {
            i3 = 3;
        }
        if (ehbVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == dhbVarArr[0]) {
                String M0 = ii6.M0(2131744973, null);
                ehbVar.w = ehb.a(i, textPaint, M0);
                ehbVar.h = ((ehbVar.H + i2) + topPadding) - bm.O(0.3f);
                ehbVar.n = (ehbVar.G + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            ahb ahbVar5 = this.o;
            if (ahbVar5 != null) {
                i4 = bm.M(8.0f) + ahbVar5.b();
            } else {
                i4 = 0;
            }
            int i7 = topPadding2 + i4;
            ahb ahbVar6 = this.p;
            if (ahbVar6 != null) {
                i5 = bm.M(8.0f) + ahbVar6.b();
            } else {
                i5 = 0;
            }
            this.m = i7 + i5;
            this.g = ehb.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            dza.c(fhbVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i8 = 0;
                while (true) {
                    bhb[] bhbVarArr = this.h;
                    if (i8 >= bhbVarArr.length) {
                        break;
                    }
                    bhb bhbVar = bhbVarArr[i8];
                    if (bhbVar != null) {
                        bn.release(fhbVar, bhbVar.a);
                    }
                    i8++;
                }
            }
            this.h = new bhb[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i9 = i3; i9 < this.e.getLineCount(); i9++) {
                    int lineStart = this.e.getLineStart(i9);
                    int lineEnd = this.e.getLineEnd(i9);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i9 - 3] = null;
                    } else {
                        StaticLayout a2 = ehb.a(i, textPaint2, subSequence);
                        ?? obj = new Object();
                        this.h[i9 - 3] = obj;
                        obj.b = a2;
                        obj.e = this.e.getLineLeft(i9);
                        obj.f = this.e.getTopPadding() + this.e.getLineTop(i9);
                        if (lineRight < ehbVar.n - bm.M(16.0f)) {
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
            if (this == dhbVarArr[0]) {
                ehbVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            dza.c(ehbVar, this.e, stack, arrayList);
        }
        int i10 = ehbVar.G;
        int i11 = ehbVar.H;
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
            ehb ehbVar = this.v;
            float f5 = lineLeft - (ehbVar.G / 3.0f);
            float lineRight = (ehbVar.G / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f4 = layout.getLineTop(i) - (ehbVar.H / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            if (i >= layout.getLineCount() - 1) {
                f3 = (ehbVar.H / 3.0f) + lineBottom;
            } else {
                f3 = lineBottom;
            }
            this.t.addRect(f + f5, f2 + f4, f + lineRight, f2 + f3, Path.Direction.CW);
            i++;
            f4 = f3;
        }
    }

    public final void g(CharSequence charSequence, ahb ahbVar, ahb ahbVar2) {
        this.n = charSequence;
        this.o = ahbVar;
        this.p = ahbVar2;
        ehb ehbVar = this.v;
        if (ahbVar != null) {
            chb chbVar = new chb(this, (byte) 0);
            ahbVar.r = ehbVar;
            ahbVar.s = chbVar;
            new ak9(ehbVar);
            ahbVar.j.setCallback(ehbVar);
            ahbVar.h.a = ehbVar;
            ahbVar.i.a = ehbVar;
            ahbVar.c();
        }
        ahb ahbVar3 = this.p;
        if (ahbVar3 != null) {
            chb chbVar2 = new chb(this, (byte) 1);
            ahbVar3.r = ehbVar;
            ahbVar3.s = chbVar2;
            new ak9(ehbVar);
            ahbVar3.j.setCallback(ehbVar);
            ahbVar3.h.a = ehbVar;
            ahbVar3.i.a = ehbVar;
            ahbVar3.c();
        }
        ehbVar.s = 0;
        ehbVar.requestLayout();
    }
}
