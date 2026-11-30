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
public final class abb {
    public w86 a;
    public hm b;
    public final s86 c;
    public dm d;
    public StaticLayout e;
    public dm f;
    public StaticLayout g;
    public yab[] h;
    public final ArrayList i;
    public final Stack j;
    public final nk0 k;
    public int l;
    public int m;
    public CharSequence n;
    public xab o;
    public xab p;
    public boolean q;
    public final mm r;
    public final dd6 s;
    private Path t;
    public final AtomicReference u;
    public final bbb v;

    public abb(bbb bbbVar) {
        this.v = bbbVar;
        this.c = new s86(bbbVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new mm(bbbVar.L, 0L, 400L, v43.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new nk0(bbbVar, arrayList, new bna(this, (byte) 19));
        dd6 dd6Var = new dd6();
        this.s = dd6Var;
        dd6Var.l(this.t);
        dd6Var.j(4.0f);
        dd6Var.g(xrb.p1(0.3f, -1), xrb.p1(0.1f, -1), xrb.p1(0.2f, -1), xrb.p1(0.7f, -1));
        dd6Var.setCallback(bbbVar);
    }

    public final int a(int i) {
        int i2;
        xab xabVar = this.o;
        int i3 = 0;
        if (xabVar != null) {
            i2 = hl.M(8.0f) + xabVar.b();
        } else {
            i2 = 0;
        }
        xab xabVar2 = this.p;
        if (xabVar2 != null) {
            i3 = hl.M(8.0f) + xabVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        bbb bbbVar = this.v;
        if (staticLayout == null) {
            return i - ((bbbVar.H << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!bbbVar.b) {
            return i - ((bbbVar.H << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * bbbVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        bbb bbbVar = this.v;
        cbb cbbVar = bbbVar.L;
        float d = this.r.d(this.q);
        if (f > 0.0f) {
            float S1 = hl.S1(f, 0.7f * f, d);
            if (S1 >= 1.0f) {
                c(canvas, d);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, cbbVar.getWidth(), cbbVar.getHeight(), (int) (S1 * 255.0f), 31);
                c(canvas2, d);
                canvas2.restore();
            }
            if (d <= 0.0f && !this.q) {
                return;
            }
            dd6 dd6Var = this.s;
            dd6Var.setAlpha((int) (d * 255.0f * S1));
            dd6Var.draw(canvas2);
            bbbVar.invalidate();
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        bbb bbbVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = bbbVar.a;
        cbb cbbVar = bbbVar.L;
        if (this.o != null) {
            canvas.save();
            canvas.translate(bbbVar.G, bbbVar.H);
            xab xabVar = this.o;
            int width = bbbVar.getWidth();
            int i3 = bbbVar.G;
            xabVar.a(canvas, (width - i3) - i3);
            int b = this.o.b();
            canvas.restore();
            i = hl.M(8.0f) + b;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(bbbVar.G, bbbVar.H + i);
        if (this.c.g(canvas)) {
            bbbVar.invalidate();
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
            if (cbbVar.W.w()) {
                canvas.save();
                canvas.translate(bbbVar.G, bbbVar.H + i);
                cbbVar.W.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(bbbVar.G, bbbVar.H + i);
                d(this.g, canvas, arrayList3);
                dm update = hm.update(0, bbbVar, this.f, this.g);
                this.f = update;
                hm.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, bbbVar.G, bbbVar.H + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    yab[] yabVarArr = this.h;
                    if (i4 >= yabVarArr.length) {
                        break;
                    }
                    yab yabVar = yabVarArr[i4];
                    if (yabVar != null) {
                        canvas.save();
                        float f3 = yabVar.c;
                        float f4 = yabVar.e;
                        int i5 = (f3 > f4 ? 1 : (f3 == f4 ? 0 : -1));
                        float f5 = bbbVar.x;
                        if (i5 == 0) {
                            if (f5 != f2) {
                                canvas.translate(bbbVar.G + f4, bbbVar.H + i + yabVar.f);
                                canvas.saveLayerAlpha(0.0f, 0.0f, yabVar.b.getWidth(), yabVar.b.getHeight(), (int) (bbbVar.x * 255.0f), 31);
                                d(yabVar.b, canvas, arrayList);
                                if (z) {
                                    f(yabVar.b, bbbVar.G + yabVar.e, bbbVar.H + i + yabVar.f);
                                }
                                yabVar.b.draw(canvas);
                                dm update2 = hm.update(0, bbbVar, yabVar.a, yabVar.b);
                                yabVar.a = update2;
                                arrayList2 = arrayList;
                                i2 = i4;
                                hm.drawAnimatedEmojis(canvas, yabVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, bbbVar.x, porterDuffColorFilter);
                                canvas.restore();
                            }
                        } else {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float S1 = hl.S1(f3, f4, f5);
                            float S12 = hl.S1(yabVar.d, yabVar.f, v43.g.getInterpolation(bbbVar.x));
                            canvas.translate(bbbVar.G + S1, bbbVar.H + i + S12);
                            if (z) {
                                f(yabVar.b, bbbVar.G + S1, bbbVar.H + i + S12);
                            }
                            yabVar.b.draw(canvas);
                            dm update3 = hm.update(0, bbbVar, yabVar.a, yabVar.b);
                            yabVar.a = update3;
                            hm.drawAnimatedEmojis(canvas, yabVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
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
            canvas.translate(bbbVar.G, bbbVar.H + i);
            if (cbbVar.W.w()) {
                cbbVar.W.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            dm update4 = hm.update(0, bbbVar, this.d, this.e);
            this.d = update4;
            hm.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, bbbVar.G, bbbVar.H + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(bbbVar.G, (hl.V1(bbbVar.x, this.m, this.l) + bbbVar.H) - this.p.b());
            xab xabVar2 = this.p;
            int width2 = bbbVar.getWidth();
            int i6 = bbbVar.G;
            xabVar2.a(canvas, (width2 - i6) - i6);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            hta.h(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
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
        bbb bbbVar = this.v;
        cbb cbbVar = bbbVar.L;
        TextPaint textPaint = bbbVar.d;
        abb[] abbVarArr = bbbVar.r;
        TextPaint textPaint2 = bbbVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            xab xabVar = this.o;
            if (xabVar != null) {
                i6 = hl.M(4.0f) + xabVar.b();
                this.l = i6;
            } else {
                i6 = 0;
            }
            xab xabVar2 = this.p;
            if (xabVar2 != null) {
                i6 = jl9.v(4.0f, xabVar2.b(), i6);
                this.l = i6;
            }
            this.m = i6;
            if (this == abbVarArr[0]) {
                bbbVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = bbb.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        xab xabVar3 = this.o;
        if (xabVar3 != null) {
            i2 = hl.M(8.0f) + xabVar3.b();
        } else {
            i2 = 0;
        }
        xab xabVar4 = this.p;
        if (xabVar4 != null) {
            this.l = jl9.v(8.0f, xabVar4.b(), this.l);
        }
        this.l += i2;
        float measureText = textPaint2.measureText(" ");
        if (this.e.getLineCount() > 3) {
            z = true;
        } else {
            z = false;
        }
        bbbVar.b = z;
        if (z) {
            i3 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    bbbVar.b = false;
                }
            }
        } else {
            i3 = 3;
        }
        if (bbbVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == abbVarArr[0]) {
                String M0 = xd6.M0(2131745059, null);
                bbbVar.w = bbb.a(i, textPaint, M0);
                bbbVar.h = ((bbbVar.H + i2) + topPadding) - hl.O(0.3f);
                bbbVar.n = (bbbVar.G + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            xab xabVar5 = this.o;
            if (xabVar5 != null) {
                i4 = hl.M(8.0f) + xabVar5.b();
            } else {
                i4 = 0;
            }
            int i7 = topPadding2 + i4;
            xab xabVar6 = this.p;
            if (xabVar6 != null) {
                i5 = hl.M(8.0f) + xabVar6.b();
            } else {
                i5 = 0;
            }
            this.m = i7 + i5;
            this.g = bbb.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            hta.c(cbbVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i8 = 0;
                while (true) {
                    yab[] yabVarArr = this.h;
                    if (i8 >= yabVarArr.length) {
                        break;
                    }
                    yab yabVar = yabVarArr[i8];
                    if (yabVar != null) {
                        hm.release(cbbVar, yabVar.a);
                    }
                    i8++;
                }
            }
            this.h = new yab[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i9 = i3; i9 < this.e.getLineCount(); i9++) {
                    int lineStart = this.e.getLineStart(i9);
                    int lineEnd = this.e.getLineEnd(i9);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i9 - 3] = null;
                    } else {
                        StaticLayout a2 = bbb.a(i, textPaint2, subSequence);
                        ?? obj = new Object();
                        this.h[i9 - 3] = obj;
                        obj.b = a2;
                        obj.e = this.e.getLineLeft(i9);
                        obj.f = this.e.getTopPadding() + this.e.getLineTop(i9);
                        if (lineRight < bbbVar.n - hl.M(16.0f)) {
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
            if (this == abbVarArr[0]) {
                bbbVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            hta.c(bbbVar, this.e, stack, arrayList);
        }
        int i10 = bbbVar.G;
        int i11 = bbbVar.H;
        nk0 nk0Var = this.k;
        nk0Var.b = i10;
        nk0Var.c = i11;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3;
        float f4 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            bbb bbbVar = this.v;
            float f5 = lineLeft - (bbbVar.G / 3.0f);
            float lineRight = (bbbVar.G / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f4 = layout.getLineTop(i) - (bbbVar.H / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            if (i >= layout.getLineCount() - 1) {
                f3 = (bbbVar.H / 3.0f) + lineBottom;
            } else {
                f3 = lineBottom;
            }
            this.t.addRect(f + f5, f2 + f4, f + lineRight, f2 + f3, Path.Direction.CW);
            i++;
            f4 = f3;
        }
    }

    public final void g(CharSequence charSequence, xab xabVar, xab xabVar2) {
        this.n = charSequence;
        this.o = xabVar;
        this.p = xabVar2;
        bbb bbbVar = this.v;
        if (xabVar != null) {
            zab zabVar = new zab(this, (byte) 0);
            xabVar.r = bbbVar;
            xabVar.s = zabVar;
            new qe9(bbbVar);
            xabVar.j.setCallback(bbbVar);
            xabVar.h.a = bbbVar;
            xabVar.i.a = bbbVar;
            xabVar.c();
        }
        xab xabVar3 = this.p;
        if (xabVar3 != null) {
            zab zabVar2 = new zab(this, (byte) 1);
            xabVar3.r = bbbVar;
            xabVar3.s = zabVar2;
            new qe9(bbbVar);
            xabVar3.j.setCallback(bbbVar);
            xabVar3.h.a = bbbVar;
            xabVar3.i.a = bbbVar;
            xabVar3.c();
        }
        bbbVar.s = 0;
        bbbVar.requestLayout();
    }
}
