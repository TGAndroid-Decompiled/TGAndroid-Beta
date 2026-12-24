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
public final class m45 {
    public static final ColorMatrixColorFilter v = new ColorMatrixColorFilter(new ColorMatrix());
    public int b;
    public vp5 c;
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
    public final RenderNode e = bw1.q();
    public final l45 f = new l45(this, 1);
    public final l45 g = new l45(this, 2);
    public final l45 h = new l45(this, 3);
    public final l45 i = new l45(this, 4);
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
            k45 k45Var = (k45) this.a.get(i3);
            if (RectF.intersects(k45Var.a, rectF)) {
                if (ho4.c(i)) {
                    rectF2 = k45Var.d;
                } else {
                    rectF2 = k45Var.c;
                }
                if (ho4.c(i)) {
                    b = k45Var.p;
                } else {
                    b = k45Var.o;
                }
                canvas.save();
                float f3 = i2 << 1;
                RectF rectF3 = k45Var.a;
                float f4 = i2;
                canvas.clipRect(((rectF3.left - f3) - f) / f4, ((rectF3.top - f3) - f2) / f4, ((rectF3.right + f3) - f) / f4, ((rectF3.bottom + f3) - f2) / f4);
                canvas.translate((rectF2.left - f) / f4, (rectF2.top - f2) / f4);
                if (b != i2) {
                    float f5 = b / f4;
                    canvas.scale(f5, f5);
                }
                canvas.drawRenderNode(k45Var.a(i));
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, int i, float f, float f2, float f3, float f4) {
        RectF rectF;
        byte b;
        for (int i2 = 0; i2 < this.b; i2++) {
            k45 k45Var = (k45) this.a.get(i2);
            if (k45Var.a.intersects(f, f2, f3, f4)) {
                if (ho4.c(i)) {
                    rectF = k45Var.d;
                } else {
                    rectF = k45Var.c;
                }
                if (ho4.c(i)) {
                    b = k45Var.p;
                } else {
                    b = k45Var.o;
                }
                RenderNode a = k45Var.a(i);
                canvas.save();
                canvas.clipRect(k45Var.a);
                canvas.translate(rectF.left, rectF.top);
                float f5 = b;
                canvas.scale(f5, f5);
                canvas.drawRenderNode(a);
                canvas.restore();
            }
        }
    }

    public final l45 d(int i) {
        int F = vu8.F(i);
        if (F != 0) {
            if (F != 1) {
                if (F != 2) {
                    if (F == 3) {
                        this.j = true;
                        return this.i;
                    }
                    vi6.i("Unknown source index: ".concat(ho4.B(i)));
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
        k45 k45Var;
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
                k45 k45Var2 = (k45) arrayList.get(i2);
                vp5 vp5Var = this.c;
                boolean z = this.j;
                int width = this.d.getWidth();
                int height = this.d.getHeight();
                RectF rectF = k45Var2.c;
                RectF rectF2 = k45Var2.d;
                float f7 = k45Var2.s;
                byte b = k45Var2.o;
                if (f7 <= 0.0f) {
                    i = i2;
                    ceil = 0;
                } else {
                    i = i2;
                    ceil = ((int) Math.ceil(m0c.z(f7, 0.57735f, 0.5f, 3.0f))) * b;
                }
                float f8 = k45Var2.t;
                byte b2 = k45Var2.p;
                if (f8 <= 0.0f) {
                    ceil2 = 0;
                } else {
                    ceil2 = ((int) Math.ceil(m0c.z(f8, 0.57735f, 0.5f, 3.0f))) * b2;
                }
                RectF rectF3 = k45Var2.r;
                rectF3.set(k45Var2.a);
                float f9 = -((k45Var2.q / 2) + ceil2 + ceil + 1);
                rectF3.inset(f9, f9);
                Rect rect = k45Var2.b;
                int i4 = k45Var2.q;
                if (i4 > 0) {
                    float f10 = i4;
                    rect.left = ((int) Math.floor(rectF3.left / f10)) * i4;
                    rect.top = ((int) Math.floor(rectF3.top / f10)) * i4;
                    rect.right = ((int) Math.ceil(rectF3.right / f10)) * i4;
                    rect.bottom = ((int) Math.ceil(rectF3.bottom / f10)) * i4;
                    rectF.set(rect);
                    rectF.offset(k45Var2.u, k45Var2.v);
                    rectF2.set(rect);
                    rectF2.offset(k45Var2.w, k45Var2.x);
                    byte b3 = k45Var2.p;
                    float f11 = rectF2.left;
                    if (f11 < 0.0f) {
                        k45Var = k45Var2;
                        rectF2.left = (((float) Math.ceil((-f11) / f6)) * b3) + f11;
                    } else {
                        k45Var = k45Var2;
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
                    k45Var.k = rect.width() / k45Var.o;
                    k45Var.l = rect.height() / k45Var.o;
                    k45Var.m = Math.max(1, Math.round(rectF2.width() / k45Var.p));
                    k45Var.n = Math.max(1, Math.round(rectF2.height() / k45Var.p));
                    k45Var.e.setPosition(0, 0, k45Var.k, k45Var.l);
                    RecordingCanvas beginRecording = k45Var.e.beginRecording();
                    beginRecording.save();
                    float f15 = 1.0f / k45Var.o;
                    beginRecording.scale(f15, f15, 0.0f, 0.0f);
                    beginRecording.translate(-rectF.left, -rectF.top);
                    vp5Var.e(beginRecording, rectF);
                    beginRecording.restore();
                    k45Var.e.endRecording();
                    k45Var.f.setPosition(0, 0, k45Var.k, k45Var.l);
                    k45Var.f.beginRecording().drawRenderNode(k45Var.e);
                    k45Var.f.endRecording();
                    k45Var.g.setPosition(0, 0, k45Var.m, k45Var.n);
                    RecordingCanvas beginRecording2 = k45Var.g.beginRecording();
                    float f16 = rectF.left - rectF2.left;
                    float f17 = k45Var.p;
                    beginRecording2.translate(f16 / f17, (rectF.top - rectF2.top) / f17);
                    byte b4 = k45Var.o;
                    byte b5 = k45Var.p;
                    if (b4 != b5) {
                        float f18 = b4 / b5;
                        beginRecording2.scale(f18, f18);
                    }
                    beginRecording2.drawRenderNode(k45Var.f);
                    k45Var.g.endRecording();
                    if (z) {
                        k45Var.h.setPosition(0, 0, k45Var.k, k45Var.l);
                        k45Var.h.beginRecording().drawRenderNode(k45Var.e);
                        k45Var.h.endRecording();
                        k45Var.i.setPosition(0, 0, k45Var.m, k45Var.n);
                        RecordingCanvas beginRecording3 = k45Var.i.beginRecording();
                        float f19 = rectF.left - rectF2.left;
                        float f20 = k45Var.p;
                        beginRecording3.translate(f19 / f20, (rectF.top - rectF2.top) / f20);
                        byte b6 = k45Var.o;
                        byte b7 = k45Var.p;
                        if (b6 != b7) {
                            float f21 = b6 / b7;
                            beginRecording3.scale(f21, f21);
                        }
                        beginRecording3.drawRenderNode(k45Var.h);
                        k45Var.i.endRecording();
                    }
                    i2 = i + 1;
                } else {
                    vi6.i("n must be positive");
                    return;
                }
            } else {
                this.e.setPosition(0, 0, this.d.getWidth(), this.d.getHeight());
                RecordingCanvas beginRecording4 = this.e.beginRecording();
                for (int i5 = 0; i5 < this.b; i5++) {
                    k45 k45Var3 = (k45) arrayList.get(i5);
                    beginRecording4.save();
                    RectF rectF4 = k45Var3.a;
                    RectF rectF5 = k45Var3.c;
                    beginRecording4.clipRect(rectF4);
                    beginRecording4.translate(rectF5.left, rectF5.top);
                    float f22 = k45Var3.o;
                    beginRecording4.scale(f22, f22);
                    beginRecording4.drawRenderNode(k45Var3.e);
                    beginRecording4.restore();
                    beginRecording4.drawRect(k45Var3.a, p0c.Bm);
                    beginRecording4.drawRect(rectF5, p0c.Am);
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
            ((k45) this.a.get(i)).b(this.m, this.n, this.o);
        }
        h();
    }

    public final void g(h55 h55Var) {
        ArrayList arrayList;
        this.b = h55Var.b;
        while (true) {
            int i = this.b;
            arrayList = this.a;
            if (i <= arrayList.size()) {
                break;
            }
            arrayList.add(new k45(arrayList.size()));
        }
        for (int i2 = 0; i2 < this.b; i2++) {
            k45 k45Var = (k45) arrayList.get(i2);
            k45Var.a.set(h55Var.c(i2));
            k45Var.b(this.m, this.n, this.o);
            k45Var.c(this.k);
            int i3 = this.p;
            int i4 = this.q;
            int i5 = this.r;
            int i6 = this.s;
            k45Var.u = i3;
            k45Var.v = i4;
            k45Var.w = i5;
            k45Var.x = i6;
        }
    }

    public final void h() {
        this.p = -a(this.t, this.m);
        this.q = -a(this.u, this.m);
        this.r = -a(this.t, this.n);
        this.s = -a(this.u, this.n);
        for (int i = 0; i < this.b; i++) {
            k45 k45Var = (k45) this.a.get(i);
            int i2 = this.p;
            int i3 = this.q;
            int i4 = this.r;
            int i5 = this.s;
            k45Var.u = i2;
            k45Var.v = i3;
            k45Var.w = i4;
            k45Var.x = i5;
        }
    }
}
