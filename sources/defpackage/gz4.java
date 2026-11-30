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
public final class gz4 {
    public static final ColorMatrixColorFilter v = new ColorMatrixColorFilter(new ColorMatrix());
    public int b;
    public xj5 c;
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
    public final RenderNode e = xk1.m();
    public final fz4 f = new fz4(this, 1);
    public final fz4 g = new fz4(this, 2);
    public final fz4 h = new fz4(this, 3);
    public final fz4 i = new fz4(this, 4);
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
            ez4 ez4Var = (ez4) this.a.get(i3);
            if (RectF.intersects(ez4Var.a, rectF)) {
                if (me4.c(i)) {
                    rectF2 = ez4Var.d;
                } else {
                    rectF2 = ez4Var.c;
                }
                if (me4.c(i)) {
                    b = ez4Var.p;
                } else {
                    b = ez4Var.o;
                }
                canvas.save();
                float f3 = i2 << 1;
                RectF rectF3 = ez4Var.a;
                float f4 = i2;
                canvas.clipRect(((rectF3.left - f3) - f) / f4, ((rectF3.top - f3) - f2) / f4, ((rectF3.right + f3) - f) / f4, ((rectF3.bottom + f3) - f2) / f4);
                canvas.translate((rectF2.left - f) / f4, (rectF2.top - f2) / f4);
                if (b != i2) {
                    float f5 = b / f4;
                    canvas.scale(f5, f5);
                }
                canvas.drawRenderNode(ez4Var.a(i));
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, int i, float f, float f2, float f3, float f4) {
        RectF rectF;
        byte b;
        for (int i2 = 0; i2 < this.b; i2++) {
            ez4 ez4Var = (ez4) this.a.get(i2);
            if (ez4Var.a.intersects(f, f2, f3, f4)) {
                if (me4.c(i)) {
                    rectF = ez4Var.d;
                } else {
                    rectF = ez4Var.c;
                }
                if (me4.c(i)) {
                    b = ez4Var.p;
                } else {
                    b = ez4Var.o;
                }
                RenderNode a = ez4Var.a(i);
                canvas.save();
                canvas.clipRect(ez4Var.a);
                canvas.translate(rectF.left, rectF.top);
                float f5 = b;
                canvas.scale(f5, f5);
                canvas.drawRenderNode(a);
                canvas.restore();
            }
        }
    }

    public final fz4 d(int i) {
        int F = km8.F(i);
        if (F != 0) {
            if (F != 1) {
                if (F != 2) {
                    if (F == 3) {
                        this.j = true;
                        return this.i;
                    }
                    kr5.i("Unknown source index: ".concat(me4.B(i)));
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
        ez4 ez4Var;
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
                ez4 ez4Var2 = (ez4) arrayList.get(i2);
                xj5 xj5Var = this.c;
                boolean z = this.j;
                int width = this.d.getWidth();
                int height = this.d.getHeight();
                RectF rectF = ez4Var2.c;
                RectF rectF2 = ez4Var2.d;
                float f7 = ez4Var2.s;
                byte b = ez4Var2.o;
                if (f7 <= 0.0f) {
                    i = i2;
                    ceil = 0;
                } else {
                    i = i2;
                    ceil = ((int) Math.ceil(mqb.z(f7, 0.57735f, 0.5f, 3.0f))) * b;
                }
                float f8 = ez4Var2.t;
                byte b2 = ez4Var2.p;
                if (f8 <= 0.0f) {
                    ceil2 = 0;
                } else {
                    ceil2 = ((int) Math.ceil(mqb.z(f8, 0.57735f, 0.5f, 3.0f))) * b2;
                }
                RectF rectF3 = ez4Var2.r;
                rectF3.set(ez4Var2.a);
                float f9 = -((ez4Var2.q / 2) + ceil2 + ceil + 1);
                rectF3.inset(f9, f9);
                Rect rect = ez4Var2.b;
                int i4 = ez4Var2.q;
                if (i4 > 0) {
                    float f10 = i4;
                    rect.left = ((int) Math.floor(rectF3.left / f10)) * i4;
                    rect.top = ((int) Math.floor(rectF3.top / f10)) * i4;
                    rect.right = ((int) Math.ceil(rectF3.right / f10)) * i4;
                    rect.bottom = ((int) Math.ceil(rectF3.bottom / f10)) * i4;
                    rectF.set(rect);
                    rectF.offset(ez4Var2.u, ez4Var2.v);
                    rectF2.set(rect);
                    rectF2.offset(ez4Var2.w, ez4Var2.x);
                    byte b3 = ez4Var2.p;
                    float f11 = rectF2.left;
                    if (f11 < 0.0f) {
                        ez4Var = ez4Var2;
                        rectF2.left = (((float) Math.ceil((-f11) / f6)) * b3) + f11;
                    } else {
                        ez4Var = ez4Var2;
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
                    ez4Var.k = rect.width() / ez4Var.o;
                    ez4Var.l = rect.height() / ez4Var.o;
                    ez4Var.m = Math.max(1, Math.round(rectF2.width() / ez4Var.p));
                    ez4Var.n = Math.max(1, Math.round(rectF2.height() / ez4Var.p));
                    ez4Var.e.setPosition(0, 0, ez4Var.k, ez4Var.l);
                    RecordingCanvas beginRecording = ez4Var.e.beginRecording();
                    beginRecording.save();
                    float f15 = 1.0f / ez4Var.o;
                    beginRecording.scale(f15, f15, 0.0f, 0.0f);
                    beginRecording.translate(-rectF.left, -rectF.top);
                    xj5Var.g(beginRecording, rectF);
                    beginRecording.restore();
                    ez4Var.e.endRecording();
                    ez4Var.f.setPosition(0, 0, ez4Var.k, ez4Var.l);
                    ez4Var.f.beginRecording().drawRenderNode(ez4Var.e);
                    ez4Var.f.endRecording();
                    ez4Var.g.setPosition(0, 0, ez4Var.m, ez4Var.n);
                    RecordingCanvas beginRecording2 = ez4Var.g.beginRecording();
                    float f16 = rectF.left - rectF2.left;
                    float f17 = ez4Var.p;
                    beginRecording2.translate(f16 / f17, (rectF.top - rectF2.top) / f17);
                    byte b4 = ez4Var.o;
                    byte b5 = ez4Var.p;
                    if (b4 != b5) {
                        float f18 = b4 / b5;
                        beginRecording2.scale(f18, f18);
                    }
                    beginRecording2.drawRenderNode(ez4Var.f);
                    ez4Var.g.endRecording();
                    if (z) {
                        ez4Var.h.setPosition(0, 0, ez4Var.k, ez4Var.l);
                        ez4Var.h.beginRecording().drawRenderNode(ez4Var.e);
                        ez4Var.h.endRecording();
                        ez4Var.i.setPosition(0, 0, ez4Var.m, ez4Var.n);
                        RecordingCanvas beginRecording3 = ez4Var.i.beginRecording();
                        float f19 = rectF.left - rectF2.left;
                        float f20 = ez4Var.p;
                        beginRecording3.translate(f19 / f20, (rectF.top - rectF2.top) / f20);
                        byte b6 = ez4Var.o;
                        byte b7 = ez4Var.p;
                        if (b6 != b7) {
                            float f21 = b6 / b7;
                            beginRecording3.scale(f21, f21);
                        }
                        beginRecording3.drawRenderNode(ez4Var.h);
                        ez4Var.i.endRecording();
                    }
                    i2 = i + 1;
                } else {
                    kr5.i("n must be positive");
                    return;
                }
            } else {
                this.e.setPosition(0, 0, this.d.getWidth(), this.d.getHeight());
                RecordingCanvas beginRecording4 = this.e.beginRecording();
                for (int i5 = 0; i5 < this.b; i5++) {
                    ez4 ez4Var3 = (ez4) arrayList.get(i5);
                    beginRecording4.save();
                    RectF rectF4 = ez4Var3.a;
                    RectF rectF5 = ez4Var3.c;
                    beginRecording4.clipRect(rectF4);
                    beginRecording4.translate(rectF5.left, rectF5.top);
                    float f22 = ez4Var3.o;
                    beginRecording4.scale(f22, f22);
                    beginRecording4.drawRenderNode(ez4Var3.e);
                    beginRecording4.restore();
                    beginRecording4.drawRect(ez4Var3.a, pqb.Jm);
                    beginRecording4.drawRect(rectF5, pqb.Im);
                }
                this.e.endRecording();
                return;
            }
        }
    }

    public final void f() {
        this.p = -a(this.t, this.m);
        this.q = -a(this.u, this.m);
        this.r = -a(this.t, this.n);
        this.s = -a(this.u, this.n);
        for (int i = 0; i < this.b; i++) {
            ez4 ez4Var = (ez4) this.a.get(i);
            int i2 = this.p;
            int i3 = this.q;
            int i4 = this.r;
            int i5 = this.s;
            ez4Var.u = i2;
            ez4Var.v = i3;
            ez4Var.w = i4;
            ez4Var.x = i5;
        }
    }
}
