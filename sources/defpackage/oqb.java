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
public final class oqb {
    public qj6 a;
    public ao b;
    public final mj6 c;
    public wn d;
    public StaticLayout e;
    public wn f;
    public StaticLayout g;
    public mqb[] h;
    public final ArrayList i;
    public final Stack j;
    public final kn0 k;
    public int l;
    public int m;
    public CharSequence n;
    public lqb o;
    public lqb p;
    public boolean q;
    public final go r;
    public final wn6 s;
    private Path t;
    public final AtomicReference u;
    public final pqb v;

    public oqb(pqb pqbVar) {
        this.v = pqbVar;
        this.c = new mj6(pqbVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new go(pqbVar.O, 0L, 400L, d93.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new kn0(pqbVar, arrayList, new qha(this, (byte) 27));
        wn6 wn6Var = new wn6();
        this.s = wn6Var;
        wn6Var.m(this.t);
        wn6Var.k(4.0f);
        wn6Var.h(ord.q1(0.3f, -1), ord.q1(0.1f, -1), ord.q1(0.2f, -1), ord.q1(0.7f, -1));
        wn6Var.setCallback(pqbVar);
    }

    public final int a(int i) {
        int i2;
        lqb lqbVar = this.o;
        int i3 = 0;
        if (lqbVar != null) {
            i2 = an.M(8.0f) + lqbVar.b();
        } else {
            i2 = 0;
        }
        lqb lqbVar2 = this.p;
        if (lqbVar2 != null) {
            i3 = an.M(8.0f) + lqbVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        pqb pqbVar = this.v;
        if (staticLayout == null) {
            return i - ((pqbVar.K << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!pqbVar.b) {
            return i - ((pqbVar.K << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * pqbVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        pqb pqbVar = this.v;
        qqb qqbVar = pqbVar.O;
        float e = this.r.e(this.q);
        if (f > 0.0f) {
            float V1 = an.V1(f, 0.7f * f, e);
            if (V1 >= 1.0f) {
                c(canvas, e);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, qqbVar.getWidth(), qqbVar.getHeight(), (int) (V1 * 255.0f), 31);
                c(canvas2, e);
                canvas2.restore();
            }
            if (e <= 0.0f && !this.q) {
                return;
            }
            wn6 wn6Var = this.s;
            wn6Var.setAlpha((int) (e * 255.0f * V1));
            wn6Var.draw(canvas2);
            pqbVar.invalidate();
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        pqb pqbVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = pqbVar.a;
        qqb qqbVar = pqbVar.O;
        if (this.o != null) {
            canvas.save();
            canvas.translate(pqbVar.J, pqbVar.K);
            lqb lqbVar = this.o;
            int width = pqbVar.getWidth();
            int i3 = pqbVar.J;
            lqbVar.a(canvas, (width - i3) - i3);
            int b = this.o.b();
            canvas.restore();
            i = an.M(8.0f) + b;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(pqbVar.J, pqbVar.K + i);
        if (this.c.g(canvas)) {
            pqbVar.invalidate();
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
            if (qqbVar.c0.w()) {
                canvas.save();
                canvas.translate(pqbVar.J, pqbVar.K + i);
                qqbVar.c0.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(pqbVar.J, pqbVar.K + i);
                d(this.g, canvas, arrayList3);
                wn update = ao.update(0, pqbVar, this.f, this.g);
                this.f = update;
                ao.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, pqbVar.J, pqbVar.K + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    mqb[] mqbVarArr = this.h;
                    if (i4 >= mqbVarArr.length) {
                        break;
                    }
                    mqb mqbVar = mqbVarArr[i4];
                    if (mqbVar != null) {
                        canvas.save();
                        float f3 = mqbVar.c;
                        float f4 = mqbVar.e;
                        int i5 = (f3 > f4 ? 1 : (f3 == f4 ? 0 : -1));
                        float f5 = pqbVar.x;
                        if (i5 == 0) {
                            if (f5 != f2) {
                                canvas.translate(pqbVar.J + f4, pqbVar.K + i + mqbVar.f);
                                canvas.saveLayerAlpha(0.0f, 0.0f, mqbVar.b.getWidth(), mqbVar.b.getHeight(), (int) (pqbVar.x * 255.0f), 31);
                                d(mqbVar.b, canvas, arrayList);
                                if (z) {
                                    f(mqbVar.b, pqbVar.J + mqbVar.e, pqbVar.K + i + mqbVar.f);
                                }
                                mqbVar.b.draw(canvas);
                                wn update2 = ao.update(0, pqbVar, mqbVar.a, mqbVar.b);
                                mqbVar.a = update2;
                                arrayList2 = arrayList;
                                i2 = i4;
                                ao.drawAnimatedEmojis(canvas, mqbVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, pqbVar.x, porterDuffColorFilter);
                                canvas.restore();
                            }
                        } else {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float V1 = an.V1(f3, f4, f5);
                            float V12 = an.V1(mqbVar.d, mqbVar.f, d93.g.getInterpolation(pqbVar.x));
                            canvas.translate(pqbVar.J + V1, pqbVar.K + i + V12);
                            if (z) {
                                f(mqbVar.b, pqbVar.J + V1, pqbVar.K + i + V12);
                            }
                            mqbVar.b.draw(canvas);
                            wn update3 = ao.update(0, pqbVar, mqbVar.a, mqbVar.b);
                            mqbVar.a = update3;
                            ao.drawAnimatedEmojis(canvas, mqbVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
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
            canvas.translate(pqbVar.J, pqbVar.K + i);
            if (qqbVar.c0.w()) {
                qqbVar.c0.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            wn update4 = ao.update(0, pqbVar, this.d, this.e);
            this.d = update4;
            ao.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, pqbVar.J, pqbVar.K + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(pqbVar.J, (an.Y1(pqbVar.x, this.m, this.l) + pqbVar.K) - this.p.b());
            lqb lqbVar2 = this.p;
            int width2 = pqbVar.getWidth();
            int i6 = pqbVar.J;
            lqbVar2.a(canvas, (width2 - i6) - i6);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            r8b.g(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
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
        pqb pqbVar = this.v;
        qqb qqbVar = pqbVar.O;
        TextPaint textPaint = pqbVar.d;
        oqb[] oqbVarArr = pqbVar.r;
        TextPaint textPaint2 = pqbVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            lqb lqbVar = this.o;
            if (lqbVar != null) {
                i6 = an.M(4.0f) + lqbVar.b();
                this.l = i6;
            } else {
                i6 = 0;
            }
            lqb lqbVar2 = this.p;
            if (lqbVar2 != null) {
                i6 = de9.v(4.0f, lqbVar2.b(), i6);
                this.l = i6;
            }
            this.m = i6;
            if (this == oqbVarArr[0]) {
                pqbVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = pqb.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        lqb lqbVar3 = this.o;
        if (lqbVar3 != null) {
            i2 = an.M(8.0f) + lqbVar3.b();
        } else {
            i2 = 0;
        }
        lqb lqbVar4 = this.p;
        if (lqbVar4 != null) {
            this.l = de9.v(8.0f, lqbVar4.b(), this.l);
        }
        this.l += i2;
        float measureText = textPaint2.measureText(" ");
        if (this.e.getLineCount() > 3) {
            z = true;
        } else {
            z = false;
        }
        pqbVar.b = z;
        if (z) {
            i3 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    pqbVar.b = false;
                }
            }
        } else {
            i3 = 3;
        }
        if (pqbVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == oqbVarArr[0]) {
                String M0 = qo6.M0(2131744895, null);
                pqbVar.w = pqb.a(i, textPaint, M0);
                pqbVar.h = ((pqbVar.K + i2) + topPadding) - an.O(0.3f);
                pqbVar.n = (pqbVar.J + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            lqb lqbVar5 = this.o;
            if (lqbVar5 != null) {
                i4 = an.M(8.0f) + lqbVar5.b();
            } else {
                i4 = 0;
            }
            int i7 = topPadding2 + i4;
            lqb lqbVar6 = this.p;
            if (lqbVar6 != null) {
                i5 = an.M(8.0f) + lqbVar6.b();
            } else {
                i5 = 0;
            }
            this.m = i7 + i5;
            this.g = pqb.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            r8b.c(qqbVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i8 = 0;
                while (true) {
                    mqb[] mqbVarArr = this.h;
                    if (i8 >= mqbVarArr.length) {
                        break;
                    }
                    mqb mqbVar = mqbVarArr[i8];
                    if (mqbVar != null) {
                        ao.release(qqbVar, mqbVar.a);
                    }
                    i8++;
                }
            }
            this.h = new mqb[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i9 = i3; i9 < this.e.getLineCount(); i9++) {
                    int lineStart = this.e.getLineStart(i9);
                    int lineEnd = this.e.getLineEnd(i9);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i9 - 3] = null;
                    } else {
                        StaticLayout a2 = pqb.a(i, textPaint2, subSequence);
                        ?? obj = new Object();
                        this.h[i9 - 3] = obj;
                        obj.b = a2;
                        obj.e = this.e.getLineLeft(i9);
                        obj.f = this.e.getTopPadding() + this.e.getLineTop(i9);
                        if (lineRight < pqbVar.n - an.M(16.0f)) {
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
            if (this == oqbVarArr[0]) {
                pqbVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            r8b.c(pqbVar, this.e, stack, arrayList);
        }
        int i10 = pqbVar.J;
        int i11 = pqbVar.K;
        kn0 kn0Var = this.k;
        kn0Var.b = i10;
        kn0Var.c = i11;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3;
        float f4 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            pqb pqbVar = this.v;
            float f5 = lineLeft - (pqbVar.J / 3.0f);
            float lineRight = (pqbVar.J / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f4 = layout.getLineTop(i) - (pqbVar.K / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            if (i >= layout.getLineCount() - 1) {
                f3 = (pqbVar.K / 3.0f) + lineBottom;
            } else {
                f3 = lineBottom;
            }
            this.t.addRect(f + f5, f2 + f4, f + lineRight, f2 + f3, Path.Direction.CW);
            i++;
            f4 = f3;
        }
    }

    public final void g(CharSequence charSequence, lqb lqbVar, lqb lqbVar2) {
        this.n = charSequence;
        this.o = lqbVar;
        this.p = lqbVar2;
        pqb pqbVar = this.v;
        if (lqbVar != null) {
            nqb nqbVar = new nqb(this, (byte) 0);
            lqbVar.r = pqbVar;
            lqbVar.s = nqbVar;
            new ms9(pqbVar);
            lqbVar.j.setCallback(pqbVar);
            lqbVar.h.a = pqbVar;
            lqbVar.i.a = pqbVar;
            lqbVar.c();
        }
        lqb lqbVar3 = this.p;
        if (lqbVar3 != null) {
            nqb nqbVar2 = new nqb(this, (byte) 1);
            lqbVar3.r = pqbVar;
            lqbVar3.s = nqbVar2;
            new ms9(pqbVar);
            lqbVar3.j.setCallback(pqbVar);
            lqbVar3.h.a = pqbVar;
            lqbVar3.i.a = pqbVar;
            lqbVar3.c();
        }
        pqbVar.s = 0;
        pqbVar.requestLayout();
    }
}
