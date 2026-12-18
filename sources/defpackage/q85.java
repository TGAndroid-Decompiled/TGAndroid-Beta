package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class q85 {
    public static final ColorMatrixColorFilter v = new ColorMatrixColorFilter(new ColorMatrix());
    public int b;
    public cu5 c;
    public FrameLayout d;
    public boolean j;
    public ColorMatrixColorFilter k;
    public boolean l;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public final ArrayList a = new ArrayList();
    public final RenderNode e = bx1.m();
    public final p85 f = new p85(this, 1);
    public final p85 g = new p85(this, 2);
    public final p85 h = new p85(this, 3);
    public final p85 i = new p85(this, 4);
    public byte m = 1;
    public byte n = 1;
    public int o = 1;

    public static int a(int i, int i2) {
        int i3 = i % i2;
        if (i3 > i2 / 2) {
            return i3 - i2;
        }
        if (i3 < (-i2) / 2) {
            return i3 + i2;
        }
        return i3;
    }

    public final void b(int i, Canvas canvas, RectF rectF, int i2, float f, float f2) {
        RectF rectF2;
        byte b;
        for (int i3 = 0; i3 < this.b; i3++) {
            o85 o85Var = (o85) this.a.get(i3);
            if (RectF.intersects(o85Var.a, rectF)) {
                if (nk4.e(i)) {
                    rectF2 = o85Var.d;
                } else {
                    rectF2 = o85Var.c;
                }
                if (nk4.e(i)) {
                    b = o85Var.p;
                } else {
                    b = o85Var.o;
                }
                canvas.save();
                float f3 = i2 << 1;
                RectF rectF3 = o85Var.a;
                float f4 = i2;
                canvas.clipRect(((rectF3.left - f3) - f) / f4, ((rectF3.top - f3) - f2) / f4, ((rectF3.right + f3) - f) / f4, ((rectF3.bottom + f3) - f2) / f4);
                canvas.translate((rectF2.left - f) / f4, (rectF2.top - f2) / f4);
                if (b != i2) {
                    float f5 = b / f4;
                    canvas.scale(f5, f5);
                }
                canvas.drawRenderNode(o85Var.a(i));
                canvas.restore();
            }
        }
    }

    public final void c(float f, float f2, float f3, float f4, int i, Canvas canvas) {
        RectF rectF;
        byte b;
        for (int i2 = 0; i2 < this.b; i2++) {
            o85 o85Var = (o85) this.a.get(i2);
            if (o85Var.a.intersects(f, f2, f3, f4)) {
                if (nk4.e(i)) {
                    rectF = o85Var.d;
                } else {
                    rectF = o85Var.c;
                }
                if (nk4.e(i)) {
                    b = o85Var.p;
                } else {
                    b = o85Var.o;
                }
                RenderNode a = o85Var.a(i);
                canvas.save();
                canvas.clipRect(o85Var.a);
                canvas.translate(rectF.left, rectF.top);
                float f5 = b;
                canvas.scale(f5, f5);
                canvas.drawRenderNode(a);
                canvas.restore();
            }
        }
    }

    public final p85 d(int i) {
        int F = wz8.F(i);
        if (F != 0) {
            if (F != 1) {
                if (F != 2) {
                    if (F == 3) {
                        this.j = true;
                        return this.i;
                    }
                    nn6.k("Unknown source index: ".concat(nk4.A(i)));
                    return null;
                }
                return this.h;
            }
            return this.g;
        }
        return this.f;
    }

    public final void e() {
        int i;
        int ceil;
        int ceil2;
        o85 o85Var;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i2 = 0;
        while (true) {
            int i3 = this.b;
            ArrayList arrayList = this.a;
            if (i2 < i3) {
                o85 o85Var2 = (o85) arrayList.get(i2);
                cu5 cu5Var = this.c;
                boolean z = this.j;
                int width = this.d.getWidth();
                int height = this.d.getHeight();
                RectF rectF = o85Var2.c;
                RectF rectF2 = o85Var2.d;
                float f7 = o85Var2.s;
                byte b = o85Var2.o;
                if (f7 <= 0.0f) {
                    i = i2;
                    ceil = 0;
                } else {
                    i = i2;
                    ceil = ((int) Math.ceil(cyb.A(f7, 0.57735f, 0.5f, 3.0f))) * b;
                }
                float f8 = o85Var2.t;
                byte b2 = o85Var2.p;
                if (f8 <= 0.0f) {
                    ceil2 = 0;
                } else {
                    ceil2 = ((int) Math.ceil(cyb.A(f8, 0.57735f, 0.5f, 3.0f))) * b2;
                }
                RectF rectF3 = o85Var2.r;
                rectF3.set(o85Var2.a);
                float f9 = -((o85Var2.q / 2) + ceil2 + ceil + 1);
                rectF3.inset(f9, f9);
                Rect rect = o85Var2.b;
                int i4 = o85Var2.q;
                if (i4 > 0) {
                    float f10 = i4;
                    rect.left = ((int) Math.floor(rectF3.left / f10)) * i4;
                    rect.top = ((int) Math.floor(rectF3.top / f10)) * i4;
                    rect.right = ((int) Math.ceil(rectF3.right / f10)) * i4;
                    rect.bottom = ((int) Math.ceil(rectF3.bottom / f10)) * i4;
                    rectF.set(rect);
                    rectF.offset(o85Var2.u, o85Var2.v);
                    rectF2.set(rect);
                    rectF2.offset(o85Var2.w, o85Var2.x);
                    byte b3 = o85Var2.p;
                    float f11 = rectF2.left;
                    if (f11 < 0.0f) {
                        o85Var = o85Var2;
                        rectF2.left = (((float) Math.ceil((-f11) / f6)) * b3) + f11;
                    } else {
                        o85Var = o85Var2;
                    }
                    float f12 = rectF2.top;
                    if (f12 < 0.0f) {
                        rectF2.top = (((float) Math.ceil((-f12) / f5)) * b3) + f12;
                    }
                    if (width > 0) {
                        float f13 = rectF2.right;
                        if (f13 > width) {
                            rectF2.right = f13 - (((float) Math.ceil((f13 - f3) / f4)) * b3);
                        }
                    }
                    if (height > 0) {
                        float f14 = rectF2.bottom;
                        if (f14 > height) {
                            rectF2.bottom = f14 - (((float) Math.ceil((f14 - f) / f2)) * b3);
                        }
                    }
                    o85Var.k = rect.width() / o85Var.o;
                    o85Var.l = rect.height() / o85Var.o;
                    o85Var.m = le9.f(rectF2.width(), o85Var.p, 1);
                    o85Var.n = le9.f(rectF2.height(), o85Var.p, 1);
                    o85Var.e.setPosition(0, 0, o85Var.k, o85Var.l);
                    RecordingCanvas beginRecording = o85Var.e.beginRecording();
                    beginRecording.save();
                    float f15 = 1.0f / o85Var.o;
                    beginRecording.scale(f15, f15, 0.0f, 0.0f);
                    beginRecording.translate(-rectF.left, -rectF.top);
                    cu5Var.e(beginRecording, rectF);
                    beginRecording.restore();
                    o85Var.e.endRecording();
                    o85Var.f.setPosition(0, 0, o85Var.k, o85Var.l);
                    o85Var.f.beginRecording().drawRenderNode(o85Var.e);
                    o85Var.f.endRecording();
                    o85Var.g.setPosition(0, 0, o85Var.m, o85Var.n);
                    RecordingCanvas beginRecording2 = o85Var.g.beginRecording();
                    float f16 = rectF.left - rectF2.left;
                    float f17 = o85Var.p;
                    beginRecording2.translate(f16 / f17, (rectF.top - rectF2.top) / f17);
                    byte b4 = o85Var.o;
                    byte b5 = o85Var.p;
                    if (b4 != b5) {
                        float f18 = b4 / b5;
                        beginRecording2.scale(f18, f18);
                    }
                    beginRecording2.drawRenderNode(o85Var.f);
                    o85Var.g.endRecording();
                    if (z) {
                        o85Var.h.setPosition(0, 0, o85Var.k, o85Var.l);
                        o85Var.h.beginRecording().drawRenderNode(o85Var.e);
                        o85Var.h.endRecording();
                        o85Var.i.setPosition(0, 0, o85Var.m, o85Var.n);
                        RecordingCanvas beginRecording3 = o85Var.i.beginRecording();
                        float f19 = rectF.left - rectF2.left;
                        float f20 = o85Var.p;
                        beginRecording3.translate(f19 / f20, (rectF.top - rectF2.top) / f20);
                        byte b6 = o85Var.o;
                        byte b7 = o85Var.p;
                        if (b6 != b7) {
                            float f21 = b6 / b7;
                            beginRecording3.scale(f21, f21);
                        }
                        beginRecording3.drawRenderNode(o85Var.h);
                        o85Var.i.endRecording();
                    }
                    i2 = i + 1;
                } else {
                    nn6.k("n must be positive");
                    return;
                }
            } else {
                this.e.setPosition(0, 0, this.d.getWidth(), this.d.getHeight());
                RecordingCanvas beginRecording4 = this.e.beginRecording();
                for (int i5 = 0; i5 < this.b; i5++) {
                    o85 o85Var3 = (o85) arrayList.get(i5);
                    beginRecording4.save();
                    RectF rectF4 = o85Var3.a;
                    RectF rectF5 = o85Var3.c;
                    beginRecording4.clipRect(rectF4);
                    beginRecording4.translate(rectF5.left, rectF5.top);
                    float f22 = o85Var3.o;
                    beginRecording4.scale(f22, f22);
                    beginRecording4.drawRenderNode(o85Var3.e);
                    beginRecording4.restore();
                    beginRecording4.drawRect(o85Var3.a, j6c.Bm);
                    beginRecording4.drawRect(rectF5, j6c.Am);
                }
                this.e.endRecording();
                return;
            }
        }
    }

    public final void f(boolean z) {
        byte b;
        if (this.l == z) {
            return;
        }
        this.l = z;
        byte b2 = 1;
        if (z) {
            b = 5;
        } else {
            b = 1;
        }
        this.m = b;
        if (z) {
            b2 = 10;
        }
        this.n = b2;
        this.o = Math.max((int) b, (int) b2);
        for (int i = 0; i < this.b; i++) {
            ((o85) this.a.get(i)).b(this.m, this.n, this.o);
        }
        h();
    }

    public final void g(l95 l95Var) {
        ArrayList arrayList;
        this.b = l95Var.b;
        while (true) {
            int i = this.b;
            arrayList = this.a;
            if (i <= arrayList.size()) {
                break;
            }
            arrayList.add(new o85(arrayList.size()));
        }
        for (int i2 = 0; i2 < this.b; i2++) {
            o85 o85Var = (o85) arrayList.get(i2);
            o85Var.a.set(l95Var.c(i2));
            o85Var.b(this.m, this.n, this.o);
            o85Var.c(this.k);
            int i3 = this.p;
            int i4 = this.q;
            int i5 = this.r;
            int i6 = this.s;
            o85Var.u = i3;
            o85Var.v = i4;
            o85Var.w = i5;
            o85Var.x = i6;
        }
    }

    public final void h() {
        this.p = -a(this.t, this.m);
        this.q = -a(this.u, this.m);
        this.r = -a(this.t, this.n);
        this.s = -a(this.u, this.n);
        for (int i = 0; i < this.b; i++) {
            o85 o85Var = (o85) this.a.get(i);
            int i2 = this.p;
            int i3 = this.q;
            int i4 = this.r;
            int i5 = this.s;
            o85Var.u = i2;
            o85Var.v = i3;
            o85Var.w = i4;
            o85Var.x = i5;
        }
    }
}
