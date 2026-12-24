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
public final class vqb {
    public wj6 a;
    public co b;
    public final sj6 c;
    public yn d;
    public StaticLayout e;
    public yn f;
    public StaticLayout g;
    public tqb[] h;
    public final ArrayList i;
    public final Stack j;
    public final on0 k;
    public int l;
    public int m;
    public CharSequence n;
    public sqb o;
    public sqb p;
    public boolean q;
    public final io r;
    public final do6 s;
    private Path t;
    public final AtomicReference u;
    public final wqb v;

    public vqb(wqb wqbVar) {
        this.v = wqbVar;
        this.c = new sj6(wqbVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new io(wqbVar.O, 0L, 400L, m93.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new on0(wqbVar, arrayList, new wka(this, (byte) 26));
        do6 do6Var = new do6();
        this.s = do6Var;
        do6Var.m(this.t);
        do6Var.k(4.0f);
        do6Var.h(l8c.q1(0.3f, -1), l8c.q1(0.1f, -1), l8c.q1(0.2f, -1), l8c.q1(0.7f, -1));
        do6Var.setCallback(wqbVar);
    }

    public final int a(int i) {
        int i2;
        sqb sqbVar = this.o;
        int i3 = 0;
        if (sqbVar != null) {
            i2 = cn.M(8.0f) + sqbVar.b();
        } else {
            i2 = 0;
        }
        sqb sqbVar2 = this.p;
        if (sqbVar2 != null) {
            i3 = cn.M(8.0f) + sqbVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        wqb wqbVar = this.v;
        if (staticLayout == null) {
            return i - ((wqbVar.K << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!wqbVar.b) {
            return i - ((wqbVar.K << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * wqbVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        wqb wqbVar = this.v;
        xqb xqbVar = wqbVar.O;
        float e = this.r.e(this.q);
        if (f > 0.0f) {
            float V1 = cn.V1(f, 0.7f * f, e);
            if (V1 >= 1.0f) {
                c(canvas, e);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, xqbVar.getWidth(), xqbVar.getHeight(), (int) (V1 * 255.0f), 31);
                c(canvas2, e);
                canvas2.restore();
            }
            if (e <= 0.0f && !this.q) {
                return;
            }
            do6 do6Var = this.s;
            do6Var.setAlpha((int) (e * 255.0f * V1));
            do6Var.draw(canvas2);
            wqbVar.invalidate();
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        wqb wqbVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = wqbVar.a;
        xqb xqbVar = wqbVar.O;
        if (this.o != null) {
            canvas.save();
            canvas.translate(wqbVar.J, wqbVar.K);
            sqb sqbVar = this.o;
            int width = wqbVar.getWidth();
            int i3 = wqbVar.J;
            sqbVar.a(canvas, (width - i3) - i3);
            int b = this.o.b();
            canvas.restore();
            i = cn.M(8.0f) + b;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(wqbVar.J, wqbVar.K + i);
        if (this.c.g(canvas)) {
            wqbVar.invalidate();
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
            if (xqbVar.c0.w()) {
                canvas.save();
                canvas.translate(wqbVar.J, wqbVar.K + i);
                xqbVar.c0.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(wqbVar.J, wqbVar.K + i);
                d(this.g, canvas, arrayList3);
                yn update = co.update(0, wqbVar, this.f, this.g);
                this.f = update;
                co.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, wqbVar.J, wqbVar.K + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    tqb[] tqbVarArr = this.h;
                    if (i4 >= tqbVarArr.length) {
                        break;
                    }
                    tqb tqbVar = tqbVarArr[i4];
                    if (tqbVar != null) {
                        canvas.save();
                        float f3 = tqbVar.c;
                        float f4 = tqbVar.e;
                        int i5 = (f3 > f4 ? 1 : (f3 == f4 ? 0 : -1));
                        float f5 = wqbVar.x;
                        if (i5 == 0) {
                            if (f5 != f2) {
                                canvas.translate(wqbVar.J + f4, wqbVar.K + i + tqbVar.f);
                                canvas.saveLayerAlpha(0.0f, 0.0f, tqbVar.b.getWidth(), tqbVar.b.getHeight(), (int) (wqbVar.x * 255.0f), 31);
                                d(tqbVar.b, canvas, arrayList);
                                if (z) {
                                    f(tqbVar.b, wqbVar.J + tqbVar.e, wqbVar.K + i + tqbVar.f);
                                }
                                tqbVar.b.draw(canvas);
                                yn update2 = co.update(0, wqbVar, tqbVar.a, tqbVar.b);
                                tqbVar.a = update2;
                                arrayList2 = arrayList;
                                i2 = i4;
                                co.drawAnimatedEmojis(canvas, tqbVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, wqbVar.x, porterDuffColorFilter);
                                canvas.restore();
                            }
                        } else {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float V1 = cn.V1(f3, f4, f5);
                            float V12 = cn.V1(tqbVar.d, tqbVar.f, m93.g.getInterpolation(wqbVar.x));
                            canvas.translate(wqbVar.J + V1, wqbVar.K + i + V12);
                            if (z) {
                                f(tqbVar.b, wqbVar.J + V1, wqbVar.K + i + V12);
                            }
                            tqbVar.b.draw(canvas);
                            yn update3 = co.update(0, wqbVar, tqbVar.a, tqbVar.b);
                            tqbVar.a = update3;
                            co.drawAnimatedEmojis(canvas, tqbVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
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
            canvas.translate(wqbVar.J, wqbVar.K + i);
            if (xqbVar.c0.w()) {
                xqbVar.c0.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            yn update4 = co.update(0, wqbVar, this.d, this.e);
            this.d = update4;
            co.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, wqbVar.J, wqbVar.K + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(wqbVar.J, (cn.Y1(wqbVar.x, this.m, this.l) + wqbVar.K) - this.p.b());
            sqb sqbVar2 = this.p;
            int width2 = wqbVar.getWidth();
            int i6 = wqbVar.J;
            sqbVar2.a(canvas, (width2 - i6) - i6);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            y8b.g(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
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
        wqb wqbVar = this.v;
        xqb xqbVar = wqbVar.O;
        TextPaint textPaint = wqbVar.d;
        vqb[] vqbVarArr = wqbVar.r;
        TextPaint textPaint2 = wqbVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            sqb sqbVar = this.o;
            if (sqbVar != null) {
                i6 = cn.M(4.0f) + sqbVar.b();
                this.l = i6;
            } else {
                i6 = 0;
            }
            sqb sqbVar2 = this.p;
            if (sqbVar2 != null) {
                i6 = dg9.w(4.0f, sqbVar2.b(), i6);
                this.l = i6;
            }
            this.m = i6;
            if (this == vqbVarArr[0]) {
                wqbVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = wqb.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        sqb sqbVar3 = this.o;
        if (sqbVar3 != null) {
            i2 = cn.M(8.0f) + sqbVar3.b();
        } else {
            i2 = 0;
        }
        sqb sqbVar4 = this.p;
        if (sqbVar4 != null) {
            this.l = dg9.w(8.0f, sqbVar4.b(), this.l);
        }
        this.l += i2;
        float measureText = textPaint2.measureText(" ");
        if (this.e.getLineCount() > 3) {
            z = true;
        } else {
            z = false;
        }
        wqbVar.b = z;
        if (z) {
            i3 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    wqbVar.b = false;
                }
            }
        } else {
            i3 = 3;
        }
        if (wqbVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == vqbVarArr[0]) {
                String M0 = xo6.M0(2131744892, null);
                wqbVar.w = wqb.a(i, textPaint, M0);
                wqbVar.h = ((wqbVar.K + i2) + topPadding) - cn.O(0.3f);
                wqbVar.n = (wqbVar.J + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            sqb sqbVar5 = this.o;
            if (sqbVar5 != null) {
                i4 = cn.M(8.0f) + sqbVar5.b();
            } else {
                i4 = 0;
            }
            int i7 = topPadding2 + i4;
            sqb sqbVar6 = this.p;
            if (sqbVar6 != null) {
                i5 = cn.M(8.0f) + sqbVar6.b();
            } else {
                i5 = 0;
            }
            this.m = i7 + i5;
            this.g = wqb.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            y8b.c(xqbVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i8 = 0;
                while (true) {
                    tqb[] tqbVarArr = this.h;
                    if (i8 >= tqbVarArr.length) {
                        break;
                    }
                    tqb tqbVar = tqbVarArr[i8];
                    if (tqbVar != null) {
                        co.release(xqbVar, tqbVar.a);
                    }
                    i8++;
                }
            }
            this.h = new tqb[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i9 = i3; i9 < this.e.getLineCount(); i9++) {
                    int lineStart = this.e.getLineStart(i9);
                    int lineEnd = this.e.getLineEnd(i9);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i9 - 3] = null;
                    } else {
                        StaticLayout a2 = wqb.a(i, textPaint2, subSequence);
                        ?? obj = new Object();
                        this.h[i9 - 3] = obj;
                        obj.b = a2;
                        obj.e = this.e.getLineLeft(i9);
                        obj.f = this.e.getTopPadding() + this.e.getLineTop(i9);
                        if (lineRight < wqbVar.n - cn.M(16.0f)) {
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
            if (this == vqbVarArr[0]) {
                wqbVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            y8b.c(wqbVar, this.e, stack, arrayList);
        }
        int i10 = wqbVar.J;
        int i11 = wqbVar.K;
        on0 on0Var = this.k;
        on0Var.b = i10;
        on0Var.c = i11;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3;
        float f4 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            wqb wqbVar = this.v;
            float f5 = lineLeft - (wqbVar.J / 3.0f);
            float lineRight = (wqbVar.J / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f4 = layout.getLineTop(i) - (wqbVar.K / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            if (i >= layout.getLineCount() - 1) {
                f3 = (wqbVar.K / 3.0f) + lineBottom;
            } else {
                f3 = lineBottom;
            }
            this.t.addRect(f + f5, f2 + f4, f + lineRight, f2 + f3, Path.Direction.CW);
            i++;
            f4 = f3;
        }
    }

    public final void g(CharSequence charSequence, sqb sqbVar, sqb sqbVar2) {
        this.n = charSequence;
        this.o = sqbVar;
        this.p = sqbVar2;
        wqb wqbVar = this.v;
        if (sqbVar != null) {
            uqb uqbVar = new uqb(this, (byte) 0);
            sqbVar.r = wqbVar;
            sqbVar.s = uqbVar;
            new ss9(wqbVar);
            sqbVar.j.setCallback(wqbVar);
            sqbVar.h.a = wqbVar;
            sqbVar.i.a = wqbVar;
            sqbVar.c();
        }
        sqb sqbVar3 = this.p;
        if (sqbVar3 != null) {
            uqb uqbVar2 = new uqb(this, (byte) 1);
            sqbVar3.r = wqbVar;
            sqbVar3.s = uqbVar2;
            new ss9(wqbVar);
            sqbVar3.j.setCallback(wqbVar);
            sqbVar3.h.a = wqbVar;
            sqbVar3.i.a = wqbVar;
            sqbVar3.c();
        }
        wqbVar.s = 0;
        wqbVar.requestLayout();
    }
}
