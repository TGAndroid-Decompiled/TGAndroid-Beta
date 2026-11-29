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
public final class cab {
    public o86 a;
    public hn b;
    public final k86 c;
    public dn d;
    public StaticLayout e;
    public dn f;
    public StaticLayout g;
    public z9b[] h;
    public final ArrayList i;
    public final Stack j;
    public final nl0 k;
    public int l;
    public int m;
    public CharSequence n;
    public y9b o;
    public y9b p;
    public boolean q;
    public final mn r;
    public final uc6 s;
    private Path t;
    public final AtomicReference u;
    public final dab v;

    public cab(dab dabVar) {
        this.v = dabVar;
        this.c = new k86(dabVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new mn(dabVar.L, 0L, 400L, r53.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new nl0(dabVar, arrayList, new eha(this, (byte) 22));
        uc6 uc6Var = new uc6();
        this.s = uc6Var;
        uc6Var.l(this.t);
        uc6Var.j(4.0f);
        uc6Var.g(brb.p1(0.3f, -1), brb.p1(0.1f, -1), brb.p1(0.2f, -1), brb.p1(0.7f, -1));
        uc6Var.setCallback(dabVar);
    }

    public final int a(int i) {
        int i2;
        y9b y9bVar = this.o;
        int i3 = 0;
        if (y9bVar != null) {
            i2 = hm.L(8.0f) + y9bVar.b();
        } else {
            i2 = 0;
        }
        y9b y9bVar2 = this.p;
        if (y9bVar2 != null) {
            i3 = hm.L(8.0f) + y9bVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        dab dabVar = this.v;
        if (staticLayout == null) {
            return i - ((dabVar.H << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!dabVar.b) {
            return i - ((dabVar.H << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * dabVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        dab dabVar = this.v;
        eab eabVar = dabVar.L;
        float d = this.r.d(this.q);
        if (f > 0.0f) {
            float R1 = hm.R1(f, 0.7f * f, d);
            if (R1 >= 1.0f) {
                c(canvas, d);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, eabVar.getWidth(), eabVar.getHeight(), (int) (R1 * 255.0f), 31);
                c(canvas2, d);
                canvas2.restore();
            }
            if (d <= 0.0f && !this.q) {
                return;
            }
            uc6 uc6Var = this.s;
            uc6Var.setAlpha((int) (d * 255.0f * R1));
            uc6Var.draw(canvas2);
            dabVar.invalidate();
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        dab dabVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = dabVar.a;
        eab eabVar = dabVar.L;
        if (this.o != null) {
            canvas.save();
            canvas.translate(dabVar.G, dabVar.H);
            y9b y9bVar = this.o;
            int width = dabVar.getWidth();
            int i3 = dabVar.G;
            y9bVar.a(canvas, (width - i3) - i3);
            int b = this.o.b();
            canvas.restore();
            i = hm.L(8.0f) + b;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(dabVar.G, dabVar.H + i);
        if (this.c.g(canvas)) {
            dabVar.invalidate();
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
            if (eabVar.W.w()) {
                canvas.save();
                canvas.translate(dabVar.G, dabVar.H + i);
                eabVar.W.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(dabVar.G, dabVar.H + i);
                d(this.g, canvas, arrayList3);
                dn update = hn.update(0, dabVar, this.f, this.g);
                this.f = update;
                hn.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, dabVar.G, dabVar.H + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    z9b[] z9bVarArr = this.h;
                    if (i4 >= z9bVarArr.length) {
                        break;
                    }
                    z9b z9bVar = z9bVarArr[i4];
                    if (z9bVar != null) {
                        canvas.save();
                        float f3 = z9bVar.c;
                        float f4 = z9bVar.e;
                        int i5 = (f3 > f4 ? 1 : (f3 == f4 ? 0 : -1));
                        float f5 = dabVar.x;
                        if (i5 == 0) {
                            if (f5 != f2) {
                                canvas.translate(dabVar.G + f4, dabVar.H + i + z9bVar.f);
                                canvas.saveLayerAlpha(0.0f, 0.0f, z9bVar.b.getWidth(), z9bVar.b.getHeight(), (int) (dabVar.x * 255.0f), 31);
                                d(z9bVar.b, canvas, arrayList);
                                if (z) {
                                    f(z9bVar.b, dabVar.G + z9bVar.e, dabVar.H + i + z9bVar.f);
                                }
                                z9bVar.b.draw(canvas);
                                dn update2 = hn.update(0, dabVar, z9bVar.a, z9bVar.b);
                                z9bVar.a = update2;
                                arrayList2 = arrayList;
                                i2 = i4;
                                hn.drawAnimatedEmojis(canvas, z9bVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, dabVar.x, porterDuffColorFilter);
                                canvas.restore();
                            }
                        } else {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float R1 = hm.R1(f3, f4, f5);
                            float R12 = hm.R1(z9bVar.d, z9bVar.f, r53.g.getInterpolation(dabVar.x));
                            canvas.translate(dabVar.G + R1, dabVar.H + i + R12);
                            if (z) {
                                f(z9bVar.b, dabVar.G + R1, dabVar.H + i + R12);
                            }
                            z9bVar.b.draw(canvas);
                            dn update3 = hn.update(0, dabVar, z9bVar.a, z9bVar.b);
                            z9bVar.a = update3;
                            hn.drawAnimatedEmojis(canvas, z9bVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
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
            canvas.translate(dabVar.G, dabVar.H + i);
            if (eabVar.W.w()) {
                eabVar.W.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            dn update4 = hn.update(0, dabVar, this.d, this.e);
            this.d = update4;
            hn.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, dabVar.G, dabVar.H + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(dabVar.G, (hm.U1(dabVar.x, this.m, this.l) + dabVar.H) - this.p.b());
            y9b y9bVar2 = this.p;
            int width2 = dabVar.getWidth();
            int i6 = dabVar.G;
            y9bVar2.a(canvas, (width2 - i6) - i6);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            isa.g(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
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
        dab dabVar = this.v;
        eab eabVar = dabVar.L;
        TextPaint textPaint = dabVar.d;
        cab[] cabVarArr = dabVar.r;
        TextPaint textPaint2 = dabVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            y9b y9bVar = this.o;
            if (y9bVar != null) {
                i6 = hm.L(4.0f) + y9bVar.b();
                this.l = i6;
            } else {
                i6 = 0;
            }
            y9b y9bVar2 = this.p;
            if (y9bVar2 != null) {
                i6 = mk9.w(4.0f, y9bVar2.b(), i6);
                this.l = i6;
            }
            this.m = i6;
            if (this == cabVarArr[0]) {
                dabVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = dab.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        y9b y9bVar3 = this.o;
        if (y9bVar3 != null) {
            i2 = hm.L(8.0f) + y9bVar3.b();
        } else {
            i2 = 0;
        }
        y9b y9bVar4 = this.p;
        if (y9bVar4 != null) {
            this.l = mk9.w(8.0f, y9bVar4.b(), this.l);
        }
        this.l += i2;
        float measureText = textPaint2.measureText(" ");
        if (this.e.getLineCount() > 3) {
            z = true;
        } else {
            z = false;
        }
        dabVar.b = z;
        if (z) {
            i3 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    dabVar.b = false;
                }
            }
        } else {
            i3 = 3;
        }
        if (dabVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == cabVarArr[0]) {
                String M0 = nd6.M0(2131745035, null);
                dabVar.w = dab.a(i, textPaint, M0);
                dabVar.h = ((dabVar.H + i2) + topPadding) - hm.N(0.3f);
                dabVar.n = (dabVar.G + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            y9b y9bVar5 = this.o;
            if (y9bVar5 != null) {
                i4 = hm.L(8.0f) + y9bVar5.b();
            } else {
                i4 = 0;
            }
            int i7 = topPadding2 + i4;
            y9b y9bVar6 = this.p;
            if (y9bVar6 != null) {
                i5 = hm.L(8.0f) + y9bVar6.b();
            } else {
                i5 = 0;
            }
            this.m = i7 + i5;
            this.g = dab.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            isa.c(eabVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i8 = 0;
                while (true) {
                    z9b[] z9bVarArr = this.h;
                    if (i8 >= z9bVarArr.length) {
                        break;
                    }
                    z9b z9bVar = z9bVarArr[i8];
                    if (z9bVar != null) {
                        hn.release(eabVar, z9bVar.a);
                    }
                    i8++;
                }
            }
            this.h = new z9b[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i9 = i3; i9 < this.e.getLineCount(); i9++) {
                    int lineStart = this.e.getLineStart(i9);
                    int lineEnd = this.e.getLineEnd(i9);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i9 - 3] = null;
                    } else {
                        StaticLayout a2 = dab.a(i, textPaint2, subSequence);
                        ?? obj = new Object();
                        this.h[i9 - 3] = obj;
                        obj.b = a2;
                        obj.e = this.e.getLineLeft(i9);
                        obj.f = this.e.getTopPadding() + this.e.getLineTop(i9);
                        if (lineRight < dabVar.n - hm.L(16.0f)) {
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
            if (this == cabVarArr[0]) {
                dabVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            isa.c(dabVar, this.e, stack, arrayList);
        }
        int i10 = dabVar.G;
        int i11 = dabVar.H;
        nl0 nl0Var = this.k;
        nl0Var.b = i10;
        nl0Var.c = i11;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3;
        float f4 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            dab dabVar = this.v;
            float f5 = lineLeft - (dabVar.G / 3.0f);
            float lineRight = (dabVar.G / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f4 = layout.getLineTop(i) - (dabVar.H / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            if (i >= layout.getLineCount() - 1) {
                f3 = (dabVar.H / 3.0f) + lineBottom;
            } else {
                f3 = lineBottom;
            }
            this.t.addRect(f + f5, f2 + f4, f + lineRight, f2 + f3, Path.Direction.CW);
            i++;
            f4 = f3;
        }
    }

    public final void g(CharSequence charSequence, y9b y9bVar, y9b y9bVar2) {
        this.n = charSequence;
        this.o = y9bVar;
        this.p = y9bVar2;
        dab dabVar = this.v;
        if (y9bVar != null) {
            aab aabVar = new aab(this, (byte) 0);
            y9bVar.r = dabVar;
            y9bVar.s = aabVar;
            new td9(dabVar);
            y9bVar.j.setCallback(dabVar);
            y9bVar.h.a = dabVar;
            y9bVar.i.a = dabVar;
            y9bVar.c();
        }
        y9b y9bVar3 = this.p;
        if (y9bVar3 != null) {
            aab aabVar2 = new aab(this, (byte) 1);
            y9bVar3.r = dabVar;
            y9bVar3.s = aabVar2;
            new td9(dabVar);
            y9bVar3.j.setCallback(dabVar);
            y9bVar3.h.a = dabVar;
            y9bVar3.i.a = dabVar;
            y9bVar3.c();
        }
        dabVar.s = 0;
        dabVar.requestLayout();
    }
}
