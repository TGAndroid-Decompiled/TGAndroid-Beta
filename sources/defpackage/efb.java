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
public final class efb {
    public ld6 a;
    public nn b;
    public final hd6 c;
    public jn d;
    public StaticLayout e;
    public jn f;
    public StaticLayout g;
    public cfb[] h;
    public final ArrayList i;
    public final Stack j;
    public final om0 k;
    public int l;
    public int m;
    public CharSequence n;
    public bfb o;
    public bfb p;
    public boolean q;
    public final sn r;
    public final qh6 s;
    private Path t;
    public final AtomicReference u;
    public final ffb v;

    public efb(ffb ffbVar) {
        this.v = ffbVar;
        this.c = new hd6(ffbVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new sn(ffbVar.O, 0L, 400L, h63.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new om0(ffbVar, arrayList, new saa(this, (byte) 25));
        qh6 qh6Var = new qh6();
        this.s = qh6Var;
        qh6Var.m(this.t);
        qh6Var.k(4.0f);
        qh6Var.h(aje.q1(0.3f, -1), aje.q1(0.1f, -1), aje.q1(0.2f, -1), aje.q1(0.7f, -1));
        qh6Var.setCallback(ffbVar);
    }

    public final int a(int i) {
        int i2;
        bfb bfbVar = this.o;
        int i3 = 0;
        if (bfbVar != null) {
            i2 = nm.M(8.0f) + bfbVar.b();
        } else {
            i2 = 0;
        }
        bfb bfbVar2 = this.p;
        if (bfbVar2 != null) {
            i3 = nm.M(8.0f) + bfbVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        ffb ffbVar = this.v;
        if (staticLayout == null) {
            return i - ((ffbVar.K << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!ffbVar.b) {
            return i - ((ffbVar.K << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * ffbVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        ffb ffbVar = this.v;
        gfb gfbVar = ffbVar.O;
        float e = this.r.e(this.q);
        if (f > 0.0f) {
            float V1 = nm.V1(f, 0.7f * f, e);
            if (V1 >= 1.0f) {
                c(canvas, e);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, gfbVar.getWidth(), gfbVar.getHeight(), (int) (V1 * 255.0f), 31);
                c(canvas2, e);
                canvas2.restore();
            }
            if (e <= 0.0f && !this.q) {
                return;
            }
            qh6 qh6Var = this.s;
            qh6Var.setAlpha((int) (e * 255.0f * V1));
            qh6Var.draw(canvas2);
            ffbVar.invalidate();
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        ffb ffbVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = ffbVar.a;
        gfb gfbVar = ffbVar.O;
        if (this.o != null) {
            canvas.save();
            canvas.translate(ffbVar.J, ffbVar.K);
            bfb bfbVar = this.o;
            int width = ffbVar.getWidth();
            int i3 = ffbVar.J;
            bfbVar.a(canvas, (width - i3) - i3);
            int b = this.o.b();
            canvas.restore();
            i = nm.M(8.0f) + b;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(ffbVar.J, ffbVar.K + i);
        if (this.c.g(canvas)) {
            ffbVar.invalidate();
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
            if (gfbVar.c0.w()) {
                canvas.save();
                canvas.translate(ffbVar.J, ffbVar.K + i);
                gfbVar.c0.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(ffbVar.J, ffbVar.K + i);
                d(this.g, canvas, arrayList3);
                jn update = nn.update(0, ffbVar, this.f, this.g);
                this.f = update;
                nn.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, ffbVar.J, ffbVar.K + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    cfb[] cfbVarArr = this.h;
                    if (i4 >= cfbVarArr.length) {
                        break;
                    }
                    cfb cfbVar = cfbVarArr[i4];
                    if (cfbVar != null) {
                        canvas.save();
                        float f3 = cfbVar.c;
                        float f4 = cfbVar.e;
                        int i5 = (f3 > f4 ? 1 : (f3 == f4 ? 0 : -1));
                        float f5 = ffbVar.x;
                        if (i5 == 0) {
                            if (f5 != f2) {
                                canvas.translate(ffbVar.J + f4, ffbVar.K + i + cfbVar.f);
                                canvas.saveLayerAlpha(0.0f, 0.0f, cfbVar.b.getWidth(), cfbVar.b.getHeight(), (int) (ffbVar.x * 255.0f), 31);
                                d(cfbVar.b, canvas, arrayList);
                                if (z) {
                                    f(cfbVar.b, ffbVar.J + cfbVar.e, ffbVar.K + i + cfbVar.f);
                                }
                                cfbVar.b.draw(canvas);
                                jn update2 = nn.update(0, ffbVar, cfbVar.a, cfbVar.b);
                                cfbVar.a = update2;
                                arrayList2 = arrayList;
                                i2 = i4;
                                nn.drawAnimatedEmojis(canvas, cfbVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, ffbVar.x, porterDuffColorFilter);
                                canvas.restore();
                            }
                        } else {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float V1 = nm.V1(f3, f4, f5);
                            float V12 = nm.V1(cfbVar.d, cfbVar.f, h63.g.getInterpolation(ffbVar.x));
                            canvas.translate(ffbVar.J + V1, ffbVar.K + i + V12);
                            if (z) {
                                f(cfbVar.b, ffbVar.J + V1, ffbVar.K + i + V12);
                            }
                            cfbVar.b.draw(canvas);
                            jn update3 = nn.update(0, ffbVar, cfbVar.a, cfbVar.b);
                            cfbVar.a = update3;
                            nn.drawAnimatedEmojis(canvas, cfbVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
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
            canvas.translate(ffbVar.J, ffbVar.K + i);
            if (gfbVar.c0.w()) {
                gfbVar.c0.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            jn update4 = nn.update(0, ffbVar, this.d, this.e);
            this.d = update4;
            nn.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, ffbVar.J, ffbVar.K + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(ffbVar.J, (nm.Y1(ffbVar.x, this.m, this.l) + ffbVar.K) - this.p.b());
            bfb bfbVar2 = this.p;
            int width2 = ffbVar.getWidth();
            int i6 = ffbVar.J;
            bfbVar2.a(canvas, (width2 - i6) - i6);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            pxa.g(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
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
        ffb ffbVar = this.v;
        gfb gfbVar = ffbVar.O;
        TextPaint textPaint = ffbVar.d;
        efb[] efbVarArr = ffbVar.r;
        TextPaint textPaint2 = ffbVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            bfb bfbVar = this.o;
            if (bfbVar != null) {
                i6 = nm.M(4.0f) + bfbVar.b();
                this.l = i6;
            } else {
                i6 = 0;
            }
            bfb bfbVar2 = this.p;
            if (bfbVar2 != null) {
                i6 = g59.v(4.0f, bfbVar2.b(), i6);
                this.l = i6;
            }
            this.m = i6;
            if (this == efbVarArr[0]) {
                ffbVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = ffb.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        bfb bfbVar3 = this.o;
        if (bfbVar3 != null) {
            i2 = nm.M(8.0f) + bfbVar3.b();
        } else {
            i2 = 0;
        }
        bfb bfbVar4 = this.p;
        if (bfbVar4 != null) {
            this.l = g59.v(8.0f, bfbVar4.b(), this.l);
        }
        this.l += i2;
        float measureText = textPaint2.measureText(" ");
        if (this.e.getLineCount() > 3) {
            z = true;
        } else {
            z = false;
        }
        ffbVar.b = z;
        if (z) {
            i3 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    ffbVar.b = false;
                }
            }
        } else {
            i3 = 3;
        }
        if (ffbVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == efbVarArr[0]) {
                String M0 = ki6.M0(2131744895, null);
                ffbVar.w = ffb.a(i, textPaint, M0);
                ffbVar.h = ((ffbVar.K + i2) + topPadding) - nm.O(0.3f);
                ffbVar.n = (ffbVar.J + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            bfb bfbVar5 = this.o;
            if (bfbVar5 != null) {
                i4 = nm.M(8.0f) + bfbVar5.b();
            } else {
                i4 = 0;
            }
            int i7 = topPadding2 + i4;
            bfb bfbVar6 = this.p;
            if (bfbVar6 != null) {
                i5 = nm.M(8.0f) + bfbVar6.b();
            } else {
                i5 = 0;
            }
            this.m = i7 + i5;
            this.g = ffb.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            pxa.c(gfbVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i8 = 0;
                while (true) {
                    cfb[] cfbVarArr = this.h;
                    if (i8 >= cfbVarArr.length) {
                        break;
                    }
                    cfb cfbVar = cfbVarArr[i8];
                    if (cfbVar != null) {
                        nn.release(gfbVar, cfbVar.a);
                    }
                    i8++;
                }
            }
            this.h = new cfb[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i9 = i3; i9 < this.e.getLineCount(); i9++) {
                    int lineStart = this.e.getLineStart(i9);
                    int lineEnd = this.e.getLineEnd(i9);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i9 - 3] = null;
                    } else {
                        StaticLayout a2 = ffb.a(i, textPaint2, subSequence);
                        ?? obj = new Object();
                        this.h[i9 - 3] = obj;
                        obj.b = a2;
                        obj.e = this.e.getLineLeft(i9);
                        obj.f = this.e.getTopPadding() + this.e.getLineTop(i9);
                        if (lineRight < ffbVar.n - nm.M(16.0f)) {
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
            if (this == efbVarArr[0]) {
                ffbVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            pxa.c(ffbVar, this.e, stack, arrayList);
        }
        int i10 = ffbVar.J;
        int i11 = ffbVar.K;
        om0 om0Var = this.k;
        om0Var.b = i10;
        om0Var.c = i11;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3;
        float f4 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            ffb ffbVar = this.v;
            float f5 = lineLeft - (ffbVar.J / 3.0f);
            float lineRight = (ffbVar.J / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f4 = layout.getLineTop(i) - (ffbVar.K / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            if (i >= layout.getLineCount() - 1) {
                f3 = (ffbVar.K / 3.0f) + lineBottom;
            } else {
                f3 = lineBottom;
            }
            this.t.addRect(f + f5, f2 + f4, f + lineRight, f2 + f3, Path.Direction.CW);
            i++;
            f4 = f3;
        }
    }

    public final void g(CharSequence charSequence, bfb bfbVar, bfb bfbVar2) {
        this.n = charSequence;
        this.o = bfbVar;
        this.p = bfbVar2;
        ffb ffbVar = this.v;
        if (bfbVar != null) {
            dfb dfbVar = new dfb(this, (byte) 0);
            bfbVar.r = ffbVar;
            bfbVar.s = dfbVar;
            new ij9(ffbVar);
            bfbVar.j.setCallback(ffbVar);
            bfbVar.h.a = ffbVar;
            bfbVar.i.a = ffbVar;
            bfbVar.c();
        }
        bfb bfbVar3 = this.p;
        if (bfbVar3 != null) {
            dfb dfbVar2 = new dfb(this, (byte) 1);
            bfbVar3.r = ffbVar;
            bfbVar3.s = dfbVar2;
            new ij9(ffbVar);
            bfbVar3.j.setCallback(ffbVar);
            bfbVar3.h.a = ffbVar;
            bfbVar3.i.a = ffbVar;
            bfbVar3.c();
        }
        ffbVar.s = 0;
        ffbVar.requestLayout();
    }
}
