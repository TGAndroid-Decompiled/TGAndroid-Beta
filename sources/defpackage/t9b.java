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
public final class t9b {
    public ba6 a;
    public pn b;
    public final x96 c;
    public ln d;
    public StaticLayout e;
    public ln f;
    public StaticLayout g;
    public r9b[] h;
    public final ArrayList i;
    public final Stack j;
    public final im0 k;
    public int l;
    public int m;
    public CharSequence n;
    public q9b o;
    public q9b p;
    public boolean q;
    public final un r;
    public final ge6 s;
    private Path t;
    public final AtomicReference u;
    public final u9b v;

    public t9b(u9b u9bVar) {
        this.v = u9bVar;
        this.c = new x96(u9bVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new un(u9bVar.O, 0L, 400L, t43.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new im0(u9bVar, arrayList, new i9b(this, (byte) 1));
        ge6 ge6Var = new ge6();
        this.s = ge6Var;
        ge6Var.l(this.t);
        ge6Var.j(4.0f);
        ge6Var.g(ave.q1(0.3f, -1), ave.q1(0.1f, -1), ave.q1(0.2f, -1), ave.q1(0.7f, -1));
        ge6Var.setCallback(u9bVar);
    }

    public final int a(int i) {
        int i2;
        q9b q9bVar = this.o;
        int i3 = 0;
        if (q9bVar != null) {
            i2 = pm.M(8.0f) + q9bVar.b();
        } else {
            i2 = 0;
        }
        q9b q9bVar2 = this.p;
        if (q9bVar2 != null) {
            i3 = pm.M(8.0f) + q9bVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        u9b u9bVar = this.v;
        if (staticLayout == null) {
            return i - ((u9bVar.K << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!u9bVar.b) {
            return i - ((u9bVar.K << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * u9bVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        u9b u9bVar = this.v;
        v9b v9bVar = u9bVar.O;
        float e = this.r.e(this.q);
        if (f > 0.0f) {
            float V1 = pm.V1(f, 0.7f * f, e);
            if (V1 >= 1.0f) {
                c(canvas, e);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, v9bVar.getWidth(), v9bVar.getHeight(), (int) (V1 * 255.0f), 31);
                c(canvas2, e);
                canvas2.restore();
            }
            if (e <= 0.0f && !this.q) {
                return;
            }
            ge6 ge6Var = this.s;
            ge6Var.setAlpha((int) (e * 255.0f * V1));
            ge6Var.draw(canvas2);
            u9bVar.invalidate();
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        u9b u9bVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = u9bVar.a;
        v9b v9bVar = u9bVar.O;
        if (this.o != null) {
            canvas.save();
            canvas.translate(u9bVar.J, u9bVar.K);
            q9b q9bVar = this.o;
            int width = u9bVar.getWidth();
            int i3 = u9bVar.J;
            q9bVar.a(canvas, (width - i3) - i3);
            int b = this.o.b();
            canvas.restore();
            i = pm.M(8.0f) + b;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(u9bVar.J, u9bVar.K + i);
        if (this.c.g(canvas)) {
            u9bVar.invalidate();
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
            if (v9bVar.c0.w()) {
                canvas.save();
                canvas.translate(u9bVar.J, u9bVar.K + i);
                v9bVar.c0.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(u9bVar.J, u9bVar.K + i);
                d(this.g, canvas, arrayList3);
                ln update = pn.update(0, u9bVar, this.f, this.g);
                this.f = update;
                pn.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, u9bVar.J, u9bVar.K + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    r9b[] r9bVarArr = this.h;
                    if (i4 >= r9bVarArr.length) {
                        break;
                    }
                    r9b r9bVar = r9bVarArr[i4];
                    if (r9bVar != null) {
                        canvas.save();
                        float f3 = r9bVar.c;
                        float f4 = r9bVar.e;
                        int i5 = (f3 > f4 ? 1 : (f3 == f4 ? 0 : -1));
                        float f5 = u9bVar.x;
                        if (i5 == 0) {
                            if (f5 != f2) {
                                canvas.translate(u9bVar.J + f4, u9bVar.K + i + r9bVar.f);
                                canvas.saveLayerAlpha(0.0f, 0.0f, r9bVar.b.getWidth(), r9bVar.b.getHeight(), (int) (u9bVar.x * 255.0f), 31);
                                d(r9bVar.b, canvas, arrayList);
                                if (z) {
                                    f(r9bVar.b, u9bVar.J + r9bVar.e, u9bVar.K + i + r9bVar.f);
                                }
                                r9bVar.b.draw(canvas);
                                ln update2 = pn.update(0, u9bVar, r9bVar.a, r9bVar.b);
                                r9bVar.a = update2;
                                arrayList2 = arrayList;
                                i2 = i4;
                                pn.drawAnimatedEmojis(canvas, r9bVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, u9bVar.x, porterDuffColorFilter);
                                canvas.restore();
                            }
                        } else {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float V1 = pm.V1(f3, f4, f5);
                            float V12 = pm.V1(r9bVar.d, r9bVar.f, t43.g.getInterpolation(u9bVar.x));
                            canvas.translate(u9bVar.J + V1, u9bVar.K + i + V12);
                            if (z) {
                                f(r9bVar.b, u9bVar.J + V1, u9bVar.K + i + V12);
                            }
                            r9bVar.b.draw(canvas);
                            ln update3 = pn.update(0, u9bVar, r9bVar.a, r9bVar.b);
                            r9bVar.a = update3;
                            pn.drawAnimatedEmojis(canvas, r9bVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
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
            canvas.translate(u9bVar.J, u9bVar.K + i);
            if (v9bVar.c0.w()) {
                v9bVar.c0.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            ln update4 = pn.update(0, u9bVar, this.d, this.e);
            this.d = update4;
            pn.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, u9bVar.J, u9bVar.K + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(u9bVar.J, (pm.Y1(u9bVar.x, this.m, this.l) + u9bVar.K) - this.p.b());
            q9b q9bVar2 = this.p;
            int width2 = u9bVar.getWidth();
            int i6 = u9bVar.J;
            q9bVar2.a(canvas, (width2 - i6) - i6);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            ssa.g(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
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
        u9b u9bVar = this.v;
        v9b v9bVar = u9bVar.O;
        TextPaint textPaint = u9bVar.d;
        t9b[] t9bVarArr = u9bVar.r;
        TextPaint textPaint2 = u9bVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            q9b q9bVar = this.o;
            if (q9bVar != null) {
                i6 = pm.M(4.0f) + q9bVar.b();
                this.l = i6;
            } else {
                i6 = 0;
            }
            q9b q9bVar2 = this.p;
            if (q9bVar2 != null) {
                i6 = dd8.v(4.0f, q9bVar2.b(), i6);
                this.l = i6;
            }
            this.m = i6;
            if (this == t9bVarArr[0]) {
                u9bVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = u9b.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        q9b q9bVar3 = this.o;
        if (q9bVar3 != null) {
            i2 = pm.M(8.0f) + q9bVar3.b();
        } else {
            i2 = 0;
        }
        q9b q9bVar4 = this.p;
        if (q9bVar4 != null) {
            this.l = dd8.v(8.0f, q9bVar4.b(), this.l);
        }
        this.l += i2;
        float measureText = textPaint2.measureText(" ");
        if (this.e.getLineCount() > 3) {
            z = true;
        } else {
            z = false;
        }
        u9bVar.b = z;
        if (z) {
            i3 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    u9bVar.b = false;
                }
            }
        } else {
            i3 = 3;
        }
        if (u9bVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == t9bVarArr[0]) {
                String M0 = rf6.M0(2131744862, null);
                u9bVar.w = u9b.a(i, textPaint, M0);
                u9bVar.h = ((u9bVar.K + i2) + topPadding) - pm.O(0.3f);
                u9bVar.n = (u9bVar.J + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            q9b q9bVar5 = this.o;
            if (q9bVar5 != null) {
                i4 = pm.M(8.0f) + q9bVar5.b();
            } else {
                i4 = 0;
            }
            int i7 = topPadding2 + i4;
            q9b q9bVar6 = this.p;
            if (q9bVar6 != null) {
                i5 = pm.M(8.0f) + q9bVar6.b();
            } else {
                i5 = 0;
            }
            this.m = i7 + i5;
            this.g = u9b.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            ssa.c(v9bVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i8 = 0;
                while (true) {
                    r9b[] r9bVarArr = this.h;
                    if (i8 >= r9bVarArr.length) {
                        break;
                    }
                    r9b r9bVar = r9bVarArr[i8];
                    if (r9bVar != null) {
                        pn.release(v9bVar, r9bVar.a);
                    }
                    i8++;
                }
            }
            this.h = new r9b[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i9 = i3; i9 < this.e.getLineCount(); i9++) {
                    int lineStart = this.e.getLineStart(i9);
                    int lineEnd = this.e.getLineEnd(i9);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i9 - 3] = null;
                    } else {
                        StaticLayout a2 = u9b.a(i, textPaint2, subSequence);
                        ?? obj = new Object();
                        this.h[i9 - 3] = obj;
                        obj.b = a2;
                        obj.e = this.e.getLineLeft(i9);
                        obj.f = this.e.getTopPadding() + this.e.getLineTop(i9);
                        if (lineRight < u9bVar.n - pm.M(16.0f)) {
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
            if (this == t9bVarArr[0]) {
                u9bVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            ssa.c(u9bVar, this.e, stack, arrayList);
        }
        int i10 = u9bVar.J;
        int i11 = u9bVar.K;
        im0 im0Var = this.k;
        im0Var.b = i10;
        im0Var.c = i11;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3;
        float f4 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            u9b u9bVar = this.v;
            float f5 = lineLeft - (u9bVar.J / 3.0f);
            float lineRight = (u9bVar.J / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f4 = layout.getLineTop(i) - (u9bVar.K / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            if (i >= layout.getLineCount() - 1) {
                f3 = (u9bVar.K / 3.0f) + lineBottom;
            } else {
                f3 = lineBottom;
            }
            this.t.addRect(f + f5, f2 + f4, f + lineRight, f2 + f3, Path.Direction.CW);
            i++;
            f4 = f3;
        }
    }

    public final void g(CharSequence charSequence, q9b q9bVar, q9b q9bVar2) {
        this.n = charSequence;
        this.o = q9bVar;
        this.p = q9bVar2;
        u9b u9bVar = this.v;
        if (q9bVar != null) {
            s9b s9bVar = new s9b(this, (byte) 0);
            q9bVar.r = u9bVar;
            q9bVar.s = s9bVar;
            new pf9(u9bVar);
            q9bVar.j.setCallback(u9bVar);
            q9bVar.h.a = u9bVar;
            q9bVar.i.a = u9bVar;
            q9bVar.c();
        }
        q9b q9bVar3 = this.p;
        if (q9bVar3 != null) {
            s9b s9bVar2 = new s9b(this, (byte) 1);
            q9bVar3.r = u9bVar;
            q9bVar3.s = s9bVar2;
            new pf9(u9bVar);
            q9bVar3.j.setCallback(u9bVar);
            q9bVar3.h.a = u9bVar;
            q9bVar3.i.a = u9bVar;
            q9bVar3.c();
        }
        u9bVar.s = 0;
        u9bVar.requestLayout();
    }
}
