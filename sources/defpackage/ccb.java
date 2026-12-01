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
public final class ccb {
    public u96 a;
    public gm b;
    public final q96 c;
    public cm d;
    public StaticLayout e;
    public cm f;
    public StaticLayout g;
    public acb[] h;
    public final ArrayList i;
    public final Stack j;
    public final yk0 k;
    public int l;
    public int m;
    public CharSequence n;
    public zbb o;
    public zbb p;
    public boolean q;
    public final lm r;
    public final ae6 s;
    private Path t;
    public final AtomicReference u;
    public final dcb v;

    public ccb(dcb dcbVar) {
        this.v = dcbVar;
        this.c = new q96(dcbVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new lm(dcbVar.L, 0L, 400L, q53.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new yk0(dcbVar, arrayList, new zka(this, (byte) 20));
        ae6 ae6Var = new ae6();
        this.s = ae6Var;
        ae6Var.l(this.t);
        ae6Var.j(4.0f);
        ae6Var.g(zsb.p1(0.3f, -1), zsb.p1(0.1f, -1), zsb.p1(0.2f, -1), zsb.p1(0.7f, -1));
        ae6Var.setCallback(dcbVar);
    }

    public final int a(int i) {
        int i2;
        zbb zbbVar = this.o;
        int i3 = 0;
        if (zbbVar != null) {
            i2 = gl.M(8.0f) + zbbVar.b();
        } else {
            i2 = 0;
        }
        zbb zbbVar2 = this.p;
        if (zbbVar2 != null) {
            i3 = gl.M(8.0f) + zbbVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        dcb dcbVar = this.v;
        if (staticLayout == null) {
            return i - ((dcbVar.H << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!dcbVar.b) {
            return i - ((dcbVar.H << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * dcbVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        dcb dcbVar = this.v;
        ecb ecbVar = dcbVar.L;
        float d = this.r.d(this.q);
        if (f > 0.0f) {
            float S1 = gl.S1(f, 0.7f * f, d);
            if (S1 >= 1.0f) {
                c(canvas, d);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, ecbVar.getWidth(), ecbVar.getHeight(), (int) (S1 * 255.0f), 31);
                c(canvas2, d);
                canvas2.restore();
            }
            if (d <= 0.0f && !this.q) {
                return;
            }
            ae6 ae6Var = this.s;
            ae6Var.setAlpha((int) (d * 255.0f * S1));
            ae6Var.draw(canvas2);
            dcbVar.invalidate();
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        dcb dcbVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = dcbVar.a;
        ecb ecbVar = dcbVar.L;
        if (this.o != null) {
            canvas.save();
            canvas.translate(dcbVar.G, dcbVar.H);
            zbb zbbVar = this.o;
            int width = dcbVar.getWidth();
            int i3 = dcbVar.G;
            zbbVar.a(canvas, (width - i3) - i3);
            int b = this.o.b();
            canvas.restore();
            i = gl.M(8.0f) + b;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(dcbVar.G, dcbVar.H + i);
        if (this.c.g(canvas)) {
            dcbVar.invalidate();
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
            if (ecbVar.W.w()) {
                canvas.save();
                canvas.translate(dcbVar.G, dcbVar.H + i);
                ecbVar.W.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(dcbVar.G, dcbVar.H + i);
                d(this.g, canvas, arrayList3);
                cm update = gm.update(0, dcbVar, this.f, this.g);
                this.f = update;
                gm.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, dcbVar.G, dcbVar.H + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    acb[] acbVarArr = this.h;
                    if (i4 >= acbVarArr.length) {
                        break;
                    }
                    acb acbVar = acbVarArr[i4];
                    if (acbVar != null) {
                        canvas.save();
                        float f3 = acbVar.c;
                        float f4 = acbVar.e;
                        int i5 = (f3 > f4 ? 1 : (f3 == f4 ? 0 : -1));
                        float f5 = dcbVar.x;
                        if (i5 == 0) {
                            if (f5 != f2) {
                                canvas.translate(dcbVar.G + f4, dcbVar.H + i + acbVar.f);
                                canvas.saveLayerAlpha(0.0f, 0.0f, acbVar.b.getWidth(), acbVar.b.getHeight(), (int) (dcbVar.x * 255.0f), 31);
                                d(acbVar.b, canvas, arrayList);
                                if (z) {
                                    f(acbVar.b, dcbVar.G + acbVar.e, dcbVar.H + i + acbVar.f);
                                }
                                acbVar.b.draw(canvas);
                                cm update2 = gm.update(0, dcbVar, acbVar.a, acbVar.b);
                                acbVar.a = update2;
                                arrayList2 = arrayList;
                                i2 = i4;
                                gm.drawAnimatedEmojis(canvas, acbVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, dcbVar.x, porterDuffColorFilter);
                                canvas.restore();
                            }
                        } else {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float S1 = gl.S1(f3, f4, f5);
                            float S12 = gl.S1(acbVar.d, acbVar.f, q53.g.getInterpolation(dcbVar.x));
                            canvas.translate(dcbVar.G + S1, dcbVar.H + i + S12);
                            if (z) {
                                f(acbVar.b, dcbVar.G + S1, dcbVar.H + i + S12);
                            }
                            acbVar.b.draw(canvas);
                            cm update3 = gm.update(0, dcbVar, acbVar.a, acbVar.b);
                            acbVar.a = update3;
                            gm.drawAnimatedEmojis(canvas, acbVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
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
            canvas.translate(dcbVar.G, dcbVar.H + i);
            if (ecbVar.W.w()) {
                ecbVar.W.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            cm update4 = gm.update(0, dcbVar, this.d, this.e);
            this.d = update4;
            gm.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, dcbVar.G, dcbVar.H + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(dcbVar.G, (gl.V1(dcbVar.x, this.m, this.l) + dcbVar.H) - this.p.b());
            zbb zbbVar2 = this.p;
            int width2 = dcbVar.getWidth();
            int i6 = dcbVar.G;
            zbbVar2.a(canvas, (width2 - i6) - i6);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            iua.h(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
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
        dcb dcbVar = this.v;
        ecb ecbVar = dcbVar.L;
        TextPaint textPaint = dcbVar.d;
        ccb[] ccbVarArr = dcbVar.r;
        TextPaint textPaint2 = dcbVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            zbb zbbVar = this.o;
            if (zbbVar != null) {
                i6 = gl.M(4.0f) + zbbVar.b();
                this.l = i6;
            } else {
                i6 = 0;
            }
            zbb zbbVar2 = this.p;
            if (zbbVar2 != null) {
                i6 = jm9.v(4.0f, zbbVar2.b(), i6);
                this.l = i6;
            }
            this.m = i6;
            if (this == ccbVarArr[0]) {
                dcbVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = dcb.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        zbb zbbVar3 = this.o;
        if (zbbVar3 != null) {
            i2 = gl.M(8.0f) + zbbVar3.b();
        } else {
            i2 = 0;
        }
        zbb zbbVar4 = this.p;
        if (zbbVar4 != null) {
            this.l = jm9.v(8.0f, zbbVar4.b(), this.l);
        }
        this.l += i2;
        float measureText = textPaint2.measureText(" ");
        if (this.e.getLineCount() > 3) {
            z = true;
        } else {
            z = false;
        }
        dcbVar.b = z;
        if (z) {
            i3 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    dcbVar.b = false;
                }
            }
        } else {
            i3 = 3;
        }
        if (dcbVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == ccbVarArr[0]) {
                String M0 = ue6.M0(2131745059, null);
                dcbVar.w = dcb.a(i, textPaint, M0);
                dcbVar.h = ((dcbVar.H + i2) + topPadding) - gl.O(0.3f);
                dcbVar.n = (dcbVar.G + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            zbb zbbVar5 = this.o;
            if (zbbVar5 != null) {
                i4 = gl.M(8.0f) + zbbVar5.b();
            } else {
                i4 = 0;
            }
            int i7 = topPadding2 + i4;
            zbb zbbVar6 = this.p;
            if (zbbVar6 != null) {
                i5 = gl.M(8.0f) + zbbVar6.b();
            } else {
                i5 = 0;
            }
            this.m = i7 + i5;
            this.g = dcb.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            iua.c(ecbVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i8 = 0;
                while (true) {
                    acb[] acbVarArr = this.h;
                    if (i8 >= acbVarArr.length) {
                        break;
                    }
                    acb acbVar = acbVarArr[i8];
                    if (acbVar != null) {
                        gm.release(ecbVar, acbVar.a);
                    }
                    i8++;
                }
            }
            this.h = new acb[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i9 = i3; i9 < this.e.getLineCount(); i9++) {
                    int lineStart = this.e.getLineStart(i9);
                    int lineEnd = this.e.getLineEnd(i9);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i9 - 3] = null;
                    } else {
                        StaticLayout a2 = dcb.a(i, textPaint2, subSequence);
                        ?? obj = new Object();
                        this.h[i9 - 3] = obj;
                        obj.b = a2;
                        obj.e = this.e.getLineLeft(i9);
                        obj.f = this.e.getTopPadding() + this.e.getLineTop(i9);
                        if (lineRight < dcbVar.n - gl.M(16.0f)) {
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
            if (this == ccbVarArr[0]) {
                dcbVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            iua.c(dcbVar, this.e, stack, arrayList);
        }
        int i10 = dcbVar.G;
        int i11 = dcbVar.H;
        yk0 yk0Var = this.k;
        yk0Var.b = i10;
        yk0Var.c = i11;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3;
        float f4 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            dcb dcbVar = this.v;
            float f5 = lineLeft - (dcbVar.G / 3.0f);
            float lineRight = (dcbVar.G / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f4 = layout.getLineTop(i) - (dcbVar.H / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            if (i >= layout.getLineCount() - 1) {
                f3 = (dcbVar.H / 3.0f) + lineBottom;
            } else {
                f3 = lineBottom;
            }
            this.t.addRect(f + f5, f2 + f4, f + lineRight, f2 + f3, Path.Direction.CW);
            i++;
            f4 = f3;
        }
    }

    public final void g(CharSequence charSequence, zbb zbbVar, zbb zbbVar2) {
        this.n = charSequence;
        this.o = zbbVar;
        this.p = zbbVar2;
        dcb dcbVar = this.v;
        if (zbbVar != null) {
            bcb bcbVar = new bcb(this, (byte) 0);
            zbbVar.r = dcbVar;
            zbbVar.s = bcbVar;
            new qf9(dcbVar);
            zbbVar.j.setCallback(dcbVar);
            zbbVar.h.a = dcbVar;
            zbbVar.i.a = dcbVar;
            zbbVar.c();
        }
        zbb zbbVar3 = this.p;
        if (zbbVar3 != null) {
            bcb bcbVar2 = new bcb(this, (byte) 1);
            zbbVar3.r = dcbVar;
            zbbVar3.s = bcbVar2;
            new qf9(dcbVar);
            zbbVar3.j.setCallback(dcbVar);
            zbbVar3.h.a = dcbVar;
            zbbVar3.i.a = dcbVar;
            zbbVar3.c();
        }
        dcbVar.s = 0;
        dcbVar.requestLayout();
    }
}
