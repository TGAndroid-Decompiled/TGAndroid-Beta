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
public final class a45 {
    public static final ColorMatrixColorFilter v = new ColorMatrixColorFilter(new ColorMatrix());
    public int b;
    public hp5 c;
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
    public final RenderNode e = iw1.m();
    public final z35 f = new z35(this, 1);
    public final z35 g = new z35(this, 2);
    public final z35 h = new z35(this, 3);
    public final z35 i = new z35(this, 4);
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
            y35 y35Var = (y35) this.a.get(i3);
            if (RectF.intersects(y35Var.a, rectF)) {
                if (io4.c(i)) {
                    rectF2 = y35Var.d;
                } else {
                    rectF2 = y35Var.c;
                }
                if (io4.c(i)) {
                    b = y35Var.p;
                } else {
                    b = y35Var.o;
                }
                canvas.save();
                float f3 = i2 << 1;
                RectF rectF3 = y35Var.a;
                float f4 = i2;
                canvas.clipRect(((rectF3.left - f3) - f) / f4, ((rectF3.top - f3) - f2) / f4, ((rectF3.right + f3) - f) / f4, ((rectF3.bottom + f3) - f2) / f4);
                canvas.translate((rectF2.left - f) / f4, (rectF2.top - f2) / f4);
                if (b != i2) {
                    float f5 = b / f4;
                    canvas.scale(f5, f5);
                }
                canvas.drawRenderNode(y35Var.a(i));
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, int i, float f, float f2, float f3, float f4) {
        RectF rectF;
        byte b;
        for (int i2 = 0; i2 < this.b; i2++) {
            y35 y35Var = (y35) this.a.get(i2);
            if (y35Var.a.intersects(f, f2, f3, f4)) {
                if (io4.c(i)) {
                    rectF = y35Var.d;
                } else {
                    rectF = y35Var.c;
                }
                if (io4.c(i)) {
                    b = y35Var.p;
                } else {
                    b = y35Var.o;
                }
                RenderNode a = y35Var.a(i);
                canvas.save();
                canvas.clipRect(y35Var.a);
                canvas.translate(rectF.left, rectF.top);
                float f5 = b;
                canvas.scale(f5, f5);
                canvas.drawRenderNode(a);
                canvas.restore();
            }
        }
    }

    public final z35 d(int i) {
        int F = ct8.F(i);
        if (F != 0) {
            if (F != 1) {
                if (F != 2) {
                    if (F == 3) {
                        this.j = true;
                        return this.i;
                    }
                    gi6.j("Unknown source index: ".concat(io4.B(i)));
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
        y35 y35Var;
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
                y35 y35Var2 = (y35) arrayList.get(i2);
                hp5 hp5Var = this.c;
                boolean z = this.j;
                int width = this.d.getWidth();
                int height = this.d.getHeight();
                RectF rectF = y35Var2.c;
                RectF rectF2 = y35Var2.d;
                float f7 = y35Var2.s;
                byte b = y35Var2.o;
                if (f7 <= 0.0f) {
                    i = i2;
                    ceil = 0;
                } else {
                    i = i2;
                    ceil = ((int) Math.ceil(j4c.f(f7, 0.57735f, 0.5f, 3.0f))) * b;
                }
                float f8 = y35Var2.t;
                byte b2 = y35Var2.p;
                if (f8 <= 0.0f) {
                    ceil2 = 0;
                } else {
                    ceil2 = ((int) Math.ceil(j4c.f(f8, 0.57735f, 0.5f, 3.0f))) * b2;
                }
                RectF rectF3 = y35Var2.r;
                rectF3.set(y35Var2.a);
                float f9 = -((y35Var2.q / 2) + ceil2 + ceil + 1);
                rectF3.inset(f9, f9);
                Rect rect = y35Var2.b;
                int i4 = y35Var2.q;
                if (i4 > 0) {
                    float f10 = i4;
                    rect.left = ((int) Math.floor(rectF3.left / f10)) * i4;
                    rect.top = ((int) Math.floor(rectF3.top / f10)) * i4;
                    rect.right = ((int) Math.ceil(rectF3.right / f10)) * i4;
                    rect.bottom = ((int) Math.ceil(rectF3.bottom / f10)) * i4;
                    rectF.set(rect);
                    rectF.offset(y35Var2.u, y35Var2.v);
                    rectF2.set(rect);
                    rectF2.offset(y35Var2.w, y35Var2.x);
                    byte b3 = y35Var2.p;
                    float f11 = rectF2.left;
                    if (f11 < 0.0f) {
                        y35Var = y35Var2;
                        rectF2.left = (((float) Math.ceil((-f11) / f6)) * b3) + f11;
                    } else {
                        y35Var = y35Var2;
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
                    y35Var.k = rect.width() / y35Var.o;
                    y35Var.l = rect.height() / y35Var.o;
                    y35Var.m = Math.max(1, Math.round(rectF2.width() / y35Var.p));
                    y35Var.n = Math.max(1, Math.round(rectF2.height() / y35Var.p));
                    y35Var.e.setPosition(0, 0, y35Var.k, y35Var.l);
                    RecordingCanvas beginRecording = y35Var.e.beginRecording();
                    beginRecording.save();
                    float f15 = 1.0f / y35Var.o;
                    beginRecording.scale(f15, f15, 0.0f, 0.0f);
                    beginRecording.translate(-rectF.left, -rectF.top);
                    hp5Var.e(beginRecording, rectF);
                    beginRecording.restore();
                    y35Var.e.endRecording();
                    y35Var.f.setPosition(0, 0, y35Var.k, y35Var.l);
                    y35Var.f.beginRecording().drawRenderNode(y35Var.e);
                    y35Var.f.endRecording();
                    y35Var.g.setPosition(0, 0, y35Var.m, y35Var.n);
                    RecordingCanvas beginRecording2 = y35Var.g.beginRecording();
                    float f16 = rectF.left - rectF2.left;
                    float f17 = y35Var.p;
                    beginRecording2.translate(f16 / f17, (rectF.top - rectF2.top) / f17);
                    byte b4 = y35Var.o;
                    byte b5 = y35Var.p;
                    if (b4 != b5) {
                        float f18 = b4 / b5;
                        beginRecording2.scale(f18, f18);
                    }
                    beginRecording2.drawRenderNode(y35Var.f);
                    y35Var.g.endRecording();
                    if (z) {
                        y35Var.h.setPosition(0, 0, y35Var.k, y35Var.l);
                        y35Var.h.beginRecording().drawRenderNode(y35Var.e);
                        y35Var.h.endRecording();
                        y35Var.i.setPosition(0, 0, y35Var.m, y35Var.n);
                        RecordingCanvas beginRecording3 = y35Var.i.beginRecording();
                        float f19 = rectF.left - rectF2.left;
                        float f20 = y35Var.p;
                        beginRecording3.translate(f19 / f20, (rectF.top - rectF2.top) / f20);
                        byte b6 = y35Var.o;
                        byte b7 = y35Var.p;
                        if (b6 != b7) {
                            float f21 = b6 / b7;
                            beginRecording3.scale(f21, f21);
                        }
                        beginRecording3.drawRenderNode(y35Var.h);
                        y35Var.i.endRecording();
                    }
                    i2 = i + 1;
                } else {
                    gi6.j("n must be positive");
                    return;
                }
            } else {
                this.e.setPosition(0, 0, this.d.getWidth(), this.d.getHeight());
                RecordingCanvas beginRecording4 = this.e.beginRecording();
                for (int i5 = 0; i5 < this.b; i5++) {
                    y35 y35Var3 = (y35) arrayList.get(i5);
                    beginRecording4.save();
                    RectF rectF4 = y35Var3.a;
                    RectF rectF5 = y35Var3.c;
                    beginRecording4.clipRect(rectF4);
                    beginRecording4.translate(rectF5.left, rectF5.top);
                    float f22 = y35Var3.o;
                    beginRecording4.scale(f22, f22);
                    beginRecording4.drawRenderNode(y35Var3.e);
                    beginRecording4.restore();
                    beginRecording4.drawRect(y35Var3.a, cyb.Bm);
                    beginRecording4.drawRect(rectF5, cyb.Am);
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
            ((y35) this.a.get(i)).b(this.m, this.n, this.o);
        }
        h();
    }

    public final void g(v45 v45Var) {
        ArrayList arrayList;
        this.b = v45Var.b;
        while (true) {
            int i = this.b;
            arrayList = this.a;
            if (i <= arrayList.size()) {
                break;
            }
            arrayList.add(new y35(arrayList.size()));
        }
        for (int i2 = 0; i2 < this.b; i2++) {
            y35 y35Var = (y35) arrayList.get(i2);
            y35Var.a.set(v45Var.c(i2));
            y35Var.b(this.m, this.n, this.o);
            y35Var.c(this.k);
            int i3 = this.p;
            int i4 = this.q;
            int i5 = this.r;
            int i6 = this.s;
            y35Var.u = i3;
            y35Var.v = i4;
            y35Var.w = i5;
            y35Var.x = i6;
        }
    }

    public final void h() {
        this.p = -a(this.t, this.m);
        this.q = -a(this.u, this.m);
        this.r = -a(this.t, this.n);
        this.s = -a(this.u, this.n);
        for (int i = 0; i < this.b; i++) {
            y35 y35Var = (y35) this.a.get(i);
            int i2 = this.p;
            int i3 = this.q;
            int i4 = this.r;
            int i5 = this.s;
            y35Var.u = i2;
            y35Var.v = i3;
            y35Var.w = i4;
            y35Var.x = i5;
        }
    }
}
