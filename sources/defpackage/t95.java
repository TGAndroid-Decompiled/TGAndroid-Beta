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
public final class t95 {
    public static final ColorMatrixColorFilter v = new ColorMatrixColorFilter(new ColorMatrix());
    public int b;
    public av5 c;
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
    public final RenderNode e = tx1.q();
    public final s95 f = new s95(this, 1);
    public final s95 g = new s95(this, 2);
    public final s95 h = new s95(this, 3);
    public final s95 i = new s95(this, 4);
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
            r95 r95Var = (r95) this.a.get(i3);
            if (RectF.intersects(r95Var.a, rectF)) {
                if (kl4.e(i)) {
                    rectF2 = r95Var.d;
                } else {
                    rectF2 = r95Var.c;
                }
                if (kl4.e(i)) {
                    b = r95Var.p;
                } else {
                    b = r95Var.o;
                }
                canvas.save();
                float f3 = i2 << 1;
                RectF rectF3 = r95Var.a;
                float f4 = i2;
                canvas.clipRect(((rectF3.left - f3) - f) / f4, ((rectF3.top - f3) - f2) / f4, ((rectF3.right + f3) - f) / f4, ((rectF3.bottom + f3) - f2) / f4);
                canvas.translate((rectF2.left - f) / f4, (rectF2.top - f2) / f4);
                if (b != i2) {
                    float f5 = b / f4;
                    canvas.scale(f5, f5);
                }
                canvas.drawRenderNode(r95Var.a(i));
                canvas.restore();
            }
        }
    }

    public final void c(float f, float f2, float f3, float f4, int i, Canvas canvas) {
        RectF rectF;
        byte b;
        for (int i2 = 0; i2 < this.b; i2++) {
            r95 r95Var = (r95) this.a.get(i2);
            if (r95Var.a.intersects(f, f2, f3, f4)) {
                if (kl4.e(i)) {
                    rectF = r95Var.d;
                } else {
                    rectF = r95Var.c;
                }
                if (kl4.e(i)) {
                    b = r95Var.p;
                } else {
                    b = r95Var.o;
                }
                RenderNode a = r95Var.a(i);
                canvas.save();
                canvas.clipRect(r95Var.a);
                canvas.translate(rectF.left, rectF.top);
                float f5 = b;
                canvas.scale(f5, f5);
                canvas.drawRenderNode(a);
                canvas.restore();
            }
        }
    }

    public final s95 d(int i) {
        int F = g19.F(i);
        if (F != 0) {
            if (F != 1) {
                if (F != 2) {
                    if (F == 3) {
                        this.j = true;
                        return this.i;
                    }
                    po6.j("Unknown source index: ".concat(kl4.A(i)));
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
        r95 r95Var;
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
                r95 r95Var2 = (r95) arrayList.get(i2);
                av5 av5Var = this.c;
                boolean z = this.j;
                int width = this.d.getWidth();
                int height = this.d.getHeight();
                RectF rectF = r95Var2.c;
                RectF rectF2 = r95Var2.d;
                float f7 = r95Var2.s;
                byte b = r95Var2.o;
                if (f7 <= 0.0f) {
                    i = i2;
                    ceil = 0;
                } else {
                    i = i2;
                    ceil = ((int) Math.ceil(ayb.A(f7, 0.57735f, 0.5f, 3.0f))) * b;
                }
                float f8 = r95Var2.t;
                byte b2 = r95Var2.p;
                if (f8 <= 0.0f) {
                    ceil2 = 0;
                } else {
                    ceil2 = ((int) Math.ceil(ayb.A(f8, 0.57735f, 0.5f, 3.0f))) * b2;
                }
                RectF rectF3 = r95Var2.r;
                rectF3.set(r95Var2.a);
                float f9 = -((r95Var2.q / 2) + ceil2 + ceil + 1);
                rectF3.inset(f9, f9);
                Rect rect = r95Var2.b;
                int i4 = r95Var2.q;
                if (i4 > 0) {
                    float f10 = i4;
                    rect.left = ((int) Math.floor(rectF3.left / f10)) * i4;
                    rect.top = ((int) Math.floor(rectF3.top / f10)) * i4;
                    rect.right = ((int) Math.ceil(rectF3.right / f10)) * i4;
                    rect.bottom = ((int) Math.ceil(rectF3.bottom / f10)) * i4;
                    rectF.set(rect);
                    rectF.offset(r95Var2.u, r95Var2.v);
                    rectF2.set(rect);
                    rectF2.offset(r95Var2.w, r95Var2.x);
                    byte b3 = r95Var2.p;
                    float f11 = rectF2.left;
                    if (f11 < 0.0f) {
                        r95Var = r95Var2;
                        rectF2.left = (((float) Math.ceil((-f11) / f6)) * b3) + f11;
                    } else {
                        r95Var = r95Var2;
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
                    r95Var.k = rect.width() / r95Var.o;
                    r95Var.l = rect.height() / r95Var.o;
                    r95Var.m = de9.e(rectF2.width(), r95Var.p, 1);
                    r95Var.n = de9.e(rectF2.height(), r95Var.p, 1);
                    r95Var.e.setPosition(0, 0, r95Var.k, r95Var.l);
                    RecordingCanvas beginRecording = r95Var.e.beginRecording();
                    beginRecording.save();
                    float f15 = 1.0f / r95Var.o;
                    beginRecording.scale(f15, f15, 0.0f, 0.0f);
                    beginRecording.translate(-rectF.left, -rectF.top);
                    av5Var.e(beginRecording, rectF);
                    beginRecording.restore();
                    r95Var.e.endRecording();
                    r95Var.f.setPosition(0, 0, r95Var.k, r95Var.l);
                    r95Var.f.beginRecording().drawRenderNode(r95Var.e);
                    r95Var.f.endRecording();
                    r95Var.g.setPosition(0, 0, r95Var.m, r95Var.n);
                    RecordingCanvas beginRecording2 = r95Var.g.beginRecording();
                    float f16 = rectF.left - rectF2.left;
                    float f17 = r95Var.p;
                    beginRecording2.translate(f16 / f17, (rectF.top - rectF2.top) / f17);
                    byte b4 = r95Var.o;
                    byte b5 = r95Var.p;
                    if (b4 != b5) {
                        float f18 = b4 / b5;
                        beginRecording2.scale(f18, f18);
                    }
                    beginRecording2.drawRenderNode(r95Var.f);
                    r95Var.g.endRecording();
                    if (z) {
                        r95Var.h.setPosition(0, 0, r95Var.k, r95Var.l);
                        r95Var.h.beginRecording().drawRenderNode(r95Var.e);
                        r95Var.h.endRecording();
                        r95Var.i.setPosition(0, 0, r95Var.m, r95Var.n);
                        RecordingCanvas beginRecording3 = r95Var.i.beginRecording();
                        float f19 = rectF.left - rectF2.left;
                        float f20 = r95Var.p;
                        beginRecording3.translate(f19 / f20, (rectF.top - rectF2.top) / f20);
                        byte b6 = r95Var.o;
                        byte b7 = r95Var.p;
                        if (b6 != b7) {
                            float f21 = b6 / b7;
                            beginRecording3.scale(f21, f21);
                        }
                        beginRecording3.drawRenderNode(r95Var.h);
                        r95Var.i.endRecording();
                    }
                    i2 = i + 1;
                } else {
                    po6.j("n must be positive");
                    return;
                }
            } else {
                this.e.setPosition(0, 0, this.d.getWidth(), this.d.getHeight());
                RecordingCanvas beginRecording4 = this.e.beginRecording();
                for (int i5 = 0; i5 < this.b; i5++) {
                    r95 r95Var3 = (r95) arrayList.get(i5);
                    beginRecording4.save();
                    RectF rectF4 = r95Var3.a;
                    RectF rectF5 = r95Var3.c;
                    beginRecording4.clipRect(rectF4);
                    beginRecording4.translate(rectF5.left, rectF5.top);
                    float f22 = r95Var3.o;
                    beginRecording4.scale(f22, f22);
                    beginRecording4.drawRenderNode(r95Var3.e);
                    beginRecording4.restore();
                    beginRecording4.drawRect(r95Var3.a, ord.Bm);
                    beginRecording4.drawRect(rectF5, ord.Am);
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
            ((r95) this.a.get(i)).b(this.m, this.n, this.o);
        }
        h();
    }

    public final void g(oa5 oa5Var) {
        ArrayList arrayList;
        this.b = oa5Var.b;
        while (true) {
            int i = this.b;
            arrayList = this.a;
            if (i <= arrayList.size()) {
                break;
            }
            arrayList.add(new r95(arrayList.size()));
        }
        for (int i2 = 0; i2 < this.b; i2++) {
            r95 r95Var = (r95) arrayList.get(i2);
            r95Var.a.set(oa5Var.c(i2));
            r95Var.b(this.m, this.n, this.o);
            r95Var.c(this.k);
            int i3 = this.p;
            int i4 = this.q;
            int i5 = this.r;
            int i6 = this.s;
            r95Var.u = i3;
            r95Var.v = i4;
            r95Var.w = i5;
            r95Var.x = i6;
        }
    }

    public final void h() {
        this.p = -a(this.t, this.m);
        this.q = -a(this.u, this.m);
        this.r = -a(this.t, this.n);
        this.s = -a(this.u, this.n);
        for (int i = 0; i < this.b; i++) {
            r95 r95Var = (r95) this.a.get(i);
            int i2 = this.p;
            int i3 = this.q;
            int i4 = this.r;
            int i5 = this.s;
            r95Var.u = i2;
            r95Var.v = i3;
            r95Var.w = i4;
            r95Var.x = i5;
        }
    }
}
